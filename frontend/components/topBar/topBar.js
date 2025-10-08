// components/topBar/topBar.js
Component({
  /**
   * 组件的属性列表
   */
  properties: {
    navigatorBarTilie:String,
    url:String
  },

  /**
   * 组件的初始数据
   */
  data: {
    paddingTopNum:100
  },

  /**
   * 组件的方法列表
   */
  methods: {

  },
  pageLifetimes:{
    show:function(){
      this.setData({
        paddingTopNum:wx.getSystemInfoSync().statusBarHeight
      })
      console.log(this.data.paddingTopNum)
    }
    
  }
})
