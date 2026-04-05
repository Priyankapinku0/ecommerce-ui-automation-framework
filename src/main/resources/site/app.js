function getCart(){ return JSON.parse(localStorage.getItem('cart') || '[]'); }
function setCart(cart){ localStorage.setItem('cart', JSON.stringify(cart)); }
function addProduct(id, name, qty){
  const cart = getCart();
  const existing = cart.find(item => item.id === id);
  if(existing){ existing.qty += qty; } else { cart.push({id, name, qty}); }
  setCart(cart);
}
function renderCart(){
  const body = document.getElementById('cart_body');
  const empty = document.getElementById('empty_cart');
  if(!body) return;
  const cart = getCart();
  body.innerHTML = '';
  if(cart.length === 0){ empty.style.display='block'; return; }
  empty.style.display='none';
  cart.forEach((item, index) => {
    const tr = document.createElement('tr');
    tr.innerHTML = `<td>${item.name}</td><td>${item.qty}</td><td><a href="#" class="cart_quantity_delete" data-index="${index}">X</a></td>`;
    body.appendChild(tr);
  });
  document.querySelectorAll('a.cart_quantity_delete').forEach(el => {
    el.addEventListener('click', e => {
      e.preventDefault();
      const index = Number(el.dataset.index);
      const cart = getCart();
      cart.splice(index,1);
      setCart(cart);
      renderCart();
    });
  });
}

document.addEventListener('DOMContentLoaded', () => {
  const searchBtn = document.getElementById('submit_search');
  if(searchBtn){
    searchBtn.addEventListener('click', () => {
      const term = (document.getElementById('search_product').value || '').toLowerCase();
      document.getElementById('searched_title').style.display = 'block';
      document.querySelectorAll('.product-image-wrapper').forEach(card => {
        card.style.display = card.dataset.name.toLowerCase().includes(term) ? 'block' : 'none';
      });
    });
  }
  document.querySelectorAll('a.add-to-cart').forEach(el => {
    el.addEventListener('click', e => {
      e.preventDefault();
      addProduct(1, 'Blue Top', 1);
      document.getElementById('cart_modal').classList.remove('hidden');
    });
  });
  const contBtn = document.querySelector('#cart_modal button');
  if(contBtn){ contBtn.addEventListener('click', ()=> document.getElementById('cart_modal').classList.add('hidden')); }
  const addDetail = document.getElementById('addToCartButton');
  if(addDetail){
    addDetail.addEventListener('click', () => {
      const qty = parseInt(document.getElementById('quantity').value || '1', 10);
      addProduct(1, 'Blue Top', isNaN(qty) ? 1 : qty);
      document.getElementById('detail_modal').classList.remove('hidden');
    });
  }
  renderCart();
});
