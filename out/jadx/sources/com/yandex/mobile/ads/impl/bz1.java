package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bz1<R, T> extends AbstractC22190oi<T> {

    /* JADX INFO: renamed from: w */
    private final R f150687w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final zj1<R, T> f150688x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final hj1 f150689y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final rv0 f150690z;

    public /* synthetic */ bz1(Context context, C21645g3 c21645g3, int i3, String str, AbstractC22190oi.a aVar, Object obj, zj1 zj1Var) {
        this(context, c21645g3, i3, str, aVar, obj, zj1Var, c21645g3.m136573q().mo138625b(), new rv0(context));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz1(@NotNull Context context, @NotNull C21645g3 adConfiguration, int i3, @NotNull String url, @NotNull AbstractC22190oi.a<T> listener, R r2, @NotNull zj1<R, T> requestReporter, @NotNull hj1 metricaReporter, @NotNull rv0 metricaLibraryEventReporter) {
        super(context, i3, url, listener);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(metricaLibraryEventReporter, "metricaLibraryEventReporter");
        this.f150687w = r2;
        this.f150688x = requestReporter;
        this.f150689y = metricaReporter;
        this.f150690z = metricaLibraryEventReporter;
        m134654a(context);
        m138262r();
        m138263s();
        m134655x();
    }

    /* JADX INFO: renamed from: a */
    private final void m134654a(Context context) {
        m138242a(new C21313b7().m134232a(context, C21313b7.f150223b));
    }

    /* JADX INFO: renamed from: x */
    private final void m134655x() {
        dj1 dj1VarMo134937a = this.f150688x.mo134937a(this.f150687w);
        this.f150689y.mo137040a(dj1VarMo134937a);
        String strM135478c = dj1VarMo134937a.m135478c();
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151561k;
        if (Intrinsics.m151739e(strM135478c, enumC21483b.m135479a())) {
            this.f150690z.m140510a(enumC21483b, dj1VarMo134937a.m135477b(), null, null);
        }
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kk1<T> mo134636a(@NotNull d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        int i3 = networkResponse.f151316a;
        kk1<T> kk1VarMo134656a = mo134656a(networkResponse, i3);
        dj1 dj1VarMo134936a = this.f150688x.mo134936a(kk1VarMo134656a, i3, this.f150687w);
        ej1 ej1Var = new ej1(dj1VarMo134936a.m135477b(), 2);
        ej1Var.m135829a(kb0.m138112a(networkResponse.f151318c, rd0.f157688y), "server_log_id");
        Map<String, String> map = networkResponse.f151318c;
        if (map != null) {
            ej1Var.m135828a(C22045m7.m138811a(map));
        }
        this.f150689y.mo137040a(dj1VarMo134936a);
        return kk1VarMo134656a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract kk1<T> mo134656a(@NotNull d71 d71Var, int i3);

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi, com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: b */
    public sa2 mo134657b(@NotNull sa2 requestError) {
        Intrinsics.m151744j(requestError, "requestError");
        d71 d71Var = requestError.f158277b;
        this.f150689y.mo137040a(this.f150688x.mo134936a(null, d71Var != null ? d71Var.f151316a : -1, this.f150687w));
        return super.mo134657b(requestError);
    }
}
