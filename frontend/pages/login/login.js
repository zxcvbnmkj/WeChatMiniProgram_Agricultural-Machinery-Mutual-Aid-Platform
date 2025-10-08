// pages/login/login.js
Page({

  /**
   * 页面的初始数据
   */
  data: {
     windowsHeight:wx.getSystemInfoSync().screenHeight,
     userInfo:{}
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
  UsersLogin(e)
  {
    wx.getUserProfile({
      //desc是getUserProfile方法的必填对象
      desc: '用于获取用户资料', 
      success: (res) => {
        this.setData({
          userInfo: res.userInfo,
        })
        //获取到的用户信息只有2个，昵称和头像
        wx.setStorageSync('userInfo', res.userInfo)

        // 查询数据库中是否有这名用户了,没有则插入这名用户,有则不执行操作
        wx.request({
          url: `http://localhost:6001/NameUrl`,
          method:"POST",
          data:{
            nickName:this.data.userInfo.nickName,
            avatarUrl:this.data.userInfo.avatarUrl,
            //这两项不存也要写出来，否则json无法转换为字符串
            phone:"",
            pos:""
          },
          success:(res)=>{
           console.log(res)
          },
          fail(err)
          {
            console.log(err)
          }
        })


        wx.navigateBack()
      }
    })   
  }
})