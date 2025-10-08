// pages/myInfo/myInfo.js
Page({

  /**
   * 页面的初始数据
   */
  data: {
      phone:"",
      pos:""
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {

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
  goBack:function(){
    wx.navigateBack()
  },

  formsub:function(e){
    console.log(e)
    var userInfo = wx.getStorageSync('userInfo')
    this.setData({
      phone:e.detail.value.inputPhone,
      pos:e.detail.value.inputPos,
    })
    
    wx.showLoading({
      title: '正在加载ing',
    })

    wx.request({
      url: `http://localhost:6001/PhonePos`,
      method:"POST",
      data:{
        phone:this.data.phone,
        pos:this.data.pos,
        nickName:userInfo.nickName,
        avatarUrl:''
      },
      success:(res)=>{
       console.log(res)
      },
      fail(err)
      {
        console.log(err)
      },
      //关闭加载提示
      complete:()=>{
        wx.hideLoading()
        this.setData()
      }
    })
  }
})