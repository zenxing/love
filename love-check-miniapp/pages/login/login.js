const app = getApp();

Page({
  data: {
    
  },

  onLoad() {
    
  },

  handleLogin() {
    wx.showLoading({
      title: '登录中...'
    });

    wx.login({
      success: (res) => {
        if (res.code) {
          this.doLogin(res.code);
        } else {
          wx.hideLoading();
          wx.showToast({
            title: '登录失败',
            icon: 'error'
          });
        }
      },
      fail: () => {
        wx.hideLoading();
        wx.showToast({
          title: '登录失败',
          icon: 'error'
        });
      }
    });
  },

  doLogin(code) {
    wx.request({
      url: app.globalData.baseUrl + '/auth/login',
      method: 'POST',
      data: {
        code: code
      },
      success: (res) => {
        wx.hideLoading();
        if (res.data.code === 0) {
          const data = res.data.data;
          app.setToken(data.accessToken, data.refreshToken, data.userInfo);
          
          if (data.userInfo.isBinded) {
            wx.switchTab({
              url: '/pages/index/index'
            });
          } else {
            wx.redirectTo({
              url: '/pages/bind/bind'
            });
          }
        } else {
          wx.showToast({
            title: res.data.message || '登录失败',
            icon: 'error'
          });
        }
      },
      fail: () => {
        wx.hideLoading();
        wx.showToast({
          title: '网络错误',
          icon: 'error'
        });
      }
    });
  }
});
