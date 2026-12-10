package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc */
/* JADX INFO: loaded from: classes10.dex */
public class C20589dc implements InterfaceC20561cc {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20561cc f147180a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements InterfaceC20465Ym<C20533bc> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f147181a;

        a(Context context) {
            this.f147181a = context;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20465Ym
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C20533bc mo131693a() {
            return C20589dc.this.f147180a.mo131884a(this.f147181a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc$b */
    /* JADX INFO: loaded from: classes8.dex */
    class b implements InterfaceC20465Ym<C20533bc> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f147183a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC20859nc f147184b;

        b(Context context, InterfaceC20859nc interfaceC20859nc) {
            this.f147183a = context;
            this.f147184b = interfaceC20859nc;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20465Ym
        /* JADX INFO: renamed from: a */
        public C20533bc mo131693a() {
            return C20589dc.this.f147180a.mo131885a(this.f147183a, this.f147184b);
        }
    }

    public C20589dc(@NonNull InterfaceC20561cc interfaceC20561cc) {
        this.f147180a = interfaceC20561cc;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C20533bc m131927a(@NonNull InterfaceC20465Ym<C20533bc> interfaceC20465Ym) {
        C20533bc c20533bcMo131693a = interfaceC20465Ym.mo131693a();
        C20505ac c20505ac = c20533bcMo131693a.f147087a;
        return (c20505ac == null || !"00000000-0000-0000-0000-000000000000".equals(c20505ac.f146999b)) ? c20533bcMo131693a : new C20533bc(null, EnumC20605e1.INVALID_ADV_ID, "AdvId is invalid: 00000000-0000-0000-0000-000000000000");
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20561cc
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20533bc mo131884a(@NonNull Context context) {
        return m131927a(new a(context));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20561cc
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20533bc mo131885a(@NonNull Context context, @NonNull InterfaceC20859nc interfaceC20859nc) {
        return m131927a(new b(context, interfaceC20859nc));
    }
}
