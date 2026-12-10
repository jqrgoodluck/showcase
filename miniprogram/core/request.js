/**
 * 统一请求通道（架构骨架）
 *
 * 横切关注点集中在这一层：baseURL、token 注入、超时、统一响应解包、错误码归一、traceId 透传。
 * 页面与 api 层不直接调用 wx.request，保证将来换 HTTP 客户端只改这一处。
 *
 * 演示版保留完整框架结构，不做真实业务调用。
 */
const env = require('../config/env.js');

function request(path, method, data, options) {
  const opt = options || {};
  const url = path.indexOf('http') === 0 ? path : env.API_BASE_URL + path;

  return new Promise(function (resolve, reject) {
    wx.request({
      url: url,
      method: method || 'GET',
      data: data || {},
      timeout: opt.timeout || env.REQUEST_TIMEOUT,
      header: Object.assign(
        { 'Content-Type': 'application/json' },
        opt.auth === false ? {} : { Authorization: 'Bearer ' + getToken() },
        opt.header || {}
      ),
      success: function (res) {
        const body = res.data || {};
        // 后端统一响应体 R<T>：{ code, message, data, timestamp, traceId }
        if (body.code === 0) {
          resolve(body);
        } else {
          reject({ code: body.code, message: body.message || '请求失败', traceId: body.traceId });
        }
      },
      fail: function (err) {
        reject({ code: -1, message: err.errMsg || '网络异常' });
      },
    });
  });
}

function getToken() {
  try {
    return wx.getStorageSync(env.TOKEN_KEY) || '';
  } catch (_) {
    return '';
  }
}

function setToken(token) {
  try {
    wx.setStorageSync(env.TOKEN_KEY, token || '');
  } catch (_) {}
}

module.exports = {
  get: function (path, query, options) { return request(path, 'GET', query, options); },
  post: function (path, body, options) { return request(path, 'POST', body, options); },
  put: function (path, body, options) { return request(path, 'PUT', body, options); },
  del: function (path, body, options) { return request(path, 'DELETE', body, options); },
  getToken: getToken,
  setToken: setToken,
};
