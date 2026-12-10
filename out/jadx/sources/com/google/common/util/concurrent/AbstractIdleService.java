package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.json.C14170v8;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractIdleService implements Service {

    /* JADX INFO: renamed from: a */
    private final Supplier f88273a;

    /* JADX INFO: renamed from: b */
    private final Service f88274b;

    /* JADX INFO: loaded from: classes5.dex */
    private final class DelegateService extends AbstractService {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ AbstractIdleService f88276l;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractIdleService$DelegateService$1 */
        /* JADX INFO: loaded from: classes.dex */
        class RunnableC114111 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ DelegateService f88277b;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f88277b.f88276l.m81959f();
                    this.f88277b.m81994i();
                } catch (Throwable th) {
                    this.f88277b.m81993h(th);
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* JADX INFO: renamed from: c */
        protected final void mo81914c() {
            MoreExecutors.m82169g(this.f88276l.m81956c(), this.f88276l.f88273a).execute(new Runnable() { // from class: com.google.common.util.concurrent.AbstractIdleService.DelegateService.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DelegateService.this.f88276l.m81958e();
                        DelegateService.this.m81995j();
                    } catch (Throwable th) {
                        DelegateService.this.m81993h(th);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return this.f88276l.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class ThreadNameSupplier implements Supplier<String> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractIdleService f88279b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            String strM81957d = this.f88279b.m81957d();
            String strValueOf = String.valueOf(this.f88279b.mo81908a());
            StringBuilder sb = new StringBuilder(String.valueOf(strM81957d).length() + 1 + strValueOf.length());
            sb.append(strM81957d);
            sb.append(" ");
            sb.append(strValueOf);
            return sb.toString();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    /* JADX INFO: renamed from: a */
    public final Service.State mo81908a() {
        return this.f88274b.mo81908a();
    }

    /* JADX INFO: renamed from: c */
    protected Executor m81956c() {
        return new Executor() { // from class: com.google.common.util.concurrent.AbstractIdleService.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                MoreExecutors.m82166d((String) AbstractIdleService.this.f88273a.get(), runnable).start();
            }
        };
    }

    /* JADX INFO: renamed from: d */
    protected String m81957d() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: e */
    protected abstract void m81958e();

    /* JADX INFO: renamed from: f */
    protected abstract void m81959f();

    public String toString() {
        String strM81957d = m81957d();
        String strValueOf = String.valueOf(mo81908a());
        StringBuilder sb = new StringBuilder(String.valueOf(strM81957d).length() + 3 + strValueOf.length());
        sb.append(strM81957d);
        sb.append(" [");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
