package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24591y2 {

    /* JADX INFO: renamed from: a */
    public final LocationManager f165978a;

    public C24591y2(Context context) {
        this((LocationManager) context.getSystemService("location"));
    }

    public C24591y2(LocationManager locationManager) {
        this.f165978a = locationManager;
    }
}
