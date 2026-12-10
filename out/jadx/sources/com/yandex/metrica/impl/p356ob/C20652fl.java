package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yandex.metrica.uiaccessor.C21218a;
import com.yandex.metrica.uiaccessor.InterfaceC21219b;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fl */
/* JADX INFO: loaded from: classes8.dex */
class C20652fl {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fl$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements C21218a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC20365Um f147405a;

        a(C20652fl c20652fl, InterfaceC20365Um interfaceC20365Um) {
            this.f147405a = interfaceC20365Um;
        }

        @Override // com.yandex.metrica.uiaccessor.C21218a.a
        public void fragmentAttached(@NonNull Activity activity) {
            this.f147405a.mo130081b(activity);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fl$b */
    /* JADX INFO: loaded from: classes6.dex */
    class b implements InterfaceC21219b {
        b(C20652fl c20652fl) {
        }

        @Override // com.yandex.metrica.uiaccessor.InterfaceC21219b
        public void subscribe(@NonNull Activity activity) throws Throwable {
        }

        @Override // com.yandex.metrica.uiaccessor.InterfaceC21219b
        public void unsubscribe(@NonNull Activity activity) throws Throwable {
        }
    }

    C20652fl() {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    InterfaceC21219b m132130a(@NonNull InterfaceC20365Um<Activity> interfaceC20365Um) {
        C21218a c21218a;
        try {
            c21218a = new C21218a(new a(this, interfaceC20365Um));
        } catch (Throwable unused) {
            c21218a = null;
        }
        return c21218a == null ? new b(this) : c21218a;
    }
}
