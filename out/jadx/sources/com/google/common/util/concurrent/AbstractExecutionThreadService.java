package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.json.C14170v8;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractExecutionThreadService implements Service {

    /* JADX INFO: renamed from: b */
    private static final Logger f88234b = Logger.getLogger(AbstractExecutionThreadService.class.getName());

    /* JADX INFO: renamed from: a */
    private final Service f88235a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1 */
    class C114051 extends AbstractService {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ AbstractExecutionThreadService f88236l;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        class AnonymousClass1 implements Supplier<String> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C114051 f88237b;

            @Override // com.google.common.base.Supplier
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String get() {
                return this.f88237b.f88236l.m81910d();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        class AnonymousClass2 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C114051 f88238b;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f88238b.f88236l.m81912f();
                    this.f88238b.m81994i();
                    if (this.f88238b.m81992g()) {
                        try {
                            this.f88238b.f88236l.m81909c();
                        } catch (Throwable th) {
                            try {
                                this.f88238b.f88236l.m81911e();
                            } catch (Exception e3) {
                                AbstractExecutionThreadService.f88234b.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e3);
                            }
                            this.f88238b.m81993h(th);
                            return;
                        }
                    }
                    this.f88238b.f88236l.m81911e();
                    this.f88238b.m81995j();
                } catch (Throwable th2) {
                    this.f88238b.m81993h(th2);
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* JADX INFO: renamed from: c */
        protected void mo81914c() {
            this.f88236l.m81913g();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return this.f88236l.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractExecutionThreadService$2 */
    /* JADX INFO: loaded from: classes6.dex */
    class ExecutorC114062 implements Executor {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractExecutionThreadService f88239b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            MoreExecutors.m82166d(this.f88239b.m81910d(), runnable).start();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    /* JADX INFO: renamed from: a */
    public final Service.State mo81908a() {
        return this.f88235a.mo81908a();
    }

    /* JADX INFO: renamed from: c */
    protected abstract void m81909c();

    /* JADX INFO: renamed from: d */
    protected String m81910d() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: e */
    protected void m81911e() {
    }

    /* JADX INFO: renamed from: f */
    protected void m81912f() {
    }

    /* JADX INFO: renamed from: g */
    protected void m81913g() {
    }

    public String toString() {
        String strM81910d = m81910d();
        String strValueOf = String.valueOf(mo81908a());
        StringBuilder sb = new StringBuilder(String.valueOf(strM81910d).length() + 3 + strValueOf.length());
        sb.append(strM81910d);
        sb.append(" [");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
