package io.appmetrica.analytics.gpllibrary.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class GplLibraryWrapper implements IGplLibraryWrapper {
    public static final String FUSED_PROVIDER = "fused";

    /* JADX INFO: renamed from: a */
    private final FusedLocationProviderClient f162897a;

    /* JADX INFO: renamed from: b */
    private final LocationListener f162898b;

    /* JADX INFO: renamed from: c */
    private final LocationCallback f162899c;

    /* JADX INFO: renamed from: d */
    private final Looper f162900d;

    /* JADX INFO: renamed from: e */
    private final Executor f162901e;

    /* JADX INFO: renamed from: f */
    private final long f162902f;

    /* JADX INFO: renamed from: io.appmetrica.analytics.gpllibrary.internal.GplLibraryWrapper$1 */
    /* JADX INFO: loaded from: classes2.dex */
    public static /* synthetic */ class C233061 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f162903a;

        static {
            int[] iArr = new int[Priority.values().length];
            f162903a = iArr;
            try {
                iArr[Priority.PRIORITY_LOW_POWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f162903a[Priority.PRIORITY_BALANCED_POWER_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f162903a[Priority.PRIORITY_HIGH_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class ClientProvider {

        /* JADX INFO: renamed from: a */
        private final Context f162904a;

        ClientProvider(Context context) {
            this.f162904a = context;
        }

        /* JADX INFO: renamed from: a */
        final FusedLocationProviderClient m143919a() {
            return new FusedLocationProviderClient(this.f162904a);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public enum Priority {
        PRIORITY_NO_POWER,
        PRIORITY_LOW_POWER,
        PRIORITY_BALANCED_POWER_ACCURACY,
        PRIORITY_HIGH_ACCURACY
    }

    public GplLibraryWrapper(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull Looper looper, @NonNull Executor executor, long j3) throws Throwable {
        this(new ClientProvider(context), locationListener, looper, executor, j3);
    }

    GplLibraryWrapper(ClientProvider clientProvider, LocationListener locationListener, Looper looper, Executor executor, long j3) {
        this.f162897a = clientProvider.m143919a();
        this.f162898b = locationListener;
        this.f162900d = looper;
        this.f162901e = executor;
        this.f162902f = j3;
        this.f162899c = new GplLocationCallback(locationListener);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    @SuppressLint({"MissingPermission"})
    public void startLocationUpdates(@NonNull Priority priority) throws Throwable {
        int i3;
        FusedLocationProviderClient fusedLocationProviderClient = this.f162897a;
        LocationRequest interval = LocationRequest.create().setInterval(this.f162902f);
        int i4 = C233061.f162903a[priority.ordinal()];
        if (i4 == 1) {
            i3 = 104;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? 105 : 100;
        } else {
            i3 = 102;
        }
        fusedLocationProviderClient.requestLocationUpdates(interval.setPriority(i3), this.f162899c, this.f162900d);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    public void stopLocationUpdates() throws Throwable {
        this.f162897a.removeLocationUpdates(this.f162899c);
    }

    @Override // io.appmetrica.analytics.gpllibrary.internal.IGplLibraryWrapper
    @SuppressLint({"MissingPermission"})
    public void updateLastKnownLocation() throws Throwable {
        this.f162897a.getLastLocation().addOnSuccessListener(this.f162901e, new GplOnSuccessListener(this.f162898b));
    }
}
