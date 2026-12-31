package com.dash.cartv;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.KeyEvent;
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
    ScrollView hubView;
    LinearLayout dock;
    TextView showDockBtn;
    String p = "https://";

    @Override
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

        hubView = new ScrollView(this);
        hubView.setBackgroundColor(Color.parseColor("#F5F6F8"));
        LinearLayout hubCol = new LinearLayout(this);
        hubCol.setOrientation(LinearLayout.VERTICAL);
        hubCol.setPadding(40, 48, 40, 220);

        TextView title = new TextView(this);
        title.setText("Browser");
        title.setTextColor(Color.parseColor("#111111"));
        title.setTextSize(28f);
        title.setTypeface(null, Typeface.BOLD);
        hubCol.addView(title);

        EditText search = new EditText(this);
        search.setHint("Search or enter website");
        search.setHintTextColor(Color.parseColor("#888888"));
        search.setTextColor(Color.parseColor("#111111"));
        search.setTextSize(15f);
        search.setSingleLine(true);
        search.setImeOptions(EditorInfo.IME_ACTION_GO);
        search.setPadding(36, 26, 36, 26);
        GradientDrawable sb = new GradientDrawable();
        sb.setColor(Color.parseColor("#E8EAED"));
        sb.setCornerRadius(32f);
        search.setBackground(sb);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.setMargins(0, 28, 0, 36);
        hubCol.addView(search, sp);

        search.setOnEditorActionListener((v, id, ev) -> {
            String q = search.getText().toString().trim();
            if (!q.isEmpty()) {
                openSite(q.contains(".") && !q.contains(" ") ? (q.startsWith("http") ? q : p + q) : p + "www.google" + ".com/search?q=" + q);
            }
            return true;
        });

        TextView sub = new TextView(this);
        sub.setText("Popular Sites");
        sub.setTextColor(Color.parseColor("#111111"));
        sub.setTextSize(18f);
        sub.setTypeface(null, Typeface.BOLD);
        sub.setPadding(0, 0, 0, 24);
        hubCol.addView(sub);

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
            card.setPadding(8, 16, 8, 16);

            TextView badge = new TextView(this);
            badge.setText(st[1]);
            badge.setTextColor(Color.WHITE);
            badge.setTextSize(18f);
            badge.setTypeface(null, Typeface.BOLD);
            badge.setGravity(Gravity.CENTER);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Color.parseColor(st[2]));
            bg.setCornerRadius(36f);
            badge.setBackground(bg);
            card.addView(badge, new LinearLayout.LayoutParams(135, 135));

            TextView lbl = new TextView(this);
            lbl.setText(st[0]);
            lbl.setTextColor(Color.parseColor("#222222"));
            lbl.setTextSize(12f);
            lbl.setGravity(Gravity.CENTER);
            lbl.setSingleLine(true);
            lbl.setPadding(0, 12, 0, 0);
            card.addView(lbl);

            card.setOnClickListener(v -> openSite(st[3]));
            GridLayout.LayoutParams gp = new GridLayout.LayoutParams();
            gp.width = 0;
            gp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            grid.addView(card, gp);
        }

        hubCol.addView(grid);
        hubView.addView(hubCol);
        root.addView(hubView, new FrameLayout.LayoutParams(-1, -1));

        dock = new LinearLayout(this);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(20, 14, 20, 14);
        GradientDrawable dg = new GradientDrawable();
        dg.setColor(Color.parseColor("#F2FFFFFF"));
        dg.setCornerRadius(70f);
        dg.setStroke(2, Color.parseColor("#DDDDDD"));
        dock.setBackground(dg);
        dock.setElevation(16f);

        TextView t1 = tab("Cockpit", false);
        TextView t2 = tab("Browser", true);
        TextView t3 = tab("Back", false);
        TextView t4 = tab("Hide", false);
        dock.addView(t1); dock.addView(t2); dock.addView(t3); dock.addView(t4);

        FrameLayout.LayoutParams dp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        dp.setMargins(24, 0, 24, 28);
        root.addView(dock, dp);

        showDockBtn = new TextView(this);
        showDockBtn.setText("Menu");
        showDockBtn.setTextColor(Color.parseColor("#111111"));
        showDockBtn.setTextSize(12f);
        showDockBtn.setTypeface(null, Typeface.BOLD);
        showDockBtn.setPadding(28, 12, 28, 12);
        GradientDrawable mg = new GradientDrawable();
        mg.setColor(Color.parseColor("#E6FFFFFF"));
        mg.setCornerRadius(40f);
        mg.setStroke(2, Color.parseColor("#00C853"));
        showDockBtn.setBackground(mg);
        showDockBtn.setVisibility(View.GONE);
        FrameLayout.LayoutParams mp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.END);
        mp.setMargins(0, 0, 24, 24);
        root.addView(showDockBtn, mp);

        t1.setOnClickListener(v -> { styleTab(t1, true); styleTab(t2, false); openSite(p + "anshyadavclussterworkdev" + ".netlify.app/"); });
        t2.setOnClickListener(v -> { styleTab(t1, false); styleTab(t2, true); web.setVisibility(View.GONE); hubView.setVisibility(View.VISIBLE); });
        t3.setOnClickListener(v -> { if (web.getVisibility() == View.VISIBLE && web.canGoBack()) web.goBack(); else { web.setVisibility(View.GONE); hubView.setVisibility(View.VISIBLE); } });
        t4.setOnClickListener(v -> { dock.setVisibility(View.GONE); showDockBtn.setVisibility(View.VISIBLE); });
        showDockBtn.setOnClickListener(v -> { dock.setVisibility(View.VISIBLE); showDockBtn.setVisibility(View.GONE); });

        setContentView(root);
    }

    void openSite(String url) {
        hubView.setVisibility(View.GONE);
        web.setVisibility(View.VISIBLE);
        web.loadUrl(url);
    }

    TextView tab(String txt, boolean active) {
        TextView tv = new TextView(this);
        tv.setText(txt);
        tv.setTextSize(13f);
        tv.setTypeface(null, Typeface.BOLD);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(34, 18, 34, 18);
        styleTab(tv, active);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.setMargins(6, 0, 6, 0);
        tv.setLayoutParams(lp);
        return tv;
    }

    void styleTab(TextView tv, boolean active) {
        GradientDrawable g = new GradientDrawable();
        g.setCornerRadius(50f);
        if (active) {
            g.setColor(Color.parseColor("#D8F5E3"));
            tv.setTextColor(Color.parseColor("#00A844"));
        } else {
            g.setColor(Color.TRANSPARENT);
            tv.setTextColor(Color.parseColor("#222222"));
        }
        tv.setBackground(g);
    }

    public void onBackPressed() {
        if (web.getVisibility() == View.VISIBLE) {
            if (web.canGoBack()) web.goBack();
            
