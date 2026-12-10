package com.kursx.smartbook.shared;

import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u000e0\u000e2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020 ¢\u0006\u0004\b%\u0010#R\u001a\u0010)\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010.\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-R\u0017\u00100\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b/\u0010-¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DateTime;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "", "i", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)Z", "", "m", "()Ljava/lang/String;", "Ljava/util/Date;", "date", "a", "(Ljava/util/Date;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", "(Lcom/kursx/smartbook/prefs/Preferences;)Z", "h", "", "readingTimeMinutes", "", "l", "(Lcom/kursx/smartbook/prefs/Preferences;I)V", "f", "(Lcom/kursx/smartbook/prefs/Preferences;)Ljava/util/Date;", "kotlin.jvm.PlatformType", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/util/Date;", "", "time", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Ljava/lang/String;", "milliseconds", "c", "I", "getDemoPeriodMinutes", "()I", "demoPeriodMinutes", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "e", "()Ljava/text/SimpleDateFormat;", "DATE_FORMAT", "g", "TIME_FORMAT", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DateTime {

    /* JADX INFO: renamed from: a */
    public static final DateTime f117260a = new DateTime();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final int demoPeriodMinutes = 60;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final SimpleDateFormat DATE_FORMAT;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final SimpleDateFormat TIME_FORMAT;

    static {
        Locale locale = Locale.UK;
        DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", locale);
        TIME_FORMAT = new SimpleDateFormat(Word.DATE_YYYY_MM_DD_HH_MM_SS, locale);
    }

    private DateTime() {
    }

    /* JADX INFO: renamed from: i */
    private final boolean m108200i(Preferences prefs, FirebaseRemoteConfig remoteConfig) {
        return ExtensionsKt.m108729a(m108206f(prefs), new Date()) < remoteConfig.mo101052b("demonstration_days");
    }

    /* JADX INFO: renamed from: a */
    public final String m108201a(Date date) {
        Intrinsics.m151744j(date, "date");
        String str = DATE_FORMAT.format(date);
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final String m108202b(Date date) {
        Intrinsics.m151744j(date, "date");
        String str = new SimpleDateFormat("d MMMM", Locale.getDefault()).format(date);
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: c */
    public final String m108203c(long milliseconds) {
        return ((milliseconds / ((long) 1000)) / ((long) 3600)) + new SimpleDateFormat(":mm:ss", Locale.getDefault()).format(Long.valueOf(milliseconds));
    }

    /* JADX INFO: renamed from: d */
    public final String m108204d(long time) {
        if (time == 0) {
            return "0";
        }
        String strM108203c = m108203c(time);
        while (StringsKt.m157971R(strM108203c, "0:", false, 2, null)) {
            strM108203c = strM108203c.substring(2);
            Intrinsics.m151743i(strM108203c, "substring(...)");
        }
        if (StringsKt.m157971R(strM108203c, "0", false, 2, null)) {
            strM108203c = strM108203c.substring(1);
            Intrinsics.m151743i(strM108203c, "substring(...)");
        }
        return strM108203c.length() == 0 ? "0" : strM108203c;
    }

    /* JADX INFO: renamed from: e */
    public final SimpleDateFormat m108205e() {
        return DATE_FORMAT;
    }

    /* JADX INFO: renamed from: f */
    public final Date m108206f(Preferences prefs) throws ParseException {
        Intrinsics.m151744j(prefs, "prefs");
        SBKey.INSTALL_DATE install_date = SBKey.INSTALL_DATE.f112606c;
        String strM104958u = prefs.m104958u(install_date);
        if (strM104958u == null) {
            strM104958u = m108212m();
            prefs.m104931C(install_date, strM104958u);
        }
        Date dateM108210k = m108210k(strM104958u);
        Intrinsics.m151743i(dateM108210k, "parse(...)");
        return dateM108210k;
    }

    /* JADX INFO: renamed from: g */
    public final SimpleDateFormat m108207g() {
        return TIME_FORMAT;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m108208h(Preferences prefs, FirebaseRemoteConfig remoteConfig) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        return m108200i(prefs, remoteConfig) || prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) < demoPeriodMinutes;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m108209j(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        return Intrinsics.m151739e(ExtensionsKt.m108731c(m108206f(prefs)), ExtensionsKt.m108731c(new Date()));
    }

    /* JADX INFO: renamed from: k */
    public final Date m108210k(String date) throws ParseException {
        Date date2;
        Intrinsics.m151744j(date, "date");
        try {
            date2 = DATE_FORMAT.parse(date);
        } catch (ArrayIndexOutOfBoundsException e3) {
            LoggerKt.m108355b(e3, date + " " + date.length());
            date2 = null;
        }
        if (date2 != null) {
            return date2;
        }
        Calendar calendar = Calendar.getInstance();
        List listO0 = StringsKt.m157995O0(date, new String[]{"-"}, false, 0, 6, null);
        calendar.set(5, Integer.parseInt((String) listO0.get(2)));
        calendar.set(2, Integer.parseInt((String) listO0.get(1)) - 1);
        calendar.set(1, Integer.parseInt((String) listO0.get(0)));
        return calendar.getTime();
    }

    /* JADX INFO: renamed from: l */
    public final void m108211l(Preferences prefs, int readingTimeMinutes) {
        Intrinsics.m151744j(prefs, "prefs");
        SBKey.LAST_READAING_TIME last_readaing_time = SBKey.LAST_READAING_TIME.f112613c;
        int iM104944e = prefs.m104944e(last_readaing_time, 0) + 1;
        int i3 = demoPeriodMinutes;
        if (iM104944e <= i3 && i3 <= readingTimeMinutes) {
            prefs.m104931C(SBKey.TrialUpdate.f112735c, m108212m());
        }
        prefs.m104929A(last_readaing_time, readingTimeMinutes);
    }

    /* JADX INFO: renamed from: m */
    public final String m108212m() {
        return m108201a(new Date());
    }
}
