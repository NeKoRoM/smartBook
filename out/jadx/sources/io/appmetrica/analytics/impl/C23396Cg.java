package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cg */
/* JADX INFO: loaded from: classes9.dex */
public final class C23396Cg extends AbstractC23723Q5 {

    /* JADX INFO: renamed from: b */
    public final C24123g5 f163064b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23371Bg f163065c;

    /* JADX INFO: renamed from: d */
    public final C23792T3 f163066d;

    public C23396Cg(@NonNull C24123g5 c24123g5, @NonNull InterfaceC23371Bg interfaceC23371Bg) {
        this(c24123g5, interfaceC23371Bg, new C23792T3());
    }

    public C23396Cg(C24123g5 c24123g5, InterfaceC23371Bg interfaceC23371Bg, C23792T3 c23792t3) {
        super(c24123g5.getContext(), c24123g5.mo143979b().m144807c());
        this.f163064b = c24123g5;
        this.f163065c = interfaceC23371Bg;
        this.f163066d = c23792t3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23446Eg m144030a() {
        return new C23446Eg(this.f163064b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.AbstractC23723Q5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23446Eg load(@NonNull C23699P5 c23699p5) {
        C23446Eg c23446Eg = (C23446Eg) super.load(c23699p5);
        c23446Eg.f163187n = ((C24631zg) c23699p5.componentArguments).f166066a;
        c23446Eg.f163192s = this.f163064b.f164858v.m145850a();
        c23446Eg.f163197x = this.f163064b.f164855s.m144056a();
        C24631zg c24631zg = (C24631zg) c23699p5.componentArguments;
        c23446Eg.f163177d = c24631zg.f166068c;
        c23446Eg.f163178e = c24631zg.f166067b;
        c23446Eg.f163179f = c24631zg.f166069d;
        c23446Eg.f163180g = c24631zg.f166070e;
        c23446Eg.f163183j = c24631zg.f166071f;
        c23446Eg.f163181h = c24631zg.f166072g;
        c23446Eg.f163182i = c24631zg.f166073h;
        Boolean boolValueOf = Boolean.valueOf(c24631zg.f166074i);
        InterfaceC23371Bg interfaceC23371Bg = this.f163065c;
        c23446Eg.f163184k = boolValueOf;
        c23446Eg.f163185l = interfaceC23371Bg;
        C24631zg c24631zg2 = (C24631zg) c23699p5.componentArguments;
        c23446Eg.f163196w = c24631zg2.f166076k;
        C24139gl c24139gl = c23699p5.f163699a;
        C24619z4 c24619z4 = c24139gl.f164910n;
        c23446Eg.f163188o = c24619z4.f166050a;
        C23707Pd c23707Pd = c24139gl.f164915s;
        if (c23707Pd != null) {
            c23446Eg.f163193t = c23707Pd.f163713a;
            c23446Eg.f163194u = c23707Pd.f163714b;
        }
        c23446Eg.f163189p = c24619z4.f166051b;
        c23446Eg.f163191r = c24139gl.f164901e;
        c23446Eg.f163190q = c24139gl.f164907k;
        C23792T3 c23792t3 = this.f163066d;
        Map<String, String> map = c24631zg2.f166075j;
        C23721Q3 c23721q3M145373d = C24235ka.f165164C.m145373d();
        c23792t3.getClass();
        c23446Eg.f163195v = C23792T3.m144581a(map, c24139gl, c23721q3M145373d);
        return c23446Eg;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    @NonNull
    public final BaseRequestConfig createBlankConfig() {
        return new C23446Eg(this.f163064b);
    }
}
