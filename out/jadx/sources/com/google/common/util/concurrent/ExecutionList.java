package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ExecutionList {

    /* JADX INFO: renamed from: c */
    private static final Logger f88456c = Logger.getLogger(ExecutionList.class.getName());

    /* JADX INFO: renamed from: a */
    private RunnableExecutorPair f88457a;

    /* JADX INFO: renamed from: b */
    private boolean f88458b;

    private static final class RunnableExecutorPair {

        /* JADX INFO: renamed from: a */
        final Runnable f88459a;

        /* JADX INFO: renamed from: b */
        final Executor f88460b;

        /* JADX INFO: renamed from: c */
        RunnableExecutorPair f88461c;

        RunnableExecutorPair(Runnable runnable, Executor executor, RunnableExecutorPair runnableExecutorPair) {
            this.f88459a = runnable;
            this.f88460b = executor;
            this.f88461c = runnableExecutorPair;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m82108c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e3) {
            Logger logger = f88456c;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            logger.log(level, sb.toString(), (Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m82109a(Runnable runnable, Executor executor) {
        Preconditions.m79304r(runnable, "Runnable was null.");
        Preconditions.m79304r(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.f88458b) {
                    m82108c(runnable, executor);
                } else {
                    this.f88457a = new RunnableExecutorPair(runnable, executor, this.f88457a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m82110b() {
        synchronized (this) {
            try {
                if (this.f88458b) {
                    return;
                }
                this.f88458b = true;
                RunnableExecutorPair runnableExecutorPair = this.f88457a;
                RunnableExecutorPair runnableExecutorPair2 = null;
                this.f88457a = null;
                while (runnableExecutorPair != null) {
                    RunnableExecutorPair runnableExecutorPair3 = runnableExecutorPair.f88461c;
                    runnableExecutorPair.f88461c = runnableExecutorPair2;
                    runnableExecutorPair2 = runnableExecutorPair;
                    runnableExecutorPair = runnableExecutorPair3;
                }
                while (runnableExecutorPair2 != null) {
                    m82108c(runnableExecutorPair2.f88459a, runnableExecutorPair2.f88460b);
                    runnableExecutorPair2 = runnableExecutorPair2.f88461c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
