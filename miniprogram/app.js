/**
 * 小程序入口（架构骨架）
 *
 * 演示重点：全局只做三件事 —— 注入环境配置、注册全局态、挂生命周期钩子。
 * 业务数据获取一律下沉到 api/ 与 core/，入口不写业务逻辑。
 */
const env = require('./config/env.js');
const bus = require('./core/event-bus.js');

App({
  globalData: {
    appName: env.APP_NAME,
    version: env.VERSION,
    mode: env.MODE,
    apiBaseUrl: env.API_BASE_URL,
    token: '',
  },

  onLaunch() {
    // TODO（演示版不实现）：静默登录、拉取远程配置、检查版本更新
    // 正式版链路：api/auth.js → core/request.js → 后端 /api/auth/login
  },

  onShow() {
    // TODO（演示版不实现）：会话续期、订单状态同步
  },

  onHide() {
    // TODO（演示版不实现）：埋点上报
  },

  /** 供各页面复用的全局事件通道，避免页面间直接耦合 */
  bus,
});
