package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.a0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C18152a0 {

    /* JADX INFO: renamed from: b */
    String f129725b;

    /* JADX INFO: renamed from: a */
    boolean f129724a = false;

    /* JADX INFO: renamed from: c */
    boolean f129726c = true;

    /* JADX INFO: renamed from: a */
    public void m118439a(Context context) {
        if (this.f129724a) {
            return;
        }
        this.f129724a = true;
        m118441b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m118440a(C18242s0 c18242s0, Context context) {
        if (TextUtils.isEmpty(this.f129725b)) {
            return;
        }
        c18242s0.m118951b(this.f129725b, this.f129726c);
    }

    /* JADX INFO: renamed from: b */
    void m118441b(Context context) {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            this.f129725b = advertisingIdInfo.getId();
            C18276z0.m119114a("HuaweiAIdDataProvider: oaid: " + this.f129725b);
            this.f129726c = advertisingIdInfo.isLimitAdTrackingEnabled() ^ true;
            C18276z0.m119114a("HuaweiAIdDataProvider: oaid tracking enabled: " + this.f129726c);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118442c(Context context) {
    }
}
