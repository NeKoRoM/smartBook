package androidx.arch.core.executor;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class ArchTaskExecutor extends TaskExecutor {

    /* JADX INFO: renamed from: c */
    private static volatile ArchTaskExecutor f3612c;

    /* JADX INFO: renamed from: d */
    private static final Executor f3613d = new Executor() { // from class: androidx.arch.core.executor.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.m1954i(runnable);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Executor f3614e = new Executor() { // from class: androidx.arch.core.executor.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.m1955j(runnable);
        }
    };

    /* JADX INFO: renamed from: a */
    private TaskExecutor f3615a;

    /* JADX INFO: renamed from: b */
    private final TaskExecutor f3616b;

    private ArchTaskExecutor() {
        DefaultTaskExecutor defaultTaskExecutor = new DefaultTaskExecutor();
        this.f3616b = defaultTaskExecutor;
        this.f3615a = defaultTaskExecutor;
    }

    /* JADX INFO: renamed from: g */
    public static Executor m1952g() {
        return f3614e;
    }

    /* JADX INFO: renamed from: h */
    public static ArchTaskExecutor m1953h() {
        if (f3612c != null) {
            return f3612c;
        }
        synchronized (ArchTaskExecutor.class) {
            try {
                if (f3612c == null) {
                    f3612c = new ArchTaskExecutor();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f3612c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m1954i(Runnable runnable) {
        m1953h().mo1958d(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m1955j(Runnable runnable) {
        m1953h().mo1956a(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: a */
    public void mo1956a(Runnable runnable) {
        this.f3615a.mo1956a(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo1957c() {
        return this.f3615a.mo1957c();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: d */
    public void mo1958d(Runnable runnable) {
        this.f3615a.mo1958d(runnable);
    }
}
