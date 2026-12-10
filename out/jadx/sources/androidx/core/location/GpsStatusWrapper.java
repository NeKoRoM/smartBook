package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class GpsStatusWrapper extends GnssStatusCompat {

    /* JADX INFO: renamed from: a */
    private final GpsStatus f35582a;

    /* JADX INFO: renamed from: b */
    private int f35583b;

    /* JADX INFO: renamed from: c */
    private Iterator f35584c;

    /* JADX INFO: renamed from: d */
    private int f35585d;

    /* JADX INFO: renamed from: e */
    private GpsSatellite f35586e;

    GpsStatusWrapper(GpsStatus gpsStatus) {
        GpsStatus gpsStatus2 = (GpsStatus) Preconditions.m27670h(gpsStatus);
        this.f35582a = gpsStatus2;
        this.f35583b = -1;
        this.f35584c = gpsStatus2.getSatellites().iterator();
        this.f35585d = -1;
        this.f35586e = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GpsStatusWrapper) {
            return this.f35582a.equals(((GpsStatusWrapper) obj).f35582a);
        }
        return false;
    }

    public int hashCode() {
        return this.f35582a.hashCode();
    }
}
