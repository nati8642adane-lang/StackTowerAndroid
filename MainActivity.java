package com.stacktower.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.view.View;
import android.os.Build;

public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state){ super.onCreate(state);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
  web=new WebView(this); setContentView(web);
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false);
  web.setWebChromeClient(new WebChromeClient());
  web.setWebViewClient(new WebViewClient(){ @Override public android.webkit.WebResourceResponse shouldInterceptRequest(WebView v, android.webkit.WebResourceRequest r){ String path=r.getUrl().getPath(); if(!"appassets.androidplatform.net".equals(r.getUrl().getHost()) || path==null || !path.startsWith("/assets/") || path.contains("..")) return null; String f=path.substring(8); String mime=f.endsWith(".html")?"text/html":f.endsWith(".js")?"text/javascript":f.endsWith(".json")?"application/json":f.endsWith(".png")?"image/png":"application/octet-stream"; try { return new android.webkit.WebResourceResponse(mime, f.endsWith(".png")?null:"UTF-8", getAssets().open(f)); } catch(java.io.IOException e){ return new android.webkit.WebResourceResponse("text/plain","UTF-8",404,"Not Found",java.util.Collections.emptyMap(),new java.io.ByteArrayInputStream(new byte[0])); } } @Override public boolean shouldOverrideUrlLoading(WebView v, android.webkit.WebResourceRequest r){ return !r.getUrl().toString().startsWith("https://appassets.androidplatform.net/assets/"); }});
  web.loadUrl("https://appassets.androidplatform.net/assets/index.html");
 }
 @Override public void onBackPressed(){ web.evaluateJavascript("document.dispatchEvent(new KeyboardEvent('keydown',{key:'Escape',bubbles:true}))",null); }
 @Override protected void onPause(){ super.onPause(); web.onPause(); }
 @Override protected void onResume(){ super.onResume(); web.onResume(); }
 @Override protected void onDestroy(){ web.destroy(); super.onDestroy(); }
}
