/**
 * 商品目录接口契约（架构骨架）
 * 与后端 CatalogController 一一对应：/api/catalog/**
 */
const http = require('../core/request.js');

module.exports = {
  products: function (query) { return http.get('/api/catalog/products', query); },
  detail: function (id) { return http.get('/api/catalog/products/' + id); },
  search: function (keyword) { return http.get('/api/catalog/search', { keyword: keyword }); },
  related: function (id) { return http.get('/api/catalog/related/' + id); },
};
