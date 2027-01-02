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
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.webkit.*;
import android.widget.*;

public class MainActivity extends Activity {
    WebView web;
    LinearLayout hub, topBar, safetyOverlay;
    TextView showBtn, favTitle;
    FrameLayout root, fullVideoContainer;
    View customView;
    WebChromeClient.CustomViewCallback customCallback;
    boolean soundOnly = false;
    String p = "https://";

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);

        root = new FrameLayout(this);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor("#3D0E12"), Color.parseColor("#14080B"), Color.parseColor("#0A0A0D")}));

        LinearLayout mainCol = new LinearLayout(this);
        mainCol.setOrientation(LinearLayout.VERTICAL);

        topBar = new LinearLayout(this);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(20, 14, 20, 14);

        TextView btnBrowser = topPill("Browser", true);
        TextView btnCluster = topPill("Cluster", false);

        EditText search = new EditText(this);
        search.setHint("Search or enter address");
        search.setHintTextColor(Color.parseColor("#B0A0A2"));
        search.setTextColor(Color.WHITE);
        search.setTextSize(14f);
        search.setSingleLine(true);
        search.setImeOptions(EditorInfo.IME_ACTION_GO);
        search.setPadding(30, 14, 30, 14);
        GradientDrawable sb = new GradientDrawable();
        sb.setColor(Color.parseColor("#2EFFFFFF"));
        sb.setCornerRadius(50f);
        search.setBackground(sb);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(0, -2, 1f);
        sp.setMargins(12, 0, 12, 0);

        TextView btnFull = topPill("Full", false);
        topBar.addView(btnBrowser); topBar.addView(btnCluster); topBar.addView(search, sp); topBar.addView(btnFull);
        mainCol.addView(topBar, new LinearLayout.LayoutParams(-1, -2));

        hub = new LinearLayout(this);
        hub.setOrientation(LinearLayout.VERTICAL);
        hub.setPadding(32, 16, 32, 20);

        favTitle = new TextView(this);
        favTitle.setText("Favorites");
        favTitle.setTextColor(Color.WHITE);
        favTitle.setTextSize(18f);
        favTitle.setTypeface(null, Typeface.BOLD);
        favTitle.setPadding(8, 0, 0, 18);
        hub.addView(favTitle);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);

        String[][] favs = {
            {"YouTube", "YT", p + "m.youtube" + ".com"},
            {"Google", "G", p + "www.google" + ".com"},
            {"Cluster", "CP", p + "anshyadavclussterworkdev" + ".netlify.app/"},
            {"Netflix", "N", p + "www.netflix" + ".com"},
            {"Prime", "PV", p + "www.primevideo" + ".com"},
            {"Hotstar", "HS", p + "www.hotstar" + ".com"},
            {"Spotify", "SP", p + "open.spotify" + ".com"},
            {"Maps", "MP", p + "maps.google" + ".com"}
        };

        for (String[] f : favs) {
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setPadding(8, 12, 8, 12);

            FavIcons icon = new FavIcons(this, f[1]);
            item.addView(icon, new LinearLayout.LayoutParams(132, 132));

            TextView lbl = new TextView(this);
            lbl.setText(f[0]);
            lbl.setTextColor(Color.parseColor("#EAEAEA"));
            lbl.setTextSize(12f);
            lbl.setGravity(Gravity.CENTER);
            lbl.setSingleLine(true);
            lbl.setPadding(0, 10, 0, 0);
            item.addView(lbl);

            item.setOnClickListener(v -> {
                if (soundOnly && !f[1].equals("SP") && !f[1].equals("CP") && !f[1].equals("MP")) {
                    Toast.makeText(this, "Sound Only Mode: Only Audio & Cluster allowed", Toast.LENGTH_SHORT).show();
                    return;
                }
                styleTop(btnBrowser, false);
                openUrl(f[2]);
            });
            GridLayout.LayoutParams gp = new GridLayout.LayoutParams();
            gp.width = 0;
            gp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            grid.addView(item, gp);
        }
        hub.addView(grid);
        mainCol.addView(hub, new LinearLayout.LayoutParams(-1, 0, 1f));

        web = new WebView(this);
        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setGeolocationEnabled(true);
        ws.setMediaPlaybackRequiresUserGesture(false);
        ws.setUserAgentString("Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Chrome/120.0.0.0 Mobile Safari/537.36");

        String adJs = "javascript:(function(){setInterval(function(){var s=document.querySelector('.ytp-ad-skip-button,.ytp-skip-ad-button');if(s)s.click();var a=document.querySelector('.ad-showing video');if(a&&isFinite(a.duration))a.currentTime=a.duration;document.querySelectorAll('ytm-promoted-sparkles-web-renderer,ytm-companion-ad-renderer,.ad-container,#player-ads').forEach(e=>e.style.display='none');},600);})();";
        web.setWebViewClient(new WebViewClient() { public void onPageFinished(WebView v, String u) { v.loadUrl(adJs); } });

        fullVideoContainer = new FrameLayout(this);
        fullVideoContainer.setBackgroundColor(Color.BLACK);
        fullVideoContainer.setVisibility(View.GONE);

        web.setWebChromeClient(new WebChromeClient() {
            public void onGeolocationPermissionsShowPrompt(String o, GeolocationPermissions.Callback c) { c.invoke(o, true, false); }
            public void onShowCustomView(View view, CustomViewCallback cb) {
                if (customView != null) { cb.onCustomViewHidden(); return; }
                customView = view; customCallback = cb;
                fullVideoContainer.addView(view, new FrameLayout.LayoutParams(-1, -1));
                fullVideoContainer.setVisibility(View.VISIBLE);
                topBar.setVisibility(View.GONE);
            }
            public void onHideCustomView() {
                if (customView == null) return;
                fullVideoContainer.removeView(customView);
                fullVideoContainer.setVisibility(View.GONE);
                customView = null;
                if (customCallback != null) customCallback.onCustomViewHidden();
                topBar.setVisibility(View.VISIBLE);
            }
        });

        web.setVisibility(View.GONE);
        mainCol.addView(web, new LinearLayout.LayoutParams(-1, 0, 1f));
        root.addView(mainCol, new FrameLayout.LayoutParams(-1, -1));
        root.addView(fullVideoContainer, new FrameLayout.LayoutParams(-1, -1));

        showBtn = new TextView(this);
        showBtn.setText("Menu");
        showBtn.setTextColor(Color.WHITE);
        showBtn.setTextSize(12f);
        showBtn.setTypeface(null, Typeface.BOLD);
        showBtn.setPadding(24, 10, 24, 10);
        GradientDrawable sg = new GradientDrawable();
        sg.setColor(Color.parseColor("#CCFF1744"));
        sg.setCornerRadius(40f);
        showBtn.setBackground(sg);
        showBtn.setVisibility(View.GONE);
        FrameLayout.LayoutParams fp = new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.END);
        fp.setMargins(0, 14, 14, 0);
        root.addView(showBtn, fp);

        safetyOverlay = new LinearLayout(this);
        safetyOverlay.setBackgroundColor(Color.parseColor("#EB090B10"));
        safetyOverlay.setGravity(Gravity.CENTER);
        safetyOverlay.setPadding(40, 40, 40, 40);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(44, 44, 44, 44);
        GradientDrawable cb = new GradientDrawable();
        cb.setColor(Color.parseColor("#181C24"));
        cb.setCornerRadius(40f);
        cb.setStroke(3, Color.parseColor("#FF1744"));
        card.setBackground(cb);

        TextView wTitle = new TextView(this);
        wTitle.setText("Driver Safety Notice");
        wTitle.setTextColor(Color.WHITE);
        wTitle.setTextSize(22f);
        wTitle.setTypeface(null, Typeface.BOLD);
        wTitle.setGravity(Gravity.CENTER);
        card.addView(wTitle);

        TextView wDesc = new TextView(this);
        wDesc.setText("Do not watch video or browse while driving. Select your current mode:");
        wDesc.setTextColor(Color.parseColor("#CCCCCC"));
        wDesc.setTextSize(14f);
        wDesc.setGravity(Gravity.CENTER);
        wDesc.setPadding(0, 18, 0, 34);
        card.addView(wDesc);

        LinearLayout btnRow = new LinearLayout(this);
        btnRow.setGravity(Gravity.CENTER);
        TextView btnParked = modeBtn("I am Parked", "#00C853");
        TextView btnAudio = modeBtn("Sound Only", "#2979FF");
        btnRow.addView(btnParked); btnRow.addView(btnAudio);
        card.addView(btnRow);
        safetyOverlay.addView(card, new LinearLayout.LayoutParams(-1, -2));
        root.addView(safetyOverlay, new FrameLayout.LayoutParams(-1, -1));

        btnParked.setOnClickListener(v -> { soundOnly = false; favTitle.setText("Favorites (Parked Mode)"); safetyOverlay.setVisibility(View.GONE); });
        
