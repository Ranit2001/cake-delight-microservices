let cart = [];
let filterTimeout = null;
let currentRequestId = 0; // Request token to stop stale concurrent renders

document.addEventListener('DOMContentLoaded', () => {
    loadCakes();

    // Bind order form submission
    const orderForm = document.getElementById('order-form');
    if (orderForm) {
        orderForm.addEventListener('submit', handleOrderSubmit);
    }

    // Manage browser URL hash navigation (#catalog, #cart, #orders)
    window.addEventListener('hashchange', handleHashChange);
    handleHashChange();
});

function handleHashChange() {
    const hash = window.location.hash.replace('#', '') || 'catalog';
    if (['catalog', 'cart', 'orders'].includes(hash)) {
        showSection(`${hash}-section`, false);
    }
}

function showSection(sectionId, updateHash = true) {
    document.querySelectorAll('.page-section').forEach(sec => sec.classList.add('hidden'));

    const targetSection = document.getElementById(sectionId);
    if (targetSection) {
        targetSection.classList.remove('hidden');
    }

    const hashName = sectionId.replace('-section', '');
    if (updateHash) {
        window.location.hash = hashName;
    }

    // Fixed: Removed duplicate loadCakes() call here to prevent double rendering
    if (hashName === 'orders') {
        loadOrders();
    }
}

function showToast(message, type = 'success') {
    const container = document.getElementById('toast-container');
    if (!container) return;

    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.innerText = message;
    container.appendChild(toast);

    setTimeout(() => { toast.remove(); }, 4000);
}

// ----------------------------------------------------
// 1. CATALOG & RATING FETCHING
// ----------------------------------------------------

async function fetchCakeRatingSummary(cakeId) {
    try {
        const res = await fetch(`/api/ratings/cake/${cakeId}/summary`);
        if (res.ok) {
            const summary = await res.json();
            const avgVal = summary.averageScore !== undefined && summary.averageScore !== null
                ? Number(summary.averageScore).toFixed(1)
                : '0.0';
            const totalVal = summary.totalReviews !== undefined && summary.totalReviews !== null
                ? summary.totalReviews
                : 0;

            return `⭐ ${avgVal} / 5.0 (${totalVal})`;
        }
    } catch (e) {
        console.warn(`Could not fetch rating summary for cake ID ${cakeId}:`, e);
    }
    return '⭐ 0.0 / 5.0 (0)';
}

async function fetchCakeReviews(cakeId) {
    try {
        const res = await fetch(`/api/ratings/cake/${cakeId}`);
        if (res.ok) {
            return await res.json();
        }
    } catch (e) {
        console.warn(`Could not fetch reviews list for cake ID ${cakeId}:`, e);
    }
    return [];
}

async function loadCakes() {
    const requestId = ++currentRequestId; // Unique ID for current fetch invocation

    const nameElem = document.getElementById('search-name');
    const minElem = document.getElementById('min-price');
    const maxElem = document.getElementById('max-price');

    const nameVal = nameElem ? nameElem.value.trim() : '';
    const minVal = minElem && minElem.value !== '' ? parseFloat(minElem.value) : null;
    const maxVal = maxElem && maxElem.value !== '' ? parseFloat(maxElem.value) : null;

    const params = new URLSearchParams();
    if (nameVal !== '') {
        params.append('name', nameVal);
    }
    if (minVal !== null && !isNaN(minVal)) {
        params.append('minPrice', minVal);
    }
    if (maxVal !== null && !isNaN(maxVal)) {
        params.append('maxPrice', maxVal);
    }

    const queryString = params.toString();
    const fetchUrl = queryString ? `/api/cakes?${queryString}` : '/api/cakes';

    const container = document.getElementById('cake-list');
    if (container) {
        container.innerHTML = '<p>Loading cakes...</p>'; // Wipes previous contents immediately
    }

    try {
        const response = await fetch(fetchUrl);
        if (!response.ok) throw new Error(`HTTP Status ${response.status}`);

        const cakes = await response.json();

        // Abort render if another search request started while waiting for backend response
        if (requestId !== currentRequestId) return;

        if (!container) return;
        container.innerHTML = '';

        if (!cakes || cakes.length === 0) {
            container.innerHTML = '<p class="no-cakes">No cakes match your search criteria.</p>';
            return;
        }

        // Fetch ratings & reviews concurrently
        const cakeDataList = await Promise.all(cakes.map(async (cake) => {
            const summaryText = await fetchCakeRatingSummary(cake.id);
            const reviews = await fetchCakeReviews(cake.id);
            return { cake, summaryText, reviews };
        }));

        // Re-check request token after async rating fetches
        if (requestId !== currentRequestId) return;

        for (const { cake, summaryText, reviews } of cakeDataList) {
            const priceVal = cake.price ? Number(cake.price) : 0;

            let reviewsHtml = '';
            if (reviews && reviews.length > 0) {
                reviewsHtml = reviews.map(r => {
                    const starsCount = r.score || 5;
                    const reviewText = r.review && r.review.trim() !== '' ? r.review : 'No comment provided';
                    const reviewer = r.customerName ? ` — <strong>${r.customerName}</strong>` : '';
                    return `
                        <div class="review-bubble">
                            <div class="review-stars">${'⭐'.repeat(starsCount)}</div>
                            <div class="review-comment">"${reviewText}"${reviewer}</div>
                        </div>
                    `;
                }).join('');
            } else {
                reviewsHtml = '<p class="no-reviews">No reviews submitted yet.</p>';
            }

            const card = document.createElement('div');
            card.className = 'card';
            card.innerHTML = `
                <img src="${cake.imageUrl || 'https://via.placeholder.com/150'}" alt="${cake.name}">
                <h3>${cake.name}</h3>
                <div class="rating-display">${summaryText}</div>
                <p>${cake.description || ''}</p>
                <p><strong>$${priceVal.toFixed(2)}</strong></p>
                
                <button class="btn-primary" onclick="addToCart(${cake.id}, '${cake.name.replace(/'/g, "\\'")}', ${priceVal})">Add to Cart</button>
                
                <div class="reviews-wrapper">
                    <button class="btn-toggle-reviews" onclick="toggleReviews(${cake.id})">💬 View Reviews (${reviews.length})</button>
                    <div id="reviews-box-${cake.id}" class="reviews-box hidden">
                        ${reviewsHtml}
                    </div>
                </div>
            `;
            container.appendChild(card);
        }
    } catch (err) {
        console.error("loadCakes Exception:", err);
        if (container) {
            container.innerHTML = '<p style="color:#ff5252">Error fetching catalog from API Gateway.</p>';
        }
    }
}

// Single debounced entry point called by inline HTML oninput/onchange
function handleFilterChange() {
    clearTimeout(filterTimeout);
    filterTimeout = setTimeout(() => {
        loadCakes();
    }, 250);
}

function resetFilters() {
    const nameInput = document.getElementById('search-name');
    const minInput = document.getElementById('min-price');
    const maxInput = document.getElementById('max-price');

    if (nameInput) nameInput.value = '';
    if (minInput) minInput.value = '';
    if (maxInput) maxInput.value = '';

    loadCakes();
}

function toggleReviews(cakeId) {
    const box = document.getElementById(`reviews-box-${cakeId}`);
    if (box) {
        box.classList.toggle('hidden');
    }
}

// Explicit window bindings
window.handleFilterChange = handleFilterChange;
window.resetFilters = resetFilters;
window.toggleReviews = toggleReviews;
window.loadCakes = loadCakes;
window.showSection = showSection;

// ----------------------------------------------------
// 2. SHOPPING CART MANAGEMENT
// ----------------------------------------------------

function addToCart(cakeId, cakeName, cakePrice) {
    const existing = cart.find(item => item.cakeId === cakeId);
    if (existing) {
        existing.quantity += 1;
    } else {
        cart.push({ cakeId: cakeId, cakeName: cakeName, unitPrice: Number(cakePrice), quantity: 1 });
    }

    updateCartUI();
    showToast(`🛒 Added "${cakeName}" to cart!`);
}

function removeFromCart(cakeId) {
    const itemIndex = cart.findIndex(i => i.cakeId === cakeId);
    if (itemIndex > -1) {
        const removedName = cart[itemIndex].cakeName;
        cart.splice(itemIndex, 1);
        updateCartUI();
        showToast(`❌ Removed "${removedName}" from cart.`, 'error');
    }
}

function decreaseQuantity(cakeId) {
    const existing = cart.find(i => i.cakeId === cakeId);
    if (existing) {
        existing.quantity -= 1;
        if (existing.quantity <= 0) {
            removeFromCart(cakeId);
        } else {
            updateCartUI();
        }
    }
}

function updateCartUI() {
    const cartCount = document.getElementById('cart-count');
    if (cartCount) {
        cartCount.innerText = cart.reduce((sum, i) => sum + i.quantity, 0);
    }

    const container = document.getElementById('cart-items-container');
    const checkoutBox = document.getElementById('checkout-box');

    if (!container || !checkoutBox) return;

    if (cart.length === 0) {
        container.innerHTML = '<p>Your cart is currently empty.</p>';
        checkoutBox.classList.add('hidden');
        return;
    }

    container.innerHTML = '';
    let total = 0;

    cart.forEach(item => {
        const subtotal = item.unitPrice * item.quantity;
        total += subtotal;
        const div = document.createElement('div');
        div.className = 'cart-item-row';
        div.innerHTML = `
            <div class="cart-details">
                <strong>${item.cakeName}</strong> - $${item.unitPrice.toFixed(2)} x ${item.quantity} = <strong>$${subtotal.toFixed(2)}</strong>
            </div>
            <div class="cart-actions">
                <button class="btn-qty" onclick="addToCart(${item.cakeId}, '${item.cakeName.replace(/'/g, "\\'")}', ${item.unitPrice})">+</button>
                <button class="btn-qty" onclick="decreaseQuantity(${item.cakeId})">-</button>
                <button class="btn-danger" onclick="removeFromCart(${item.cakeId})">Remove</button>
            </div>
        `;
        container.appendChild(div);
    });

    const totalEl = document.getElementById('cart-total-price');
    if (totalEl) totalEl.innerText = total.toFixed(2);
    checkoutBox.classList.remove('hidden');
}

window.addToCart = addToCart;
window.removeFromCart = removeFromCart;
window.decreaseQuantity = decreaseQuantity;

// ----------------------------------------------------
// 3. ORDER SUBMISSION
// ----------------------------------------------------

async function handleOrderSubmit(e) {
    e.preventDefault();

    const nameInput = document.getElementById('customerName');
    const emailInput = document.getElementById('customerEmail');

    if (!nameInput || !emailInput) {
        showToast("Error: Name or email fields missing.", "error");
        return;
    }

    if (cart.length === 0) {
        showToast("Your cart is empty!", "error");
        return;
    }

    const orderRequestDTO = {
        customerName: nameInput.value.trim(),
        customerEmail: emailInput.value.trim(),
        items: cart.map(i => ({ cakeId: parseInt(i.cakeId), quantity: parseInt(i.quantity) }))
    };

    try {
        const response = await fetch('/api/orders', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(orderRequestDTO)
        });

        if (response.ok) {
            const orderResponseDTO = await response.json();
            showToast(`🎉 Order #${orderResponseDTO.id} placed successfully!`, 'success');

            cart = [];
            updateCartUI();
            document.getElementById('order-form').reset();
            showSection('orders-section');
        } else {
            const errData = await response.json().catch(() => null);
            showToast(`Failed to place order. ${errData?.message || ''}`, 'error');
        }
    } catch (err) {
        console.error("Order submission exception:", err);
        showToast('Error connecting to Order Service via Gateway.', 'error');
    }
}

// ----------------------------------------------------
// 4. ORDER HISTORY & BATCH RATING SUBMISSION
// ----------------------------------------------------

async function loadOrders() {
    const container = document.getElementById('orders-list');
    if (!container) return;

    container.innerHTML = '<p>Fetching placed orders...</p>';

    try {
        const response = await fetch('/api/orders');
        if (!response.ok) throw new Error('Order Service unreachable');

        let orders = await response.json();
        container.innerHTML = '';

        if (!orders || orders.length === 0) {
            container.innerHTML = '<p>No placed orders found.</p>';
            return;
        }

        orders.reverse();

        orders.forEach(order => {
            const div = document.createElement('div');
            div.className = 'order-card';

            let unratedItemsHtml = '';
            let ratedItemsHtml = '';
            let ratedCount = 0;
            let hasUnratedItems = false;

            if (order.items && order.items.length > 0) {
                order.items.forEach(item => {
                    const ratingKey = `rated_order_${order.id}_cake_${item.cakeId}`;
                    const savedRatingData = localStorage.getItem(ratingKey);

                    if (savedRatingData) {
                        ratedCount++;
                        let details = { score: 5, review: 'Delicious cake!' };
                        try { details = JSON.parse(savedRatingData); } catch(e) {}

                        ratedItemsHtml += `
                            <div class="rated-detail-row">
                                <span class="rated-cake-name">${item.cakeName || 'Cake ID #' + item.cakeId}</span>
                                <div class="rated-detail-info">
                                    <span class="rated-stars">${'⭐'.repeat(details.score || 5)}</span>
                                    <span class="rated-review">"${details.review || 'No comment'}"</span>
                                </div>
                            </div>
                        `;
                    } else {
                        hasUnratedItems = true;
                        unratedItemsHtml += `
                            <div class="rating-item-box" data-cake-id="${item.cakeId}" id="rating-row-${order.id}-${item.cakeId}">
                                <span>${item.cakeName || 'Cake ID #' + item.cakeId}</span>
                                <div class="rating-form">
                                    <select id="stars-${order.id}-${item.cakeId}">
                                        <option value="5">⭐⭐⭐⭐⭐ (5)</option>
                                        <option value="4">⭐⭐⭐⭐ (4)</option>
                                        <option value="3">⭐⭐⭐ (3)</option>
                                        <option value="2">⭐⭐ (2)</option>
                                        <option value="1">⭐ (1)</option>
                                    </select>
                                    <input type="text" id="comment-${order.id}-${item.cakeId}" placeholder="Write a review...">
                                </div>
                            </div>
                        `;
                    }
                });
            }

            let batchSubmitBtnHtml = '';
            if (hasUnratedItems) {
                batchSubmitBtnHtml = `
                    <div class="batch-submit-wrapper" style="margin-top: 15px; text-align: right;">
                        <button class="btn-primary" id="btn-submit-all-${order.id}" onclick="submitAllRatings(${order.id}, '${(order.customerName || 'Customer').replace(/'/g, "\\'")}')">⭐ Submit All Reviews</button>
                    </div>
                `;
            }

            let ratedDrawerHtml = '';
            if (ratedCount > 0) {
                ratedDrawerHtml = `
                    <div class="rated-drawer-container">
                        <button class="btn-toggle-rated" onclick="toggleRatedItems(${order.id})">
                            <span id="drawer-arrow-${order.id}">►</span> View Rated Items (${ratedCount}/${order.items.length})
                        </button>
                        <div id="rated-box-${order.id}" class="rated-box hidden">
                            ${ratedItemsHtml}
                        </div>
                    </div>
                `;
            }

            const totalPaid = order.totalPrice ? Number(order.totalPrice) : 0;

            div.innerHTML = `
                <div class="order-header">
                    <span>Order #${order.id} - ${order.customerName}</span>
                    <span class="badge">${order.status || 'PLACED'}</span>
                </div>
                <p>Email: ${order.customerEmail}</p>
                <p><strong>Total Paid: $${totalPaid.toFixed(2)}</strong></p>
                <hr>
                ${unratedItemsHtml ? '<h4>Items to Rate:</h4>' + unratedItemsHtml : ''}
                ${batchSubmitBtnHtml}
                ${ratedDrawerHtml}
            `;
            container.appendChild(div);
        });
    } catch (err) {
        console.error("loadOrders Exception:", err);
        container.innerHTML = '<p style="color:#ff5252">Could not load orders from API Gateway.</p>';
    }
}

function toggleRatedItems(orderId) {
    const box = document.getElementById(`rated-box-${orderId}`);
    const arrow = document.getElementById(`drawer-arrow-${orderId}`);
    if (box) {
        box.classList.toggle('hidden');
        if (arrow) {
            arrow.innerText = box.classList.contains('hidden') ? '►' : '▼';
        }
    }
}

window.loadOrders = loadOrders;
window.toggleRatedItems = toggleRatedItems;

// ----------------------------------------------------
// 5. BATCH RATING SUBMISSION
// ----------------------------------------------------

async function submitAllRatings(orderId, customerName) {
    const submitBtn = document.getElementById(`btn-submit-all-${orderId}`);
    if (submitBtn) submitBtn.disabled = true;

    const ratingRows = document.querySelectorAll(`[id^="rating-row-${orderId}-"]`);
    if (ratingRows.length === 0) {
        if (submitBtn) submitBtn.disabled = false;
        return;
    }

    let successCount = 0;

    for (const row of ratingRows) {
        const cakeId = row.getAttribute('data-cake-id');
        const scoreSelect = document.getElementById(`stars-${orderId}-${cakeId}`);
        const commentInput = document.getElementById(`comment-${orderId}-${cakeId}`);

        const scoreVal = scoreSelect ? parseInt(scoreSelect.value) : 5;
        const commentText = commentInput ? commentInput.value.trim() : '';

        const ratingDTO = {
            cakeId: parseInt(cakeId),
            customerName: customerName || 'Anonymous Customer',
            score: scoreVal,
            review: commentText !== '' ? commentText : 'Delicious cake!'
        };

        try {
            const res = await fetch('/api/ratings', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(ratingDTO)
            });

            if (res.ok) {
                successCount++;
                const ratingKey = `rated_order_${orderId}_cake_${cakeId}`;
                localStorage.setItem(ratingKey, JSON.stringify({ score: scoreVal, review: ratingDTO.review }));
            }
        } catch (e) {
            console.error(`Failed to submit rating for cake ID ${cakeId}:`, e);
        }
    }

    if (successCount > 0) {
        showToast(`🎉 Successfully submitted ${successCount} review(s)!`, 'success');
        loadOrders();
        loadCakes();
    } else {
        if (submitBtn) submitBtn.disabled = false;
        showToast('Failed to submit reviews.', 'error');
    }
}

window.submitAllRatings = submitAllRatings;