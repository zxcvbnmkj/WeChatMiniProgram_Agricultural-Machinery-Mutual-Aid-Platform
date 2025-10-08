// pages/submitMachine/submitMachine.js
// import {myRequest} from "../../utils/req.js";
Page({
  /**
   * 页面的初始数据
   */
  data: {
      type:"",
      series:"",
      price:"",
      mileageFee:"",
      notes:"",
      scope:"",
      submitList:[
        {title:"农机类型",
        inputName:'inputType'
      },
      {title:"具体型号",
        inputName:'inputSeries'
      },
      {title:"价格（元/亩）",
        inputName:'inputPrice'
      },
      {title:"路程价格",
        inputName:'inputMileageFee'
      },
      {title:"意向范围",
        inputName:'inputScope'
      },
      {title:"备注",
        inputName:'inputNotes'
      },
      ]
      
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


  formsub:function(e){
    var userInfo = wx.getStorageSync('userInfo')
    this.setData({
      type:e.detail.value.inputType,
      series:e.detail.value.inputSeries,
      price:e.detail.value.inputPrice,
      mileageFee:e.detail.value.inputMileageFee,
      notes:e.detail.value.inputNotes,
      scope:e.detail.value.inputScope,

      initValue:''

    //  ['Machineinfo.type']:e.detail.value.inputType,
    //  ['Machineinfo.series']:e.detail.value.inputSeries,
    //  ['Machineinfo.price']:e.detail.value.inputPrice,
    //  ['Machineinfo.mileageFee']:e.detail.value.inputMileageFee,
    //  ['Machineinfo.notes']:e.detail.value.inputNotes,
    //  ['Machineinfo.title']:e.detail.value.inputTitle,
    //  ['Machineinfo.scope']:e.detail.value.inputScope
    })

    //todo发送GET请求
    // myRequest({
    //   url:'/machineInsert?insertMI=this??Machineinfo'
    // })
    wx.showLoading({
      title: '正在加载ing',
    })


    wx.request({
      url: `http://localhost:6001/machineInsert`,
      method:"POST",
      data:{
        // info:this.data.Machineinfo
        owner:userInfo.nickName,
        type:this.data.type,
        series:this.data.series,
        price:this.data.price,
        mileageFee:this.data.mileageFee,
        notes:this.data.notes,
        scope:this.data.scope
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
  },
  goBack:function(){
    wx.navigateBack()
  }
})