package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h1 */
/* JADX INFO: loaded from: classes10.dex */
public class C20686h1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20216Om f147510a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20270R2 f147511b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20053I9 f147512c;

    /* JADX INFO: renamed from: d */
    private long f147513d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C21189zi f147514e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20393W0 f147515f;

    @VisibleForTesting
    C20686h1(@NonNull C20053I9 c20053i9, @Nullable C21189zi c21189zi, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20270R2 c20270r2, @NonNull InterfaceC20393W0 interfaceC20393W0) {
        this.f147512c = c20053i9;
        this.f147514e = c21189zi;
        this.f147513d = c20053i9.m130496d(0L);
        this.f147510a = interfaceC20216Om;
        this.f147511b = c20270r2;
        this.f147515f = interfaceC20393W0;
    }

    /* JADX INFO: renamed from: a */
    public void m132210a() {
        C21189zi c21189zi = this.f147514e;
        if (c21189zi == null || !this.f147511b.m131144b(this.f147513d, c21189zi.f149396a, "should send EVENT_IDENTITY_LIGHT")) {
            return;
        }
        this.f147515f.mo130556b();
        long jMo130850b = this.f147510a.mo130850b();
        this.f147513d = jMo130850b;
        this.f147512c.m130507i(jMo130850b);
    }

    /* JADX INFO: renamed from: a */
    public void m132211a(@Nullable C21189zi c21189zi) {
        this.f147514e = c21189zi;
    }
}
