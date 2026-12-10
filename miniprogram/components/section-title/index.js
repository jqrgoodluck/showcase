/**
 * 区块标题（组件骨架）
 * 统一区块头部；演示 slot 与外部样式类 externalClasses
 *
 * 演示版只声明对外契约，不实现业务方法。
 */
Component({
  properties: {
    title: { type: String, value: '' },
    extra: { type: String, value: '' },
  },

  data: {},

  lifetimes: {
    attached: function () {
      // TODO（演示版不实现）：根据 properties 初始化内部状态
    },
  },

  methods: {
    onTap: function () {
      // 通过 triggerEvent 向页面冒泡，组件不直接改页面数据
      this.triggerEvent('tap', { id: this.data.id });
    },
  },
});
