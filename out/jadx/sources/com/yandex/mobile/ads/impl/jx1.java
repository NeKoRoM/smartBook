package com.yandex.mobile.ads.impl;

import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class jx1 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ix1 f154337b;

    jx1(ix1 ix1Var) {
        this.f154337b = ix1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ex1 ex1VarM137622b;
        long jMo137626a;
        while (true) {
            ix1 ix1Var = this.f154337b;
            synchronized (ix1Var) {
                ex1VarM137622b = ix1Var.m137622b();
            }
            if (ex1VarM137622b == null) {
                return;
            }
            hx1 hx1VarM136029d = ex1VarM137622b.m136029d();
            Intrinsics.m151741g(hx1VarM136029d);
            ix1 ix1Var2 = this.f154337b;
            ix1 ix1Var3 = ix1.f153966h;
            boolean zIsLoggable = ix1.C21821b.m137629a().isLoggable(Level.FINE);
            if (zIsLoggable) {
                jMo137626a = hx1VarM136029d.m137118h().m137624d().mo137626a();
                fx1.m136484b(ex1VarM137622b, hx1VarM136029d, "starting");
            } else {
                jMo137626a = -1;
            }
            try {
                ix1Var2.m137620b(ex1VarM137622b);
                try {
                    Unit unit = Unit.f175455a;
                    if (zIsLoggable) {
                        fx1.m136484b(ex1VarM137622b, hx1VarM136029d, "finished run in " + fx1.m136482a(hx1VarM136029d.m137118h().m137624d().mo137626a() - jMo137626a));
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        fx1.m136484b(ex1VarM137622b, hx1VarM136029d, "failed a run in " + fx1.m136482a(hx1VarM136029d.m137118h().m137624d().mo137626a() - jMo137626a));
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                ix1Var2.m137624d().execute(this);
                throw th2;
            }
        }
    }
}
