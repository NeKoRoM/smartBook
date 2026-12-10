package p000a;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.MapProviderFactory;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0206u0 implements InterfaceC0035d0 {

    /* JADX INFO: renamed from: A */
    public Provider f1072A;

    /* JADX INFO: renamed from: B */
    public Provider f1073B;

    /* JADX INFO: renamed from: C */
    public Provider f1074C;

    /* JADX INFO: renamed from: D */
    public Provider f1075D;

    /* JADX INFO: renamed from: E */
    public Provider f1076E;

    /* JADX INFO: renamed from: F */
    public Provider f1077F;

    /* JADX INFO: renamed from: G */
    public Provider f1078G;

    /* JADX INFO: renamed from: a */
    public final C0183r7 f1079a;

    /* JADX INFO: renamed from: b */
    public final C0025c1 f1080b;

    /* JADX INFO: renamed from: c */
    public Provider f1081c;

    /* JADX INFO: renamed from: d */
    public C0232w6 f1082d;

    /* JADX INFO: renamed from: e */
    public C0019b6 f1083e;

    /* JADX INFO: renamed from: f */
    public C0122l6 f1084f;

    /* JADX INFO: renamed from: g */
    public C0071g5 f1085g;

    /* JADX INFO: renamed from: h */
    public C0171q5 f1086h;

    /* JADX INFO: renamed from: i */
    public C0230w4 f1087i;

    /* JADX INFO: renamed from: j */
    public Provider f1088j;

    /* JADX INFO: renamed from: k */
    public C0133m7 f1089k;

    /* JADX INFO: renamed from: l */
    public C0117l1 f1090l;

    /* JADX INFO: renamed from: m */
    public C0014b1 f1091m;

    /* JADX INFO: renamed from: n */
    public C0249y3 f1092n;

    /* JADX INFO: renamed from: o */
    public C0050e4 f1093o;

    /* JADX INFO: renamed from: p */
    public C0061f5 f1094p;

    /* JADX INFO: renamed from: q */
    public C0175r f1095q;

    /* JADX INFO: renamed from: r */
    public C0067g1 f1096r;

    /* JADX INFO: renamed from: s */
    public C0155p f1097s;

    /* JADX INFO: renamed from: t */
    public C0016b3 f1098t;

    /* JADX INFO: renamed from: u */
    public C0258z2 f1099u;

    /* JADX INFO: renamed from: v */
    public MapProviderFactory f1100v;

    /* JADX INFO: renamed from: w */
    public Provider f1101w;

    /* JADX INFO: renamed from: x */
    public Provider f1102x;

    /* JADX INFO: renamed from: y */
    public Provider f1103y;

    /* JADX INFO: renamed from: z */
    public Provider f1104z;

    public C0206u0(C0025c1 c0025c1, C0183r7 c0183r7, C0063f7 c0063f7, C0078h2 c0078h2) {
        this.f1080b = c0025c1;
        this.f1079a = c0183r7;
        m139a(c0183r7, c0063f7, c0078h2);
    }

    /* JADX INFO: renamed from: a */
    public final void m139a(C0183r7 c0183r7, C0063f7 c0063f7, C0078h2 c0078h2) {
        Provider providerM143798d = DoubleCheck.m143798d(new C0083h7(c0078h2));
        this.f1081c = providerM143798d;
        C0025c1 c0025c1 = this.f1080b;
        Factory factory = c0025c1.f129f;
        C0232w6 c0232w6 = new C0232w6(c0078h2, factory, c0025c1.f136m, c0025c1.f135l);
        this.f1082d = c0232w6;
        Provider provider = c0025c1.f131h;
        C0036d1 c0036d1 = c0025c1.f137n;
        this.f1083e = new C0019b6(c0078h2, c0232w6, providerM143798d, provider, c0036d1);
        this.f1084f = new C0122l6(c0078h2, c0232w6, providerM143798d, provider, c0036d1);
        this.f1085g = new C0071g5(c0078h2, c0232w6, providerM143798d, c0036d1);
        this.f1086h = new C0171q5(c0078h2, c0232w6, providerM143798d, c0036d1);
        this.f1087i = new C0230w4(c0078h2, c0232w6, providerM143798d, c0036d1);
        this.f1088j = DoubleCheck.m143798d(new C0163p7(c0063f7, factory, c0025c1.f133j));
        Provider providerM143798d2 = DoubleCheck.m143798d(new C0263z7(c0063f7, this.f1088j, DoubleCheck.m143798d(new C0104j8(c0063f7))));
        Provider provider2 = this.f1081c;
        C0158p2 c0158p2 = new C0158p2(c0078h2, providerM143798d2, provider2);
        C0099j3 c0099j3 = new C0099j3(c0078h2, providerM143798d2);
        C0199t3 c0199t3 = new C0199t3(c0078h2, providerM143798d2);
        C0232w6 c0232w7 = this.f1082d;
        C0025c1 c0025c2 = this.f1080b;
        Provider provider3 = c0025c2.f135l;
        C0036d1 c0036d2 = c0025c2.f137n;
        C0244x8 c0244x8 = new C0244x8(c0232w7, provider2, provider3, c0036d2);
        C0062f6 c0062f6 = new C0062f6(new C0140n4(c0078h2, c0232w7, c0036d2), new C0039d4(c0078h2, c0232w7, c0036d2), new C0098j2(c0232w7, c0036d2), provider2, provider3);
        C0248y2 c0248y2 = new C0248y2(c0078h2, c0232w7, provider3, provider2, c0062f6);
        C0011a9 c0011a9 = new C0011a9(provider3);
        C0019b6 c0019b6 = this.f1083e;
        C0122l6 c0122l6 = this.f1084f;
        C0071g5 c0071g5 = this.f1085g;
        C0171q5 c0171q5 = this.f1086h;
        C0230w4 c0230w4 = this.f1087i;
        Provider provider4 = c0025c2.f131h;
        C0034d c0034d = c0025c2.f132i;
        this.f1089k = new C0133m7(provider2, provider3, c0019b6, c0122l6, c0071g5, c0171q5, c0230w4, c0158p2, c0099j3, c0199t3, c0244x8, c0248y2, c0011a9, c0062f6, provider4, c0034d);
        this.f1090l = new C0117l1(c0034d, provider3);
        this.f1091m = new C0014b1(c0034d, provider3, provider4, new C0030c6(c0025c2.f138o, provider3));
        this.f1092n = new C0249y3(c0034d, provider3, provider4);
        C0021b8 c0021b8 = new C0021b8(c0183r7, provider3);
        this.f1093o = new C0050e4(c0034d, provider3, c0021b8);
        this.f1094p = new C0061f5(c0034d, provider3);
        this.f1095q = new C0175r(c0034d, provider3);
        this.f1096r = new C0067g1(c0034d, provider3, c0021b8);
        this.f1097s = new C0155p(c0034d, provider3, c0021b8);
        this.f1098t = new C0016b3(c0034d, provider3);
        this.f1099u = new C0258z2(c0034d, provider3, c0011a9);
        MapProviderFactory mapProviderFactoryM143812b = MapProviderFactory.m143810b(11).m143814d(C0038d3.class, this.f1089k).m143814d(C0186s0.class, this.f1090l).m143814d(C0235x.class, this.f1091m).m143814d(C0139n3.class, this.f1092n).m143814d(C0209u3.class, this.f1093o).m143814d(C0220v4.class, this.f1094p).m143814d(C0075h.class, this.f1095q).m143814d(C0126m0.class, this.f1096r).m143814d(C0065g.class, this.f1097s).m143814d(C0188s2.class, this.f1098t).m143814d(C0088i2.class, this.f1099u).m143812b();
        this.f1100v = mapProviderFactoryM143812b;
        this.f1101w = DoubleCheck.m143798d(new C0207u1(mapProviderFactoryM143812b));
        this.f1102x = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1103y = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1104z = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1072A = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1073B = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1074C = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1075D = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1076E = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1077F = DoubleCheck.m143798d(new C0207u1(this.f1100v));
        this.f1078G = DoubleCheck.m143798d(new C0207u1(this.f1100v));
    }
}
