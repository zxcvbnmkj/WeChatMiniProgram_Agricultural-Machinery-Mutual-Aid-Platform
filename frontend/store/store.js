//在这个JS文件中，专门用来创建 Store 的实例对象
import {action, observable} from 'mobx-miniprogram'
 
export const store = observable({
    active:0,
    info:0,
    //发布栏初始隐藏
    submitShow:false,
    showEmpty:true,


    Message:[
//       {
//       nickName:"as",
//     flag:true,
//   id:"100"},
//   {nickName:"fs",flag:false,
// id:"200"}
],
   
    //action方法
  
    changeMessage:action(function(object){
       this.Message=[...object,...this.Message]
    }),
   


    changeActive:action(function(step){
        this.active = step
    }),
    addInfo:action(function(){
        this.info +=1
        this.showEmpty=false
    }),
    changeEmpty:action(function(){
      this.showEmpty=false
  }),
  openEmpty:action(function(){
    this.showEmpty=true
}),
    resetInfo:action(function(){
      this.info=0
    }),
    //形参status未true或者false
    changeSubmitShow:action(function(status){
      this.submitShow=status
    }),

  
})

