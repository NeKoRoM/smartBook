package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class LottieTask<T> {

    /* JADX INFO: renamed from: e */
    public static Executor f51024e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a */
    private final Set f51025a;

    /* JADX INFO: renamed from: b */
    private final Set f51026b;

    /* JADX INFO: renamed from: c */
    private final Handler f51027c;

    /* JADX INFO: renamed from: d */
    private volatile LottieResult f51028d;

    /* JADX INFO: loaded from: classes12.dex */
    private class LottieFutureTask extends FutureTask<LottieResult<T>> {
        LottieFutureTask(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                LottieTask.this.m43780k(get());
            } catch (InterruptedException | ExecutionException e3) {
                LottieTask.this.m43780k(new LottieResult(e3));
            }
        }
    }

    public LottieTask(Callable callable) {
        this(callable, false);
    }

    LottieTask(Callable callable, boolean z2) {
        this.f51025a = new LinkedHashSet(1);
        this.f51026b = new LinkedHashSet(1);
        this.f51027c = new Handler(Looper.getMainLooper());
        this.f51028d = null;
        if (!z2) {
            f51024e.execute(new LottieFutureTask(callable));
            return;
        }
        try {
            m43780k((LottieResult) callable.call());
        } catch (Throwable th) {
            m43780k(new LottieResult(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m43776e() {
        LottieResult lottieResult = this.f51028d;
        if (lottieResult == null) {
            return;
        }
        if (lottieResult.m43773b() != null) {
            m43779h(lottieResult.m43773b());
        } else {
            m43777f(lottieResult.m43772a());
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m43777f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f51026b);
        if (arrayList.isEmpty()) {
            Logger.m44310d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m43778g() {
        this.f51027c.post(new Runnable() { // from class: com.airbnb.lottie.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f51107b.m43776e();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m43779h(Object obj) {
        Iterator it = new ArrayList(this.f51025a).iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m43780k(LottieResult lottieResult) {
        if (this.f51028d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f51028d = lottieResult;
        m43778g();
    }

    /* JADX INFO: renamed from: c */
    public synchronized LottieTask m43781c(LottieListener lottieListener) {
        try {
            LottieResult lottieResult = this.f51028d;
            if (lottieResult != null && lottieResult.m43772a() != null) {
                lottieListener.onResult(lottieResult.m43772a());
            }
            this.f51026b.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized LottieTask m43782d(LottieListener lottieListener) {
        try {
            LottieResult lottieResult = this.f51028d;
            if (lottieResult != null && lottieResult.m43773b() != null) {
                lottieListener.onResult(lottieResult.m43773b());
            }
            this.f51025a.add(lottieListener);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public synchronized LottieTask m43783i(LottieListener lottieListener) {
        this.f51026b.remove(lottieListener);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public synchronized LottieTask m43784j(LottieListener lottieListener) {
        this.f51025a.remove(lottieListener);
        return this;
    }
}
