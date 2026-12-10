package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R1 */
/* JADX INFO: loaded from: classes2.dex */
public class C20269R1 extends C21086vn implements InterfaceC19971F2 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Executor f146051b;

    /* JADX INFO: renamed from: g */
    private volatile b f146056g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private C20281Rd f146057h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20053I9 f146058i;

    /* JADX INFO: renamed from: d */
    private final BlockingQueue<b> f146053d = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: e */
    private final Object f146054e = new Object();

    /* JADX INFO: renamed from: f */
    private final Object f146055f = new Object();

    /* JADX INFO: renamed from: c */
    private Executor f146052c = new ExecutorC20897on();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R1$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        final AbstractC20319T1 f146059a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final String f146060b;

        private b(@NonNull AbstractC20319T1 abstractC20319T1) {
            this.f146059a = abstractC20319T1;
            this.f146060b = abstractC20319T1.mo130632a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            return this.f146060b.equals(((b) obj).f146060b);
        }

        public int hashCode() {
            return this.f146060b.hashCode();
        }
    }

    public C20269R1(@NonNull Context context, @NonNull Executor executor, @NonNull C20053I9 c20053i9) {
        this.f146051b = executor;
        this.f146058i = c20053i9;
        this.f146057h = new C20281Rd(context);
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    RunnableC20394W1 m131140a(@NonNull AbstractC20319T1 abstractC20319T1) {
        return new RunnableC20394W1(this.f146057h, new C20306Sd(new C20331Td(this.f146058i, abstractC20319T1.mo130634b()), abstractC20319T1.mo130636j()), abstractC20319T1, this, new C20369V1(), "NetworkTaskQueue");
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: a */
    public void mo130194a() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19971F2
    /* JADX INFO: renamed from: b */
    public void mo130196b() {
        synchronized (this.f146055f) {
            try {
                b bVar = this.f146056g;
                if (bVar != null) {
                    bVar.f146059a.mo131339x();
                }
                ArrayList arrayList = new ArrayList(this.f146053d.size());
                this.f146053d.drainTo(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).f146059a.mo131339x();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m131141b(AbstractC20319T1 abstractC20319T1) {
        synchronized (this.f146054e) {
            try {
                b bVar = new b(abstractC20319T1);
                if (mo132901c() && !this.f146053d.contains(bVar) && !bVar.equals(this.f146056g) && bVar.f146059a.m131336u()) {
                    this.f146053d.offer(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AbstractC20319T1 abstractC20319T1 = null;
        while (mo132901c()) {
            try {
                synchronized (this.f146055f) {
                    try {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f146056g = this.f146053d.take();
                abstractC20319T1 = this.f146056g.f146059a;
                (abstractC20319T1.mo130642z() ? this.f146051b : this.f146052c).execute(m131140a(abstractC20319T1));
                synchronized (this.f146055f) {
                    this.f146056g = null;
                    abstractC20319T1.mo131338w();
                    abstractC20319T1.mo131339x();
                }
            } catch (InterruptedException unused) {
                synchronized (this.f146055f) {
                    try {
                        this.f146056g = null;
                        if (abstractC20319T1 != null) {
                            abstractC20319T1.mo131338w();
                            abstractC20319T1.mo131339x();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                synchronized (this.f146055f) {
                    try {
                        this.f146056g = null;
                        if (abstractC20319T1 != null) {
                            abstractC20319T1.mo131338w();
                            abstractC20319T1.mo131339x();
                        }
                        throw th3;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }
}
