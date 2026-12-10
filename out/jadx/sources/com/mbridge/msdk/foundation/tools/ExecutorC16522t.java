package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.t */
/* JADX INFO: loaded from: classes10.dex */
public final class ExecutorC16522t implements Executor {

    /* JADX INFO: renamed from: a */
    private Runnable f123642a;

    /* JADX INFO: renamed from: b */
    private Runnable f123643b;

    /* JADX INFO: renamed from: a */
    private Runnable m113171a(final Runnable runnable) {
        return new Runnable() { // from class: com.mbridge.msdk.foundation.tools.t.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        runnable.run();
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("LimitExecutor", e3.getMessage());
                        }
                    }
                } finally {
                    ExecutorC16522t.this.m113172a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m113172a() {
        Runnable runnable = this.f123643b;
        this.f123642a = runnable;
        this.f123643b = null;
        if (runnable != null) {
            C16520r.m113168a().execute(this.f123642a);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        try {
            if (this.f123642a == null) {
                this.f123642a = m113171a(runnable);
                C16520r.m113168a().execute(this.f123642a);
            } else if (this.f123643b == null) {
                this.f123643b = m113171a(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
