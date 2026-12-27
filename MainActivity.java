package com.bombastic.shadowninja;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private WebView gameView;
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().getDecorView().setSystemUiVisibility(
      View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
      View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    gameView = new WebView(this);
    WebSettings s = gameView.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setUseWideViewPort(true);
    s.setLoadWithOverviewMode(true);
    gameView.setWebViewClient(new WebViewClient());
    setContentView(gameView);
    gameView.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() {
    if (gameView != null && gameView.canGoBack()) gameView.goBack();
    else super.onBackPressed();
  }
}
