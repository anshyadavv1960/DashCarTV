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
import android.widget.TextView;

public class MainActivity extends Activity {
    WebView web;
    LinearLayout hub, topBar;
    TextView showBtn;
    String p = "https://";

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);

        FrameLayout root = new FrameLayout(this);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor("#4A1216"), Color.parseColor("#180A0D"), Color.parseColor("#0D0D10")}));

        LinearLayout mainCol = new LinearLayout(this);
        mainCol.setOrientation(LinearLayout.VERTICAL);

        topBar = new LinearLayout(this);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(20, 16, 20, 16);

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
        sb.setColor(Color.parseColor("#33FFFFFF"));
        sb.setCornerRadius(50f);
        search.setBackground(sb);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(0, -2, 1f);
        sp.setMargins(12, 0, 12, 0);

        TextView btnFull = topPill("Full", false);
        topBar.addView(btnBrowser); topBar.addView(btnCluster); topBar.addView(search, sp); topBar.addView(btnFull);
        mainCol.addView(topBar, new LinearLayout.LayoutParams(-1, -2));

        hub = new LinearLayout(this);
        hub.setOrientation(LinearLayout.VERTICAL);
        hub.setPadding(32, 18, 32, 20);

        TextView favTitle = new TextView(this);
        favTitle.setText("Favorites");
        favTitle.setTextColor(Color.WHITE);
        favTitle.setTextSize(18f);
        favTitle.setTypeface(null, Typeface.BOLD);
        favTitle.setPadding(8, 0, 0, 20);
        hub.addView(favTitle);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);

        String[][] favs = {
            {"YouTube", "YT", "#FF0000", p + "m.youtube" + ".com"},
            {"Google", "G", "#4285F4", p + "www.google" + ".com"},
            {"Cluster", "CP", "#00C853", p + "anshyadavclussterworkdev" + ".netlify.app/"},
            {"Netflix", "N", "#E50914", p + "www.netflix" + ".com"},
            {"Prime", "PV", "#00A8E1", p + "www.primevideo" + ".com"},
            {"Hotstar", "HS", "#141B29", p + "www.hotstar" + ".com"},
            {"Spotify", "SP", "#1DB954", p + "open.spotify" + ".com"},
            {"Maps", "MP", "#34A853", p + "maps.google" + ".com"}
        };

        for (String[] f : favs) {
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setPadding(8, 12, 8, 12);

            TextView icon = new TextView(this);
            icon.setText(f[1]);
            icon.setTextColor(Color.WHITE);
            icon.setTextSize(19f);
            icon.setTypeface(null, Typeface.BOLD);
            icon.setGravity(Gravity.CENTER);
            GradientDrawable ib = new GradientDrawable();
            ib.setColor(Color.parseColor(f[2]));
            ib.setCornerRadius(32f);
            ib.setStroke(3, Color.parseColor("#44FFFFFF"));
            icon.setBackground(ib);
            item.addView(icon, new LinearLayout.LayoutParams(130, 130));

            TextView lbl = new TextView(this);
            lbl.setText(f[0]);
            lbl.setTextColor(Color.parseColor("#EAEAEA"));
            lbl.setTextSize(12f);
            lbl.setGravity(Gravity.CENTER);
            lbl.setSingleLine(true);
            lbl.setPadding(0, 10, 0, 0);
            item.addView(lbl);

            item.setOnClickListener(v -> { styleTop(btnBrowser, false); openUrl(f[3]); });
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
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient() {
            public void onGeolocationPermissionsShowPrompt(String o, GeolocationPermissions.Callback c) { c.invoke(o, true, false); }
        });
        web.setVisibility(View.GONE);
        mainCol.addView(web, new LinearLayout.LayoutParams(-1, 0, 1f));
        root.addView(mainCol, new FrameLayout.LayoutParams(-1, -1));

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

        search.setOnEditorActionListener((v, id, ev) -> {
            String q = search.getText().toString().trim();
            if (!q.isEmpty()) {
                styleTop(btnBrowser, false);
                openUrl(q.contains(".") && !q.contains(" ") ? (q.startsWith("http") ? q : p + q) : p + "www.google" + ".com/search?q=" + q);
            }
            return true;
        });

        btnBrowser.setOnClickListener(v -> { styleTop(btnBrowser, true); styleTop(btnCluster, false); web.setVisibility(View.GONE); hub.setVisibility(View.VISIBLE); });
        btnCluster.setOnClickListener(v -> { styleTop(btnBrowser, false); styleTop(btnCluster, true); openUrl(p + "anshyadavclussterworkdev" + ".netlify.app/"); });
        btnFull.setOnClickListener(v -> { topBar.setVisibility(View.GONE); showBtn.setVisibility(View.VISIBLE); });
        showBtn.setOnClickListener(v -> { topBar.setVisibility(View.VISIBLE); showBtn.setVisibility(View.GONE); });

        setContentView(root);
    }

    void openUrl(String u) { hub.setVisibility(View.GONE); web.setVisibility(View.VISIBLE); web.loadUrl(u); }

    TextView topPill(String t, boolean active) {
        TextView tv = new TextView(this);
        tv.setText(t);
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(13f);
        tv.setTypeface(null, Typeface.BOLD);
        tv.setPadding(26, 14, 26, 14);
        styleTop(tv, active);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.setMargins(5, 0, 5, 0);
        tv.setLayoutParams(lp);
        return tv;
    }

    void styleTop(TextView tv, boolean active) {
        GradientDrawable g = new GradientDrawable();
        g.setCornerRadius(45f);
        g.setColor(Color.parseColor(active ? "#FF1744" : "#26FFFFFF"));
        tv.setBackground(g);
    }

    public void onBackPressed() {
        if (web.getVisibility() == View.VISIBLE) {
            if (web.canGoBack()) web.goBack();
            else { web.setVisibility(View.GONE); hub.setVisibility(View.VISIBLE); }
        } else super.onBackPressed();
    }
}
