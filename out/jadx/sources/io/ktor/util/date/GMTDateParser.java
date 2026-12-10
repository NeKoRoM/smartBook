package io.ktor.util.date;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/util/date/GMTDateParser;", "", "", "pattern", "<init>", "(Ljava/lang/String;)V", "Lio/ktor/util/date/GMTDateBuilder;", "", "type", "chunk", "", "a", "(Lio/ktor/util/date/GMTDateBuilder;CLjava/lang/String;)V", "dateString", "Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/util/date/GMTDate;", "Ljava/lang/String;", "Companion", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class GMTDateParser {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String pattern;

    public GMTDateParser(String pattern) {
        Intrinsics.m151744j(pattern, "pattern");
        this.pattern = pattern;
        if (pattern.length() <= 0) {
            throw new IllegalStateException("Date parser pattern shouldn't be empty.");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m148214a(GMTDateBuilder gMTDateBuilder, char c3, String str) {
        if (c3 == 's') {
            gMTDateBuilder.m148212g(Integer.valueOf(Integer.parseInt(str)));
            return;
        }
        if (c3 == 'm') {
            gMTDateBuilder.m148210e(Integer.valueOf(Integer.parseInt(str)));
            return;
        }
        if (c3 == 'h') {
            gMTDateBuilder.m148209d(Integer.valueOf(Integer.parseInt(str)));
            return;
        }
        if (c3 == 'd') {
            gMTDateBuilder.m148208c(Integer.valueOf(Integer.parseInt(str)));
            return;
        }
        if (c3 == 'M') {
            gMTDateBuilder.m148211f(Month.INSTANCE.m148219b(str));
            return;
        }
        if (c3 == 'Y') {
            gMTDateBuilder.m148213h(Integer.valueOf(Integer.parseInt(str)));
            return;
        }
        if (c3 == 'z') {
            if (!Intrinsics.m151739e(str, "GMT")) {
                throw new IllegalStateException("Check failed.");
            }
        } else if (c3 != '*') {
            for (int i3 = 0; i3 < str.length(); i3++) {
                if (str.charAt(i3) != c3) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final GMTDate m148215b(String dateString) {
        Intrinsics.m151744j(dateString, "dateString");
        GMTDateBuilder gMTDateBuilder = new GMTDateBuilder();
        char cCharAt = this.pattern.charAt(0);
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i3 < this.pattern.length()) {
            try {
                if (this.pattern.charAt(i3) == cCharAt) {
                    i3++;
                } else {
                    int i6 = (i4 + i3) - i5;
                    String strSubstring = dateString.substring(i4, i6);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    m148214a(gMTDateBuilder, cCharAt, strSubstring);
                    try {
                        cCharAt = this.pattern.charAt(i3);
                        i5 = i3;
                        i3++;
                        i4 = i6;
                    } catch (Throwable unused) {
                        i4 = i6;
                        throw new InvalidDateStringException(dateString, i4, this.pattern);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i4 < dateString.length()) {
            String strSubstring2 = dateString.substring(i4);
            Intrinsics.m151743i(strSubstring2, "this as java.lang.String).substring(startIndex)");
            m148214a(gMTDateBuilder, cCharAt, strSubstring2);
        }
        return gMTDateBuilder.m148206a();
    }
}
