/**
 * 路由封装（架构骨架）
 * 统一 navigate / redirect / switchTab，避免页面里散落字符串 URL。
 */
const PAGES = {
  index: '/pages/index/index',
  category: '/pages/category/category',
  cart: '/pages/cart/cart',
  profile: '/pages/profile/profile',
  detail: '/pages/detail/detail',
  orders: '/pages/orders/orders',
  admin: '/pages/admin/admin',
};

const TABS = ['index', 'category', 'cart', 'profile'];

function go(key, query) {
  const path = PAGES[key] || key;
  const url = query ? path + '?' + serialize(query) : path;
  if (TABS.indexOf(key) >= 0) {
    wx.switchTab({ url: path });
  } else {
    wx.navigateTo({ url: url });
  }
}

function serialize(obj) {
  return Object.keys(obj)
    .map(function (k) { return encodeURIComponent(k) + '=' + encodeURIComponent(obj[k]); })
    .join('&');
}

module.exports = { PAGES: PAGES, go: go, back: function () { wx.navigateBack(); } };
