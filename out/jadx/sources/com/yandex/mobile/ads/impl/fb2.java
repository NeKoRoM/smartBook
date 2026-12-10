package com.yandex.mobile.ads.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes8.dex */
final class fb2 implements kj1.InterfaceC21936b {

    /* JADX INFO: renamed from: a */
    private final HashMap f152345a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final sk1 f152346b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final C22506tk f152347c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final BlockingQueue<kj1<?>> f152348d;

    fb2(@NonNull C22506tk c22506tk, @NonNull PriorityBlockingQueue priorityBlockingQueue, sk1 sk1Var) {
        this.f152346b = sk1Var;
        this.f152347c = c22506tk;
        this.f152348d = priorityBlockingQueue;
    }

    /* JADX INFO: renamed from: a */
    public final void m136130a(kj1<?> kj1Var, kk1<?> kk1Var) {
        List list;
        InterfaceC22194ok.a aVar = kk1Var.f154709b;
        if (aVar == null || aVar.f156356e < System.currentTimeMillis()) {
            m136132b(kj1Var);
            return;
        }
        String strM138250d = kj1Var.m138250d();
        synchronized (this) {
            list = (List) this.f152345a.remove(strM138250d);
        }
        if (list != null) {
            if (ta2.f158706a) {
                dl0.m135500e(Integer.valueOf(list.size()), strM138250d);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((p20) this.f152346b).m139726a((kj1) it.next(), kk1Var, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    final synchronized boolean m136131a(kj1<?> kj1Var) {
        try {
            String strM138250d = kj1Var.m138250d();
            if (!this.f152345a.containsKey(strM138250d)) {
                this.f152345a.put(strM138250d, null);
                kj1Var.m138238a((kj1.InterfaceC21936b) this);
                if (ta2.f158706a) {
                    dl0.m135495a(strM138250d);
                }
                return false;
            }
            List arrayList = (List) this.f152345a.get(strM138250d);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            kj1Var.m138244a("waiting-for-response");
            arrayList.add(kj1Var);
            this.f152345a.put(strM138250d, arrayList);
            if (ta2.f158706a) {
                dl0.m135495a(strM138250d);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m136132b(kj1<?> kj1Var) {
        BlockingQueue<kj1<?>> blockingQueue;
        try {
            String strM138250d = kj1Var.m138250d();
            List list = (List) this.f152345a.remove(strM138250d);
            if (list != null && !list.isEmpty()) {
                if (ta2.f158706a) {
                    dl0.m135500e(Integer.valueOf(list.size()), strM138250d);
                }
                kj1<?> kj1Var2 = (kj1) list.remove(0);
                this.f152345a.put(strM138250d, list);
                kj1Var2.m138238a((kj1.InterfaceC21936b) this);
                if (this.f152347c != null && (blockingQueue = this.f152348d) != null) {
                    try {
                        blockingQueue.put(kj1Var2);
                    } catch (InterruptedException e3) {
                        dl0.m135497b(e3.toString());
                        Thread.currentThread().interrupt();
                        this.f152347c.m141119b();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
