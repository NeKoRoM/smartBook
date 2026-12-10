package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.android.installreferrer.api.InstallReferrerClient;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yg */
/* JADX INFO: loaded from: classes4.dex */
public class C20459Yg {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20160Mg f146853a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Yg$a */
    class a implements InterfaceC20160Mg {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20160Mg
        /* JADX INFO: renamed from: a */
        public void mo130801a(@NonNull InterfaceC20434Xg interfaceC20434Xg) throws Throwable {
            throw new IllegalStateException("No class: com.android.installreferrer.api.InstallReferrerClient");
        }
    }

    public C20459Yg(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(m131684a(context, interfaceExecutorC21005sn));
    }

    @VisibleForTesting
    C20459Yg(@NonNull InterfaceC20160Mg interfaceC20160Mg) {
        this.f146853a = interfaceC20160Mg;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static InterfaceC20160Mg m131684a(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        C20309Sg c20309Sg;
        if (C19871B2.m130085a("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                c20309Sg = new C20309Sg(InstallReferrerClient.newBuilder(context).build(), interfaceExecutorC21005sn);
            } catch (Throwable unused) {
                c20309Sg = null;
            }
        } else {
            c20309Sg = null;
        }
        return c20309Sg == null ? new a() : c20309Sg;
    }

    /* JADX INFO: renamed from: a */
    public void m131685a(@NonNull InterfaceC20434Xg interfaceC20434Xg) {
        try {
            this.f146853a.mo130801a(interfaceC20434Xg);
        } catch (Throwable th) {
            interfaceC20434Xg.mo130964a(th);
        }
    }
}
