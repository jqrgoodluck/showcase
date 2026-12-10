/**
 * 商品卡片（组件骨架）
 * 展示商品主图、标题、价格与标签；演示 properties / observers 规范
 *
 * 演示版只声明对外契约，不实现业务方法。
 */
Component({
  properties: {
    product: { type: Object, value: {} },
    mode: { type: String, value: 'grid' },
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
