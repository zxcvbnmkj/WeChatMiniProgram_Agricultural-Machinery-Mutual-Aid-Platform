import {createStoreBindings} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
Page({

  /**
   * 页面的初始数据
   */
  data: {
      Mlist:[],
      // 这两个是有机者信息
      type:"",
      owner:"",
      page:1,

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
    this.getMachineInfo()
    this.storeBindings = createStoreBindings(this, {
      store,
      fields: ['info'],
      actions: ['addInfo','changeMessage']
    })
  },
onUnload(){
  this.storeBindings.detroyStoreBindings()
},




  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom() {
    this.setData({ 
      page:this.data.page+1
   })
   this.getMachineInfo()

  },

  onPullDownRefresh() {
    this.setData({
      page:1,
      Mlist:[]
    })











    this.getMachineInfo()
    wx.stopPullDownRefresh()
  },

  getMachineInfo()
{
  wx.showLoading({
    title: '正在加载ing',
  })
  wx.request({
    url: `http://localhost:6001/QueryMachienPage`,
    method:"GET",
    data:{
      pageNum:this.data.page,
      pageSize:4
    },
    success:(res)=>{
     this.setData({
      Mlist:[...this.data.Mlist,...res.data],
      //  sum:res.header['X-Total-Count']-0
     })
     console.log(res.data)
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
      status:"待确认"
    },
    success:(res)=>{
     console.log(res.data)
     //  【】号千万不能少[...xxx,...xxx]是两个数组之间的拼接
     this.changeMessage([{nickName:this.data.owner,flag:true,id:res.data}])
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
}
})


