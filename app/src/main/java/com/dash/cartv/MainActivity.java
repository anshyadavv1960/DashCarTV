package com.dash.cartv;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    WebView web;
    LinearLayout bar;
    TextView menuBtn;
    String p = "https://";

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);

        FrameLayout root = new FrameLayout(this);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);

        bar = new LinearLayout(this);
        bar.setBackgroundColor(Color.parseColor("#10151C"));
        bar.setPadding(14, 10, 14, 10);

        TextView b1 = pill("Cockpit", "#00E676", "#0A2E1A");
        TextView b2 = pill("YouTube", "#FF1744", "#2E0A12");
        TextView b3 = pill("Browser", "#2979FF", "#0A1B33");
        TextView b4 = pill("Back", "#B0BEC5", "#1E2732");
        TextView b5 = pill("Full", "#FFD600", "#2B2608");
        bar.addView(b1); bar.addView(b2); bar.addView(b3); bar.addView(b4); bar.addView(b5);

        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setGeolocationEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setUserAgentString("Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120.0.0.0 Mobile Safari/537.36");
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient() {
            public void onGeolocationPermissionsShowPrompt(String o, GeolocationPermissions.Callback c) { c.invoke(o, true, false); }
        });

        col.addView(bar, new LinearLayout.LayoutParams(-1, -2));
        col.addView(web, new LinearLayout.LayoutParams(-1, 0, 1f));
        root.addView(col);

        menuBtn = new TextView(this);
        menuBtn.setText("Menu");
        menuBtn.setTextColor(Color.WHITE);
        menuBtn.setTypeface(null, Typeface.BOLD);
        menuBtn.setPadding(24, 10, 24, 10);
        GradientDrawable fg = new GradientDrawable();
        fg.setColor(Color.parseColor("#CC10151C"));
        fg.setCornerRadius(40f);
        fg.setStroke(2, Color.parseColor("#00E676"));
        menuBtn.setBackground(fg);
        menuBtn.setVisibility(View.GONE);
        FrameLayout.LayoutParams fp = new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.END);
        fp.setMargins(0, 14, 14, 0);
        root.addView(menuBtn, fp);

        b1.setOnClickListener(v -> web.loadUrl(p + "anshyadavclussterworkdev" + ".netlify.app/"));
        b2.setOnClickListener(v -> web.loadUrl(p + "m.youtube" + ".com"));
        b3.setOnClickListener(v -> web.loadUrl(p + "www.google" + ".com"));
        b4.setOnClickListener(v -> { if (web.canGoBack()) web.goBack(); });
        b5.setOnClickListener(v -> { bar.setVisibility(View.GONE); menuBtn.setVisibility(View.VISIBLE); });
        menuBtn.setOnClickListener(v -> { bar.setVisibility(View.VISIBLE); menuBtn.setVisibility(View.GONE); });

        setContentView(root);
        web.loadUrl(p + "anshyadavclussterworkdev" + ".netlify.app/");
    }

    TextView pill(String t, String st, String fl) {
        TextView tv = new TextView(this);
        tv.setText(t);
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(12f);
        tv.setTypeface(null, Typeface.BOLD);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(8, 16, 8, 16);
        GradientDrawable g = new GradientDrawable();
        g.setColor(Color.parseColor(fl));
        g.setCornerRadius(32f);
        g.setStroke(3, Color.parseColor(st));
        tv.setBackground(g);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1f);
        lp.setMargins(5, 0, 5, 0);
        tv.setLayoutParams(lp);
        return tv;
    }

    public void onBackPressed() {
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
