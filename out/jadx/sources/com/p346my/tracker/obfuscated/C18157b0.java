package com.p346my.tracker.obfuscated;

import android.content.Context;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerClient;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.b0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C18157b0 {

    /* JADX INFO: renamed from: f */
    static int f129761f = 3;

    /* JADX INFO: renamed from: g */
    static volatile C18157b0 f129762g;

    /* JADX INFO: renamed from: a */
    final C18226p f129763a;

    /* JADX INFO: renamed from: b */
    final C18186h f129764b;

    /* JADX INFO: renamed from: c */
    final Context f129765c;

    /* JADX INFO: renamed from: d */
    InstallReferrerClient f129766d;

    /* JADX INFO: renamed from: e */
    int f129767e;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.b0$a */
    /* JADX INFO: loaded from: classes4.dex */
    final class a implements InstallReferrerStateListener {
        a() {
        }

        public void onInstallReferrerServiceDisconnected() {
            C18276z0.m119114a("HuaweiReferrerHandler: install referrer service is disconnected. Connection attempts: " + C18157b0.this.f129767e);
            C18157b0.this.m118518a(this);
        }

        public void onInstallReferrerSetupFinished(int i3) {
            if (i3 == -1) {
                C18157b0.this.m118518a(this);
            } else {
                C18276z0.m119114a("HuaweiReferrerHandler: install referrer setup is finished");
                C18157b0.this.m118517a(i3);
            }
        }
    }

    C18157b0(C18226p c18226p, C18186h c18186h, Context context) {
        this.f129763a = c18226p;
        this.f129764b = c18186h;
        this.f129765c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m118515a(C18226p c18226p, C18186h c18186h, Context context) {
        if (f129762g != null) {
            return;
        }
        synchronized (C18157b0.class) {
            try {
                if (f129762g != null) {
                    return;
                }
                final C18157b0 c18157b0 = new C18157b0(c18226p, c18186h, context);
                C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.p1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f130031b.m118516a();
                    }
                });
                f129762g = c18157b0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m118516a() {
        if (C18237r0.m118877a(this.f129765c).m118912o()) {
            return;
        }
        try {
            C18276z0.m119114a("HuaweiReferrerHandler: initialize InstallReferrerClient");
            this.f129766d = InstallReferrerClient.newBuilder(this.f129765c).build();
            m118518a(new a());
        } catch (Throwable th) {
            C18276z0.m119119b("HuaweiReferrerHandler: error occurred while initialization InstallReferrerClient", th);
        }
    }

    /* JADX INFO: renamed from: a */
    void m118517a(int i3) {
        if (this.f129766d == null) {
            C18276z0.m119118b("HuaweiReferrerHandler: install referrer client is null");
            return;
        }
        try {
            if (i3 == 0) {
                C18276z0.m119114a("HuaweiReferrerHandler: retrieving install referrer");
                m118519a(this.f129766d.getInstallReferrer());
            } else {
                C18276z0.m119114a("HuaweiReferrerHandler: InstallReferrerResponse code: " + i3);
            }
        } catch (Throwable th) {
            C18276z0.m119119b("HuaweiReferrerHandler: error occurred while retrieving install referrer", th);
        }
        try {
            this.f129766d.endConnection();
        } catch (Throwable unused) {
        }
        this.f129766d = null;
    }

    /* JADX INFO: renamed from: a */
    void m118518a(InstallReferrerStateListener installReferrerStateListener) {
        if (this.f129766d == null) {
            C18276z0.m119114a("HuaweiReferrerHandler: InstallReferrerClient is null");
            return;
        }
        int i3 = this.f129767e;
        if (i3 >= f129761f) {
            C18276z0.m119114a("HuaweiReferrerHandler: max count of reconnection attempts is reached");
            try {
                this.f129766d.endConnection();
            } catch (Throwable unused) {
            }
            this.f129766d = null;
            return;
        }
        this.f129767e = i3 + 1;
        try {
            C18276z0.m119114a("HuaweiReferrerHandler: connect to referrer client");
            this.f129766d.startConnection(installReferrerStateListener);
        } catch (Throwable th) {
            C18276z0.m119119b("HuaweiReferrerHandler: error occurred while connection InstallReferrerClient", th);
            m118518a(installReferrerStateListener);
        }
    }

    /* JADX INFO: renamed from: a */
    void m118519a(ReferrerDetails referrerDetails) {
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f129765c);
        if (c18237r0M118877a.m118912o()) {
            C18276z0.m119114a("HuaweiReferrerHandler: api referrer has been tracked");
            return;
        }
        String installReferrer = referrerDetails.getInstallReferrer();
        C18276z0.m119114a("HuaweiReferrerHandler: retrieving install referrer is completed. Referrer: " + installReferrer);
        this.f129763a.m118842b(installReferrer, AbstractC18201k.m118670b(this.f129765c), referrerDetails.getInstallBeginTimestampSeconds(), referrerDetails.getReferrerClickTimestampSeconds());
        this.f129764b.m118582a(installReferrer);
        c18237r0M118877a.m118916s();
    }
}
