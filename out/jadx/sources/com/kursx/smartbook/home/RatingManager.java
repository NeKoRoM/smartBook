package com.kursx.smartbook.home;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/home/RatingManager;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "", "h", "()I", "", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "e", "g", "", "c", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "getReadingTimeRepository", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RatingManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public RatingManager(Preferences prefs, ReadingTimeRepository readingTimeRepository, AnalyticsImpl analytics) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(analytics, "analytics");
        this.prefs = prefs;
        this.readingTimeRepository = readingTimeRepository;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: b */
    private final long m103054b() {
        return TimeUnit.DAYS.convert(new Date().getTime() - DateTime.f117260a.m108210k(this.prefs.m104947h(SBKey.LAST_RATING_FLOW.f112612c, ExtensionsKt.m108731c(new Date()))).getTime(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m103055f() {
        return m103059d() != 0;
    }

    /* JADX INFO: renamed from: h */
    private final int m103056h() {
        return this.prefs.m104944e(SBKey.RATING_FLOWS_COUNT.f112649c, 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m103057a() {
        int iM103059d = m103059d();
        return 1 <= iM103059d && iM103059d < 5 && !this.prefs.m104950k(SBKey.BAD_RATING_DIALOG.f112575c, false);
    }

    /* JADX INFO: renamed from: c */
    public final void m103058c() {
        this.prefs.m104929A(SBKey.RATING_FLOWS_COUNT.f112649c, m103056h() + 1);
        this.prefs.m104931C(SBKey.LAST_RATING_FLOW.f112612c, ExtensionsKt.m108731c(new Date()));
        AnalyticsImpl.m108162g(this.analytics, "RATED", null, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public final int m103059d() {
        return this.prefs.m104944e(SBKey.RATING_SCORE.f112650c, 0);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m103060e() {
        return !m103055f() && this.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) > 15;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m103061g() {
        if (m103059d() != 5 || this.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) <= 30) {
            return false;
        }
        return Intrinsics.m151739e(this.prefs.m104947h(SBKey.LAST_RATING_FLOW.f112612c, ""), "") || (m103056h() < 5 && m103054b() >= 7);
    }
}
