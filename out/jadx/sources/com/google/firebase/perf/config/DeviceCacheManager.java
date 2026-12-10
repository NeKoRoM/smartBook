package com.google.firebase.perf.config;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes14.dex */
@VisibleForTesting
public class DeviceCacheManager {

    /* JADX INFO: renamed from: c */
    private static final AndroidLogger f91450c = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: d */
    private static DeviceCacheManager f91451d;

    /* JADX INFO: renamed from: a */
    private volatile SharedPreferences f91452a;

    /* JADX INFO: renamed from: b */
    private final ExecutorService f91453b;

    public DeviceCacheManager(ExecutorService executorService) {
        this.f91453b = executorService;
    }

    /* JADX INFO: renamed from: d */
    private Context m85721d() {
        try {
            FirebaseApp.m82267l();
            return FirebaseApp.m82267l().m82279k();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static synchronized DeviceCacheManager m85722e() {
        try {
            if (f91451d == null) {
                f91451d = new DeviceCacheManager(Executors.newSingleThreadExecutor());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91451d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m85723h(Context context) {
        if (this.f91452a != null || context == null) {
            return;
        }
        this.f91452a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    /* JADX INFO: renamed from: b */
    public Optional m85724b(String str) {
        if (str == null) {
            f91450c.m85771a("Key is null when getting boolean value on device cache.");
            return Optional.m86073a();
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return Optional.m86073a();
            }
        }
        if (!this.f91452a.contains(str)) {
            return Optional.m86073a();
        }
        try {
            return Optional.m86075e(Boolean.valueOf(this.f91452a.getBoolean(str, false)));
        } catch (ClassCastException e3) {
            f91450c.m85772b("Key %s from sharedPreferences has type other than long: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: c */
    public Optional m85725c(String str) {
        if (str == null) {
            f91450c.m85771a("Key is null when getting double value on device cache.");
            return Optional.m86073a();
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return Optional.m86073a();
            }
        }
        if (!this.f91452a.contains(str)) {
            return Optional.m86073a();
        }
        try {
            try {
                return Optional.m86075e(Double.valueOf(Double.longBitsToDouble(this.f91452a.getLong(str, 0L))));
            } catch (ClassCastException unused) {
                return Optional.m86075e(Double.valueOf(Float.valueOf(this.f91452a.getFloat(str, 0.0f)).doubleValue()));
            }
        } catch (ClassCastException e3) {
            f91450c.m85772b("Key %s from sharedPreferences has type other than double: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: f */
    public Optional m85726f(String str) {
        if (str == null) {
            f91450c.m85771a("Key is null when getting long value on device cache.");
            return Optional.m86073a();
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return Optional.m86073a();
            }
        }
        if (!this.f91452a.contains(str)) {
            return Optional.m86073a();
        }
        try {
            return Optional.m86075e(Long.valueOf(this.f91452a.getLong(str, 0L)));
        } catch (ClassCastException e3) {
            f91450c.m85772b("Key %s from sharedPreferences has type other than long: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: g */
    public Optional m85727g(String str) {
        if (str == null) {
            f91450c.m85771a("Key is null when getting String value on device cache.");
            return Optional.m86073a();
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return Optional.m86073a();
            }
        }
        if (!this.f91452a.contains(str)) {
            return Optional.m86073a();
        }
        try {
            return Optional.m86075e(this.f91452a.getString(str, ""));
        } catch (ClassCastException e3) {
            f91450c.m85772b("Key %s from sharedPreferences has type other than String: %s", str, e3.getMessage());
            return Optional.m86073a();
        }
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m85728i(final Context context) {
        if (this.f91452a == null && context != null) {
            this.f91453b.execute(new Runnable() { // from class: com.google.firebase.perf.config.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91454b.m85723h(context);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m85729j(String str, double d3) {
        if (str == null) {
            f91450c.m85771a("Key is null when setting double value on device cache.");
            return false;
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return false;
            }
        }
        this.f91452a.edit().putLong(str, Double.doubleToRawLongBits(d3)).apply();
        return true;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85730k(String str, long j3) {
        if (str == null) {
            f91450c.m85771a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return false;
            }
        }
        this.f91452a.edit().putLong(str, j3).apply();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85731l(String str, String str2) {
        if (str == null) {
            f91450c.m85771a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f91452a.edit().remove(str).apply();
            return true;
        }
        this.f91452a.edit().putString(str, str2).apply();
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85732m(String str, boolean z2) {
        if (str == null) {
            f91450c.m85771a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f91452a == null) {
            m85728i(m85721d());
            if (this.f91452a == null) {
                return false;
            }
        }
        this.f91452a.edit().putBoolean(str, z2).apply();
        return true;
    }
}
