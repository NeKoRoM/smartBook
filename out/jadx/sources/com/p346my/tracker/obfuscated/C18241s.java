package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C18241s {

    /* JADX INFO: renamed from: a */
    boolean f130082a = false;

    /* JADX INFO: renamed from: b */
    boolean f130083b = true;

    /* JADX INFO: renamed from: c */
    String f130084c;

    C18241s() {
    }

    /* JADX INFO: renamed from: a */
    public void m118919a(Context context) {
        if (this.f130082a) {
            return;
        }
        m118921b(context);
        this.f130082a = true;
    }

    /* JADX INFO: renamed from: a */
    public void m118920a(C18242s0 c18242s0, Context context) {
        if (TextUtils.isEmpty(this.f130084c)) {
            return;
        }
        c18242s0.m118939a(this.f130084c, this.f130083b);
    }

    /* JADX INFO: renamed from: b */
    void m118921b(Context context) {
        C18276z0.m119114a("get google AId");
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            this.f130084c = advertisingIdInfo.getId();
            C18276z0.m119114a("AId: " + this.f130084c);
            this.f130083b = advertisingIdInfo.isLimitAdTrackingEnabled() ^ true;
            C18276z0.m119114a("AId ad tracking enabled: " + this.f130083b);
        } catch (Throwable th) {
            C18276z0.m119119b("failed to get google AId", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118922c(Context context) {
    }
}
