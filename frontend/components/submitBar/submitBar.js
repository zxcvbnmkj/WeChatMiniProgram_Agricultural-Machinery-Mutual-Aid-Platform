import {storeBindingsBehavior} from 'mobx-miniprogram-bindings'
import {store} from '../../store/store'
Component({


  behaviors:[storeBindingsBehavior],
  storeBindings:{
      //数据源
      store,
      fields:{
          submitShow:'submitShow'
      },
      actions:{
        changeSubmitShow:'changeSubmitShow'
      }
  },
  properties: {

  },

  /**
   * 组件的初始数据
   */
  data: {
    submitPhoto:[
      {
        photoPath:'../../image/submit/submitMachine.png',
        name:"发布农机",
        path:"/pages/submitMachine/submitMachine"
      },
      {
        photoPath:'../../image/submit/submitWork.png',
        name:"发布农活",
        path:"/pages/submitWork/submitWork"
      }
    ]
  },

  /**
   * 组件的方法列表
   */
  methods: {
    onClose() {
      this.changeSubmitShow(false)
    },

  }
})
