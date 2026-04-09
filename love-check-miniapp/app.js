App({
  globalData: {
    accessToken: null,
    refreshToken: null,
    userInfo: null,
    baseUrl: 'https://api.yourdomain.com/api/v1'
  },

  onLaunch() {
    this.checkLoginStatus();
  },

  checkLoginStatus() {
    const accessToken = wx.getStorageSync('access_token');
    const refreshToken = wx.getStorageSync('refresh_token');
    const userInfo = wx.getStorageSync('user_info');

    if (accessToken) {
      this.globalData.accessToken = accessToken;
      this.globalData.refreshToken = refreshToken;
      this.globalData.userInfo = userInfo;
    } else {
      wx.redirectTo({
        url: '/pages/login/login'
      });
    }
  },

  setToken(accessToken, refreshToken, userInfo) {
    this.globalData.accessToken = accessToken;
    this.globalData.refreshToken = refreshToken;
    this.globalData.userInfo = userInfo;
    wx.setStorageSync('access_token', accessToken);
    wx.setStorageSync('refresh_token', refreshToken);
    wx.setStorageSync('user_info', userInfo);
  },

  clearToken() {
    this.globalData.accessToken = null;
    this.globalData.refreshToken = null;
    this.globalData.userInfo = null;
    wx.removeStorageSync('access_token');
    wx.removeStorageSync('refresh_token');
    wx.removeStorageSync('user_info');
  }
})
