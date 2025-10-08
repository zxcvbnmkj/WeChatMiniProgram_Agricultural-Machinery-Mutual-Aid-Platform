// pages/mySubmit/mySubmit.js
Page({

  /**
   * 页面的初始数据
   */
  data: {
    jumpPara:{},
    List:[]

  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    this.setData({jumpPara:options})
    this.getInfo()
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
  getInfo()
  {
    wx.showLoading({
      title: '正在加载ing',
    })
    var userInfo = wx.getStorageSync('userInfo')
    wx.request({
      url: `http://localhost:6001/${this.data.jumpPara.http}`,
      method:"GET",
      data:{
         userName:userInfo.nickName
        //userName:'小张'
      },
      success:(res)=>{
       this.setData({
        List:res.data,
       })
       console.log(res)
       console.log(res.data)
      //  console.log(this.jumpPara.http)
      },
      fail(err)
      {
        console.log(err)
      },
      //关闭加载提示
      complete:()=>{
        wx.hideLoading()
      }
    })
  },
  goBack:function(){
    wx.navigateBack()
  }
})