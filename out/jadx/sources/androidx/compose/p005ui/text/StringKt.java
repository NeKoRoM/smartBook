package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.intl.Locale;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.platform.AndroidStringDelegate_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000b\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"", "Landroidx/compose/ui/text/intl/Locale;", CommonUrlParts.LOCALE, "g", "(Ljava/lang/String;Landroidx/compose/ui/text/intl/Locale;)Ljava/lang/String;", "e", "a", "c", "Landroidx/compose/ui/text/intl/LocaleList;", "localeList", "h", "(Ljava/lang/String;Landroidx/compose/ui/text/intl/LocaleList;)Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/PlatformStringDelegate;", "Landroidx/compose/ui/text/PlatformStringDelegate;", "stringDelegate", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class StringKt {

    /* JADX INFO: renamed from: a */
    private static final PlatformStringDelegate f29856a = AndroidStringDelegate_androidKt.m23221a();

    /* JADX INFO: renamed from: a */
    public static final String m22305a(String str, Locale locale) {
        return f29856a.mo22199d(str, locale.getPlatformLocale());
    }

    /* JADX INFO: renamed from: b */
    public static final String m22306b(String str, LocaleList localeList) {
        return m22305a(str, localeList.isEmpty() ? Locale.INSTANCE.m23185a() : localeList.m23188f(0));
    }

    /* JADX INFO: renamed from: c */
    public static final String m22307c(String str, Locale locale) {
        return f29856a.mo22198c(str, locale.getPlatformLocale());
    }

    /* JADX INFO: renamed from: d */
    public static final String m22308d(String str, LocaleList localeList) {
        return m22307c(str, localeList.isEmpty() ? Locale.INSTANCE.m23185a() : localeList.m23188f(0));
    }

    /* JADX INFO: renamed from: e */
    public static final String m22309e(String str, Locale locale) {
        return f29856a.mo22196a(str, locale.getPlatformLocale());
    }

    /* JADX INFO: renamed from: f */
    public static final String m22310f(String str, LocaleList localeList) {
        return m22309e(str, localeList.isEmpty() ? Locale.INSTANCE.m23185a() : localeList.m23188f(0));
    }

    /* JADX INFO: renamed from: g */
    public static final String m22311g(String str, Locale locale) {
        return f29856a.mo22197b(str, locale.getPlatformLocale());
    }

    /* JADX INFO: renamed from: h */
    public static final String m22312h(String str, LocaleList localeList) {
        return m22311g(str, localeList.isEmpty() ? Locale.INSTANCE.m23185a() : localeList.m23188f(0));
    }
}
