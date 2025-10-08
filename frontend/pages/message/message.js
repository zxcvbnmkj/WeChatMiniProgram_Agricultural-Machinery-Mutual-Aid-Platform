import {createStoreBindings} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
const AppUtil = require('../../utils/util')
Page({

  /**
   * 页面的初始数据
   */
  data: {
    confirmList:[],
    informWorkPublisherList:[]
    
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    this.storeBindings = createStoreBindings(this, {
      store,
      fields: ['Message','showEmpty'],
      actions: ['changeEmpty','openEmpty']
    })

    this.comfirm()
    this.informWorkPublisher()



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
    this.setData({
      confirmList:[],
    informWorkPublisherList:[]
    })
    this.comfirm()
    this.informWorkPublisher()
    wx.stopPullDownRefresh()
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

  comfirm:function(e){
    var userInfo = wx.getStorageSync('userInfo')
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/ownerConfirm`,
      method:"GET",
      data:{
         machineOwner:userInfo.nickName,
        // machineOwner:"老魏"
      },
      success:(res)=>{
       console.log(res)
      this.setData({
        confirmList:[...this.data.confirmList,...res.data]
      })
      if(res.data.length!=0){
        this.changeEmpty()
      }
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
  changeStatusY:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/changeStatus`,
      method:"GET",
      data:{
         id:e.currentTarget.dataset.id,
         status:'未完成'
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
        if(AppUtil.isNull(this.Message)&&AppUtil.isNull(this.data.confirmList)&&AppUtil.isNull(this.data.informWorkPublisherList)){
          console.log("开启空状态")
         this.openEmpty()
       }
      }
    })
  },
  changeStatusN:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/changeStatus`,
      method:"GET",
      data:{
        id:e.currentTarget.dataset.id,
         status:'机手拒接'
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
        if(AppUtil.isNull(this.Message)&&AppUtil.isNull(this.data.confirmList)&&AppUtil.isNull(this.data.informWorkPublisherList)){
          console.log("开启空状态")
         this.openEmpty()
       }
      }
    })
  },
  completed:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/changeStatus`,
      method:"GET",
      data:{
        id:e.currentTarget.dataset.id,
         status:'已完成'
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
        if(AppUtil.isNull(this.Message)&&AppUtil.isNull(this.data.confirmList)&&AppUtil.isNull(this.data.informWorkPublisherList)){
          console.log("开启空状态")
         this.openEmpty()
       }
      }
    })
  },
  NOTcompleted:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/changeStatus`,
      method:"GET",
      data:{
        id:e.currentTarget.dataset.id,
         status:'订单中断'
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
        if(AppUtil.isNull(this.Message)&&AppUtil.isNull(this.data.confirmList)&&AppUtil.isNull(this.data.informWorkPublisherList)){
          console.log("开启空状态")
         this.openEmpty()
       }
      }
    })
  },
  informWorkPublisher:function(e){
    var userInfo = wx.getStorageSync('userInfo')
    wx.showLoading({
      title: '正在加载ing',
    })
    wx.request({
      url: `http://localhost:6001/informWorkPublisher`,
      method:"GET",
      data:{
         workPublisher:userInfo.nickName,
      
      },
      success:(res)=>{
       console.log(res)
      this.setData({
        informWorkPublisherList:res.data
      })
      if(res.data.length!=0){
        this.changeEmpty()
      }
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
  }


  

})

