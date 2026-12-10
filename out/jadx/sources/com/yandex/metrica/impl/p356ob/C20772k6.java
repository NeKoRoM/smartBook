package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k6 */
/* JADX INFO: loaded from: classes3.dex */
public class C20772k6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20718i6 f147866a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20745j6 f147867b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC21152y8 f147868c;

    public C20772k6(@NonNull Context context, @NonNull C20553c4 c20553c4) {
        this(new C20745j6(), new C20718i6(), C20254Qa.m130989a(context).m130997a(c20553c4), "event_hashes");
    }

    @VisibleForTesting
    C20772k6(@NonNull C20745j6 c20745j6, @NonNull C20718i6 c20718i6, @NonNull InterfaceC21152y8 interfaceC21152y8, @NonNull String str) {
        this.f147867b = c20745j6;
        this.f147866a = c20718i6;
        this.f147868c = interfaceC21152y8;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20691h6 m132449a() {
        try {
            byte[] bArrMo130871a = this.f147868c.mo130871a("event_hashes");
            if (C20345U2.m131420a(bArrMo130871a)) {
                C20718i6 c20718i6 = this.f147866a;
                this.f147867b.getClass();
                return c20718i6.mo130023a(new C20620eg());
            }
            C20718i6 c20718i7 = this.f147866a;
            this.f147867b.getClass();
            return c20718i7.mo130023a((C20620eg) AbstractC20603e.m131989a(new C20620eg(), bArrMo130871a));
        } catch (Throwable unused) {
            C20718i6 c20718i8 = this.f147866a;
            this.f147867b.getClass();
            return c20718i8.mo130023a(new C20620eg());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132450a(@NonNull C20691h6 c20691h6) {
        InterfaceC21152y8 interfaceC21152y8 = this.f147868c;
        C20745j6 c20745j6 = this.f147867b;
        C20620eg c20620egMo130024b = this.f147866a.mo130024b(c20691h6);
        c20745j6.getClass();
        interfaceC21152y8.mo130870a("event_hashes", AbstractC20603e.m131990a(c20620egMo130024b));
    }
}
