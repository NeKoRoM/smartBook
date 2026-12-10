package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Consumer;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes11.dex */
public final class LocationManagerCompat {

    /* JADX INFO: renamed from: a */
    static final WeakHashMap f35591a = new WeakHashMap();

    /* JADX INFO: loaded from: classes5.dex */
    static class Api19Impl {

        /* JADX INFO: renamed from: a */
        private static Class f35592a;

        /* JADX INFO: renamed from: b */
        private static Method f35593b;

        @DoNotInline
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: a */
        static boolean m27329a(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, LocationListenerCompat locationListenerCompat, Looper looper) {
            try {
                if (f35592a == null) {
                    f35592a = Class.forName("android.location.LocationRequest");
                }
                if (f35593b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f35592a, LocationListener.class, Looper.class);
                    f35593b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestM27392i = locationRequestCompat.m27392i(str);
                if (locationRequestM27392i != null) {
                    f35593b.invoke(locationManager, locationRequestM27392i, locationListenerCompat, looper);
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }

        @RequiresPermission
        @DoNotInline
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: b */
        static boolean m27330b(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, LocationListenerTransport locationListenerTransport) {
            try {
                if (f35592a == null) {
                    f35592a = Class.forName("android.location.LocationRequest");
                }
                if (f35593b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f35592a, LocationListener.class, Looper.class);
                    f35593b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestM27392i = locationRequestCompat.m27392i(str);
                if (locationRequestM27392i != null) {
                    synchronized (LocationManagerCompat.f35591a) {
                        f35593b.invoke(locationManager, locationRequestM27392i, locationListenerTransport, Looper.getMainLooper());
                        LocationManagerCompat.m27328a(locationManager, locationListenerTransport);
                    }
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api24Impl {
        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m27331a(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(callback);
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27332b(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback, @NonNull Handler handler) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27333c(LocationManager locationManager, Handler handler, Executor executor, GnssStatusCompat.Callback callback) {
            Preconditions.m27663a(handler != null);
            SimpleArrayMap simpleArrayMap = GnssListenersHolder.f35602a;
            synchronized (simpleArrayMap) {
                try {
                    PreRGnssStatusTransport preRGnssStatusTransport = (PreRGnssStatusTransport) simpleArrayMap.get(callback);
                    if (preRGnssStatusTransport == null) {
                        preRGnssStatusTransport = new PreRGnssStatusTransport(callback);
                    } else {
                        preRGnssStatusTransport.m27383j();
                    }
                    preRGnssStatusTransport.m27382i(executor);
                    if (!locationManager.registerGnssStatusCallback(preRGnssStatusTransport, handler)) {
                        return false;
                    }
                    simpleArrayMap.put(callback, preRGnssStatusTransport);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m27334d(@NonNull LocationManager locationManager, @NonNull GnssMeasurementsEvent.Callback callback) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m27335e(LocationManager locationManager, Object obj) {
            if (obj instanceof PreRGnssStatusTransport) {
                ((PreRGnssStatusTransport) obj).m27383j();
            }
            locationManager.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27336a(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static int m27337b(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27338c(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class Api30Impl {

        /* JADX INFO: renamed from: a */
        private static Class f35594a;

        /* JADX INFO: renamed from: b */
        private static Method f35595b;

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27339a(LocationManager locationManager, @NonNull String str, @Nullable CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull final Consumer<Location> consumer) {
            Objects.requireNonNull(consumer);
            locationManager.getCurrentLocation(str, cancellationSignal, executor, new java.util.function.Consumer() { // from class: androidx.core.location.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    consumer.accept((Location) obj);
                }
            });
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static boolean m27340b(LocationManager locationManager, Handler handler, Executor executor, GnssStatusCompat.Callback callback) {
            SimpleArrayMap simpleArrayMap = GnssListenersHolder.f35602a;
            synchronized (simpleArrayMap) {
                try {
                    GnssStatusTransport gnssStatusTransport = (GnssStatusTransport) simpleArrayMap.get(callback);
                    if (gnssStatusTransport == null) {
                        gnssStatusTransport = new GnssStatusTransport(callback);
                    }
                    if (!locationManager.registerGnssStatusCallback(executor, gnssStatusTransport)) {
                        return false;
                    }
                    simpleArrayMap.put(callback, gnssStatusTransport);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static boolean m27341c(LocationManager locationManager, String str, LocationRequestCompat locationRequestCompat, Executor executor, LocationListenerCompat locationListenerCompat) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    if (f35594a == null) {
                        f35594a = Class.forName("android.location.LocationRequest");
                    }
                    if (f35595b == null) {
                        Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f35594a, Executor.class, LocationListener.class);
                        f35595b = declaredMethod;
                        declaredMethod.setAccessible(true);
                    }
                    LocationRequest locationRequestM27392i = locationRequestCompat.m27392i(str);
                    if (locationRequestM27392i != null) {
                        f35595b.invoke(locationManager, locationRequestM27392i, executor, locationListenerCompat);
                        return true;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                }
            }
            return false;
        }
    }

    @RequiresApi
    private static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m27342a(LocationManager locationManager, @NonNull String str) {
            return locationManager.hasProvider(str);
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27343b(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        @RequiresPermission
        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m27344c(LocationManager locationManager, @NonNull String str, @NonNull LocationRequest locationRequest, @NonNull Executor executor, @NonNull LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class CancellableLocationListener implements LocationListener {

        /* JADX INFO: renamed from: b */
        private final LocationManager f35596b;

        /* JADX INFO: renamed from: c */
        private final Executor f35597c;

        /* JADX INFO: renamed from: d */
        private final Handler f35598d;

        /* JADX INFO: renamed from: f */
        private Consumer f35599f;

        /* JADX INFO: renamed from: g */
        private boolean f35600g;

        /* JADX INFO: renamed from: h */
        Runnable f35601h;

        /* JADX INFO: renamed from: b */
        private void m27346b() {
            this.f35599f = null;
            this.f35596b.removeUpdates(this);
            Runnable runnable = this.f35601h;
            if (runnable != null) {
                this.f35598d.removeCallbacks(runnable);
                this.f35601h = null;
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            synchronized (this) {
                try {
                    if (this.f35600g) {
                        return;
                    }
                    this.f35600g = true;
                    final Consumer consumer = this.f35599f;
                    this.f35597c.execute(new Runnable() { // from class: androidx.core.location.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            consumer.accept(location);
                        }
                    });
                    m27346b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i3, Bundle bundle) {
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class GnssListenersHolder {

        /* JADX INFO: renamed from: a */
        static final SimpleArrayMap f35602a = new SimpleArrayMap();

        /* JADX INFO: renamed from: b */
        static final SimpleArrayMap f35603b = new SimpleArrayMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class GnssMeasurementsTransport extends GnssMeasurementsEvent.Callback {

        /* JADX INFO: renamed from: a */
        final GnssMeasurementsEvent.Callback f35604a;

        /* JADX INFO: renamed from: b */
        volatile Executor f35605b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m27350c(Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (this.f35605b != executor) {
                return;
            }
            this.f35604a.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m27351d(Executor executor, int i3) {
            if (this.f35605b != executor) {
                return;
            }
            this.f35604a.onStatusChanged(i3);
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(final GnssMeasurementsEvent gnssMeasurementsEvent) {
            final Executor executor = this.f35605b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35633b.m27350c(executor, gnssMeasurementsEvent);
                }
            });
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(final int i3) {
            final Executor executor = this.f35605b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35636b.m27351d(executor, i3);
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static class GnssStatusTransport extends GnssStatus.Callback {

        /* JADX INFO: renamed from: a */
        final GnssStatusCompat.Callback f35606a;

        GnssStatusTransport(GnssStatusCompat.Callback callback) {
            Preconditions.m27664b(callback != null, "invalid null callback");
            this.f35606a = callback;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i3) {
            this.f35606a.m27287a(i3);
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.f35606a.m27288b(GnssStatusCompat.m27285a(gnssStatus));
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            this.f35606a.m27289c();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            this.f35606a.m27290d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes10.dex */
    static class GpsStatusTransport implements GpsStatus.Listener {

        /* JADX INFO: renamed from: a */
        private final LocationManager f35607a;

        /* JADX INFO: renamed from: b */
        final GnssStatusCompat.Callback f35608b;

        /* JADX INFO: renamed from: c */
        volatile Executor f35609c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m27356e(Executor executor) {
            if (this.f35609c != executor) {
                return;
            }
            this.f35608b.m27289c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m27357f(Executor executor) {
            if (this.f35609c != executor) {
                return;
            }
            this.f35608b.m27290d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void m27358g(Executor executor, int i3) {
            if (this.f35609c != executor) {
                return;
            }
            this.f35608b.m27287a(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void m27359h(Executor executor, GnssStatusCompat gnssStatusCompat) {
            if (this.f35609c != executor) {
                return;
            }
            this.f35608b.m27288b(gnssStatusCompat);
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i3) {
            GpsStatus gpsStatus;
            final Executor executor = this.f35609c;
            if (executor == null) {
                return;
            }
            if (i3 == 1) {
                executor.execute(new Runnable() { // from class: androidx.core.location.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f35639b.m27356e(executor);
                    }
                });
                return;
            }
            if (i3 == 2) {
                executor.execute(new Runnable() { // from class: androidx.core.location.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f35641b.m27357f(executor);
                    }
                });
                return;
            }
            if (i3 != 3) {
                if (i3 == 4 && (gpsStatus = this.f35607a.getGpsStatus(null)) != null) {
                    final GnssStatusCompat gnssStatusCompatM27286b = GnssStatusCompat.m27286b(gpsStatus);
                    executor.execute(new Runnable() { // from class: androidx.core.location.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f35646b.m27359h(executor, gnssStatusCompatM27286b);
                        }
                    });
                    return;
                }
                return;
            }
            GpsStatus gpsStatus2 = this.f35607a.getGpsStatus(null);
            if (gpsStatus2 != null) {
                final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                executor.execute(new Runnable() { // from class: androidx.core.location.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f35643b.m27358g(executor, timeToFirstFix);
                    }
                });
            }
        }
    }

    private static final class InlineHandlerExecutor implements Executor {

        /* JADX INFO: renamed from: b */
        private final Handler f35610b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (Looper.myLooper() == this.f35610b.getLooper()) {
                runnable.run();
            } else {
                if (this.f35610b.post((Runnable) Preconditions.m27670h(runnable))) {
                    return;
                }
                throw new RejectedExecutionException(this.f35610b + " is shutting down");
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class LocationListenerKey {

        /* JADX INFO: renamed from: a */
        final String f35611a;

        /* JADX INFO: renamed from: b */
        final LocationListenerCompat f35612b;

        public boolean equals(Object obj) {
            if (!(obj instanceof LocationListenerKey)) {
                return false;
            }
            LocationListenerKey locationListenerKey = (LocationListenerKey) obj;
            return this.f35611a.equals(locationListenerKey.f35611a) && this.f35612b.equals(locationListenerKey.f35612b);
        }

        public int hashCode() {
            return ObjectsCompat.m27655b(this.f35611a, this.f35612b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static class LocationListenerTransport implements LocationListener {

        /* JADX INFO: renamed from: b */
        volatile LocationListenerKey f35613b;

        /* JADX INFO: renamed from: c */
        final Executor f35614c;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void m27366h(int i3) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onFlushComplete(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void m27367i(Location location) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onLocationChanged(location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m27368j(List list) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onLocationChanged(list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void m27369k(String str) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onProviderDisabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void m27370l(String str) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onProviderEnabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void m27371m(String str, int i3, Bundle bundle) {
            LocationListenerKey locationListenerKey = this.f35613b;
            if (locationListenerKey == null) {
                return;
            }
            locationListenerKey.f35612b.onStatusChanged(str, i3, bundle);
        }

        /* JADX INFO: renamed from: g */
        public LocationListenerKey m27372g() {
            return (LocationListenerKey) ObjectsCompat.m27656c(this.f35613b);
        }

        /* JADX INFO: renamed from: n */
        public void m27373n() {
            this.f35613b = null;
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i3) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35657b.m27366h(i3);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35655b.m27367i(location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final List list) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35653b.m27368j(list);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(final String str) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35651b.m27369k(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(final String str) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35649b.m27370l(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i3, final Bundle bundle) {
            if (this.f35613b == null) {
                return;
            }
            this.f35614c.execute(new Runnable() { // from class: androidx.core.location.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35659b.m27371m(str, i3, bundle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class PreRGnssStatusTransport extends GnssStatus.Callback {

        /* JADX INFO: renamed from: a */
        final GnssStatusCompat.Callback f35615a;

        /* JADX INFO: renamed from: b */
        volatile Executor f35616b;

        PreRGnssStatusTransport(GnssStatusCompat.Callback callback) {
            Preconditions.m27664b(callback != null, "invalid null callback");
            this.f35615a = callback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m27378e(Executor executor, int i3) {
            if (this.f35616b != executor) {
                return;
            }
            this.f35615a.m27287a(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void m27379f(Executor executor, GnssStatus gnssStatus) {
            if (this.f35616b != executor) {
                return;
            }
            this.f35615a.m27288b(GnssStatusCompat.m27285a(gnssStatus));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void m27380g(Executor executor) {
            if (this.f35616b != executor) {
                return;
            }
            this.f35615a.m27289c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void m27381h(Executor executor) {
            if (this.f35616b != executor) {
                return;
            }
            this.f35615a.m27290d();
        }

        /* JADX INFO: renamed from: i */
        public void m27382i(Executor executor) {
            Preconditions.m27664b(executor != null, "invalid null executor");
            Preconditions.m27672j(this.f35616b == null);
            this.f35616b = executor;
        }

        /* JADX INFO: renamed from: j */
        public void m27383j() {
            this.f35616b = null;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(final int i3) {
            final Executor executor = this.f35616b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35663b.m27378e(executor, i3);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.f35616b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35666b.m27379f(executor, gnssStatus);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            final Executor executor = this.f35616b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35671b.m27380g(executor);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            final Executor executor = this.f35616b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: androidx.core.location.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35669b.m27381h(executor);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    static void m27328a(LocationManager locationManager, LocationListenerTransport locationListenerTransport) {
        WeakReference weakReference = (WeakReference) f35591a.put(locationListenerTransport.m27372g(), new WeakReference(locationListenerTransport));
        LocationListenerTransport locationListenerTransport2 = weakReference != null ? (LocationListenerTransport) weakReference.get() : null;
        if (locationListenerTransport2 != null) {
            locationListenerTransport2.m27373n();
            locationManager.removeUpdates(locationListenerTransport2);
        }
    }
}
