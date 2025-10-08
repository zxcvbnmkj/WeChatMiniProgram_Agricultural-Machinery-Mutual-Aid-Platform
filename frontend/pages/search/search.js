import {createStoreBindings} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
Page({

  /**
   * 页面的初始数据
   */
  data: {
    Mlist:[],
    type:"",
    owner:"",


    show: false,


    time:"",
    pos:"",
    area:"",
    submitList:[
      {title:"作业时间",
      inputName:'inputTime'
    },
    {title:"农田地址",
      inputName:'inputFarmlandPos'
    },
    {title:"亩数",
      inputName:'inputArea'
    },
    ]
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {
    //this.getMachineInfo()
    this.storeBindings = createStoreBindings(this, {
      store,
      fields: ['info'],
      actions: ['addInfo']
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
    this.storeBindings.detroyStoreBindings()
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
  //当键盘输入回车时触发
  search:function(e){
    wx.showLoading({
      title: '正在加载ing',
    })

    wx.request({
      url: `http://localhost:6001/searchMachine`,
      method:"GET",
      data:{
       userInput:e.detail.value
      },
      success:(res)=>{
        this.setData({
          Mlist:res.data,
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
  bookMachine(e){
    this.setData({
      show: true ,
      type:e.currentTarget.dataset.type,
      owner:e.currentTarget.dataset.owner
    })
  },
  formsub:function(e){
    var userInfo = wx.getStorageSync('userInfo')
    this.setData({
      time:e.detail.value.inputTime,
      pos:e.detail.value.inputFarmlandPos,
      area:e.detail.value.inputArea,
   })
    wx.showLoading({
      title: '请求提交成功',
    })
    wx.request({
      url: `http://localhost:6001/orderInsert`,
      method:"POST",
      data:{
        machineOwner:this.data.owner,
        machineType:this.data.type,
  
  
        workPublisher:userInfo.nickName,
        workTime:this.data.time,
        workPos:this.data.pos,
        workArea:this.data.area,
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
        this.setData({ 
          show: false,
         })
         this.addInfo()
  
      }
    })
  },
  onClickHide() {
    this.setData({ show: false });
  },
  goBack:function(){
    wx.navigateBack()
  }
})