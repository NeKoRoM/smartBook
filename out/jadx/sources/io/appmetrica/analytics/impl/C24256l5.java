package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l5 */
/* JADX INFO: loaded from: classes5.dex */
public class C24256l5 {

    /* JADX INFO: renamed from: a */
    public final C24204j5 f165248a;

    /* JADX INFO: renamed from: b */
    public final C24230k5 f165249b;

    /* JADX INFO: renamed from: c */
    @NonNull
    protected final Context f165250c;

    /* JADX INFO: renamed from: d */
    public final C23937Z4 f165251d;

    /* JADX INFO: renamed from: e */
    public final C23384C4 f165252e;

    /* JADX INFO: renamed from: f */
    public final AbstractC24069e5 f165253f;

    /* JADX INFO: renamed from: g */
    @NonNull
    protected final C24139gl f165254g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC23371Bg f165255h;

    /* JADX INFO: renamed from: i */
    public final C23413D8 f165256i;

    /* JADX INFO: renamed from: j */
    public final ICommonExecutor f165257j;

    /* JADX INFO: renamed from: k */
    public final C24626zb f165258k;

    /* JADX INFO: renamed from: l */
    public final int f165259l;

    public C24256l5(Context context, C23937Z4 c23937z4, C23384C4 c23384c4, AbstractC24069e5 abstractC24069e5, C24139gl c24139gl, InterfaceC23371Bg interfaceC23371Bg, ICommonExecutor iCommonExecutor, int i3, C24626zb c24626zb) {
        this(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, interfaceC23371Bg, iCommonExecutor, new C23413D8(), i3, new C24204j5(c23384c4.f163035a), new C24230k5(context, c23937z4), c24626zb);
    }

    public C24256l5(Context context, C23937Z4 c23937z4, C23384C4 c23384c4, AbstractC24069e5 abstractC24069e5, C24139gl c24139gl, InterfaceC23371Bg interfaceC23371Bg, ICommonExecutor iCommonExecutor, C23413D8 c23413d8, int i3, C24204j5 c24204j5, C24230k5 c24230k5, C24626zb c24626zb) {
        this.f165250c = context;
        this.f165251d = c23937z4;
        this.f165252e = c23384c4;
        this.f165253f = abstractC24069e5;
        this.f165254g = c24139gl;
        this.f165255h = interfaceC23371Bg;
        this.f165257j = iCommonExecutor;
        this.f165256i = c23413d8;
        this.f165259l = i3;
        this.f165248a = c24204j5;
        this.f165249b = c24230k5;
        this.f165258k = c24626zb;
    }

    /* JADX INFO: renamed from: a */
    public static C23410D5 m145416a(C23604L6 c23604l6) {
        return new C23410D5(c23604l6);
    }

    /* JADX INFO: renamed from: a */
    public static C23591Kh m145417a(C24123g5 c24123g5, C23845V8 c23845v8) {
        return new C23591Kh(c23845v8, c24123g5);
    }

    /* JADX INFO: renamed from: a */
    public static C23832Uj m145418a(C24123g5 c24123g5, C24482tn c24482tn, C24096f5 c24096f5) {
        C23808Tj c23808Tj = new C23808Tj(c24482tn);
        return new C23832Uj(c24123g5, c23808Tj, c24096f5, new C24074ea(c24123g5, c23808Tj, new C23904Xj(c24123g5.m145169g(), "foreground"), AbstractC24226k1.m145354a(), new SystemTimeProvider()), new C23480G2(c24123g5, c23808Tj, new C23904Xj(c24123g5.m145169g(), C23480G2.f163257g), AbstractC24226k1.m145354a(), new SystemTimeProvider()), new C23559J9(c24123g5.f164837a));
    }

    /* JADX INFO: renamed from: a */
    public static C24338o9 m145419a(ArrayList arrayList, InterfaceC24416r9 interfaceC24416r9) {
        return new C24338o9(arrayList, interfaceC24416r9);
    }

    /* JADX INFO: renamed from: a */
    public static C24367pc m145420a(C23604L6 c23604l6, C24161hg c24161hg) {
        return new C24367pc(c23604l6, c24161hg);
    }

    /* JADX INFO: renamed from: b */
    public static C23989b5 m145421b() {
        return new C23989b5();
    }

    /* JADX INFO: renamed from: c */
    public static C23845V8 m145422c(C24123g5 c24123g5) {
        return new C23845V8(c24123g5);
    }

    /* JADX INFO: renamed from: a */
    public final C23408D3 m145423a(C24317ne c24317ne) {
        Context context = this.f165250c;
        return new C23408D3(context, c24317ne, context.getPackageName(), new SafePackageManager());
    }

    /* JADX INFO: renamed from: a */
    public final C23534I8 m145424a() {
        Context context = this.f165250c;
        C23937Z4 c23937z4 = this.f165251d;
        return new C23534I8(new C23654N8(context, c23937z4), this.f165259l);
    }

    /* JADX INFO: renamed from: a */
    public final C24161hg m145425a(C24123g5 c24123g5) {
        return new C24161hg(new C23396Cg(c24123g5, this.f165255h, new C23792T3()), this.f165254g, new C24631zg(this.f165252e));
    }

    /* JADX INFO: renamed from: a */
    public final C24181i9 m145426a(C24317ne c24317ne, C24482tn c24482tn, C23832Uj c23832Uj, C23604L6 c23604l6, C23984b0 c23984b0, C23641Mj c23641Mj, C23639Mh c23639Mh) {
        return new C24181i9(c24317ne, c24482tn, c23832Uj, c23604l6, c23984b0, this.f165256i, c23641Mj, this.f165259l, new C24177i5(c23639Mh), new C23702P8(c24482tn, new C23726Q8(c24482tn)), new SystemTimeProvider());
    }

    /* JADX INFO: renamed from: b */
    public final C23604L6 m145427b(C24123g5 c24123g5) {
        return new C23604L6(c24123g5, C23939Z6.m144815a(this.f165250c).m144821c(this.f165251d), new C23508H6(c24123g5.mo143980c()), new C24125g7());
    }

    /* JADX INFO: renamed from: c */
    public final C23641Mj m145428c() {
        return new C23641Mj(this.f165250c, this.f165251d);
    }

    /* JADX INFO: renamed from: d */
    public final C23639Mh m145429d(C24123g5 c24123g5) {
        C23639Mh c23639Mh = new C23639Mh(c24123g5, this.f165253f.mo144702a(), this.f165257j);
        C24626zb c24626zb = this.f165258k;
        synchronized (c24626zb) {
            c24626zb.f166062c.add(c23639Mh);
        }
        return c23639Mh;
    }

    /* JADX INFO: renamed from: d */
    public final C24204j5 m145430d() {
        return this.f165248a;
    }

    /* JADX INFO: renamed from: e */
    public final C24230k5 m145431e() {
        return this.f165249b;
    }

    /* JADX INFO: renamed from: f */
    public final C24482tn m145432f() {
        C24482tn c24482tn;
        InterfaceC24586xn c23918y9;
        C24560wn c24560wnM145368A = C24235ka.f165164C.m145368A();
        C23937Z4 c23937z4 = this.f165251d;
        synchronized (c24560wnM145368A) {
            try {
                String strValueOf = String.valueOf(c23937z4);
                LinkedHashMap linkedHashMap = c24560wnM145368A.f165922b;
                Object c24482tn2 = linkedHashMap.get(strValueOf);
                if (c24482tn2 == null) {
                    C24317ne c24317ne = new C24317ne(C23939Z6.m144815a(c24560wnM145368A.f165921a).m144819b(c23937z4));
                    if (c23937z4.mo144808d()) {
                        String str = "appmetrica_vital_" + c23937z4.f164242b + ".dat";
                        c23918y9 = new C24308n5(CollectionsKt.m151045q(TuplesKt.m150704a(str, new C23918Y9(c24560wnM145368A.f165921a, str)), TuplesKt.m150704a("appmetrica_vital_main.dat", new C23918Y9(c24560wnM145368A.f165921a, "appmetrica_vital_main.dat"))));
                    } else {
                        c23918y9 = new C23918Y9(c24560wnM145368A.f165921a, "appmetrica_vital_" + c23937z4.f164242b + ".dat");
                    }
                    c24482tn2 = new C24482tn(c24317ne, c23918y9, strValueOf);
                    linkedHashMap.put(strValueOf, c24482tn2);
                }
                c24482tn = (C24482tn) c24482tn2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c24482tn;
    }
}
