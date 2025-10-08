// pages/submitWork/submitWork.js
Page({

  /**
   * 页面的初始数据
   */
  data: {
    workType:"",
    workDescribe:"",
    workPos:"",
    workTime:"",

    submitList:[
      {
        title:"农活类型",
        inputName:'WorkType'
      },
      {
        title:"需求描述",
        inputName:'WorkDescribe'
      },
      {
        title:"作业地址",
        inputName:'WorkPos'
      },
      {
        title:"作业时间",
        inputName:'WorkTime'
      },
    ]
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    this.setData({
    
    })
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

  formsub:function(e){
    var userInfo = wx.getStorageSync('userInfo')
    this.setData({
      workType:e.detail.value.WorkType,
      workDescribe:e.detail.value.WorkDescribe,
      workPos:e.detail.value.WorkPos,
      workTime:e.detail.value.WorkTime,

    })

  
    wx.showLoading({
      title: '正在加载ing',
    })


    wx.request({
      url: `http://localhost:6001/workInsert`,
      method:"POST",
      data:{
        publisher:userInfo.nickName,
        workType:this.data.workType,
        workDescribe:this.data.workDescribe,
        workPos:this.data.workPos,
        workTime:this.data.workTime,
      
      },
      success:(res)=>{
       console.log(res)
       this.setData({
        initValue:''
       })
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
  },
  goBack:function(){
    wx.navigateBack()
  }
})