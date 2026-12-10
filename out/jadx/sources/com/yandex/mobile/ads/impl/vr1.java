package com.yandex.mobile.ads.impl;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.AbstractC21504dw;
import com.yandex.mobile.ads.impl.C21373bw;
import com.yandex.mobile.ads.impl.C21434cw;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes12.dex */
public abstract class vr1<I extends C21434cw, O extends AbstractC21504dw, E extends C21373bw> implements InterfaceC22909zv<I, O, E> {

    /* JADX INFO: renamed from: a */
    private final Thread f160269a;

    /* JADX INFO: renamed from: b */
    private final Object f160270b = new Object();

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<I> f160271c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private final ArrayDeque<O> f160272d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e */
    private final I[] f160273e;

    /* JADX INFO: renamed from: f */
    private final O[] f160274f;

    /* JADX INFO: renamed from: g */
    private int f160275g;

    /* JADX INFO: renamed from: h */
    private int f160276h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private I f160277i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private mw1 f160278j;

    /* JADX INFO: renamed from: k */
    private boolean f160279k;

    /* JADX INFO: renamed from: l */
    private boolean f160280l;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vr1$a */
    final class C22652a extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ vr1 f160281b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22652a(as1 as1Var) {
            super("ExoPlayer:SimpleDecoder");
            this.f160281b = as1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            vr1 vr1Var = this.f160281b;
            vr1Var.getClass();
            do {
                try {
                } catch (InterruptedException e3) {
                    throw new IllegalStateException(e3);
                }
            } while (vr1Var.m142234e());
        }
    }

    protected vr1(I[] iArr, O[] oArr) {
        this.f160273e = iArr;
        this.f160275g = iArr.length;
        for (int i3 = 0; i3 < this.f160275g; i3++) {
            this.f160273e[i3] = mo134086c();
        }
        this.f160274f = oArr;
        this.f160276h = oArr.length;
        for (int i4 = 0; i4 < this.f160276h; i4++) {
            ((O[]) this.f160274f)[i4] = mo134087d();
        }
        C22652a c22652a = new C22652a((as1) this);
        this.f160269a = c22652a;
        c22652a.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public boolean m142234e() throws InterruptedException {
        mw1 mw1Var;
        mw1 mw1VarMo134084a;
        synchronized (this.f160270b) {
            while (!this.f160280l && (this.f160271c.isEmpty() || this.f160276h <= 0)) {
                try {
                    this.f160270b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f160280l) {
                return false;
            }
            I iRemoveFirst = this.f160271c.removeFirst();
            O[] oArr = this.f160274f;
            int i3 = this.f160276h - 1;
            this.f160276h = i3;
            O o2 = oArr[i3];
            boolean z2 = this.f160279k;
            this.f160279k = false;
            if (iRemoveFirst.m134515c(4)) {
                o2.m134513b(4);
            } else {
                if (iRemoveFirst.m134515c(Integer.MIN_VALUE)) {
                    o2.m134513b(Integer.MIN_VALUE);
                }
                if (iRemoveFirst.m134515c(134217728)) {
                    o2.m134513b(134217728);
                }
                try {
                    mw1VarMo134084a = mo134084a(iRemoveFirst, o2, z2);
                } catch (OutOfMemoryError e3) {
                    mw1Var = new mw1("Unexpected decode error", e3);
                    mw1VarMo134084a = mw1Var;
                } catch (RuntimeException e4) {
                    mw1Var = new mw1("Unexpected decode error", e4);
                    mw1VarMo134084a = mw1Var;
                }
                if (mw1VarMo134084a != null) {
                    synchronized (this.f160270b) {
                        this.f160278j = mw1VarMo134084a;
                    }
                    return false;
                }
            }
            synchronized (this.f160270b) {
                try {
                    if (this.f160279k || o2.m134515c(Integer.MIN_VALUE)) {
                        o2.mo135584h();
                    } else {
                        this.f160272d.addLast(o2);
                    }
                    iRemoveFirst.mo134512b();
                    I[] iArr = this.f160273e;
                    int i4 = this.f160275g;
                    this.f160275g = i4 + 1;
                    iArr[i4] = iRemoveFirst;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected abstract mw1 mo134084a(C21434cw c21434cw, AbstractC21504dw abstractC21504dw, boolean z2);

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo139944a() throws C21373bw {
        synchronized (this.f160270b) {
            try {
                mw1 mw1Var = this.f160278j;
                if (mw1Var != null) {
                    throw mw1Var;
                }
                if (this.f160272d.isEmpty()) {
                    return null;
                }
                return this.f160272d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @CallSuper
    /* JADX INFO: renamed from: a */
    public final void m142235a(O o2) {
        synchronized (this.f160270b) {
            try {
                o2.mo134512b();
                O[] oArr = this.f160274f;
                int i3 = this.f160276h;
                this.f160276h = i3 + 1;
                oArr[i3] = o2;
                if (!this.f160271c.isEmpty() && this.f160276h > 0) {
                    this.f160270b.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    /* JADX INFO: renamed from: a */
    public final void mo139945a(ow1 ow1Var) throws C21373bw {
        synchronized (this.f160270b) {
            try {
                mw1 mw1Var = this.f160278j;
                if (mw1Var != null) {
                    throw mw1Var;
                }
                if (ow1Var != this.f160277i) {
                    throw new IllegalArgumentException();
                }
                this.f160271c.addLast(ow1Var);
                if (!this.f160271c.isEmpty() && this.f160276h > 0) {
                    this.f160270b.notify();
                }
                this.f160277i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object mo139946b() throws C21373bw {
        I i3;
        synchronized (this.f160270b) {
            try {
                mw1 mw1Var = this.f160278j;
                if (mw1Var != null) {
                    throw mw1Var;
                }
                if (this.f160277i != null) {
                    throw new IllegalStateException();
                }
                int i4 = this.f160275g;
                if (i4 == 0) {
                    i3 = null;
                } else {
                    I[] iArr = this.f160273e;
                    int i5 = i4 - 1;
                    this.f160275g = i5;
                    i3 = iArr[i5];
                }
                this.f160277i = i3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    protected abstract ow1 mo134086c();

    /* JADX INFO: renamed from: d */
    protected abstract O mo134087d();

    /* JADX INFO: renamed from: f */
    protected final void m142236f() {
        int i3 = this.f160275g;
        I[] iArr = this.f160273e;
        if (i3 != iArr.length) {
            throw new IllegalStateException();
        }
        for (I i4 : iArr) {
            i4.m135087e(1024);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void flush() {
        synchronized (this.f160270b) {
            try {
                this.f160279k = true;
                I i3 = this.f160277i;
                if (i3 != null) {
                    i3.mo134512b();
                    I[] iArr = this.f160273e;
                    int i4 = this.f160275g;
                    this.f160275g = i4 + 1;
                    iArr[i4] = i3;
                    this.f160277i = null;
                }
                while (!this.f160271c.isEmpty()) {
                    I iRemoveFirst = this.f160271c.removeFirst();
                    iRemoveFirst.mo134512b();
                    I[] iArr2 = this.f160273e;
                    int i5 = this.f160275g;
                    this.f160275g = i5 + 1;
                    iArr2[i5] = iRemoveFirst;
                }
                while (!this.f160272d.isEmpty()) {
                    this.f160272d.removeFirst().mo135584h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @CallSuper
    public final void release() {
        synchronized (this.f160270b) {
            this.f160280l = true;
            this.f160270b.notify();
        }
        try {
            this.f160269a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
