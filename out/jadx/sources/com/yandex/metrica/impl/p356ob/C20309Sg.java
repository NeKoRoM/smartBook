package com.yandex.metrica.impl.p356ob;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C20309Sg implements InterfaceC20160Mg {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InstallReferrerClient f146266a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceExecutorC21005sn f146267b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sg$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements InstallReferrerStateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC20434Xg f146268a;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sg$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes9.dex */
        class RunnableC28382a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C19985Fg f146270a;

            RunnableC28382a(C19985Fg c19985Fg) {
                this.f146270a = c19985Fg;
            }

            @Override // java.lang.Runnable
            @WorkerThread
            public void run() {
                a.this.f146268a.mo130963a(this.f146270a);
            }
        }

        a(InterfaceC20434Xg interfaceC20434Xg) {
            this.f146268a = interfaceC20434Xg;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        @MainThread
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        @MainThread
        public void onInstallReferrerSetupFinished(int i3) {
            if (i3 == 0) {
                try {
                    ReferrerDetails installReferrer = C20309Sg.this.f146266a.getInstallReferrer();
                    ((C20978rn) C20309Sg.this.f146267b).execute(new RunnableC28382a(new C19985Fg(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), C19985Fg.a.GP)));
                } catch (Throwable th) {
                    C20309Sg.m131296a(C20309Sg.this, this.f146268a, th);
                }
            } else {
                C20309Sg.m131296a(C20309Sg.this, this.f146268a, new IllegalStateException("Referrer check failed with error " + i3));
            }
            try {
                C20309Sg.this.f146266a.endConnection();
            } catch (Throwable unused) {
            }
        }
    }

    @VisibleForTesting
    C20309Sg(@NonNull InstallReferrerClient installReferrerClient, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f146266a = installReferrerClient;
        this.f146267b = interfaceExecutorC21005sn;
    }

    /* JADX INFO: renamed from: a */
    static void m131296a(C20309Sg c20309Sg, InterfaceC20434Xg interfaceC20434Xg, Throwable th) {
        ((C20978rn) c20309Sg.f146267b).execute(new RunnableC20334Tg(c20309Sg, interfaceC20434Xg, th));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20160Mg
    /* JADX INFO: renamed from: a */
    public void mo130801a(@NonNull InterfaceC20434Xg interfaceC20434Xg) throws Throwable {
        this.f146266a.startConnection(new a(interfaceC20434Xg));
    }
}
