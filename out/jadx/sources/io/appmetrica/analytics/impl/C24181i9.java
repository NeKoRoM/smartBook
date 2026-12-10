package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i9 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24181i9 {

    /* JADX INFO: renamed from: a */
    public final C24317ne f165038a;

    /* JADX INFO: renamed from: b */
    public final C24482tn f165039b;

    /* JADX INFO: renamed from: c */
    public final C23832Uj f165040c;

    /* JADX INFO: renamed from: d */
    public final C23604L6 f165041d;

    /* JADX INFO: renamed from: e */
    public final C23413D8 f165042e;

    /* JADX INFO: renamed from: f */
    public final C23641Mj f165043f;

    /* JADX INFO: renamed from: g */
    public final C23984b0 f165044g;

    /* JADX INFO: renamed from: h */
    public final C23702P8 f165045h;

    /* JADX INFO: renamed from: i */
    public final C24177i5 f165046i;

    /* JADX INFO: renamed from: j */
    public final TimeProvider f165047j;

    /* JADX INFO: renamed from: k */
    public final int f165048k;

    /* JADX INFO: renamed from: l */
    public long f165049l;

    /* JADX INFO: renamed from: m */
    public int f165050m;

    public C24181i9(C24317ne c24317ne, C24482tn c24482tn, C23832Uj c23832Uj, C23604L6 c23604l6, C23984b0 c23984b0, C23413D8 c23413d8, C23641Mj c23641Mj, int i3, C24177i5 c24177i5, C23702P8 c23702p8, SystemTimeProvider systemTimeProvider) {
        this.f165038a = c24317ne;
        this.f165039b = c24482tn;
        this.f165040c = c23832Uj;
        this.f165041d = c23604l6;
        this.f165044g = c23984b0;
        this.f165042e = c23413d8;
        this.f165043f = c23641Mj;
        this.f165048k = i3;
        this.f165045h = c23702p8;
        this.f165047j = systemTimeProvider;
        this.f165046i = c24177i5;
        this.f165049l = c24317ne.m145583h();
        this.f165050m = c24317ne.m145582g();
    }

    /* JADX INFO: renamed from: a */
    public final void m145325a(C23794T5 c23794t5, C23880Wj c23880Wj) {
        Map map = c23794t5.f163873p;
        C23641Mj c23641Mj = this.f165043f;
        c23641Mj.getClass();
        map.putAll(new HashMap(c23641Mj.f163585b));
        c23794t5.mo144608c(this.f165038a.m145586i());
        c23794t5.f163872o = Integer.valueOf(this.f165039b.m145854b());
        C23957a0 c23957a0M144884a = this.f165044g.m144884a();
        C23413D8 c23413d8 = this.f165042e;
        c23413d8.getClass();
        InterfaceC23388C8 interfaceC23388C8 = (InterfaceC23388C8) c23413d8.f163107b.m145616a(EnumC23871Wa.m144697a(c23794t5.f163861d));
        C23604L6 c23604l6 = this.f165041d;
        C24545w8 c24545w8Mo144015a = interfaceC23388C8.mo144015a(c23794t5);
        int i3 = c23794t5.f163861d;
        C23702P8 c23702p8 = this.f165045h;
        C24179i7 c24179i7 = new C24179i7(c23604l6.f163534g, c23880Wj, i3, c23702p8, c24545w8Mo144015a, (C23446Eg) c23604l6.f163535h.f164848l.m145868a(), c23957a0M144884a);
        Long lValueOf = Long.valueOf(c23880Wj.f164086a);
        EnumC23928Yj enumC23928Yj = c23880Wj.f164089d;
        Long lValueOf2 = Long.valueOf(c23880Wj.f164087b);
        EnumC23871Wa enumC23871WaM144697a = EnumC23871Wa.m144697a(c24179i7.f165034h.f163861d);
        long jOptLong = 0;
        if (!AbstractC24442s9.f165696g.contains(EnumC23871Wa.m144697a(i3))) {
            C24482tn c24482tn = c23702p8.f163708b;
            synchronized (c24482tn) {
                jOptLong = c24482tn.f165794a.m145906a().optLong("global_number", 0L);
            }
            c23702p8.f163708b.m145856b(1 + jOptLong);
        }
        c23604l6.m144338a(c23604l6.f163539l.fromModel(new C24098f7(lValueOf, enumC23928Yj, lValueOf2, enumC23871WaM144697a, Long.valueOf(jOptLong), Long.valueOf(c23880Wj.f164088c), c24179i7.m145319a())));
        this.f165046i.f165023a.m144391g();
    }
}
