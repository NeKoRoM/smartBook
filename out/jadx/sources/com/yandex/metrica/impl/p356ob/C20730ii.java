package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ii */
/* JADX INFO: loaded from: classes.dex */
public class C20730ii {

    /* JADX INFO: renamed from: a */
    private long f147614a;

    /* JADX INFO: renamed from: b */
    private long f147615b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20216Om f147616c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20166Mm f147617d;

    C20730ii() {
        this(new C20191Nm(), new C20166Mm());
    }

    @VisibleForTesting
    C20730ii(@NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20166Mm c20166Mm) {
        this.f147616c = interfaceC20216Om;
        this.f147617d = c20166Mm;
    }

    /* JADX INFO: renamed from: a */
    synchronized double m132278a() {
        return this.f147617d.m130806b(this.f147615b, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b */
    synchronized double m132279b() {
        return this.f147617d.m130806b(this.f147614a, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    synchronized void m132280c() {
        this.f147615b = this.f147616c.mo130849a();
    }

    /* JADX INFO: renamed from: d */
    synchronized void m132281d() {
        this.f147614a = this.f147616c.mo130849a();
    }

    /* JADX INFO: renamed from: e */
    synchronized void m132282e() {
        this.f147615b = 0L;
    }
}
