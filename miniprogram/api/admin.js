/**
 * 管理端接口契约（架构骨架）
 * 与后端 AdminController 对应：/api/admin/**
 */
const http = require('../core/request.js');

module.exports = {
  stats: function () { return http.get('/api/admin/stats'); },
  products: function () { return http.get('/api/admin/products'); },
};
