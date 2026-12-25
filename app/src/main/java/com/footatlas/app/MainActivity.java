package com.footatlas.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
import androidx.webkit.WebViewAssetLoader;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) { super.onCreate(state);
 WebView view=new WebView(this); setContentView(view);
 view.getSettings().setJavaScriptEnabled(true); view.getSettings().setDomStorageEnabled(true);
 view.getSettings().setAllowFileAccess(false); view.getSettings().setAllowContentAccess(false);
 WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
 view.setWebViewClient(new WebViewClient(){
 @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){return loader.shouldInterceptRequest(r.getUrl());}
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){Uri u=r.getUrl(); if("https".equals(u.getScheme())&&"appassets.androidplatform.net".equals(u.getHost()))return false; if("https".equals(u.getScheme())){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception ignored){}} return true;}
 }); view.loadUrl("https://appassets.androidplatform.net/assets/index.html");
 }
}