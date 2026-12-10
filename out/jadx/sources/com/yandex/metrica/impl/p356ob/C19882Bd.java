package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bd */
/* JADX INFO: loaded from: classes11.dex */
class C19882Bd extends AbstractC20806ld<C19956Ec> {

    /* JADX INFO: renamed from: f */
    @Nullable
    private final LocationManager f144886f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final String f144887g;

    @VisibleForTesting
    C19882Bd(@NonNull Context context, @NonNull Looper looper, @Nullable LocationManager locationManager, @NonNull InterfaceC20672ge interfaceC20672ge, @NonNull String str, @NonNull LocationListener locationListener) {
        super(context, locationListener, interfaceC20672ge, looper);
        this.f144886f = locationManager;
        this.f144887g = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    /* JADX INFO: renamed from: a */
    public void mo130104a() {
        LocationManager locationManager = this.f144886f;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this.f148146c);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo130105a(@NonNull C19956Ec c19956Ec) {
        return m130107c();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20806ld
    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    public void mo130106b() {
        Location lastKnownLocation;
        if (this.f148145b.mo131607a(this.f148144a)) {
            LocationManager locationManager = this.f144886f;
            if (locationManager != null) {
                try {
                    lastKnownLocation = locationManager.getLastKnownLocation(this.f144887g);
                } catch (Throwable unused) {
                    lastKnownLocation = null;
                }
            } else {
                lastKnownLocation = null;
            }
            this.f148146c.onLocationChanged(lastKnownLocation);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m130107c() {
        if (!this.f148145b.mo131607a(this.f148144a)) {
            return false;
        }
        String str = this.f144887g;
        long j3 = AbstractC20806ld.f148143e;
        LocationListener locationListener = this.f148146c;
        Looper looper = this.f148147d;
        LocationManager locationManager = this.f144886f;
        if (locationManager == null) {
            return false;
        }
        try {
            locationManager.requestLocationUpdates(str, j3, 0.0f, locationListener, looper);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
