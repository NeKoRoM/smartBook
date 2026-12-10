package androidx.arch.core.executor;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public abstract class TaskExecutor {
    /* JADX INFO: renamed from: a */
    public abstract void mo1956a(Runnable runnable);

    /* JADX INFO: renamed from: b */
    public void m1961b(Runnable runnable) {
        if (mo1957c()) {
            runnable.run();
        } else {
            mo1958d(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1957c();

    /* JADX INFO: renamed from: d */
    public abstract void mo1958d(Runnable runnable);
}
