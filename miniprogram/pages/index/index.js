/**
 * 首页（页面骨架）
 * 首页框架：搜索入口 / 运营位 / 快捷分类 / 推荐流
 *
 * 架构约定：
 *   1. 页面只负责 UI 状态与事件分发，不直接发网络请求
 *   2. 数据访问统一走 api/ → core/request.js
 *   3. 跨页面通信走 core/event-bus.js 或 core/router.js
 *
 * 本演示版保留完整的 Page 结构与方法签名，方法体不实现业务逻辑。
 */
const catalogApi = require('../../api/catalog.js');

Page({
  data: {
    pageTitle: '首页',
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

  onSearch(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  onBannerTap(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  loadRecommend(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
});
