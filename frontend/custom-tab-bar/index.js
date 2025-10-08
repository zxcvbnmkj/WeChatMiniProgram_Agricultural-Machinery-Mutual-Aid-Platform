import {storeBindingsBehavior} from '../miniprogram_npm/mobx-miniprogram-bindings/index'
import {store} from '../store/store'
Component({
  options:{
    styleIsolation:"shared"
  },

  behaviors:[storeBindingsBehavior],
    storeBindings:{
        //数据源
        store,
        fields:{
            active:'active',
            info:'info'
        },
        actions:{
          changeActive:'changeActive',
          resetInfo:'resetInfo',
          changeSubmitShow:'changeSubmitShow'
        }
    },




    observers:{
      'info':function(val){
        this.setData({
          'list[3].info':val
        })
      }
    },
  /**
   * 组件的属性列表
   */
  properties: {

  },

  /**
   * 组件的初始数据
   */
  data: {
    show:"",
    "list": [
      {"pagePath":"/pages/searchMachine/searchMachine","text": "找农机",
      "iconPath": "../image/tabBar/searchMachine.png",
       "selectedIconPath": "../image/tabBar/找农机-选中.jpg"},

       {"pagePath":"/pages/searchWork/searchWork","text": "找农活",
      "iconPath": "../image/tabBar/searchWork.png",
      "selectedIconPath": "../image/tabBar/searchWorkSelected.png"},

       {"pagePath":"","text": "发布",
        "iconPath": "../image/tabBar/发布.png",
        "selectedIconPath": "../image/tabBar/发布-选中.png"
      },

    {"pagePath":"/pages/message/message","text": "消息",
      "iconPath": "../image/tabBar/message.png",
    "selectedIconPath": "../image/tabBar/messageSelected.png",
  info:0
},

    {"pagePath":"/pages/me/me","text": "我的",
      "iconPath": "../image/tabBar/me.png",
    "selectedIconPath": "../image/tabBar/meSelect.png"}
    ]
  },

  /**
   * 组件的方法列表
   */
  methods: {
    onChange(event) {
      this.changeActive(event.detail)
      
      if(event.detail==2){
        this.changeSubmitShow(true)
      }else{
        wx.switchTab({
          url: this.data.list[event.detail].pagePath
       })
      }

      if(event.detail==3){
        this.resetInfo()
      }
      
    }
  },
  
  
})