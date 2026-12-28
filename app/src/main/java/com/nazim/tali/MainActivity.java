package com.nazim.tali;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;
public class MainActivity extends Activity{
WebView w;
protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);
WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);
w.setWebViewClient(new WebViewClient());w.loadUrl("file:///android_asset/www/index.html");}
public void onBackPressed(){if(w!=null&&w.canGoBack())w.goBack();else super.onBackPressed();}
}
