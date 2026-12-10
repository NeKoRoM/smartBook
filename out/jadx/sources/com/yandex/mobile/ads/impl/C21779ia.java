package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import android.os.Handler;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ia */
/* JADX INFO: loaded from: classes3.dex */
public final class C21779ia {

    /* JADX INFO: renamed from: f */
    private static final long f153670f = TimeUnit.SECONDS.toMillis(5);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Dialog f153671a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22233pa f153672b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final j20 f153673c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final j91 f153674d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Handler f153675e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ia$a */
    /* JADX INFO: loaded from: classes9.dex */
    private final class a implements InterfaceC22430sa {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22430sa
        /* JADX INFO: renamed from: a */
        public final void mo137390a() {
            C21779ia.m137388d(C21779ia.this);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22430sa
        /* JADX INFO: renamed from: a */
        public final void mo137391a(@NotNull String url) {
            Intrinsics.m151744j(url, "url");
            C21779ia.this.f153674d.mo135475a(url);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22430sa
        /* JADX INFO: renamed from: b */
        public final void mo137392b() {
            C21779ia.this.f153673c.mo137676a();
            C22592uy.m141798a(C21779ia.this.f153671a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ia$b */
    private final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C22592uy.m141798a(C21779ia.this.f153671a);
        }
    }

    public C21779ia(@NotNull Dialog dialog, @NotNull C22233pa adtuneWebView, @NotNull j20 eventListenerController, @NotNull j91 openUrlHandler, @NotNull Handler handler) {
        Intrinsics.m151744j(dialog, "dialog");
        Intrinsics.m151744j(adtuneWebView, "adtuneWebView");
        Intrinsics.m151744j(eventListenerController, "eventListenerController");
        Intrinsics.m151744j(openUrlHandler, "openUrlHandler");
        Intrinsics.m151744j(handler, "handler");
        this.f153671a = dialog;
        this.f153672b = adtuneWebView;
        this.f153673c = eventListenerController;
        this.f153674d = openUrlHandler;
        this.f153675e = handler;
    }

    /* JADX INFO: renamed from: d */
    public static final void m137388d(C21779ia c21779ia) {
        c21779ia.f153675e.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m137389a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f153672b.setAdtuneWebViewListener(new a());
        this.f153672b.loadUrl(url);
        this.f153675e.postDelayed(new b(), f153670f);
        this.f153671a.show();
    }
}
