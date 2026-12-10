package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hi */
/* JADX INFO: loaded from: classes9.dex */
class C20703hi {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20166Mm f147562a;

    /* JADX INFO: renamed from: b */
    private final long f147563b;

    /* JADX INFO: renamed from: c */
    private long f147564c;

    /* JADX INFO: renamed from: d */
    private long f147565d;

    /* JADX INFO: renamed from: e */
    private long f147566e;

    @VisibleForTesting
    C20703hi(@NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20166Mm c20166Mm) {
        this.f147563b = ((C20191Nm) interfaceC20216Om).mo130849a();
        this.f147562a = c20166Mm;
    }

    /* JADX INFO: renamed from: a */
    void m132234a() {
        this.f147564c = this.f147562a.m130806b(this.f147563b, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b */
    void m132235b() {
        this.f147565d = this.f147562a.m130806b(this.f147563b, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    void m132236c() {
        this.f147566e = this.f147562a.m130806b(this.f147563b, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: d */
    long m132237d() {
        return this.f147564c;
    }

    /* JADX INFO: renamed from: e */
    long m132238e() {
        return this.f147565d;
    }

    /* JADX INFO: renamed from: f */
    long m132239f() {
        return this.f147566e;
    }
}
