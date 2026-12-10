package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class wj1 {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f160553a;

    /* JADX INFO: renamed from: b */
    private final HashSet f160554b;

    /* JADX INFO: renamed from: c */
    private final PriorityBlockingQueue<kj1<?>> f160555c;

    /* JADX INFO: renamed from: d */
    private final PriorityBlockingQueue<kj1<?>> f160556d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC22194ok f160557e;

    /* JADX INFO: renamed from: f */
    private final y61 f160558f;

    /* JADX INFO: renamed from: g */
    private final sk1 f160559g;

    /* JADX INFO: renamed from: h */
    private final z61[] f160560h;

    /* JADX INFO: renamed from: i */
    private C22506tk f160561i;

    /* JADX INFO: renamed from: j */
    private final ArrayList f160562j;

    /* JADX INFO: renamed from: k */
    private final ArrayList f160563k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wj1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22698a {
        /* JADX INFO: renamed from: a */
        void m142447a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wj1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC22699b {
        /* JADX INFO: renamed from: a */
        boolean mo139543a(kj1<?> kj1Var);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wj1$c */
    /* JADX INFO: loaded from: classes3.dex */
    @Deprecated
    public interface InterfaceC22700c<T> {
        /* JADX INFO: renamed from: a */
        void m142448a();
    }

    public wj1(InterfaceC22194ok interfaceC22194ok, C22630vi c22630vi, int i3) {
        this(interfaceC22194ok, c22630vi, i3, new p20(new Handler(Looper.getMainLooper())));
    }

    public wj1(InterfaceC22194ok interfaceC22194ok, C22630vi c22630vi, int i3, p20 p20Var) {
        this.f160553a = new AtomicInteger();
        this.f160554b = new HashSet();
        this.f160555c = new PriorityBlockingQueue<>();
        this.f160556d = new PriorityBlockingQueue<>();
        this.f160562j = new ArrayList();
        this.f160563k = new ArrayList();
        this.f160557e = interfaceC22194ok;
        this.f160558f = c22630vi;
        this.f160560h = new z61[i3];
        this.f160559g = p20Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m142442a() {
        C22506tk c22506tk = this.f160561i;
        if (c22506tk != null) {
            c22506tk.m141119b();
        }
        for (z61 z61Var : this.f160560h) {
            if (z61Var != null) {
                z61Var.m143509b();
            }
        }
        C22506tk c22506tk2 = new C22506tk(this.f160555c, this.f160556d, this.f160557e, this.f160559g);
        this.f160561i = c22506tk2;
        c22506tk2.start();
        for (int i3 = 0; i3 < this.f160560h.length; i3++) {
            z61 z61Var2 = new z61(this.f160556d, this.f160558f, this.f160557e, this.f160559g);
            this.f160560h[i3] = z61Var2;
            z61Var2.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142443a(kj1 kj1Var) {
        kj1Var.m138243a(this);
        synchronized (this.f160554b) {
            this.f160554b.add(kj1Var);
        }
        kj1Var.m138245b(this.f160553a.incrementAndGet());
        kj1Var.m138244a("add-to-queue");
        m142444a(kj1Var, 0);
        if (kj1Var.m138264t()) {
            this.f160555c.add(kj1Var);
        } else {
            this.f160556d.add(kj1Var);
        }
    }

    /* JADX INFO: renamed from: a */
    final void m142444a(kj1<?> kj1Var, int i3) {
        synchronized (this.f160563k) {
            try {
                Iterator it = this.f160563k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22698a) it.next()).m142447a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142445a(InterfaceC22699b interfaceC22699b) {
        synchronized (this.f160554b) {
            try {
                for (kj1<?> kj1Var : this.f160554b) {
                    if (interfaceC22699b.mo139543a(kj1Var)) {
                        kj1Var.mo134637a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final <T> void m142446b(kj1<T> kj1Var) {
        synchronized (this.f160554b) {
            this.f160554b.remove(kj1Var);
        }
        synchronized (this.f160562j) {
            try {
                Iterator it = this.f160562j.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22700c) it.next()).m142448a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m142444a(kj1Var, 5);
    }
}
