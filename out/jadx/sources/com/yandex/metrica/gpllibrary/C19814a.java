package com.yandex.metrica.gpllibrary;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.gpllibrary.a */
/* JADX INFO: loaded from: classes6.dex */
public class C19814a implements InterfaceC19815b {

    /* JADX INFO: renamed from: a */
    private final FusedLocationProviderClient f144729a;

    /* JADX INFO: renamed from: b */
    private final LocationListener f144730b;

    /* JADX INFO: renamed from: c */
    private final LocationCallback f144731c;

    /* JADX INFO: renamed from: d */
    private final Looper f144732d;

    /* JADX INFO: renamed from: e */
    private final Executor f144733e;

    /* JADX INFO: renamed from: f */
    private final long f144734f;

    /* JADX INFO: renamed from: com.yandex.metrica.gpllibrary.a$a */
    static class a {

        /* JADX INFO: renamed from: a */
        private final Context f144735a;

        a(Context context) {
            this.f144735a = context;
        }

        /* JADX INFO: renamed from: a */
        FusedLocationProviderClient m129983a() {
            return new FusedLocationProviderClient(this.f144735a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.gpllibrary.a$b */
    /* JADX INFO: loaded from: classes8.dex */
    public enum b {
        PRIORITY_NO_POWER,
        PRIORITY_LOW_POWER,
        PRIORITY_BALANCED_POWER_ACCURACY,
        PRIORITY_HIGH_ACCURACY
    }

    public C19814a(Context context, LocationListener locationListener, Looper looper, Executor executor, long j3) {
        this(new a(context), locationListener, looper, executor, j3);
    }

    C19814a(a aVar, LocationListener locationListener, Looper looper, Executor executor, long j3) {
        this.f144729a = aVar.m129983a();
        this.f144730b = locationListener;
        this.f144732d = looper;
        this.f144733e = executor;
        this.f144734f = j3;
        this.f144731c = new GplLocationCallback(locationListener);
    }

    @Override // com.yandex.metrica.gpllibrary.InterfaceC19815b
    public void startLocationUpdates(b bVar) {
        int i3;
        Log.d("[GplLibraryWrapper]", "startLocationUpdates");
        FusedLocationProviderClient fusedLocationProviderClient = this.f144729a;
        LocationRequest interval = LocationRequest.create().setInterval(this.f144734f);
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 1) {
            i3 = 104;
        } else if (iOrdinal != 2) {
            i3 = iOrdinal != 3 ? 105 : 100;
        } else {
            i3 = 102;
        }
        fusedLocationProviderClient.requestLocationUpdates(interval.setPriority(i3), this.f144731c, this.f144732d);
    }

    @Override // com.yandex.metrica.gpllibrary.InterfaceC19815b
    public void stopLocationUpdates() {
        Log.d("[GplLibraryWrapper]", "stopLocationUpdates");
        this.f144729a.removeLocationUpdates(this.f144731c);
    }

    @Override // com.yandex.metrica.gpllibrary.InterfaceC19815b
    public void updateLastKnownLocation() {
        Log.d("[GplLibraryWrapper]", "updateLastKnownLocation");
        this.f144729a.getLastLocation().addOnSuccessListener(this.f144733e, new GplOnSuccessListener(this.f144730b));
    }
}
