/**
 * 订单接口契约（架构骨架）
 * 与后端 OrderController 对应：/api/orders/**
 */
const http = require('../core/request.js');

module.exports = {
  create: function (payload) { return http.post('/api/orders', payload); },
  pay: function (id) { return http.post('/api/orders/' + id + '/pay'); },
  listByUser: function (userId) { return http.get('/api/orders/user/' + userId); },
  listAll: function () { return http.get('/api/orders'); },
};
