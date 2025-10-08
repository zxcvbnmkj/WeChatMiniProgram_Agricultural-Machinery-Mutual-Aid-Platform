// pages/me/me.js
Page({

  /**
   * 页面的初始数据
   */
  data: {
      noLoginBars:["我的农机","我的农田","我的订单","我的收藏","关于平台","清除缓存"],
      LoginBars:["黑名单与屏蔽词","关于平台","清除缓存"],
      
      middileBar:[{name:"我的资料",path:"/image/农田.png",pageUrl:"/pages/myInfo/myInfo"},
      {name:"我的订单",path:"/image/订单.png",pageUrl:"/pages/mySubmit/mySubmit?title=我的订单&&http=myOrder"},
      {name:"我的收藏",path:"/image/收藏.png",pageUrl:"/pages/myCollection/myCollection"}],
      userInfo:{},
      firstBox:[{name:"我发布的农活",image:"/image/农活.jpg",http:"mySubmitWork"},
    {name:"我发布的农机",image:"/image/农机.jpg",http:"mySubmitMachine"}]
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    console.log("页面加载1次")
  },

  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady() {

  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow() {
      var userInfo=wx.getStorageSync("userInfo")
      
      this.setData({userInfo})
      console.log(this.data.userInfo)
  },

  /**
   * 生命周期函数--监听页面隐藏
   */
  onHide() {

  },

  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload() {

  },

  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh() {

  },

  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom() {

  },

  /**
   * 用户点击右上角分享
   */
  onShareAppMessage() {

  },
  thirdBox:function(e){
    console.log(e)
    console.log(e.currentTarget.dataset.name)
    if(e.currentTarget.dataset.name=='清除缓存'){
      console.log("清除缓存!!!")
      wx.removeStorageSync('userInfo')
      this.setData({userInfo:{}})
      this.onLoad()
    }
     if(e.currentTarget.dataset.name=='关于平台'){
       wx.navigateTo({
         url: '../aboutPlatform/aboutPlatform',
       })
    }
     if(e.currentTarget.dataset.name=='黑名单与屏蔽词'){}
  },
  meNOloginTap:function(e){
    // if(e.currentTarget.dataset.name=='清除缓存'){
    //   console.log("清除缓存!!!")
    //   wx.removeStorageSync('userInfo')
    //   this.setData({userInfo:{}})
    //   this.onLoad()
    // }
     if(e.currentTarget.dataset.name=='关于平台'){
       wx.navigateTo({
         url: '../aboutPlatform/aboutPlatform',
       })
    }
     if(e.currentTarget.dataset.name=='我的农田'||e.currentTarget.dataset.name=='我的订单'||e.currentTarget.dataset.name=='我的收藏'||e.currentTarget.dataset.name=='我的农机'){
      wx.navigateTo({
        url: '../login/login',
      })
     }
  }

})