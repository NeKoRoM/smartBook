package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.S8 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23773S8 {

    /* JADX INFO: renamed from: h */
    public static final Map f163819h;

    /* JADX INFO: renamed from: i */
    public static final C23773S8 f163820i;

    /* JADX INFO: renamed from: a */
    public final InterfaceC23970ad f163821a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24378pn f163822b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24519v8 f163823c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC24364p9 f163824d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23657Nb f163825e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC24368pd f163826f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC23583K9 f163827g;

    static {
        HashMap map = new HashMap();
        map.put(EnumC23967aa.FIRST_OCCURRENCE, 1);
        map.put(EnumC23967aa.NON_FIRST_OCCURENCE, 0);
        map.put(EnumC23967aa.UNKNOWN, -1);
        f163819h = Collections.unmodifiableMap(map);
        f163820i = new C23773S8(new C24163hi(), new C23954Zl(), new C24576xd(), new C24136gi(), new C24128ga(), new C24155ha(), new C24101fa());
    }

    public C23773S8(C23749R8 c23749r8) {
        this(c23749r8.f163776a, c23749r8.f163777b, c23749r8.f163778c, c23749r8.f163779d, c23749r8.f163780e, c23749r8.f163781f, c23749r8.f163782g);
    }

    public C23773S8(InterfaceC23970ad interfaceC23970ad, InterfaceC24378pn interfaceC24378pn, InterfaceC24519v8 interfaceC24519v8, InterfaceC24364p9 interfaceC24364p9, InterfaceC23657Nb interfaceC23657Nb, InterfaceC24368pd interfaceC24368pd, InterfaceC23583K9 interfaceC23583K9) {
        this.f163821a = interfaceC23970ad;
        this.f163822b = interfaceC24378pn;
        this.f163823c = interfaceC24519v8;
        this.f163824d = interfaceC24364p9;
        this.f163825e = interfaceC23657Nb;
        this.f163826f = interfaceC24368pd;
        this.f163827g = interfaceC23583K9;
    }

    /* JADX INFO: renamed from: a */
    public static C23749R8 m144550a() {
        return new C23749R8(f163820i);
    }

    /* JADX INFO: renamed from: a */
    public final C24020c9 m144558a(C23558J8 c23558j8, C23446Eg c23446Eg) {
        C24020c9 c24020c9 = new C24020c9();
        C23993b9 c23993b9Mo144660a = this.f163826f.mo144660a(c23558j8.f163445l, c23558j8.f163446m);
        C23893X8 c23893x8Mo144405a = this.f163825e.mo144405a(c23558j8.f163440g);
        if (c23993b9Mo144660a != null) {
            c24020c9.f164506g = c23993b9Mo144660a;
        }
        if (c23893x8Mo144405a != null) {
            c24020c9.f164505f = c23893x8Mo144405a;
        }
        String strMo144872a = this.f163821a.mo144872a(c23558j8.f163434a);
        if (strMo144872a != null) {
            c24020c9.f164503d = strMo144872a;
        }
        c24020c9.f164504e = this.f163822b.mo144356a(c23558j8, c23446Eg);
        String str = c23558j8.f163443j;
        if (str != null) {
            c24020c9.f164507h = str;
        }
        Integer numMo145039a = this.f163824d.mo145039a(c23558j8);
        if (numMo145039a != null) {
            c24020c9.f164502c = numMo145039a.intValue();
        }
        Long l2 = c23558j8.f163436c;
        if (l2 != null) {
            c24020c9.f164500a = l2.longValue();
        }
        Long l3 = c23558j8.f163437d;
        if (l3 != null) {
            c24020c9.f164513n = l3.longValue();
        }
        Long l4 = c23558j8.f163438e;
        if (l4 != null) {
            c24020c9.f164514o = l4.longValue();
        }
        Long l5 = c23558j8.f163439f;
        if (l5 != null) {
            c24020c9.f164501b = l5.longValue();
        }
        Integer num = c23558j8.f163444k;
        if (num != null) {
            c24020c9.f164508i = num.intValue();
        }
        c24020c9.f164509j = this.f163823c.mo144875a(c23558j8.f163448o);
        C24206j7 c24206j7 = c23558j8.f163440g;
        c24020c9.f164510k = c24206j7 != null ? new C24231k6().m144218a(c24206j7.f165082a) : -1;
        String str2 = c23558j8.f163447n;
        if (str2 != null) {
            c24020c9.f164511l = str2.getBytes();
        }
        EnumC23967aa enumC23967aa = c23558j8.f163449p;
        Integer num2 = enumC23967aa != null ? (Integer) f163819h.get(enumC23967aa) : null;
        if (num2 != null) {
            c24020c9.f164512m = num2.intValue();
        }
        EnumC24234k9 enumC24234k9 = c23558j8.f163450q;
        if (enumC24234k9 != null) {
            c24020c9.f164515p = enumC24234k9.f165163a;
        }
        Boolean bool = c23558j8.f163451r;
        if (bool != null) {
            c24020c9.f164516q = bool.booleanValue();
        }
        Integer num3 = c23558j8.f163452s;
        if (num3 != null) {
            c24020c9.f164517r = num3.intValue();
        }
        c24020c9.f164518s = ((C24101fa) this.f163827g).m145133a(c23558j8.f163453t);
        return c24020c9;
    }
}
