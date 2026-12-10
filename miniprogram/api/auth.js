/**
 * 认证接口契约（架构骨架）
 * 与后端 AuthController 对应：/api/auth/**
 */
const http = require('../core/request.js');

module.exports = {
  sendCode: function (phone) { return http.post('/api/auth/send-code', { phone: phone }, { auth: false }); },
  login: function (phone, code) {
    return http.post('/api/auth/login', { phone: phone, code: code }, { auth: false });
  },
};
