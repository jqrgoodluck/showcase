/**
 * 管理看板（页面骨架）
 * 管理端框架：KPI / 状态分布 / 售后工单（原生页面，不用 web-view）
 *
 * 架构约定：
 *   1. 页面只负责 UI 状态与事件分发，不直接发网络请求
 *   2. 数据访问统一走 api/ → core/request.js
 *   3. 跨页面通信走 core/event-bus.js 或 core/router.js
 *
 * 本演示版保留完整的 Page 结构与方法签名，方法体不实现业务逻辑。
 */
const adminApi = require('../../api/admin.js');

Page({
  data: {
    pageTitle: '管理看板',
    mode: 'showcase',
    loading: false,
    modules: [],
  },

  onLoad(options) {
    // TODO（演示版不实现）：解析 options → 调用 api 层初始化页面数据
  },

  onShow() {
    // TODO（演示版不实现）：刷新角标 / 登录态
  },

  onPullDownRefresh() {
    // TODO（演示版不实现）：下拉刷新
  },

  loadStats(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  loadTickets(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  onRefresh(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
});
