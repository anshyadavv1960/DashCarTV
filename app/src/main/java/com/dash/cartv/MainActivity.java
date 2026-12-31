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
import android.view.inputmethod.EditorInfo;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    WebView web;
    ScrollView hub;
    LinearLayout dock;
    TextView menuBtn;
    String p = "https://";

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.parseColor("#F5F6F8"));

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
        web.setVisibility(View.GONE);
        root.addView(web, new FrameLayout.LayoutParams(-1, -1));

        hub = new ScrollView(this);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(36, 44, 36, 200);

        TextView title = new TextView(this);
        title.setText("Browser");
        title.setTextColor(Color.parseColor("#111111"));
        title.setTextSize(26f);
        title.setTypeface(null, Typeface.BOLD);
        col.addView(title);

        EditText search = new EditText(this);
        search.setHint("Search or enter website");
        search.setHintTextColor(Color.parseColor("#888888"));
        search.setTextColor(Color.parseColor("#111111"));
        search.setSingleLine(true);
        search.setImeOptions(EditorInfo.IME_ACTION_GO);
        search.setPadding(32, 22, 32, 22);
        GradientDrawable sb = new GradientDrawable();
        sb.setColor(Color.parseColor("#E8EAED"));
        sb.setCornerRadius(30f);
        search.setBackground(sb);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.setMargins(0, 24, 0, 32);
        col.addView(search, sp);

        search.setOnEditorActionListener((v, id, ev) -> {
            String q = search.getText().toString().trim();
            if (!q.isEmpty()) openSite(q.contains(".") && !q.contains(" ") ? (q.startsWith("http") ? q : p + q) : p + "www.google" + ".com/search?q=" + q);
            return true;
        });

        TextView sub = new TextView(this);
        sub.setText("Popular Sites");
        sub.setTextColor(Color.parseColor("#111111"));
        sub.setTextSize(17f);
        sub.setTypeface(null, Typeface.BOLD);
        sub.setPadding(0, 0, 0, 20);
        col.addView(sub);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);

        String[][] sites = {
            {"Cockpit", "CP", "#00C853", p + "anshyadavclussterworkdev" + ".netlify.app/"},
            {"Google", "G", "#4285F4", p + "www.google" + ".com"},
            {"YouTube", "YT", "#FF0000", p + "m.youtube" + ".com"},
            {"Netflix", "N", "#E50914", p + "www.netflix" + ".com"},
            {"Prime Video", "PV", "#00A8E1", p + "www.primevideo" + ".com"},
            {"Hotstar", "HS", "#0F1014", p + "www.hotstar" + ".com"},
            {"JioCinema", "JC", "#D9008D", p + "www.jiocinema" + ".com"},
            {"Spotify", "SP", "#1DB954", p + "open.spotify" + ".com"},
            {"Instagram", "IG", "#E1306C", p + "www.instagram" + ".com"},
            {"Facebook", "FB", "#1877F2", p + "m.facebook" + ".com"},
            {"Maps", "MP", "#34A853", p + "maps.google" + ".com"},
            {"FM Radio", "FM", "#FF6D00", p + "mytuner-radio" + ".com"}
        };

        for (String[] st : sites) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setGravity(Gravity.CENTER);
            card.setPadding(6, 14, 6, 14);
            TextView badge = new TextView(this);
            badge.setText(st[1]);
            badge.setTextColor(Color.WHITE);
            badge.setTextSize(17f);
            badge.setTypeface(null, Typeface.BOLD);
            badge.setGravity(Gravity.CENTER);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Color.parseColor(st[2]));
            bg.setCornerRadius(34f);
            badge.setBackground(bg);
            card.addView(badge, new LinearLayout.LayoutParams(128, 128));
            TextView lbl = new TextView(this);
            lbl.setText(st[0]);
            lbl.setTextColor(Color.parseColor("#222222"));
            lbl.setTextSize(11f);
            lbl.setGravity(Gravity.CENTER);
            lbl.setSingleLine(true);
            lbl.setPadding(0, 10, 0, 0);
            card.addView(lbl);
            card.setOnClickListener(v -> openSite(st[3]));
            GridLayout.LayoutParams gp = new GridLayout.LayoutParams();
            gp.width = 0;
            gp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            grid.addView(card, gp);
        }

        col.addView(grid);
        hub.addView(col);
        root.addView(hub, new FrameLayout.LayoutParams(-1, -1));

        dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(16, 12, 16, 12);
        GradientDrawable dg = new GradientDrawable();
        dg.setColor(Color.parseColor("#F5FFFFFF"));
        dg.setCornerRadius(70f);
        dg.setStroke(2, Color.parseColor("#DDDDDD"));
        dock.setBackground(dg);
        dock.setElevation(14f);

        TextView t1 = tab("Cockpit", false);
        TextView t2 = tab("Browser", true);
        TextView t3 = tab("Back", false);
        TextView t4 = tab("Hide", false);
        dock.addView(t1); dock.addView(t2); dock.addView(t3); dock.addView(t4);

        FrameLayout.LayoutParams dp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        dp.setMargins(20, 0, 20, 24);
        root.addView(dock, dp);

        menuBtn = new TextView(this);
        menuBtn.setText("Menu");
        menuBtn.setTextColor(Color.parseColor("#111111"));
        menuBtn.setTextSize(12f);
        menuBtn.setTypeface(null, Typeface.BOLD);
        menuBtn.setPadding(26, 12, 26, 12);
        GradientDrawable mg = new GradientDrawable();
        mg.setColor(Color.parseColor("#EBFFFFFF"));
        mg.setCornerRadius(40f);
        mg.setStroke(2, Color.parseColor("#00C853"));
        menuBtn.setBackground(mg);
        menuBtn.setVisibility(View.GONE);
        FrameLayout.LayoutParams mp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.END);
        mp.setMargins(0, 0, 20, 20);
        root.addView(menuBtn, mp);

        t1.setOnClickListener(v -> { styleTab(t1, true); styleTab(t2, false); openSite(p + "anshyadavclussterworkdev" + ".netlify.app/"); });
        t2.setOnClickListener(v -> { styleTab(t1, false); styleTab(t2, true); web.setVisibility(View.GONE); hub.setVisibility(View.VISIBLE); });
        t3.setOnClickListener(v -> { if (web.getVisibility() == View.VISIBLE && web.canGoBack()) web.goBack(); else { web.setVisibility(View.GONE); hub.setVisibility(View.VISIBLE); } });
        t4.setOnClickListener(v -> { dock.setVisibility(View.GONE); menuBtn.setVisibility(View.VISIBLE); });
        menuBtn.setOnClickListener(v -> { dock.setVisibility(View.VISIBLE); menuBtn.setVisibility(View.GONE); });

        setContentView(root);
    }

    void openSite(String url) { hub.setVisibility(View.GONE); web.setVisibility(View.VISIBLE); web.loadUrl(url); }

    TextView tab(String txt, boolean active) {
        TextView tv = new TextView(this);
        tv.setText(txt);
        tv.setTextSize(13f);
        tv.setTypeface(null, Typeface.BOLD);
        tv.setPadding(30, 16, 30, 16);
        styleTab(tv, active);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.setMargins(4, 0, 4, 0);
        tv.setLayoutParams(lp);
        return tv;
    }

    void styleTab(TextView tv, boolean active) {
        GradientDrawable g = new GradientDrawable();
        g.setCornerRadius(50f);
        g.setColor(active ? Color.parseColor("#D8F5E3") : Color.TRANSPARENT);
        tv.setTextColor(Color.parseColor(active ? "#00A844" : "#222222"));
        tv.setBackground(g);
    }

    public void onBackPressed() {
        if (web.getVisibility() == View.VISIBLE) {
            if (web.canGoBack()) web.goBack(); else { web.setVisibility(View.GONE); hub.setVisibility(View.VISIBLE); }
        } else super.onBackPressed();
    }
}
