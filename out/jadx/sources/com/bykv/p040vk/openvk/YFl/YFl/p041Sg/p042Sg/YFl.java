package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.C5471Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.C5483tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.C5485wN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.InterfaceC5482Sg;
import com.mbridge.msdk.foundation.download.Command;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
abstract class YFl implements InterfaceRunnableC5473eT {

    /* JADX INFO: renamed from: q */
    private static final AtomicLong f62117q = new AtomicLong();

    /* JADX INFO: renamed from: b */
    protected volatile com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl f62118b;

    /* JADX INFO: renamed from: c */
    protected final C5469tN f62119c;

    /* JADX INFO: renamed from: g */
    protected com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.AlY.YFl f62122g;

    /* JADX INFO: renamed from: h */
    protected volatile List f62123h;

    /* JADX INFO: renamed from: i */
    protected volatile String f62124i;

    /* JADX INFO: renamed from: j */
    protected volatile String f62125j;

    /* JADX INFO: renamed from: k */
    protected volatile NjR f62126k;

    /* JADX INFO: renamed from: l */
    protected volatile YoT f62127l;

    /* JADX INFO: renamed from: d */
    protected final AtomicInteger f62120d = new AtomicInteger();

    /* JADX INFO: renamed from: f */
    protected final AtomicLong f62121f = new AtomicLong();

    /* JADX INFO: renamed from: m */
    protected volatile boolean f62128m = false;

    /* JADX INFO: renamed from: n */
    public final long f62129n = f62117q.incrementAndGet();

    /* JADX INFO: renamed from: o */
    private final AtomicInteger f62130o = new AtomicInteger(0);

    /* JADX INFO: renamed from: p */
    private int f62131p = -1;

    public YFl(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl yFl, C5469tN c5469tN) {
        this.f62118b = yFl;
        this.f62119c = c5469tN;
    }

    /* JADX INFO: renamed from: a */
    public boolean m55468a() {
        return this.f62130o.get() == 2;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m55469b() {
        return m55474i() == 1;
    }

    /* JADX INFO: renamed from: c */
    public boolean m55470c() {
        return this.f62130o.get() == 1;
    }

    /* JADX INFO: renamed from: e */
    protected com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl m55471e(YoT.YFl yFl, int i3, int i4, String str) {
        InterfaceC5482Sg interfaceC5482SgM55564a = C5483tN.m55563b().m55564a();
        C5485wN c5485wN = new C5485wN();
        HashMap map = new HashMap();
        c5485wN.f62220b = yFl.f62160a;
        c5485wN.f62219a = 0;
        if ("HEAD".equalsIgnoreCase(str)) {
            c5485wN.f62219a = 4;
        }
        List<NjR.C5465Sg> list = this.f62123h;
        if (list != null && !list.isEmpty()) {
            for (NjR.C5465Sg c5465Sg : list) {
                if (!Command.HTTP_HEADER_RANGE.equalsIgnoreCase(c5465Sg.f62075a) && !"Connection".equalsIgnoreCase(c5465Sg.f62075a) && !"Proxy-Connection".equalsIgnoreCase(c5465Sg.f62075a) && !"Host".equalsIgnoreCase(c5465Sg.f62075a)) {
                    map.put(c5465Sg.f62075a, c5465Sg.f62076b);
                }
            }
        }
        String strM55634j = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55634j(i3, i4);
        if (strM55634j != null) {
            map.put(Command.HTTP_HEADER_RANGE, strM55634j);
        }
        if (C5481wN.f62210h) {
            map.put("Cache-Control", "no-cache");
        }
        AlY alYM55401o = AlY.m55401o();
        C5478vc c5478vcM55514k = C5478vc.m55514k();
        boolean z2 = this.f62126k == null;
        C5475tN c5475tNM55404e = z2 ? alYM55401o.m55404e() : c5478vcM55514k.m55525g();
        C5475tN c5475tNM55403c = z2 ? alYM55401o.m55403c() : c5478vcM55514k.m55530t();
        if ((c5475tNM55404e != null || c5475tNM55403c != null) && (c5475tNM55404e != null || c5475tNM55403c != null)) {
            throw null;
        }
        c5485wN.f62223e = map;
        if (!this.f62128m) {
            return interfaceC5482SgM55564a.mo55552a(c5485wN);
        }
        this.f62128m = false;
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void mo55425f() {
        this.f62130o.compareAndSet(0, 1);
    }

    /* JADX INFO: renamed from: g */
    protected void m55472g(int i3, int i4) {
        if (i3 <= 0 || i4 < 0) {
            return;
        }
        int i5 = C5481wN.f62211i;
        int iM55474i = m55474i();
        if (i5 == 1 || (i5 == 2 && iM55474i == 1)) {
            int i6 = (int) ((i4 / i3) * 100.0f);
            if (i6 > 100) {
                i6 = 100;
            }
            synchronized (this) {
                try {
                    if (i6 <= this.f62131p) {
                        return;
                    }
                    this.f62131p = i6;
                    com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55644t(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            YFl yFl = YFl.this;
                            if (yFl.f62122g != null) {
                                YoT yoT = yFl.f62127l;
                                int unused = YFl.this.f62131p;
                            }
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    protected void m55473h() {
        this.f62130o.compareAndSet(0, 2);
    }

    /* JADX INFO: renamed from: i */
    protected int m55474i() {
        if (this.f62126k != null) {
            return this.f62126k.f62074c.f62077a;
        }
        return this.f62118b instanceof C5471Sg ? 1 : 0;
    }

    /* JADX INFO: renamed from: j */
    protected void m55475j() {
        if (m55470c()) {
            throw new com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.YFl();
        }
    }
}
