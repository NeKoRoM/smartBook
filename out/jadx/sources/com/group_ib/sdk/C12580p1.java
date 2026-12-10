package com.group_ib.sdk;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import com.json.C12918ad;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C12580p1 implements InterfaceC12576o1, LocationListener {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94379b;

    /* JADX INFO: renamed from: c */
    public boolean f94380c = false;

    /* JADX INFO: renamed from: d */
    public boolean f94381d = false;

    /* JADX INFO: renamed from: f */
    public boolean f94382f = false;

    /* JADX INFO: renamed from: g */
    public boolean f94383g = false;

    /* JADX INFO: renamed from: h */
    public LocationManager f94384h = null;

    public C12580p1(MobileSdkService mobileSdkService) {
        this.f94379b = mobileSdkService;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        if (this.f94382f || this.f94380c) {
            m89121c();
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (i3 == 16) {
            if (this.f94380c) {
                this.f94381d = false;
            } else {
                boolean zM89048e = C12548i0.m89048e(this.f94379b, "android.permission.ACCESS_COARSE_LOCATION");
                this.f94381d = zM89048e;
                this.f94380c = zM89048e;
            }
            if (this.f94382f) {
                this.f94383g = false;
            } else {
                boolean zM89048e2 = C12548i0.m89048e(this.f94379b, "android.permission.ACCESS_FINE_LOCATION");
                this.f94383g = zM89048e2;
                this.f94382f = zM89048e2;
            }
            if (this.f94380c || this.f94382f) {
                m89120b("network", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, this.f94381d);
            }
            if (this.f94382f) {
                m89120b("gps", 30000L, this.f94383g);
                return;
            }
            return;
        }
        if (i3 == 32) {
            if (this.f94382f || this.f94380c) {
                m89121c();
                return;
            }
            return;
        }
        if (i3 != 256) {
            return;
        }
        if (this.f94380c) {
            this.f94381d = false;
        } else {
            boolean zM89048e3 = C12548i0.m89048e(this.f94379b, "android.permission.ACCESS_COARSE_LOCATION");
            this.f94381d = zM89048e3;
            this.f94380c = zM89048e3;
        }
        if (this.f94382f) {
            this.f94383g = false;
        } else {
            boolean zM89048e4 = C12548i0.m89048e(this.f94379b, "android.permission.ACCESS_FINE_LOCATION");
            this.f94383g = zM89048e4;
            this.f94382f = zM89048e4;
        }
        if (this.f94381d || this.f94383g) {
            m89120b("network", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, true);
        }
        if (this.f94383g) {
            m89120b("gps", 30000L, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m89120b(String str, long j3, boolean z2) {
        LocationManager locationManager = this.f94384h;
        if (locationManager == null) {
            return;
        }
        if (!locationManager.isProviderEnabled(str)) {
            C12572n1.m89100n("LocationProvider", "Location provider '" + str + "' is disabled");
            return;
        }
        C12572n1.m89100n("LocationProvider", "Start listening location provider '" + str + "'");
        if (z2) {
            onLocationChanged(this.f94384h.getLastKnownLocation(str));
        }
        this.f94384h.requestLocationUpdates(str, j3, 500.0f, this);
    }

    /* JADX INFO: renamed from: c */
    public final void m89121c() {
        LocationManager locationManager = this.f94384h;
        if (locationManager != null) {
            locationManager.removeUpdates(this);
            C12572n1.m89100n("LocationProvider", "Stop listening location provider(s)");
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put(TtmlNode.TAG_P, location.getProvider()).put("t", location.getTime()).put(C12918ad.f95479q, location.getLatitude()).put("lon", location.getLongitude()).put("acc", location.getAccuracy());
            if (location.hasAltitude()) {
                jSONObjectPut.put("alt", location.getAltitude());
            }
            if (location.hasSpeed()) {
                jSONObjectPut.put("speed", location.getSpeed());
            }
            if (location.hasBearing()) {
                jSONObjectPut.put("bearing", location.getBearing());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                if (location.hasVerticalAccuracy()) {
                    jSONObjectPut.put("alt_acc", location.getVerticalAccuracyMeters());
                }
                if (location.hasSpeedAccuracy()) {
                    jSONObjectPut.put("speed_acc", location.getSpeedAccuracyMetersPerSecond());
                }
                if (location.hasBearingAccuracy()) {
                    jSONObjectPut.put("bearing_acc", location.getBearingAccuracyDegrees());
                }
            }
            if (C12572n1.m89096j(5)) {
                C12572n1.m89100n("LocationProvider", "Location updated: " + jSONObjectPut.toString());
            }
            this.f94379b.m88963G(jSONObjectPut);
        } catch (Exception unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        if (str == null) {
            return;
        }
        C12572n1.m89100n("LocationProvider", "Provider '" + str + "' disabled");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        if (str == null) {
            return;
        }
        C12572n1.m89100n("LocationProvider", "Provider '" + str + "' enabled");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i3, Bundle bundle) {
        if (str == null) {
            return;
        }
        C12572n1.m89100n("LocationProvider", "Provider '" + str + "' status changed to " + i3);
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        this.f94384h = (LocationManager) this.f94379b.getSystemService("location");
    }
}
