package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C18177f0 {

    /* JADX INFO: renamed from: a */
    Location f129819a;

    /* JADX INFO: renamed from: b */
    int f129820b = -1;

    /* JADX INFO: renamed from: c */
    private volatile boolean f129821c = true;

    C18177f0() {
    }

    /* JADX INFO: renamed from: a */
    public void m118565a(Context context) {
        LocationManager locationManager;
        int i3;
        Location location = null;
        this.f129819a = null;
        this.f129820b = -1;
        if (this.f129821c && C18222o0.m118745a("android.permission.ACCESS_FINE_LOCATION", context) && C18222o0.m118745a("android.permission.ACCESS_COARSE_LOCATION", context) && !C18222o0.m118744a() && (locationManager = (LocationManager) context.getSystemService("location")) != null) {
            String str = null;
            long j3 = 0;
            float f3 = Float.MAX_VALUE;
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j3 && accuracy < f3)) {
                            str = str2;
                            location = lastKnownLocation;
                            f3 = accuracy;
                            j3 = time;
                        }
                    }
                } catch (SecurityException unused) {
                    C18276z0.m119114a("Permission android.permission.ACCESS_COARSE_LOCATION or android.permission.ACCESS_FINE_LOCATION check was positive, but still got security exception on the location provider");
                }
            }
            if (location != null) {
                this.f129819a = location;
                str.hashCode();
                switch (str) {
                    case "passive":
                        i3 = 4;
                        break;
                    case "gps":
                        this.f129820b = 2;
                        return;
                    case "network":
                        i3 = 3;
                        break;
                    default:
                        this.f129820b = 1;
                        return;
                }
                this.f129820b = i3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118566a(C18242s0 c18242s0, Context context) {
        Location location = this.f129819a;
        if (location != null) {
            c18242s0.m118930a(location, this.f129820b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118567a(boolean z2) {
        this.f129821c = z2;
    }

    /* JADX INFO: renamed from: b */
    public void m118568b(Context context) {
    }
}
