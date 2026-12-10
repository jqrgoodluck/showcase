/**
 * 商品详情（页面骨架）
 * 详情框架：主图与价格 / 规格参数 / 购买须知 / 底部操作
 *
 * 架构约定：
 *   1. 页面只负责 UI 状态与事件分发，不直接发网络请求
 *   2. 数据访问统一走 api/ → core/request.js
 *   3. 跨页面通信走 core/event-bus.js 或 core/router.js
 *
 * 本演示版保留完整的 Page 结构与方法签名，方法体不实现业务逻辑。
 */
const catalogApi = require('../../api/catalog.js');
const orderApi = require('../../api/order.js');

Page({
  data: {
    pageTitle: '商品详情',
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

  onAddToCart(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  onBuyNow(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
  onFavorite(e) {
    // TODO（演示版不实现）：通过 api 层取数 / 触发事件 / 路由跳转
  },
});
