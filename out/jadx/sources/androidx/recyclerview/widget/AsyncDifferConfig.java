package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public final class AsyncDifferConfig<T> {

    /* JADX INFO: renamed from: a */
    private final Executor f46419a;

    /* JADX INFO: renamed from: b */
    private final Executor f46420b;

    /* JADX INFO: renamed from: c */
    private final DiffUtil.ItemCallback f46421c;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Builder<T> {

        /* JADX INFO: renamed from: d */
        private static final Object f46422d = new Object();

        /* JADX INFO: renamed from: e */
        private static Executor f46423e;

        /* JADX INFO: renamed from: a */
        private Executor f46424a;

        /* JADX INFO: renamed from: b */
        private Executor f46425b;

        /* JADX INFO: renamed from: c */
        private final DiffUtil.ItemCallback f46426c;

        public Builder(DiffUtil.ItemCallback itemCallback) {
            this.f46426c = itemCallback;
        }

        /* JADX INFO: renamed from: a */
        public AsyncDifferConfig m39587a() {
            if (this.f46425b == null) {
                synchronized (f46422d) {
                    try {
                        if (f46423e == null) {
                            f46423e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f46425b = f46423e;
            }
            return new AsyncDifferConfig(this.f46424a, this.f46425b, this.f46426c);
        }
    }

    AsyncDifferConfig(Executor executor, Executor executor2, DiffUtil.ItemCallback itemCallback) {
        this.f46419a = executor;
        this.f46420b = executor2;
        this.f46421c = itemCallback;
    }

    /* JADX INFO: renamed from: a */
    public Executor m39584a() {
        return this.f46420b;
    }

    /* JADX INFO: renamed from: b */
    public DiffUtil.ItemCallback m39585b() {
        return this.f46421c;
    }

    /* JADX INFO: renamed from: c */
    public Executor m39586c() {
        return this.f46419a;
    }
}
