package androidx.core.location;

import android.location.GnssStatus;
import android.location.GpsStatus;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GnssStatusCompat {

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class Callback {
        /* JADX INFO: renamed from: a */
        public void m27287a(int i3) {
        }

        /* JADX INFO: renamed from: b */
        public void m27288b(GnssStatusCompat gnssStatusCompat) {
        }

        /* JADX INFO: renamed from: c */
        public void m27289c() {
        }

        /* JADX INFO: renamed from: d */
        public void m27290d() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ConstellationType {
    }

    GnssStatusCompat() {
    }

    /* JADX INFO: renamed from: a */
    public static GnssStatusCompat m27285a(GnssStatus gnssStatus) {
        return new GnssStatusWrapper(gnssStatus);
    }

    /* JADX INFO: renamed from: b */
    public static GnssStatusCompat m27286b(GpsStatus gpsStatus) {
        return new GpsStatusWrapper(gpsStatus);
    }
}
