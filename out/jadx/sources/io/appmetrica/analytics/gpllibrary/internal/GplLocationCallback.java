package io.appmetrica.analytics.gpllibrary.internal;

import android.location.LocationListener;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes11.dex */
class GplLocationCallback extends LocationCallback {

    /* JADX INFO: renamed from: a */
    private final LocationListener f162906a;

    GplLocationCallback(LocationListener locationListener) {
        this.f162906a = locationListener;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public void onLocationResult(LocationResult locationResult) {
        this.f162906a.onLocationChanged(locationResult.getLastLocation());
    }
}
