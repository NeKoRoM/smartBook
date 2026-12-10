package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C20685h0<T> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20604e0<T> f147506a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20631f0<T> f147507b;

    /* JADX INFO: renamed from: c */
    private final C20194O0 f147508c;

    /* JADX INFO: renamed from: d */
    private final String f147509d;

    @VisibleForTesting
    public C20685h0(@NotNull InterfaceC20604e0<T> interfaceC20604e0, @NotNull InterfaceC20631f0<T> interfaceC20631f0, @NotNull C20194O0 c20194o0, @NotNull String str) {
        this.f147506a = interfaceC20604e0;
        this.f147507b = interfaceC20631f0;
        this.f147508c = c20194o0;
        this.f147509d = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m132209a(@NotNull Context context, @NotNull ContentValues contentValues) {
        try {
            Object objInvoke = this.f147506a.invoke(contentValues);
            if (objInvoke != null) {
                this.f147508c.m130859a(context);
                if (((Boolean) this.f147507b.invoke(objInvoke)).booleanValue()) {
                    C19871B2.m130083a("Successfully saved " + this.f147509d, new Object[0]);
                } else {
                    C19871B2.m130089b("Did not save " + this.f147509d + " because data is already present", new Object[0]);
                }
            }
        } catch (Throwable th) {
            C19871B2.m130084a(th, "Unexpected error occurred", new Object[0]);
        }
    }
}
