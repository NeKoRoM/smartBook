package com.bytedance.adsdk.p085Sg;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.GA */
/* JADX INFO: loaded from: classes8.dex */
public class C5678GA<T> {
    public static Executor YFl = Executors.newCachedThreadPool();
    private final Handler AlY;

    /* JADX INFO: renamed from: Sg */
    private final Set<InterfaceC5723eT<T>> f62982Sg;

    /* JADX INFO: renamed from: tN */
    private final Set<InterfaceC5723eT<Throwable>> f62983tN;

    /* JADX INFO: renamed from: wN */
    private volatile YoT<T> f62984wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.GA$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    private class YFl extends FutureTask<YoT<T>> {
        YFl(Callable<YoT<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                C5678GA.this.YFl((YoT) get());
            } catch (InterruptedException | ExecutionException e3) {
                C5678GA.this.YFl(new YoT(e3));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C5678GA(Callable<YoT<T>> callable) {
        this(callable, false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    C5678GA(Callable<YoT<T>> callable, boolean z2) {
        this.f62982Sg = new LinkedHashSet(1);
        this.f62983tN = new LinkedHashSet(1);
        this.AlY = new Handler(Looper.getMainLooper());
        this.f62984wN = null;
        if (!z2) {
            YFl.execute(new YFl(callable));
            return;
        }
        try {
            YFl((YoT) callable.call());
        } catch (Throwable th) {
            YFl((YoT) new YoT<>(th));
        }
    }

    private void YFl() {
        this.AlY.post(new Runnable() { // from class: com.bytedance.adsdk.Sg.GA.1
            @Override // java.lang.Runnable
            public void run() {
                YoT yoT = C5678GA.this.f62984wN;
                if (yoT == null) {
                    return;
                }
                if (yoT.YFl() != null) {
                    C5678GA.this.YFl(yoT.YFl());
                } else {
                    C5678GA.this.YFl(yoT.m56256Sg());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(YoT<T> yoT) {
        if (this.f62984wN != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f62984wN = yoT;
        YFl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void YFl(T t2) {
        Iterator it = new ArrayList(this.f62982Sg).iterator();
        while (it.hasNext()) {
            ((InterfaceC5723eT) it.next()).YFl(t2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void YFl(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f62983tN);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC5723eT) it.next()).YFl(th);
        }
    }

    public synchronized C5678GA<T> AlY(InterfaceC5723eT<Throwable> interfaceC5723eT) {
        this.f62983tN.remove(interfaceC5723eT);
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public synchronized C5678GA<T> m56164Sg(InterfaceC5723eT<T> interfaceC5723eT) {
        this.f62982Sg.remove(interfaceC5723eT);
        return this;
    }

    public synchronized C5678GA<T> YFl(InterfaceC5723eT<T> interfaceC5723eT) {
        try {
            YoT<T> yoT = this.f62984wN;
            if (yoT != null && yoT.YFl() != null) {
                interfaceC5723eT.YFl(yoT.YFl());
            }
            this.f62982Sg.add(interfaceC5723eT);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public synchronized C5678GA<T> m56165tN(InterfaceC5723eT<Throwable> interfaceC5723eT) {
        try {
            YoT<T> yoT = this.f62984wN;
            if (yoT != null && yoT.m56256Sg() != null) {
                interfaceC5723eT.YFl(yoT.m56256Sg());
            }
            this.f62983tN.add(interfaceC5723eT);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }
}
