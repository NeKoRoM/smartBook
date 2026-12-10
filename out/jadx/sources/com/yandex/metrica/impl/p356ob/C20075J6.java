package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J6 */
/* JADX INFO: loaded from: classes.dex */
public class C20075J6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceExecutorC21005sn f145453a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J6$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        @NonNull
        private final AbstractC20225P6 f145454a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final Bundle f145455b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final InterfaceC20200O6 f145456c;

        public a(@NonNull AbstractC20225P6 abstractC20225P6, @Nullable Bundle bundle, @Nullable InterfaceC20200O6 interfaceC20200O6) {
            this.f145454a = abstractC20225P6;
            this.f145455b = bundle;
            this.f145456c = interfaceC20200O6;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f145454a.mo130936a(this.f145455b, this.f145456c);
            } catch (Throwable unused) {
                InterfaceC20200O6 interfaceC20200O6 = this.f145456c;
                if (interfaceC20200O6 != null) {
                    interfaceC20200O6.mo129977a();
                }
            }
        }
    }

    public C20075J6() {
        this(C20219P0.m130902i().m130922s().m133547a());
    }

    @VisibleForTesting
    C20075J6(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f145453a = interfaceExecutorC21005sn;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceExecutorC21005sn m130593a() {
        return this.f145453a;
    }

    /* JADX INFO: renamed from: a */
    public void m130594a(@NonNull AbstractC20225P6 abstractC20225P6, @Nullable Bundle bundle) {
        ((C20978rn) this.f145453a).execute(new a(abstractC20225P6, bundle, null));
    }

    /* JADX INFO: renamed from: a */
    public void m130595a(@NonNull AbstractC20225P6 abstractC20225P6, @Nullable Bundle bundle, @Nullable InterfaceC20200O6 interfaceC20200O6) {
        ((C20978rn) this.f145453a).execute(new a(abstractC20225P6, bundle, interfaceC20200O6));
    }
}
