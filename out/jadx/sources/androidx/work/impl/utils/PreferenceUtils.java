package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class PreferenceUtils {

    /* JADX INFO: renamed from: a */
    private final WorkDatabase f49337a;

    public PreferenceUtils(WorkDatabase workDatabase) {
        this.f49337a = workDatabase;
    }

    /* JADX INFO: renamed from: d */
    public static void m42482d(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j3 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j4 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            supportSQLiteDatabase.mo40354z();
            try {
                supportSQLiteDatabase.mo40344a1("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j3)});
                supportSQLiteDatabase.mo40344a1("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j4)});
                sharedPreferences.edit().clear().apply();
                supportSQLiteDatabase.mo40326B();
            } finally {
                supportSQLiteDatabase.mo40327D();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public long m42483a() {
        Long lMo42298b = this.f49337a.mo42038G().mo42298b("last_cancel_all_time_ms");
        if (lMo42298b != null) {
            return lMo42298b.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public long m42484b() {
        Long lMo42298b = this.f49337a.mo42038G().mo42298b("last_force_stop_ms");
        if (lMo42298b != null) {
            return lMo42298b.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public boolean m42485c() {
        Long lMo42298b = this.f49337a.mo42038G().mo42298b("reschedule_needed");
        return lMo42298b != null && lMo42298b.longValue() == 1;
    }

    /* JADX INFO: renamed from: e */
    public void m42486e(long j3) {
        this.f49337a.mo42038G().mo42297a(new Preference("last_cancel_all_time_ms", Long.valueOf(j3)));
    }

    /* JADX INFO: renamed from: f */
    public void m42487f(long j3) {
        this.f49337a.mo42038G().mo42297a(new Preference("last_force_stop_ms", Long.valueOf(j3)));
    }

    /* JADX INFO: renamed from: g */
    public void m42488g(boolean z2) {
        this.f49337a.mo42038G().mo42297a(new Preference("reschedule_needed", z2));
    }
}
