package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22533u0 implements InterfaceC21827j1, C22871z2.c {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159042a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final RelativeLayout f159043b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21639g1 f159044c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Window f159045d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final String f159046e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private C22871z2 f159047f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final LinearLayout f159048g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final TextView f159049h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final ProgressBar f159050i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final n12 f159051j;

    @JvmOverloads
    public C22533u0(@NotNull Context context, @NotNull RelativeLayout rootLayout, @NotNull C22157o1 adActivityListener, @NotNull Window window, @NotNull String browserUrl, @NotNull C22871z2 adBrowserView, @NotNull LinearLayout controlPanel, @NotNull TextView browserTitle, @NotNull ProgressBar browserProgressBar, @NotNull n12 urlViewerLauncher) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rootLayout, "rootLayout");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(window, "window");
        Intrinsics.m151744j(browserUrl, "browserUrl");
        Intrinsics.m151744j(adBrowserView, "adBrowserView");
        Intrinsics.m151744j(controlPanel, "controlPanel");
        Intrinsics.m151744j(browserTitle, "browserTitle");
        Intrinsics.m151744j(browserProgressBar, "browserProgressBar");
        Intrinsics.m151744j(urlViewerLauncher, "urlViewerLauncher");
        this.f159042a = context;
        this.f159043b = rootLayout;
        this.f159044c = adActivityListener;
        this.f159045d = window;
        this.f159046e = browserUrl;
        this.f159047f = adBrowserView;
        this.f159048g = controlPanel;
        this.f159049h = browserTitle;
        this.f159050i = browserProgressBar;
        this.f159051j = urlViewerLauncher;
    }

    /* JADX INFO: renamed from: a */
    private final void m141260a(int i3) {
        if (i3 == 0 && this.f159050i.getVisibility() != 0) {
            this.f159050i.bringToFront();
            this.f159043b.requestLayout();
            this.f159043b.invalidate();
        }
        this.f159050i.setVisibility(i3);
    }

    /* JADX INFO: renamed from: a */
    private final void m141261a(ImageView imageView, ImageView imageView2) {
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.zt2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22533u0.m141262a(this.f162022b, view);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.mobile.ads.impl.au2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22533u0.m141263b(this.f150085b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141262a(C22533u0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        String url = this$0.f159047f.getUrl();
        if (url != null) {
            this$0.f159051j.m139011a(this$0.f159042a, url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m141263b(C22533u0 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f159044c.mo136515a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: a */
    public final void mo135192a() {
        this.f159047f.m141085f();
    }

    @Override // com.yandex.mobile.ads.impl.C22871z2.c
    /* JADX INFO: renamed from: a */
    public final void mo141266a(@NotNull WebView view) {
        Intrinsics.m151744j(view, "view");
        m141260a(0);
    }

    @Override // com.yandex.mobile.ads.impl.C22871z2.c
    /* JADX INFO: renamed from: a */
    public final void mo141267a(@NotNull WebView view, int i3) {
        Intrinsics.m151744j(view, "view");
        int i4 = i3 * 100;
        this.f159050i.setProgress(i4);
        if (10000 > i4) {
            m141260a(0);
        } else {
            this.f159049h.setText(view.getTitle());
            m141260a(8);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: b */
    public final void mo135193b() {
        this.f159047f.m141084e();
    }

    @Override // com.yandex.mobile.ads.impl.C22871z2.c
    /* JADX INFO: renamed from: b */
    public final void mo141268b(@NotNull WebView view) {
        Intrinsics.m151744j(view, "view");
        m141260a(8);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: c */
    public final void mo135194c() {
        this.f159043b.setBackgroundDrawable(C21455d7.f151309a);
        LinearLayout linearLayout = this.f159048g;
        ImageView imageViewM135710b = C21527e7.m135710b(this.f159042a);
        ImageView imageViewM135708a = C21527e7.m135708a(this.f159042a);
        m141261a(imageViewM135710b, imageViewM135708a);
        linearLayout.addView(this.f159049h, new LinearLayout.LayoutParams(0, -1, 1.0f));
        linearLayout.addView(imageViewM135710b, new LinearLayout.LayoutParams(-2, -1));
        linearLayout.addView(imageViewM135708a, new LinearLayout.LayoutParams(-2, -1));
        RelativeLayout relativeLayout = this.f159043b;
        LinearLayout linearLayout2 = this.f159048g;
        Context context = this.f159042a;
        Intrinsics.m151744j(context, "context");
        EnumC21589f7 enumC21589f7 = EnumC21589f7.f152307d;
        Intrinsics.m151744j(context, "context");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, w92.m142364a(context, enumC21589f7.m136105a(context)));
        layoutParams.addRule(10);
        relativeLayout.addView(linearLayout2, layoutParams);
        Context context2 = this.f159042a;
        LinearLayout anchorView = this.f159048g;
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(anchorView, "anchorView");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, w92.m142364a(context2, 2.0f));
        layoutParams2.addRule(3, anchorView.getId());
        this.f159043b.addView(this.f159050i, layoutParams2);
        m141260a(8);
        RelativeLayout relativeLayout2 = this.f159043b;
        C22871z2 c22871z2 = this.f159047f;
        LinearLayout anchorView2 = this.f159048g;
        Intrinsics.m151744j(anchorView2, "anchorView");
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(3, anchorView2.getId());
        relativeLayout2.addView(c22871z2, layoutParams3);
        this.f159047f.loadUrl(this.f159046e);
        this.f159044c.mo136517a(6, null);
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: d */
    public final void mo135195d() {
        this.f159047f.mo133887d();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: e */
    public final boolean mo135196e() {
        boolean z2;
        if (this.f159047f.canGoBack()) {
            C22871z2 c22871z2 = this.f159047f;
            if (c22871z2.canGoBack()) {
                c22871z2.goBack();
            }
            z2 = true;
        } else {
            z2 = false;
        }
        return !z2;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: g */
    public final void mo135198g() {
        this.f159045d.requestFeature(1);
        if (C21915k9.m138103a(16)) {
            this.f159045d.getDecorView().setSystemUiVisibility(256);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    public final void onAdClosed() {
        this.f159044c.mo136517a(8, null);
    }
}
