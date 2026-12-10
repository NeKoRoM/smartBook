package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n22 implements sj1<m22> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u22 f155778a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f155779b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sj1<m22> f155780c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final d62 f155781d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n22$a */
    /* JADX INFO: loaded from: classes13.dex */
    public final class C22105a implements sj1<List<? extends v32>> {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final m22 f155782a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final sj1<m22> f155783b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ n22 f155784c;

        public C22105a(n22 n22Var, @NotNull m22 vastData, @NotNull sj1<m22> requestListener) {
            Intrinsics.m151744j(vastData, "vastData");
            Intrinsics.m151744j(requestListener, "requestListener");
            this.f155784c = n22Var;
            this.f155782a = vastData;
            this.f155783b = requestListener;
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135243a(@NotNull b42 error) {
            Intrinsics.m151744j(error, "error");
            n22.m139014a(this.f155784c, error);
            this.f155783b.mo135243a(error);
        }

        @Override // com.yandex.mobile.ads.impl.sj1
        /* JADX INFO: renamed from: a */
        public final void mo135244a(List<? extends v32> list) {
            List<? extends v32> result = list;
            Intrinsics.m151744j(result, "result");
            n22.m139013a(this.f155784c);
            this.f155783b.mo135244a(new m22(new h22(this.f155782a.m138790b().m136879a(), result), this.f155782a.m138789a()));
        }
    }

    public n22(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull u22 vastRequestConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull k22 reportParametersProvider, @NotNull w22 requestListener, @NotNull d62 responseHandler) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(vastRequestConfiguration, "vastRequestConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(requestListener, "requestListener");
        Intrinsics.m151744j(responseHandler, "responseHandler");
        this.f155778a = vastRequestConfiguration;
        this.f155779b = adLoadingPhasesManager;
        this.f155780c = requestListener;
        this.f155781d = responseHandler;
    }

    /* JADX INFO: renamed from: a */
    public static final void m139013a(n22 n22Var) {
        n22Var.getClass();
        n22Var.f155779b.m143498a(EnumC22809y4.f161271r, new s22("success", null), n22Var.f155778a);
    }

    /* JADX INFO: renamed from: a */
    public static final void m139014a(n22 n22Var, b42 b42Var) {
        n22Var.getClass();
        n22Var.f155779b.m143498a(EnumC22809y4.f161271r, new s22("error", b42Var), n22Var.f155778a);
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f155779b.m143498a(EnumC22809y4.f161271r, new s22("error", error), this.f155778a);
        this.f155780c.mo135243a(error);
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135244a(m22 m22Var) {
        m22 result = m22Var;
        Intrinsics.m151744j(result, "result");
        this.f155781d.m135241a(result.m138790b().m136880b(), new C22105a(this, result, this.f155780c));
    }
}
