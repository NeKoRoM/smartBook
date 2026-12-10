package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k3 */
/* JADX INFO: loaded from: classes4.dex */
public class C20769k3 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20241Pm f147862a;

    /* JADX INFO: renamed from: b */
    private Boolean f147863b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC20550c1 f147864c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC20578d1 f147865d;

    public C20769k3() {
        this(new C20241Pm());
    }

    @VisibleForTesting
    C20769k3(@NonNull C20241Pm c20241Pm) {
        this.f147862a = c20241Pm;
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m132446a(@NonNull Context context) {
        try {
            if (this.f147863b == null) {
                this.f147863b = Boolean.valueOf(!this.f147862a.m130975a(context));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f147863b.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC20550c1 m132447a(@NonNull Context context, @NonNull C20951qn c20951qn) {
        try {
            if (this.f147864c == null) {
                if (m132446a(context)) {
                    this.f147864c = new C20213Oj(c20951qn.m132831b(), c20951qn.m132831b().m132895a(), c20951qn.m132830a(), new C20467Z());
                } else {
                    this.f147864c = new C20742j3(context, c20951qn);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f147864c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC20578d1 m132448a(@NonNull Context context, @NonNull InterfaceC20550c1 interfaceC20550c1) {
        try {
            if (this.f147865d == null) {
                if (m132446a(context)) {
                    this.f147865d = new C20238Pj();
                } else {
                    this.f147865d = new C20850n3(context, interfaceC20550c1);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f147865d;
    }
}
