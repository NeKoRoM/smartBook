package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
class TwilightManager {

    /* JADX INFO: renamed from: d */
    private static TwilightManager f2420d;

    /* JADX INFO: renamed from: a */
    private final Context f2421a;

    /* JADX INFO: renamed from: b */
    private final LocationManager f2422b;

    /* JADX INFO: renamed from: c */
    private final TwilightState f2423c = new TwilightState();

    /* JADX INFO: loaded from: classes5.dex */
    private static class TwilightState {

        /* JADX INFO: renamed from: a */
        boolean f2424a;

        /* JADX INFO: renamed from: b */
        long f2425b;

        TwilightState() {
        }
    }

    TwilightManager(Context context, LocationManager locationManager) {
        this.f2421a = context;
        this.f2422b = locationManager;
    }

    /* JADX INFO: renamed from: a */
    static TwilightManager m816a(Context context) {
        if (f2420d == null) {
            Context applicationContext = context.getApplicationContext();
            f2420d = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f2420d;
    }

    /* JADX INFO: renamed from: b */
    private Location m817b() {
        Location locationM818c = PermissionChecker.m26925b(this.f2421a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m818c("network") : null;
        Location locationM818c2 = PermissionChecker.m26925b(this.f2421a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m818c("gps") : null;
        if (locationM818c2 == null || locationM818c == null) {
            return locationM818c2 != null ? locationM818c2 : locationM818c;
        }
        return locationM818c2.getTime() > locationM818c.getTime() ? locationM818c2 : locationM818c;
    }

    /* JADX INFO: renamed from: c */
    private Location m818c(String str) {
        try {
            if (this.f2422b.isProviderEnabled(str)) {
                return this.f2422b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e3) {
            Log.d("TwilightManager", "Failed to get last known location", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m819e() {
        return this.f2423c.f2425b > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    private void m820f(Location location) {
        long j3;
        TwilightState twilightState = this.f2423c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TwilightCalculator twilightCalculatorM814b = TwilightCalculator.m814b();
        twilightCalculatorM814b.m815a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        twilightCalculatorM814b.m815a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z2 = twilightCalculatorM814b.f2419c == 1;
        long j4 = twilightCalculatorM814b.f2418b;
        long j5 = twilightCalculatorM814b.f2417a;
        twilightCalculatorM814b.m815a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j6 = twilightCalculatorM814b.f2418b;
        if (j4 == -1 || j5 == -1) {
            j3 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis <= j5) {
                j6 = jCurrentTimeMillis > j4 ? j5 : j4;
            }
            j3 = j6 + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        twilightState.f2424a = z2;
        twilightState.f2425b = j3;
    }

    /* JADX INFO: renamed from: d */
    boolean m821d() {
        TwilightState twilightState = this.f2423c;
        if (m819e()) {
            return twilightState.f2424a;
        }
        Location locationM817b = m817b();
        if (locationM817b != null) {
            m820f(locationM817b);
            return twilightState.f2424a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i3 = Calendar.getInstance().get(11);
        return i3 < 6 || i3 >= 22;
    }
}
