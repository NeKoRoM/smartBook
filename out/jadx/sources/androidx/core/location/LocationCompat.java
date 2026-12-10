package androidx.core.location;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes11.dex */
public final class LocationCompat {

    /* JADX INFO: renamed from: a */
    private static Field f35587a;

    /* JADX INFO: renamed from: b */
    private static Integer f35588b;

    /* JADX INFO: renamed from: c */
    private static Integer f35589c;

    /* JADX INFO: renamed from: d */
    private static Integer f35590d;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27299a(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static float m27300b(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static float m27301c(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m27302d(Location location) {
            return location.hasBearingAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static boolean m27303e(Location location) {
            return location.hasSpeedAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static boolean m27304f(Location location) {
            return location.hasVerticalAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m27305g(Location location) {
            try {
                LocationCompat.m27295a().setByte(location, (byte) (LocationCompat.m27295a().getByte(location) & (~LocationCompat.m27296b())));
            } catch (IllegalAccessException e3) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e3);
                throw illegalAccessError;
            } catch (NoSuchFieldException e4) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e4);
                throw noSuchFieldError;
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m27306h(Location location) {
            try {
                LocationCompat.m27295a().setByte(location, (byte) (LocationCompat.m27295a().getByte(location) & (~LocationCompat.m27297c())));
            } catch (IllegalAccessException e3) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e3);
                throw illegalAccessError;
            } catch (NoSuchFieldException e4) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e4);
                throw noSuchFieldError;
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static void m27307i(Location location) {
            try {
                LocationCompat.m27295a().setByte(location, (byte) (LocationCompat.m27295a().getByte(location) & (~LocationCompat.m27298d())));
            } catch (IllegalAccessException | NoSuchFieldException e3) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e3);
                throw illegalAccessError;
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static void m27308j(Location location, float f3) {
            location.setBearingAccuracyDegrees(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static void m27309k(Location location, float f3) {
            location.setSpeedAccuracyMetersPerSecond(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        static void m27310l(Location location, float f3) {
            location.setVerticalAccuracyMeters(f3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27311a(Location location) {
            if (location.hasBearingAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasSpeedAccuracy) {
                    location.setBearingAccuracyDegrees(speedAccuracyMetersPerSecond);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27312b(Location location) {
            if (location.hasSpeedAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m27313c(Location location) {
            if (location.hasVerticalAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasSpeedAccuracy) {
                    location.setSpeedAccuracyMetersPerSecond(speedAccuracyMetersPerSecond);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27314a(Location location) {
            if (location.hasBearingAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                Api28Impl.m27311a(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27315b(Location location) {
            if (location.hasSpeedAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                Api28Impl.m27312b(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m27316c(Location location) {
            if (location.hasVerticalAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                Api28Impl.m27313c(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27317a(Location location) {
            location.removeBearingAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27318b(Location location) {
            location.removeSpeedAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m27319c(Location location) {
            location.removeVerticalAccuracy();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static float m27320a(Location location) {
            return location.getMslAltitudeAccuracyMeters();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static double m27321b(Location location) {
            return location.getMslAltitudeMeters();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27322c(Location location) {
            return location.hasMslAltitude();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static boolean m27323d(Location location) {
            return location.hasMslAltitudeAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static void m27324e(Location location) {
            location.removeMslAltitude();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m27325f(Location location) {
            location.removeMslAltitudeAccuracy();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static void m27326g(Location location, float f3) {
            location.setMslAltitudeAccuracyMeters(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static void m27327h(Location location, double d3) {
            location.setMslAltitudeMeters(d3);
        }
    }

    /* JADX INFO: renamed from: a */
    static Field m27295a() throws NoSuchFieldException {
        if (f35587a == null) {
            Field declaredField = Location.class.getDeclaredField("mFieldsMask");
            f35587a = declaredField;
            declaredField.setAccessible(true);
        }
        return f35587a;
    }

    /* JADX INFO: renamed from: b */
    static int m27296b() throws NoSuchFieldException {
        if (f35589c == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f35589c = Integer.valueOf(declaredField.getInt(null));
        }
        return f35589c.intValue();
    }

    /* JADX INFO: renamed from: c */
    static int m27297c() throws NoSuchFieldException {
        if (f35588b == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f35588b = Integer.valueOf(declaredField.getInt(null));
        }
        return f35588b.intValue();
    }

    /* JADX INFO: renamed from: d */
    static int m27298d() throws NoSuchFieldException {
        if (f35590d == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f35590d = Integer.valueOf(declaredField.getInt(null));
        }
        return f35590d.intValue();
    }
}
