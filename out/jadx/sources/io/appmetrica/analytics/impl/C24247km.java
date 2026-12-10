package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.km */
/* JADX INFO: loaded from: classes11.dex */
public final class C24247km {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24299mm f165238a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24299mm f165239b;

    public C24247km(Context context) {
        if (new SafePackageManager().hasSystemFeature(context, "android.hardware.telephony")) {
            this.f165238a = new C23791T2(new C24349ok(context));
            this.f165239b = new C23791T2(new C24549wc(context));
        } else {
            this.f165238a = new C23868W7();
            this.f165239b = new C23868W7();
        }
    }
}
