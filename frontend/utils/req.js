//异步请求
//请求次数
let AJAXtimes=0;
//myRequest是一个函数名，params是它的参数，大括号内的是函数体
export const myRequest=(params)=>{
  wx.showLoading({
    title: '请求已发送，加载中',
  })
    const baseUrl = "http://localhost:6001";
    //resolve表示已完成，reject表示失败，它们都是promise中的
    return new Promise((resolve, reject) => {
        wx.request({
            url: baseUrl + params.url,
            //result是请求成功后的返回形参
            success: (result) => {
                resolve(result.data)
            },
            fail: (err) => {
                reject(err)
            },
            complete:()=>{
              AJAXtimes--;
              if(AJAXtimes===0){
                wx.hideLoading();
              }
            }
        });
    })
}