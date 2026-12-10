/**
 * 环境配置（架构骨架）
 * 后端地址集中在此，页面与 api 层不允许硬编码 URL。
 */
module.exports = {
  APP_NAME: '云选商城',
  VERSION: '1.0.0',
  MODE: 'showcase',

  // 对应后端 showcase 的 REST 服务；真机需换成已备案 HTTPS 域名
  API_BASE_URL: 'http://localhost:18090',

  REQUEST_TIMEOUT: 15000,
  TOKEN_KEY: 'yx_token',

  // 演示开关：true 时页面走造数占位，false 时走真实接口
  USE_MOCK: true,
};
