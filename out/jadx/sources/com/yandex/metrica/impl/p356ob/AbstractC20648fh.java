package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.p356ob.C20594dh;
import com.yandex.metrica.impl.p356ob.C20594dh.d;
import com.yandex.metrica.impl.p356ob.InterfaceC20566ch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fh */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC20648fh<T extends C20594dh, IA, A extends InterfaceC20566ch<IA, A>, L extends C20594dh.d<T, C20594dh.c<A>>> implements C20902p1.a {

    /* JADX INFO: renamed from: a */
    @Nullable
    private T f147400a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private L f147401b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20594dh.c<A> f147402c;

    public AbstractC20648fh(@NonNull L l2, @NonNull C20262Qi c20262Qi, @NonNull A a3) {
        this.f147401b = l2;
        C20902p1.m132740a(C20219P0.m130902i().m130910f()).m132743a(this);
        m132122a((C20594dh.c) new C20594dh.c<>(c20262Qi, a3));
    }

    @Override // com.yandex.metrica.impl.p356ob.C20902p1.a
    /* JADX INFO: renamed from: a */
    public void mo132120a() {
        synchronized (this) {
            this.f147400a = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    /* JADX INFO: renamed from: a */
    public synchronized void m132121a(@NonNull C20262Qi c20262Qi) {
        synchronized (this) {
        }
        synchronized (this) {
            this.f147400a = null;
        }
        C20594dh.c<A> cVar = new C20594dh.c<>(c20262Qi, this.f147402c.f147234b);
        synchronized (this) {
            this.f147402c = cVar;
            synchronized (this) {
                this.f147400a = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected synchronized void m132122a(@NonNull C20594dh.c<A> cVar) {
        this.f147402c = cVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132123a(@NonNull IA ia) {
        try {
            if (!this.f147402c.f147234b.mo131588b(ia)) {
                synchronized (this) {
                    C20594dh.c<A> cVar = this.f147402c;
                    C20594dh.c<A> cVar2 = new C20594dh.c<>(cVar.f147233a, cVar.f147234b.mo131587a(ia));
                    synchronized (this) {
                        this.f147402c = cVar2;
                    }
                }
                synchronized (this) {
                    this.f147400a = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public synchronized T m132124b() {
        try {
            if (this.f147400a == null) {
                this.f147400a = (T) this.f147401b.mo130959a(this.f147402c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f147400a;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: c */
    public synchronized A m132125c() {
        return this.f147402c.f147234b;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public synchronized C20262Qi m132126d() {
        return this.f147402c.f147233a;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m132127e() {
        this.f147400a = null;
    }
}
