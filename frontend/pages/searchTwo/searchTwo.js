import {createStoreBindings} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
Page({

  /**
   * 页面的初始数据
   */
  data: {
    Wlist:[],
    machineOwner:"",
    machineType:"",
    workPublisher:"",
    workTime:"",
    workPos:"",
    workArea:"",
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    // this.getWorkInfo()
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
  // onUnload() {
  //   this.storeBindings.detroyStoreBindings()
  // },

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
  search:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })

    wx.request({
      url: `http://localhost:6001/searchWork`,
      method:"GET",
      data:{
       userInput:e.detail.value
      },
      success:(res)=>{
        this.setData({
          Wlist:res.data,
         })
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
  receiveOrder(e){
    wx.showLoading({
      title: '请求提交成功',
    })
    var userInfo = wx.getStorageSync('userInfo')
    wx.request({
      url: `http://localhost:6001/orderInsert`,
      method:"POST",
      data:{
        machineType:e.currentTarget.dataset.machinetype,
        machineOwner:userInfo.nickName,
        workPublisher:e.currentTarget.dataset.workpublisher,
        workTime:e.currentTarget.dataset.worktime,
        workPos:e.currentTarget.dataset.workpos,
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
        this.addInfo()
      }
    })},
    goBack:function(){
      wx.navigateBack()
    }
})