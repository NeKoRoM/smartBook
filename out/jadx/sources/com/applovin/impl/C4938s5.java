package com.applovin.impl;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.s5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4938s5 implements InterfaceC5301y1, InterfaceC5287xo {

    /* JADX INFO: renamed from: p */
    public static final C4320eb f57935p = m51419b();

    /* JADX INFO: renamed from: q */
    public static final AbstractC4283db f57936q = AbstractC4283db.m47262a(6200000L, 3900000L, 2300000L, 1300000L, 620000L);

    /* JADX INFO: renamed from: r */
    public static final AbstractC4283db f57937r = AbstractC4283db.m47262a(248000L, 160000L, 142000L, 127000L, 113000L);

    /* JADX INFO: renamed from: s */
    public static final AbstractC4283db f57938s = AbstractC4283db.m47262a(2200000L, 1300000L, 950000L, 760000L, 520000L);

    /* JADX INFO: renamed from: t */
    public static final AbstractC4283db f57939t = AbstractC4283db.m47262a(4400000L, 2300000L, 1500000L, 1100000L, 640000L);

    /* JADX INFO: renamed from: u */
    public static final AbstractC4283db f57940u = AbstractC4283db.m47262a(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);

    /* JADX INFO: renamed from: v */
    public static final AbstractC4283db f57941v = AbstractC4283db.m47262a(2600000L, 2200000L, 2000000L, 1500000L, 470000L);

    /* JADX INFO: renamed from: w */
    private static C4938s5 f57942w;

    /* JADX INFO: renamed from: a */
    private final AbstractC4357fb f57943a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5301y1.a.C28244a f57944b;

    /* JADX INFO: renamed from: c */
    private final C4477ik f57945c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4570l3 f57946d;

    /* JADX INFO: renamed from: e */
    private final boolean f57947e;

    /* JADX INFO: renamed from: f */
    private int f57948f;

    /* JADX INFO: renamed from: g */
    private long f57949g;

    /* JADX INFO: renamed from: h */
    private long f57950h;

    /* JADX INFO: renamed from: i */
    private int f57951i;

    /* JADX INFO: renamed from: j */
    private long f57952j;

    /* JADX INFO: renamed from: k */
    private long f57953k;

    /* JADX INFO: renamed from: l */
    private long f57954l;

    /* JADX INFO: renamed from: m */
    private long f57955m;

    /* JADX INFO: renamed from: n */
    private boolean f57956n;

    /* JADX INFO: renamed from: o */
    private int f57957o;

    /* JADX INFO: renamed from: com.applovin.impl.s5$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Context f57958a;

        /* JADX INFO: renamed from: b */
        private Map f57959b;

        /* JADX INFO: renamed from: c */
        private int f57960c;

        /* JADX INFO: renamed from: d */
        private InterfaceC4570l3 f57961d;

        /* JADX INFO: renamed from: e */
        private boolean f57962e;

        public b(Context context) {
            this.f57958a = context == null ? null : context.getApplicationContext();
            this.f57959b = m51429b(AbstractC5288xp.m53968b(context));
            this.f57960c = 2000;
            this.f57961d = InterfaceC4570l3.f55957a;
            this.f57962e = true;
        }

        /* JADX INFO: renamed from: a */
        private static AbstractC4283db m51428a(String str) {
            AbstractC4283db abstractC4283dbM47579b = C4938s5.f57935p.m47579b(str);
            return abstractC4283dbM47579b.isEmpty() ? AbstractC4283db.m47263a(2, 2, 2, 2, 2, 2) : abstractC4283dbM47579b;
        }

        /* JADX INFO: renamed from: b */
        private static Map m51429b(String str) {
            AbstractC4283db abstractC4283dbM51428a = m51428a(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            AbstractC4283db abstractC4283db = C4938s5.f57936q;
            map.put(2, (Long) abstractC4283db.get(((Integer) abstractC4283dbM51428a.get(0)).intValue()));
            map.put(3, (Long) C4938s5.f57937r.get(((Integer) abstractC4283dbM51428a.get(1)).intValue()));
            map.put(4, (Long) C4938s5.f57938s.get(((Integer) abstractC4283dbM51428a.get(2)).intValue()));
            map.put(5, (Long) C4938s5.f57939t.get(((Integer) abstractC4283dbM51428a.get(3)).intValue()));
            map.put(10, (Long) C4938s5.f57940u.get(((Integer) abstractC4283dbM51428a.get(4)).intValue()));
            map.put(9, (Long) C4938s5.f57941v.get(((Integer) abstractC4283dbM51428a.get(5)).intValue()));
            map.put(7, (Long) abstractC4283db.get(((Integer) abstractC4283dbM51428a.get(0)).intValue()));
            return map;
        }

        /* JADX INFO: renamed from: a */
        public C4938s5 m51430a() {
            return new C4938s5(this.f57958a, this.f57959b, this.f57960c, this.f57961d, this.f57962e);
        }
    }

    private C4938s5(Context context, Map map, int i3, InterfaceC4570l3 interfaceC4570l3, boolean z2) {
        this.f57943a = AbstractC4357fb.m47804a(map);
        this.f57944b = new InterfaceC5301y1.a.C28244a();
        this.f57945c = new C4477ik(i3);
        this.f57946d = interfaceC4570l3;
        this.f57947e = z2;
        if (context == null) {
            this.f57951i = 0;
            this.f57954l = m51414a(0);
            return;
        }
        C4325eg c4325egM47623b = C4325eg.m47623b(context);
        int iM47626a = c4325egM47623b.m47626a();
        this.f57951i = iM47626a;
        this.f57954l = m51414a(iM47626a);
        c4325egM47623b.m47627b(new C4325eg.c() { // from class: com.applovin.impl.g50
            @Override // com.applovin.impl.C4325eg.c
            /* JADX INFO: renamed from: a */
            public final void mo47629a(int i4) {
                this.f54620a.m51420b(i4);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private long m51414a(int i3) {
        Long l2 = (Long) this.f57943a.get(Integer.valueOf(i3));
        if (l2 == null) {
            l2 = (Long) this.f57943a.get(0);
        }
        if (l2 == null) {
            l2 = 1000000L;
        }
        return l2.longValue();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4938s5 m51415a(Context context) {
        try {
            if (f57942w == null) {
                f57942w = new b(context).m51430a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f57942w;
    }

    /* JADX INFO: renamed from: a */
    private void m51416a(int i3, long j3, long j4) {
        if (i3 == 0 && j3 == 0 && j4 == this.f57955m) {
            return;
        }
        this.f57955m = j4;
        this.f57944b.m54054a(i3, j3, j4);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m51418a(C4535k5 c4535k5, boolean z2) {
        return z2 && !c4535k5.m49224b(8);
    }

    /* JADX INFO: renamed from: b */
    private static C4320eb m51419b() {
        return C4320eb.m47577k().m47582b("AD", 1, 2, 0, 0, 2, 2).m47582b("AE", 1, 4, 4, 4, 2, 2).m47582b("AF", 4, 4, 3, 4, 2, 2).m47582b("AG", 4, 2, 1, 4, 2, 2).m47582b("AI", 1, 2, 2, 2, 2, 2).m47582b("AL", 1, 1, 1, 1, 2, 2).m47582b("AM", 2, 2, 1, 3, 2, 2).m47582b("AO", 3, 4, 3, 1, 2, 2).m47582b("AR", 2, 4, 2, 1, 2, 2).m47582b("AS", 2, 2, 3, 3, 2, 2).m47582b("AT", 0, 1, 0, 0, 0, 2).m47582b("AU", 0, 2, 0, 1, 1, 2).m47582b("AW", 1, 2, 0, 4, 2, 2).m47582b("AX", 0, 2, 2, 2, 2, 2).m47582b("AZ", 3, 3, 3, 4, 4, 2).m47582b("BA", 1, 1, 0, 1, 2, 2).m47582b("BB", 0, 2, 0, 0, 2, 2).m47582b("BD", 2, 0, 3, 3, 2, 2).m47582b("BE", 0, 0, 2, 3, 2, 2).m47582b("BF", 4, 4, 4, 2, 2, 2).m47582b("BG", 0, 1, 0, 0, 2, 2).m47582b("BH", 1, 0, 2, 4, 2, 2).m47582b("BI", 4, 4, 4, 4, 2, 2).m47582b("BJ", 4, 4, 4, 4, 2, 2).m47582b("BL", 1, 2, 2, 2, 2, 2).m47582b("BM", 0, 2, 0, 0, 2, 2).m47582b("BN", 3, 2, 1, 0, 2, 2).m47582b("BO", 1, 2, 4, 2, 2, 2).m47582b("BQ", 1, 2, 1, 2, 2, 2).m47582b("BR", 2, 4, 3, 2, 2, 2).m47582b("BS", 2, 2, 1, 3, 2, 2).m47582b("BT", 3, 0, 3, 2, 2, 2).m47582b("BW", 3, 4, 1, 1, 2, 2).m47582b("BY", 1, 1, 1, 2, 2, 2).m47582b("BZ", 2, 2, 2, 2, 2, 2).m47582b("CA", 0, 3, 1, 2, 4, 2).m47582b("CD", 4, 2, 2, 1, 2, 2).m47582b("CF", 4, 2, 3, 2, 2, 2).m47582b("CG", 3, 4, 2, 2, 2, 2).m47582b("CH", 0, 0, 0, 0, 1, 2).m47582b("CI", 3, 3, 3, 3, 2, 2).m47582b("CK", 2, 2, 3, 0, 2, 2).m47582b("CL", 1, 1, 2, 2, 2, 2).m47582b("CM", 3, 4, 3, 2, 2, 2).m47582b("CN", 2, 2, 2, 1, 3, 2).m47582b("CO", 2, 3, 4, 2, 2, 2).m47582b("CR", 2, 3, 4, 4, 2, 2).m47582b("CU", 4, 4, 2, 2, 2, 2).m47582b("CV", 2, 3, 1, 0, 2, 2).m47582b("CW", 1, 2, 0, 0, 2, 2).m47582b("CY", 1, 1, 0, 0, 2, 2).m47582b("CZ", 0, 1, 0, 0, 1, 2).m47582b("DE", 0, 0, 1, 1, 0, 2).m47582b("DJ", 4, 0, 4, 4, 2, 2).m47582b("DK", 0, 0, 1, 0, 0, 2).m47582b("DM", 1, 2, 2, 2, 2, 2).m47582b("DO", 3, 4, 4, 4, 2, 2).m47582b("DZ", 3, 3, 4, 4, 2, 4).m47582b("EC", 2, 4, 3, 1, 2, 2).m47582b("EE", 0, 1, 0, 0, 2, 2).m47582b("EG", 3, 4, 3, 3, 2, 2).m47582b("EH", 2, 2, 2, 2, 2, 2).m47582b("ER", 4, 2, 2, 2, 2, 2).m47582b("ES", 0, 1, 1, 1, 2, 2).m47582b("ET", 4, 4, 4, 1, 2, 2).m47582b("FI", 0, 0, 0, 0, 0, 2).m47582b("FJ", 3, 0, 2, 3, 2, 2).m47582b("FK", 4, 2, 2, 2, 2, 2).m47582b("FM", 3, 2, 4, 4, 2, 2).m47582b("FO", 1, 2, 0, 1, 2, 2).m47582b("FR", 1, 1, 2, 0, 1, 2).m47582b("GA", 3, 4, 1, 1, 2, 2).m47582b("GB", 0, 0, 1, 1, 1, 2).m47582b("GD", 1, 2, 2, 2, 2, 2).m47582b("GE", 1, 1, 1, 2, 2, 2).m47582b("GF", 2, 2, 2, 3, 2, 2).m47582b("GG", 1, 2, 0, 0, 2, 2).m47582b("GH", 3, 1, 3, 2, 2, 2).m47582b("GI", 0, 2, 0, 0, 2, 2).m47582b("GL", 1, 2, 0, 0, 2, 2).m47582b("GM", 4, 3, 2, 4, 2, 2).m47582b("GN", 4, 3, 4, 2, 2, 2).m47582b("GP", 2, 1, 2, 3, 2, 2).m47582b("GQ", 4, 2, 2, 4, 2, 2).m47582b("GR", 1, 2, 0, 0, 2, 2).m47582b("GT", 3, 2, 3, 1, 2, 2).m47582b("GU", 1, 2, 3, 4, 2, 2).m47582b("GW", 4, 4, 4, 4, 2, 2).m47582b("GY", 3, 3, 3, 4, 2, 2).m47582b("HK", 0, 1, 2, 3, 2, 0).m47582b("HN", 3, 1, 3, 3, 2, 2).m47582b("HR", 1, 1, 0, 0, 3, 2).m47582b("HT", 4, 4, 4, 4, 2, 2).m47582b("HU", 0, 0, 0, 0, 0, 2).m47582b("ID", 3, 2, 3, 3, 2, 2).m47582b("IE", 0, 0, 1, 1, 3, 2).m47582b("IL", 1, 0, 2, 3, 4, 2).m47582b("IM", 0, 2, 0, 1, 2, 2).m47582b("IN", 2, 1, 3, 3, 2, 2).m47582b("IO", 4, 2, 2, 4, 2, 2).m47582b("IQ", 3, 3, 4, 4, 2, 2).m47582b("IR", 3, 2, 3, 2, 2, 2).m47582b(IronSourceConstants.INTERSTITIAL_EVENT_TYPE, 0, 2, 0, 0, 2, 2).m47582b("IT", 0, 4, 0, 1, 2, 2).m47582b("JE", 2, 2, 1, 2, 2, 2).m47582b("JM", 3, 3, 4, 4, 2, 2).m47582b("JO", 2, 2, 1, 1, 2, 2).m47582b("JP", 0, 0, 0, 0, 2, 1).m47582b("KE", 3, 4, 2, 2, 2, 2).m47582b("KG", 2, 0, 1, 1, 2, 2).m47582b("KH", 1, 0, 4, 3, 2, 2).m47582b("KI", 4, 2, 4, 3, 2, 2).m47582b("KM", 4, 3, 2, 3, 2, 2).m47582b("KN", 1, 2, 2, 2, 2, 2).m47582b("KP", 4, 2, 2, 2, 2, 2).m47582b("KR", 0, 0, 1, 3, 1, 2).m47582b("KW", 1, 3, 1, 1, 1, 2).m47582b("KY", 1, 2, 0, 2, 2, 2).m47582b("KZ", 2, 2, 2, 3, 2, 2).m47582b("LA", 1, 2, 1, 1, 2, 2).m47582b("LB", 3, 2, 0, 0, 2, 2).m47582b("LC", 1, 2, 0, 0, 2, 2).m47582b("LI", 0, 2, 2, 2, 2, 2).m47582b("LK", 2, 0, 2, 3, 2, 2).m47582b("LR", 3, 4, 4, 3, 2, 2).m47582b("LS", 3, 3, 2, 3, 2, 2).m47582b("LT", 0, 0, 0, 0, 2, 2).m47582b("LU", 1, 0, 1, 1, 2, 2).m47582b("LV", 0, 0, 0, 0, 2, 2).m47582b("LY", 4, 2, 4, 3, 2, 2).m47582b(RequestConfiguration.MAX_AD_CONTENT_RATING_MA, 3, 2, 2, 1, 2, 2).m47582b("MC", 0, 2, 0, 0, 2, 2).m47582b("MD", 1, 2, 0, 0, 2, 2).m47582b("ME", 1, 2, 0, 1, 2, 2).m47582b("MF", 2, 2, 1, 1, 2, 2).m47582b("MG", 3, 4, 2, 2, 2, 2).m47582b("MH", 4, 2, 2, 4, 2, 2).m47582b("MK", 1, 1, 0, 0, 2, 2).m47582b("ML", 4, 4, 2, 2, 2, 2).m47582b("MM", 2, 3, 3, 3, 2, 2).m47582b("MN", 2, 4, 2, 2, 2, 2).m47582b("MO", 0, 2, 4, 4, 2, 2).m47582b("MP", 0, 2, 2, 2, 2, 2).m47582b("MQ", 2, 2, 2, 3, 2, 2).m47582b("MR", 3, 0, 4, 3, 2, 2).m47582b("MS", 1, 2, 2, 2, 2, 2).m47582b("MT", 0, 2, 0, 0, 2, 2).m47582b("MU", 2, 1, 1, 2, 2, 2).m47582b("MV", 4, 3, 2, 4, 2, 2).m47582b("MW", 4, 2, 1, 0, 2, 2).m47582b("MX", 2, 4, 4, 4, 4, 2).m47582b("MY", 1, 0, 3, 2, 2, 2).m47582b("MZ", 3, 3, 2, 1, 2, 2).m47582b("NA", 4, 3, 3, 2, 2, 2).m47582b("NC", 3, 0, 4, 4, 2, 2).m47582b("NE", 4, 4, 4, 4, 2, 2).m47582b("NF", 2, 2, 2, 2, 2, 2).m47582b("NG", 3, 3, 2, 3, 2, 2).m47582b("NI", 2, 1, 4, 4, 2, 2).m47582b("NL", 0, 2, 3, 2, 0, 2).m47582b("NO", 0, 1, 2, 0, 0, 2).m47582b("NP", 2, 0, 4, 2, 2, 2).m47582b("NR", 3, 2, 3, 1, 2, 2).m47582b("NU", 4, 2, 2, 2, 2, 2).m47582b("NZ", 0, 2, 1, 2, 4, 2).m47582b("OM", 2, 2, 1, 3, 3, 2).m47582b("PA", 1, 3, 3, 3, 2, 2).m47582b("PE", 2, 3, 4, 4, 2, 2).m47582b("PF", 2, 2, 2, 1, 2, 2).m47582b(RequestConfiguration.MAX_AD_CONTENT_RATING_PG, 4, 4, 3, 2, 2, 2).m47582b("PH", 2, 1, 3, 3, 3, 2).m47582b("PK", 3, 2, 3, 3, 2, 2).m47582b("PL", 1, 0, 1, 2, 3, 2).m47582b("PM", 0, 2, 2, 2, 2, 2).m47582b("PR", 2, 1, 2, 2, 4, 3).m47582b("PS", 3, 3, 2, 2, 2, 2).m47582b("PT", 0, 1, 1, 0, 2, 2).m47582b("PW", 1, 2, 4, 1, 2, 2).m47582b("PY", 2, 0, 3, 2, 2, 2).m47582b("QA", 2, 3, 1, 2, 3, 2).m47582b("RE", 1, 0, 2, 2, 2, 2).m47582b("RO", 0, 1, 0, 1, 0, 2).m47582b("RS", 1, 2, 0, 0, 2, 2).m47582b("RU", 0, 1, 0, 1, 4, 2).m47582b("RW", 3, 3, 3, 1, 2, 2).m47582b("SA", 2, 2, 2, 1, 1, 2).m47582b("SB", 4, 2, 3, 2, 2, 2).m47582b("SC", 4, 2, 1, 3, 2, 2).m47582b("SD", 4, 4, 4, 4, 2, 2).m47582b("SE", 0, 0, 0, 0, 0, 2).m47582b("SG", 1, 0, 1, 2, 3, 2).m47582b("SH", 4, 2, 2, 2, 2, 2).m47582b("SI", 0, 0, 0, 0, 2, 2).m47582b("SJ", 2, 2, 2, 2, 2, 2).m47582b("SK", 0, 1, 0, 0, 2, 2).m47582b("SL", 4, 3, 4, 0, 2, 2).m47582b("SM", 0, 2, 2, 2, 2, 2).m47582b("SN", 4, 4, 4, 4, 2, 2).m47582b("SO", 3, 3, 3, 4, 2, 2).m47582b("SR", 3, 2, 2, 2, 2, 2).m47582b("SS", 4, 4, 3, 3, 2, 2).m47582b("ST", 2, 2, 1, 2, 2, 2).m47582b("SV", 2, 1, 4, 3, 2, 2).m47582b("SX", 2, 2, 1, 0, 2, 2).m47582b("SY", 4, 3, 3, 2, 2, 2).m47582b("SZ", 3, 3, 2, 4, 2, 2).m47582b("TC", 2, 2, 2, 0, 2, 2).m47582b("TD", 4, 3, 4, 4, 2, 2).m47582b("TG", 3, 2, 2, 4, 2, 2).m47582b("TH", 0, 3, 2, 3, 2, 2).m47582b("TJ", 4, 4, 4, 4, 2, 2).m47582b("TL", 4, 0, 4, 4, 2, 2).m47582b("TM", 4, 2, 4, 3, 2, 2).m47582b("TN", 2, 1, 1, 2, 2, 2).m47582b("TO", 3, 3, 4, 3, 2, 2).m47582b("TR", 1, 2, 1, 1, 2, 2).m47582b("TT", 1, 4, 0, 1, 2, 2).m47582b("TV", 3, 2, 2, 4, 2, 2).m47582b("TW", 0, 0, 0, 0, 1, 0).m47582b("TZ", 3, 3, 3, 2, 2, 2).m47582b("UA", 0, 3, 1, 1, 2, 2).m47582b("UG", 3, 2, 3, 3, 2, 2).m47582b("US", 1, 1, 2, 2, 4, 2).m47582b("UY", 2, 2, 1, 1, 2, 2).m47582b("UZ", 2, 1, 3, 4, 2, 2).m47582b("VC", 1, 2, 2, 2, 2, 2).m47582b("VE", 4, 4, 4, 4, 2, 2).m47582b("VG", 2, 2, 1, 1, 2, 2).m47582b("VI", 1, 2, 1, 2, 2, 2).m47582b("VN", 0, 1, 3, 4, 2, 2).m47582b("VU", 4, 0, 3, 1, 2, 2).m47582b("WF", 4, 2, 2, 4, 2, 2).m47582b("WS", 3, 1, 3, 1, 2, 2).m47582b("XK", 0, 1, 1, 0, 2, 2).m47582b("YE", 4, 4, 4, 3, 2, 2).m47582b("YT", 4, 2, 2, 3, 2, 2).m47582b("ZA", 3, 3, 2, 1, 2, 2).m47582b("ZM", 3, 2, 3, 3, 2, 2).m47582b("ZW", 3, 2, 4, 3, 2, 2).m47583c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m51420b(int i3) {
        int i4 = this.f57951i;
        if (i4 == 0 || this.f57947e) {
            if (this.f57956n) {
                i3 = this.f57957o;
            }
            if (i4 == i3) {
                return;
            }
            this.f57951i = i3;
            if (i3 != 1 && i3 != 0 && i3 != 8) {
                this.f57954l = m51414a(i3);
                long jMo49376c = this.f57946d.mo49376c();
                m51416a(this.f57948f > 0 ? (int) (jMo49376c - this.f57949g) : 0, this.f57950h, this.f57954l);
                this.f57949g = jMo49376c;
                this.f57950h = 0L;
                this.f57953k = 0L;
                this.f57952j = 0L;
                this.f57945c.m48838c();
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC5301y1
    /* JADX INFO: renamed from: a */
    public InterfaceC5287xo mo51421a() {
        return this;
    }

    @Override // com.applovin.impl.InterfaceC5301y1
    /* JADX INFO: renamed from: a */
    public void mo51422a(Handler handler, InterfaceC5301y1.a aVar) {
        AbstractC4198b1.m46363a(handler);
        AbstractC4198b1.m46363a(aVar);
        this.f57944b.m54055a(handler, aVar);
    }

    @Override // com.applovin.impl.InterfaceC5287xo
    /* JADX INFO: renamed from: a */
    public synchronized void mo51423a(InterfaceC4425h5 interfaceC4425h5, C4535k5 c4535k5, boolean z2) {
        try {
            if (m51418a(c4535k5, z2)) {
                if (this.f57948f == 0) {
                    this.f57949g = this.f57946d.mo49376c();
                }
                this.f57948f++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.applovin.impl.InterfaceC5287xo
    /* JADX INFO: renamed from: a */
    public synchronized void mo51424a(InterfaceC4425h5 interfaceC4425h5, C4535k5 c4535k5, boolean z2, int i3) {
        if (m51418a(c4535k5, z2)) {
            this.f57950h += (long) i3;
        }
    }

    @Override // com.applovin.impl.InterfaceC5301y1
    /* JADX INFO: renamed from: a */
    public void mo51425a(InterfaceC5301y1.a aVar) {
        this.f57944b.m54056a(aVar);
    }

    @Override // com.applovin.impl.InterfaceC5287xo
    /* JADX INFO: renamed from: b */
    public void mo51426b(InterfaceC4425h5 interfaceC4425h5, C4535k5 c4535k5, boolean z2) {
    }

    @Override // com.applovin.impl.InterfaceC5287xo
    /* JADX INFO: renamed from: c */
    public synchronized void mo51427c(InterfaceC4425h5 interfaceC4425h5, C4535k5 c4535k5, boolean z2) {
        try {
            if (m51418a(c4535k5, z2)) {
                AbstractC4198b1.m46369b(this.f57948f > 0);
                long jMo49376c = this.f57946d.mo49376c();
                int i3 = (int) (jMo49376c - this.f57949g);
                this.f57952j += (long) i3;
                long j3 = this.f57953k;
                long j4 = this.f57950h;
                this.f57953k = j3 + j4;
                if (i3 > 0) {
                    this.f57945c.m48837a((int) Math.sqrt(j4), (j4 * 8000.0f) / i3);
                    if (this.f57952j >= 2000 || this.f57953k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.f57954l = (long) this.f57945c.m48836a(0.5f);
                    }
                    m51416a(i3, this.f57950h, this.f57954l);
                    this.f57949g = jMo49376c;
                    this.f57950h = 0L;
                }
                this.f57948f--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
