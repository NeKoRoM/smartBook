package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "ch", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(C)C", "Lio/ktor/util/CaseInsensitiveString;", "a", "(Ljava/lang/String;)Lio/ktor/util/CaseInsensitiveString;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TextKt {
    /* JADX INFO: renamed from: a */
    public static final CaseInsensitiveString m148168a(String str) {
        Intrinsics.m151744j(str, "<this>");
        return new CaseInsensitiveString(str);
    }

    /* JADX INFO: renamed from: b */
    private static final char m148169b(char c3) {
        if ('A' > c3 || c3 >= '[') {
            return (c3 < 0 || c3 >= 128) ? Character.toLowerCase(c3) : c3;
        }
        return (char) (c3 + ' ');
    }

    /* JADX INFO: renamed from: c */
    public static final String m148170c(String str) {
        Intrinsics.m151744j(str, "<this>");
        int length = str.length();
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            char cCharAt = str.charAt(i3);
            if (m148169b(cCharAt) != cCharAt) {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append((CharSequence) str, 0, i3);
        int iE0 = StringsKt.m158023e0(str);
        if (i3 <= iE0) {
            while (true) {
                sb.append(m148169b(str.charAt(i3)));
                if (i3 == iE0) {
                    break;
                }
                i3++;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
