package com.yandex.metrica.impl.p356ob;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k8 */
/* JADX INFO: loaded from: classes13.dex */
class C20774k8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f147870a;

    /* JADX INFO: renamed from: b */
    public final boolean f147871b;

    /* JADX INFO: renamed from: c */
    public final boolean f147872c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final C20425X7 f147873d;

    C20774k8(@NonNull String str, boolean z2, @Nullable C20425X7 c20425x7) {
        this(str, z2, c20425x7, C20345U2.m131417a(23) && Process.is64Bit());
    }

    @VisibleForTesting
    C20774k8(@NonNull String str, boolean z2, @Nullable C20425X7 c20425x7, boolean z3) {
        this.f147870a = str;
        this.f147872c = z2;
        this.f147873d = c20425x7;
        this.f147871b = z3;
    }
}
