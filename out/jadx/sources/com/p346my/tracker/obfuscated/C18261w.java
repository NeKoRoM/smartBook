package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.w */
/* JADX INFO: loaded from: classes11.dex */
public final class C18261w {

    /* JADX INFO: renamed from: f */
    static int f130307f = 3;

    /* JADX INFO: renamed from: g */
    static volatile C18261w f130308g;

    /* JADX INFO: renamed from: a */
    final C18226p f130309a;

    /* JADX INFO: renamed from: b */
    final C18186h f130310b;

    /* JADX INFO: renamed from: c */
    final Context f130311c;

    /* JADX INFO: renamed from: d */
    InstallReferrerClient f130312d;

    /* JADX INFO: renamed from: e */
    int f130313e;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.w$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class a implements InstallReferrerStateListener {
        a() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            C18276z0.m119114a("ReferrerHandler: install referrer service is disconnected. Connection attempts: " + C18261w.this.f130313e);
            C18261w.this.m119086a(this);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i3) {
            C18276z0.m119114a("ReferrerHandler: install referrer setup is finished");
            if (i3 == -1) {
                C18261w.this.m119086a(this);
            } else {
                C18261w.this.m119085a(i3);
            }
        }
    }

    C18261w(C18226p c18226p, C18186h c18186h, Context context) {
        this.f130309a = c18226p;
        this.f130310b = c18186h;
        this.f130311c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m119076a(C18226p c18226p, C18186h c18186h, Context context) {
        if (f130308g != null) {
            return;
        }
        synchronized (C18261w.class) {
            try {
                if (f130308g != null) {
                    return;
                }
                final C18261w c18261w = new C18261w(c18226p, c18186h, context);
                C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.t3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C18261w.m119077a(this.f130277b);
                    }
                });
                f130308g = c18261w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m119077a(C18261w c18261w) {
        c18261w.m119089b();
        c18261w.m119084a();
    }

    /* JADX INFO: renamed from: a */
    public static void m119079a(String str, Context context, Runnable runnable) {
        C18261w c18261w = f130308g;
        if (c18261w != null) {
            c18261w.m119088a(str, runnable);
            return;
        }
        C18237r0 c18237r0M118877a = C18237r0.m118877a(context);
        if (!c18237r0M118877a.m118914q()) {
            c18237r0M118877a.m118909l(str);
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m119082c() {
        try {
            C18276z0.m119114a("ReferrerHandler: initialize InstallReferrerClient");
            this.f130312d = InstallReferrerClient.newBuilder(this.f130311c).build();
            m119086a(new a());
        } catch (Throwable th) {
            C18276z0.m119119b("ReferrerHandler: error occurred while initialization InstallReferrerClient", th);
        }
    }

    /* JADX INFO: renamed from: a */
    void m119084a() {
        if (C18237r0.m118877a(this.f130311c).m118911n()) {
            return;
        }
        C18181g.m118571c(new Runnable() { // from class: com.my.tracker.obfuscated.u3
            @Override // java.lang.Runnable
            public final void run() {
                this.f130290b.m119082c();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    void m119085a(int i3) {
        if (this.f130312d == null) {
            C18276z0.m119118b("ReferrerHandler: install referrer client is null");
            return;
        }
        try {
            if (i3 == 0) {
                C18276z0.m119114a("ReferrerHandler: retrieving install referrer");
                final ReferrerDetails installReferrer = this.f130312d.getInstallReferrer();
                C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.s3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f130233b.m119080b(installReferrer);
                    }
                });
            } else {
                C18276z0.m119114a("ReferrerHandler: InstallReferrerResponse code: " + i3);
            }
        } catch (Throwable th) {
            C18276z0.m119119b("ReferrerHandler: error occurred while retrieving install referrer", th);
        }
        try {
            this.f130312d.endConnection();
        } catch (Throwable unused) {
        }
        this.f130312d = null;
    }

    /* JADX INFO: renamed from: a */
    void m119086a(InstallReferrerStateListener installReferrerStateListener) {
        InstallReferrerClient installReferrerClient = this.f130312d;
        if (installReferrerClient == null) {
            C18276z0.m119114a("ReferrerHandler: InstallReferrerClient is null");
            return;
        }
        int i3 = this.f130313e;
        if (i3 >= f130307f) {
            try {
                installReferrerClient.endConnection();
            } catch (Throwable unused) {
            }
            this.f130312d = null;
            return;
        }
        this.f130313e = i3 + 1;
        try {
            C18276z0.m119114a("ReferrerHandler: connect to referrer client");
            this.f130312d.startConnection(installReferrerStateListener);
        } catch (Throwable th) {
            C18276z0.m119119b("ReferrerHandler: error occurred while connection InstallReferrerClient", th);
            m119086a(installReferrerStateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m119080b(ReferrerDetails referrerDetails) {
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f130311c);
        if (c18237r0M118877a.m118911n()) {
            C18276z0.m119114a("ReferrerHandler: api referrer has been tracked");
            return;
        }
        String installReferrer = referrerDetails.getInstallReferrer();
        C18276z0.m119114a("ReferrerHandler: retrieving install referrer is completed. Referrer: " + installReferrer);
        this.f130309a.m118828a(installReferrer, AbstractC18201k.m118670b(this.f130311c), referrerDetails.getInstallBeginTimestampSeconds(), referrerDetails.getReferrerClickTimestampSeconds());
        this.f130310b.m118582a(installReferrer);
        c18237r0M118877a.m118915r();
    }

    /* JADX INFO: renamed from: a */
    void m119088a(String str, Runnable runnable) {
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f130311c);
        if (c18237r0M118877a.m118914q()) {
            C18276z0.m119114a("ReferrerHandler: referrer has been tracked");
            return;
        }
        this.f130309a.m118829a(str, AbstractC18201k.m118670b(this.f130311c), runnable);
        this.f130310b.m118582a(str);
        c18237r0M118877a.m118918u();
    }

    /* JADX INFO: renamed from: b */
    void m119089b() {
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f130311c);
        if (c18237r0M118877a.m118914q()) {
            return;
        }
        String strM118908l = c18237r0M118877a.m118908l();
        if (TextUtils.isEmpty(strM118908l)) {
            return;
        }
        m119088a(strM118908l, (Runnable) null);
    }
}
