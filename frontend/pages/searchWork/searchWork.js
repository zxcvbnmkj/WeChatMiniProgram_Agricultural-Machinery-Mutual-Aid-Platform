import {createStoreBindings} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
Page({

  data: {
    Wlist:[],
    machineOwner:"",
    machineType:"",
    workPublisher:"",
    workTime:"",
    workPos:"",
    workArea:"",
    id:'',
    page:1
  },

  onLoad(options) {
    this.getWorkInfo()
    this.storeBindings = createStoreBindings(this, {
      store,
      fields: ['info'],
      actions: ['addInfo','changeMessage']
    })
  },
  onUnload(){
    this.storeBindings.detroyStoreBindings()
  },
  onReachBottom() {
    
    this.setData({ 
      page:this.data.page+1
   })
   this.getWorkInfo()

  },
  onPullDownRefresh() {
    this.setData({
      page:1,
      Wlist:[]
    })
    this.getWorkInfo()
    wx.stopPullDownRefresh()
  },

  getWorkInfo()
{
  wx.showLoading({
    title: '正在加载ing',
  })
  wx.request({
    url: `http://localhost:6001/QueryWorkPage`,
    method:"GET",
    data:{
      pageNum:this.data.page,
      pageSize:5
    },
    success:(res)=>{
     this.setData({
      Wlist:[...this.data.Wlist,...res.data],
      //  sum:res.header['X-Total-Count']-0
      id:res.data
     })
     console.log(res)
    
    //  this.getOrderID([res.data])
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
      status:"未完成"
    },
    success:(res)=>{
     console.log(res.data)
     this.changeMessage([{nickName:e.currentTarget.dataset.workpublisher,flag:false,id:res.data}])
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
  })}
})
