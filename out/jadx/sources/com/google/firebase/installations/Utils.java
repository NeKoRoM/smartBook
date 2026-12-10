package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.time.Clock;
import com.google.firebase.installations.time.SystemClock;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class Utils {

    /* JADX INFO: renamed from: b */
    public static final long f91028b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c */
    private static final Pattern f91029c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d */
    private static Utils f91030d;

    /* JADX INFO: renamed from: a */
    private final Clock f91031a;

    private Utils(Clock clock) {
        this.f91031a = clock;
    }

    /* JADX INFO: renamed from: c */
    public static Utils m85121c() {
        return m85122d(SystemClock.m85219a());
    }

    /* JADX INFO: renamed from: d */
    public static Utils m85122d(Clock clock) {
        if (f91030d == null) {
            f91030d = new Utils(clock);
        }
        return f91030d;
    }

    /* JADX INFO: renamed from: g */
    static boolean m85123g(String str) {
        return f91029c.matcher(str).matches();
    }

    /* JADX INFO: renamed from: h */
    static boolean m85124h(String str) {
        return str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER);
    }

    /* JADX INFO: renamed from: a */
    public long m85125a() {
        return this.f91031a.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public long m85126b() {
        return TimeUnit.MILLISECONDS.toSeconds(m85125a());
    }

    /* JADX INFO: renamed from: e */
    public long m85127e() {
        return (long) (Math.random() * 1000.0d);
    }

    /* JADX INFO: renamed from: f */
    public boolean m85128f(PersistedInstallationEntry persistedInstallationEntry) {
        return TextUtils.isEmpty(persistedInstallationEntry.mo85130b()) || persistedInstallationEntry.mo85136h() + persistedInstallationEntry.mo85131c() < m85126b() + f91028b;
    }
}
