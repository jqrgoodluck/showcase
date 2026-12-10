/**
 * 轻量事件总线（架构骨架）
 * 用于跨页面通知（登录态变更、购物车角标刷新），避免页面互相引用。
 */
const handlers = {};

function on(name, fn) {
  if (!handlers[name]) handlers[name] = [];
  handlers[name].push(fn);
}

function off(name, fn) {
  if (!handlers[name]) return;
  handlers[name] = handlers[name].filter(function (f) { return f !== fn; });
}

function emit(name, payload) {
  (handlers[name] || []).forEach(function (fn) {
    try { fn(payload); } catch (_) {}
  });
}

module.exports = { on: on, off: off, emit: emit };
