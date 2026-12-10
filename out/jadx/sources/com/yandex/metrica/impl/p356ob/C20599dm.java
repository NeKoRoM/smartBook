package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dm */
/* JADX INFO: loaded from: classes6.dex */
public class C20599dm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20393W0 f147237a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20543bm f147238b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dm$a */
    /* JADX INFO: loaded from: classes4.dex */
    static class a {
        a() {
        }
    }

    @VisibleForTesting
    C20599dm(@NonNull C20543bm c20543bm, @NonNull InterfaceC20393W0 interfaceC20393W0) {
        this.f147238b = c20543bm;
        this.f147237a = interfaceC20393W0;
    }

    /* JADX INFO: renamed from: a */
    public void m131985a(@NonNull String str, @Nullable Throwable th) {
        if (this.f147238b.f147111f) {
            this.f147237a.reportError(str, th);
        }
    }
}
