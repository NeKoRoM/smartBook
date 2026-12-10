package androidx.core.location;

import android.location.LocationRequest;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.TimeUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationRequestCompat {

    /* JADX INFO: renamed from: a */
    final int f35617a;

    /* JADX INFO: renamed from: b */
    final long f35618b;

    /* JADX INFO: renamed from: c */
    final long f35619c;

    /* JADX INFO: renamed from: d */
    final long f35620d;

    /* JADX INFO: renamed from: e */
    final int f35621e;

    /* JADX INFO: renamed from: f */
    final float f35622f;

    /* JADX INFO: renamed from: g */
    final long f35623g;

    private static class Api19Impl {

        /* JADX INFO: renamed from: a */
        private static Class f35624a;

        /* JADX INFO: renamed from: b */
        private static Method f35625b;

        /* JADX INFO: renamed from: c */
        private static Method f35626c;

        /* JADX INFO: renamed from: d */
        private static Method f35627d;

        /* JADX INFO: renamed from: e */
        private static Method f35628e;

        /* JADX INFO: renamed from: f */
        private static Method f35629f;

        /* JADX INFO: renamed from: a */
        public static Object m27393a(LocationRequestCompat locationRequestCompat, String str) {
            try {
                if (f35624a == null) {
                    f35624a = Class.forName("android.location.LocationRequest");
                }
                if (f35625b == null) {
                    Method declaredMethod = f35624a.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                    f35625b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = f35625b.invoke(null, str, Long.valueOf(locationRequestCompat.m27385b()), Float.valueOf(locationRequestCompat.m27388e()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                if (f35626c == null) {
                    Method declaredMethod2 = f35624a.getDeclaredMethod("setQuality", Integer.TYPE);
                    f35626c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                f35626c.invoke(objInvoke, Integer.valueOf(locationRequestCompat.m27390g()));
                if (f35627d == null) {
                    Method declaredMethod3 = f35624a.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    f35627d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                f35627d.invoke(objInvoke, Long.valueOf(locationRequestCompat.m27389f()));
                if (locationRequestCompat.m27387d() < Integer.MAX_VALUE) {
                    if (f35628e == null) {
                        Method declaredMethod4 = f35624a.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        f35628e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    f35628e.invoke(objInvoke, Integer.valueOf(locationRequestCompat.m27387d()));
                }
                if (locationRequestCompat.m27384a() < Long.MAX_VALUE) {
                    if (f35629f == null) {
                        Method declaredMethod5 = f35624a.getDeclaredMethod("setExpireIn", Long.TYPE);
                        f35629f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f35629f.invoke(objInvoke, Long.valueOf(locationRequestCompat.m27384a()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static LocationRequest m27394a(LocationRequestCompat locationRequestCompat) {
            return new LocationRequest.Builder(locationRequestCompat.m27385b()).setQuality(locationRequestCompat.m27390g()).setMinUpdateIntervalMillis(locationRequestCompat.m27389f()).setDurationMillis(locationRequestCompat.m27384a()).setMaxUpdates(locationRequestCompat.m27387d()).setMinUpdateDistanceMeters(locationRequestCompat.m27388e()).setMaxUpdateDelayMillis(locationRequestCompat.m27386c()).build();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Quality {
    }

    /* JADX INFO: renamed from: a */
    public long m27384a() {
        return this.f35620d;
    }

    /* JADX INFO: renamed from: b */
    public long m27385b() {
        return this.f35618b;
    }

    /* JADX INFO: renamed from: c */
    public long m27386c() {
        return this.f35623g;
    }

    /* JADX INFO: renamed from: d */
    public int m27387d() {
        return this.f35621e;
    }

    /* JADX INFO: renamed from: e */
    public float m27388e() {
        return this.f35622f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRequestCompat)) {
            return false;
        }
        LocationRequestCompat locationRequestCompat = (LocationRequestCompat) obj;
        return this.f35617a == locationRequestCompat.f35617a && this.f35618b == locationRequestCompat.f35618b && this.f35619c == locationRequestCompat.f35619c && this.f35620d == locationRequestCompat.f35620d && this.f35621e == locationRequestCompat.f35621e && Float.compare(locationRequestCompat.f35622f, this.f35622f) == 0 && this.f35623g == locationRequestCompat.f35623g;
    }

    /* JADX INFO: renamed from: f */
    public long m27389f() {
        long j3 = this.f35619c;
        return j3 == -1 ? this.f35618b : j3;
    }

    /* JADX INFO: renamed from: g */
    public int m27390g() {
        return this.f35617a;
    }

    /* JADX INFO: renamed from: h */
    public LocationRequest m27391h() {
        return Api31Impl.m27394a(this);
    }

    public int hashCode() {
        int i3 = this.f35617a * 31;
        long j3 = this.f35618b;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f35619c;
        return i4 + ((int) (j4 ^ (j4 >>> 32)));
    }

    /* JADX INFO: renamed from: i */
    public LocationRequest m27392i(String str) {
        return Build.VERSION.SDK_INT >= 31 ? m27391h() : AbstractC1991x.m27400a(Api19Impl.m27393a(this, str));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.f35618b != Long.MAX_VALUE) {
            sb.append("@");
            TimeUtils.m27682b(this.f35618b, sb);
            int i3 = this.f35617a;
            if (i3 == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i3 == 102) {
                sb.append(" BALANCED");
            } else if (i3 == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        if (this.f35620d != Long.MAX_VALUE) {
            sb.append(", duration=");
            TimeUtils.m27682b(this.f35620d, sb);
        }
        if (this.f35621e != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.f35621e);
        }
        long j3 = this.f35619c;
        if (j3 != -1 && j3 < this.f35618b) {
            sb.append(", minUpdateInterval=");
            TimeUtils.m27682b(this.f35619c, sb);
        }
        if (this.f35622f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f35622f);
        }
        if (this.f35623g / 2 > this.f35618b) {
            sb.append(", maxUpdateDelay=");
            TimeUtils.m27682b(this.f35623g, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
