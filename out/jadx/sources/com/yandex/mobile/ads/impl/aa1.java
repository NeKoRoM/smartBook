package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.webkit.WebSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class aa1 extends AbstractC22501ti implements xc0, ib1.InterfaceC21783b, y92.InterfaceC22821a {

    /* JADX INFO: renamed from: i */
    private static boolean f149851i;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final y92 f149852b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ib1 f149853c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final js1 f149854d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private zc0 f149855e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private yc0 f149856f;

    /* JADX INFO: renamed from: g */
    private boolean f149857g;

    /* JADX INFO: renamed from: h */
    private boolean f149858h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ aa1(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, applicationContext, new y92(), ib1.f153703g.m137412a(applicationContext));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa1(@NotNull Context context, @NotNull Context appContext, @NotNull y92 viewableChecker, @NotNull ib1 phoneStateTracker) {
        super(appContext);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(viewableChecker, "viewableChecker");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        this.f149852b = viewableChecker;
        this.f149853c = phoneStateTracker;
        this.f149854d = new js1();
        mo133882a(context);
        if (f149851i) {
            return;
        }
        f149851i = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m133877a(aa1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.mo133888h();
    }

    /* JADX INFO: renamed from: a */
    private final void m133878a(boolean z2) {
        if (this.f149857g != z2) {
            this.f149857g = z2;
            zc0 zc0VarMo133889i = mo133889i();
            if (zc0VarMo133889i != null) {
                zc0VarMo133889i.mo136927a(this.f149857g);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public void mo133880a() {
        this.f149854d.m137831a(new Runnable() { // from class: com.yandex.mobile.ads.impl.hh2
            @Override // java.lang.Runnable
            public final void run() {
                aa1.m133877a(this.f153214b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public void mo133881a(int i3) {
        yc0 yc0Var = this.f149856f;
        if (yc0Var != null) {
            yc0Var.mo140012a(i3);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: a */
    protected void mo133882a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        setBackgroundColor(0);
        setVisibility(4);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setScrollBarStyle(0);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setSupportZoom(false);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setTextZoom(100);
        getSettings().setMinimumFontSize(1);
        getSettings().setMinimumLogicalFontSize(1);
        WebSettings settings = getSettings();
        Intrinsics.m151743i(settings, "getSettings(...)");
        if (C21915k9.m138103a(21)) {
            settings.setMixedContentMode(2);
        }
        WebSettings settings2 = getSettings();
        Intrinsics.m151743i(settings2, "getSettings(...)");
        settings2.setMediaPlaybackRequiresUserGesture(false);
        setWebViewClient(new wc0(this, om1.m139495b()));
        setWebChromeClient(new rc0());
    }

    @Override // com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public void mo133883a(@NotNull Context context, @NotNull String url) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        zc0 zc0VarMo133889i = mo133889i();
        if (zc0VarMo133889i != null) {
            zc0VarMo133889i.mo136926a(url);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    @Override // com.yandex.mobile.ads.impl.ib1.InterfaceC21783b
    /* JADX INFO: renamed from: a */
    public final void mo133884a(@NotNull fb1 phoneState) {
        boolean z2;
        Intrinsics.m151744j(phoneState, "phoneState");
        if (phoneState == fb1.f152342c) {
            z2 = false;
        } else {
            this.f149852b.getClass();
            if (y92.m143116a(this) && this.f149853c.m137411b()) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        m133878a(z2);
    }

    @Override // com.yandex.mobile.ads.impl.y92.InterfaceC22821a
    /* JADX INFO: renamed from: b */
    public final boolean mo133885b() {
        return this.f149858h;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22501ti
    @NotNull
    /* JADX INFO: renamed from: c */
    public String mo133886c() {
        return "<style type='text/css'> \n  * { \n      -webkit-tap-highlight-color: rgba(0, 0, 0, 0) !important; \n      -webkit-focus-ring-color: rgba(0, 0, 0, 0) !important; \n      outline: none !important; \n    } \n</style> \n" + pb2.m139766a();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22501ti
    /* JADX INFO: renamed from: d */
    public void mo133887d() {
        setHtmlWebViewListener(null);
        super.mo133887d();
    }

    /* JADX INFO: renamed from: h */
    protected abstract void mo133888h();

    @Nullable
    /* JADX INFO: renamed from: i */
    public zc0 mo133889i() {
        return this.f149855e;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f149858h = true;
        this.f149853c.m137409a(this);
        this.f149852b.getClass();
        m133878a(y92.m143116a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f149858h = false;
        this.f149852b.getClass();
        m133878a(y92.m143116a(this));
        this.f149853c.m137410b(this);
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onVisibilityChanged(@NotNull View changedView, int i3) {
        Intrinsics.m151744j(changedView, "changedView");
        super.onVisibilityChanged(changedView, i3);
        this.f149852b.getClass();
        m133878a(y92.m143116a(this));
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        this.f149852b.getClass();
        m133878a(y92.m143116a(this));
    }

    public final void setHtmlWebViewErrorListener(@Nullable yc0 yc0Var) {
        this.f149856f = yc0Var;
    }

    public void setHtmlWebViewListener(@Nullable zc0 zc0Var) {
        this.f149855e = zc0Var;
    }
}
