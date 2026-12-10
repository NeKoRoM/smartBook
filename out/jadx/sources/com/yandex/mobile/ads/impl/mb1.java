package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class mb1 implements k12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uj1 f155432a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i12 f155433b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f155434c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mb1$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C22051a implements AbstractC22190oi.a<d71> {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f155435a;

        public C22051a(@NotNull String trackingUrl) {
            Intrinsics.m151744j(trackingUrl, "trackingUrl");
            this.f155435a = trackingUrl;
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
        /* JADX INFO: renamed from: a */
        public final void mo133953a(@NotNull sa2 error) {
            Intrinsics.m151744j(error, "error");
            dl0.m135497b(this.f155435a, error.toString());
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
        /* JADX INFO: renamed from: a */
        public final void mo133680a(Object obj) {
            d71 response = (d71) obj;
            Intrinsics.m151744j(response, "response");
            dl0.m135500e(this.f155435a, Integer.valueOf(response.f151316a));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb1(Context context) {
        this(context, uj1.C22563a.m141448a(), new i12(context));
        int i3 = uj1.f159247c;
    }

    public mb1(@NotNull Context context, @NotNull uj1 requestManager, @NotNull i12 urlModifier) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(requestManager, "requestManager");
        Intrinsics.m151744j(urlModifier, "urlModifier");
        this.f155432a = requestManager;
        this.f155433b = urlModifier;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f155434c = applicationContext;
    }

    @Override // com.yandex.mobile.ads.impl.k12
    /* JADX INFO: renamed from: a */
    public final void mo135443a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        lb1 request = new lb1(this.f155434c, this.f155433b.m137182a(url), new C22051a(url));
        uj1 uj1Var = this.f155432a;
        Context context = this.f155434c;
        synchronized (uj1Var) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(request, "request");
            n71.m139058a(context).m142443a(request);
        }
    }
}
