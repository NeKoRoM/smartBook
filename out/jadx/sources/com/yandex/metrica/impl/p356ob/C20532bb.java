package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bb */
/* JADX INFO: loaded from: classes10.dex */
public class C20532bb {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147081a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f147082b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20560cb f147083c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20494a1 f147084d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20216Om f147085e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20270R2 f147086f;

    public C20532bb(@NonNull Context context, @NonNull String str, @NonNull InterfaceC20560cb interfaceC20560cb, @NonNull InterfaceC20494a1 interfaceC20494a1) {
        this(context, str, interfaceC20560cb, interfaceC20494a1, new C20191Nm(), new C20270R2());
    }

    @VisibleForTesting
    C20532bb(@NonNull Context context, @NonNull String str, @NonNull InterfaceC20560cb interfaceC20560cb, @NonNull InterfaceC20494a1 interfaceC20494a1, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C20270R2 c20270r2) {
        this.f147081a = context;
        this.f147082b = str;
        this.f147083c = interfaceC20560cb;
        this.f147084d = interfaceC20494a1;
        this.f147085e = interfaceC20216Om;
        this.f147086f = c20270r2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m131857a(@Nullable C20403Wa c20403Wa) {
        long jMo130850b = this.f147085e.mo130850b();
        if (c20403Wa == null) {
            return false;
        }
        boolean z2 = true;
        boolean z3 = jMo130850b <= c20403Wa.f146639a;
        if (!z3) {
            z2 = z3;
        } else if (jMo130850b + this.f147084d.mo130527a() > c20403Wa.f146639a) {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        C19928D9 c19928d9 = new C19928D9(C20254Qa.m130989a(this.f147081a).m131005g());
        return this.f147086f.m131144b(this.f147083c.mo131444a(c19928d9), c20403Wa.f146640b, this.f147082b + " diagnostics event");
    }
}
