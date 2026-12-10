package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151303a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pc2 f151304b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c62 f151305c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayList f151306d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d62$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class C21454a implements sj1<List<? extends v32>> {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final sj1<List<v32>> f151307a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d62 f151308b;

        public C21454a(d62 d62Var, @NotNull n22.C22105a requestListener) {
            Intrinsics.m151744j(requestListener, "requestListener");
            this.f151308b = d62Var;
            this.f151307a = requestListener;
        }

        /* JADX INFO: renamed from: a */
        private final void m135242a() {
            if (!this.f151308b.f151306d.isEmpty()) {
                this.f151307a.mo135244a(this.f151308b.f151306d);
                return;
            }
            t10 error = new t10();
            sj1<List<v32>> sj1Var = this.f151307a;
            Intrinsics.m151744j(error, "error");
            String message = error.getMessage();
            if (message == null) {
                message = "Ad request completed successfully, but there are no ads available.";
            }
            sj1Var.mo135243a(new b42(3, message));
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135243a(@NotNull b42 error) {
            Intrinsics.m151744j(error, "error");
            m135242a();
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135244a(List<? extends v32> list) {
            List<? extends v32> result = list;
            Intrinsics.m151744j(result, "result");
            this.f151308b.f151305c.getClass();
            b62 b62VarM134729a = c62.m134729a(result);
            this.f151308b.f151306d.addAll(b62VarM134729a.m134229a());
            List<v32> listM134230b = b62VarM134729a.m134230b();
            if (listM134230b.isEmpty()) {
                m135242a();
            } else {
                this.f151308b.f151304b.m139773a(this.f151308b.f151303a, listM134230b, this);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ d62(Context context, C21645g3 c21645g3, k22 k22Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, c21645g3, k22Var, applicationContext, new pc2(applicationContext, c21645g3, k22Var), new c62());
    }

    public d62(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull k22 reportParametersProvider, @NotNull Context applicationContext, @NotNull pc2 wrapperAdsLoadManager, @NotNull c62 videoAdsResponseFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(wrapperAdsLoadManager, "wrapperAdsLoadManager");
        Intrinsics.m151744j(videoAdsResponseFactory, "videoAdsResponseFactory");
        this.f151303a = applicationContext;
        this.f151304b = wrapperAdsLoadManager;
        this.f151305c = videoAdsResponseFactory;
        this.f151306d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m135241a(@NotNull List videoAds, @NotNull n22.C22105a listener) {
        Intrinsics.m151744j(videoAds, "videoAds");
        Intrinsics.m151744j(listener, "listener");
        this.f151305c.getClass();
        b62 b62VarM134729a = c62.m134729a(videoAds);
        this.f151306d.addAll(b62VarM134729a.m134229a());
        this.f151304b.m139773a(this.f151303a, b62VarM134729a.m134230b(), new C21454a(this, listener));
    }
}
