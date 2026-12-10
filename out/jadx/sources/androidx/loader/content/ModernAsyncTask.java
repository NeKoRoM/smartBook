package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
abstract class ModernAsyncTask<Result> {

    /* JADX INFO: renamed from: g */
    private static Handler f38580g;

    /* JADX INFO: renamed from: c */
    private volatile Status f38582c = Status.PENDING;

    /* JADX INFO: renamed from: d */
    final AtomicBoolean f38583d = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    final AtomicBoolean f38584f = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private final FutureTask f38581b = new FutureTask<Result>(new Callable<Result>() { // from class: androidx.loader.content.ModernAsyncTask.1
        @Override // java.util.concurrent.Callable
        public Object call() {
            ModernAsyncTask.this.f38584f.set(true);
            Object objMo31601b = null;
            try {
                Process.setThreadPriority(10);
                objMo31601b = ModernAsyncTask.this.mo31601b();
                Binder.flushPendingCommands();
                ModernAsyncTask.this.m31613i(objMo31601b);
                return objMo31601b;
            } catch (Throwable th) {
                try {
                    ModernAsyncTask.this.f38583d.set(true);
                    throw th;
                } catch (Throwable th2) {
                    ModernAsyncTask.this.m31613i(objMo31601b);
                    throw th2;
                }
            }
        }
    }) { // from class: androidx.loader.content.ModernAsyncTask.2
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.m31614j(get());
            } catch (InterruptedException e3) {
                Log.w("AsyncTask", e3);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.m31614j(null);
            } catch (ExecutionException e4) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e4.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    };

    /* JADX INFO: renamed from: androidx.loader.content.ModernAsyncTask$4 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C24004 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f38589a;

        static {
            int[] iArr = new int[Status.values().length];
            f38589a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38589a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    ModernAsyncTask() {
    }

    /* JADX INFO: renamed from: e */
    private static Handler m31608e() {
        Handler handler;
        synchronized (ModernAsyncTask.class) {
            try {
                if (f38580g == null) {
                    f38580g = new Handler(Looper.getMainLooper());
                }
                handler = f38580g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m31609a(boolean z2) {
        this.f38583d.set(true);
        return this.f38581b.cancel(z2);
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo31601b();

    /* JADX INFO: renamed from: c */
    public final void m31610c(Executor executor) {
        if (this.f38582c == Status.PENDING) {
            this.f38582c = Status.RUNNING;
            executor.execute(this.f38581b);
            return;
        }
        int i3 = C24004.f38589a[this.f38582c.ordinal()];
        if (i3 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i3 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* JADX INFO: renamed from: d */
    void m31611d(Object obj) {
        if (m31612f()) {
            mo31602g(obj);
        } else {
            mo31603h(obj);
        }
        this.f38582c = Status.FINISHED;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m31612f() {
        return this.f38583d.get();
    }

    /* JADX INFO: renamed from: g */
    protected void mo31602g(Object obj) {
    }

    /* JADX INFO: renamed from: h */
    protected void mo31603h(Object obj) {
    }

    /* JADX INFO: renamed from: i */
    void m31613i(final Object obj) {
        m31608e().post(new Runnable() { // from class: androidx.loader.content.ModernAsyncTask.3
            @Override // java.lang.Runnable
            public void run() {
                ModernAsyncTask.this.m31611d(obj);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    void m31614j(Object obj) {
        if (this.f38584f.get()) {
            return;
        }
        m31613i(obj);
    }
}
