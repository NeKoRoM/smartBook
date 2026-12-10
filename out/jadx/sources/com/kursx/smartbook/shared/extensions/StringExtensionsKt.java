package com.kursx.smartbook.shared.extensions;

import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a%\u0010\t\u001a\u00020\b*\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\u00020\b*\u00020\u00002\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0006\"\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", "f", "(Ljava/lang/String;)Ljava/lang/String;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "", "endings", "", "c", "(Ljava/lang/String;[Ljava/lang/String;)Z", "Lcom/kursx/smartbook/common/FileExtension;", "extensions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;[Lcom/kursx/smartbook/common/FileExtension;)Z", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StringExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final String m108762a(String str) {
        Intrinsics.m151744j(str, "<this>");
        return StringsKt.m157963J(str, "'", "''", false, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m108763b(String str, FileExtension... extensions) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(extensions, "extensions");
        for (FileExtension fileExtension : extensions) {
            if (StringsKt.m157979y(str, fileExtension.getValue(), true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m108764c(String str, String... endings) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(endings, "endings");
        for (String str2 : endings) {
            if (StringsKt.m157979y(str, str2, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final String m108765d(String str) {
        Intrinsics.m151744j(str, "<this>");
        Locale locale = Locale.getDefault();
        Intrinsics.m151743i(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: e */
    public static final String m108766e(String str) {
        Intrinsics.m151744j(str, "<this>");
        return StringExtensions_androidKt.m101055b(str);
    }

    /* JADX INFO: renamed from: f */
    public static final String m108767f(String str) {
        Intrinsics.m151744j(str, "<this>");
        if (str.length() <= 1) {
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String strSubstring = str.substring(0, 1);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.m151743i(locale2, "getDefault(...)");
        String upperCase2 = strSubstring.toUpperCase(locale2);
        Intrinsics.m151743i(upperCase2, "toUpperCase(...)");
        String strSubstring2 = str.substring(1);
        Intrinsics.m151743i(strSubstring2, "substring(...)");
        return upperCase2 + strSubstring2;
    }
}
