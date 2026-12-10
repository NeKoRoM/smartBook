package com.p346my.target;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import java.net.URI;

/* JADX INFO: renamed from: com.my.target.gb */
/* JADX INFO: loaded from: classes13.dex */
public class C17814gb extends LinearLayout {

    /* JADX INFO: renamed from: n */
    public static final int f128159n = C17881ka.m117173c();

    /* JADX INFO: renamed from: o */
    public static final int f128160o = C17881ka.m117173c();

    /* JADX INFO: renamed from: a */
    public final C17881ka f128161a;

    /* JADX INFO: renamed from: b */
    public final ImageButton f128162b;

    /* JADX INFO: renamed from: c */
    public final LinearLayout f128163c;

    /* JADX INFO: renamed from: d */
    public final TextView f128164d;

    /* JADX INFO: renamed from: e */
    public final TextView f128165e;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f128166f;

    /* JADX INFO: renamed from: g */
    public final View f128167g;

    /* JADX INFO: renamed from: h */
    public final FrameLayout f128168h;

    /* JADX INFO: renamed from: i */
    public final ImageButton f128169i;

    /* JADX INFO: renamed from: j */
    public final RelativeLayout f128170j;

    /* JADX INFO: renamed from: k */
    public final C17820h0 f128171k;

    /* JADX INFO: renamed from: l */
    public final ProgressBar f128172l;

    /* JADX INFO: renamed from: m */
    public d f128173m;

    /* JADX INFO: renamed from: com.my.target.gb$a */
    /* JADX INFO: loaded from: classes12.dex */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            C17814gb c17814gb = C17814gb.this;
            c17814gb.f128164d.setText(c17814gb.m116874a(str));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.my.target.gb$b */
    public class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i3) {
            if (i3 < 100 && C17814gb.this.f128172l.getVisibility() == 8) {
                C17814gb.this.f128172l.setVisibility(0);
                C17814gb.this.f128167g.setVisibility(8);
            }
            C17814gb.this.f128172l.setProgress(i3);
            if (i3 >= 100) {
                C17814gb.this.f128172l.setVisibility(8);
                C17814gb.this.f128167g.setVisibility(0);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            C17814gb.this.f128165e.setText(webView.getTitle());
            C17814gb.this.f128165e.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.my.target.gb$c */
    /* JADX INFO: loaded from: classes.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17814gb c17814gb = C17814gb.this;
            if (view != c17814gb.f128162b) {
                if (view == c17814gb.f128169i) {
                    c17814gb.m116879e();
                }
            } else {
                d dVar = c17814gb.f128173m;
                if (dVar != null) {
                    dVar.mo116807a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.gb$d */
    /* JADX INFO: loaded from: classes14.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo116807a();
    }

    public C17814gb(Context context) {
        super(context);
        this.f128170j = new RelativeLayout(context);
        this.f128171k = new C17820h0(context);
        this.f128162b = new ImageButton(context);
        this.f128163c = new LinearLayout(context);
        this.f128164d = new TextView(context);
        this.f128165e = new TextView(context);
        this.f128166f = new FrameLayout(context);
        this.f128168h = new FrameLayout(context);
        this.f128169i = new ImageButton(context);
        this.f128172l = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        this.f128167g = new View(context);
        this.f128161a = C17881ka.m117180e(context);
    }

    /* JADX INFO: renamed from: a */
    public final String m116874a(String str) {
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m116875a() {
        return this.f128171k.m116899a();
    }

    /* JADX INFO: renamed from: b */
    public void m116876b() {
        this.f128171k.setWebChromeClient(null);
        this.f128171k.m116895a(0);
    }

    /* JADX INFO: renamed from: c */
    public void m116877c() {
        this.f128171k.m116900b();
    }

    /* JADX INFO: renamed from: d */
    public void m116878d() {
        WebSettings settings = this.f128171k.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setDomStorageEnabled(true);
        }
        this.f128171k.setWebViewClient(new a());
        this.f128171k.setWebChromeClient(new b());
        m116880f();
    }

    /* JADX INFO: renamed from: e */
    public final void m116879e() {
        String url = this.f128171k.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            if (!(getContext() instanceof Activity)) {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            getContext().startActivity(intent);
        } catch (Throwable unused) {
            AbstractC17864ja.m117087a("WebViewBrowser: Unable to open url " + url);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m116880f() {
        setOrientation(1);
        setGravity(16);
        c cVar = new c();
        this.f128171k.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        TypedValue typedValue = new TypedValue();
        int iM117183b = this.f128161a.m117183b(50);
        if (getContext().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            iM117183b = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        this.f128170j.setLayoutParams(new LinearLayout.LayoutParams(-1, iM117183b));
        this.f128166f.setLayoutParams(new LinearLayout.LayoutParams(iM117183b, iM117183b));
        FrameLayout frameLayout = this.f128166f;
        int i3 = f128159n;
        frameLayout.setId(i3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f128162b.setLayoutParams(layoutParams);
        this.f128162b.setImageBitmap(AbstractC17803g0.m116820a(iM117183b / 4, this.f128161a.m117183b(2)));
        this.f128162b.setContentDescription("Close");
        this.f128162b.setOnClickListener(cVar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM117183b, iM117183b);
        layoutParams2.addRule(21);
        this.f128168h.setLayoutParams(layoutParams2);
        FrameLayout frameLayout2 = this.f128168h;
        int i4 = f128160o;
        frameLayout2.setId(i4);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.f128169i.setLayoutParams(layoutParams3);
        this.f128169i.setImageBitmap(AbstractC17803g0.m116822b(getContext()));
        this.f128169i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f128169i.setContentDescription("Open outside");
        this.f128169i.setOnClickListener(cVar);
        C17881ka.m117161a(this.f128162b, 0, -3355444);
        C17881ka.m117161a(this.f128169i, 0, -3355444);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15, -1);
        layoutParams4.addRule(1, i3);
        layoutParams4.addRule(0, i4);
        this.f128163c.setLayoutParams(layoutParams4);
        this.f128163c.setOrientation(1);
        this.f128163c.setPadding(this.f128161a.m117183b(4), this.f128161a.m117183b(4), this.f128161a.m117183b(4), this.f128161a.m117183b(4));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        this.f128165e.setVisibility(8);
        this.f128165e.setLayoutParams(layoutParams5);
        this.f128165e.setTextColor(-16777216);
        this.f128165e.setTextSize(2, 18.0f);
        this.f128165e.setSingleLine();
        TextView textView = this.f128165e;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MIDDLE;
        textView.setEllipsize(truncateAt);
        this.f128164d.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f128164d.setSingleLine();
        this.f128164d.setTextSize(2, 12.0f);
        this.f128164d.setEllipsize(truncateAt);
        ClipDrawable clipDrawable = new ClipDrawable(new ColorDrawable(-16537100), 8388611, 1);
        ColorDrawable colorDrawable = new ColorDrawable(-1968642);
        LayerDrawable layerDrawable = (LayerDrawable) this.f128172l.getProgressDrawable();
        layerDrawable.setDrawableByLayerId(R.id.background, colorDrawable);
        layerDrawable.setDrawableByLayerId(R.id.progress, clipDrawable);
        this.f128172l.setProgressDrawable(layerDrawable);
        this.f128172l.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f128161a.m117183b(2)));
        this.f128172l.setProgress(0);
        this.f128163c.addView(this.f128165e);
        this.f128163c.addView(this.f128164d);
        this.f128166f.addView(this.f128162b);
        this.f128168h.addView(this.f128169i);
        this.f128170j.addView(this.f128166f);
        this.f128170j.addView(this.f128163c);
        this.f128170j.addView(this.f128168h);
        addView(this.f128170j);
        this.f128167g.setBackgroundColor(-5592406);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, 1);
        this.f128167g.setVisibility(8);
        this.f128167g.setLayoutParams(layoutParams6);
        addView(this.f128172l);
        addView(this.f128167g);
        addView(this.f128171k);
    }

    public void setListener(@Nullable d dVar) {
        this.f128173m = dVar;
    }

    public void setUrl(@NonNull String str) {
        this.f128171k.m116897a(str);
        this.f128164d.setText(m116874a(str));
    }
}
