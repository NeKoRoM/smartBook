package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0002\u001a\u001f\u0010\f\u001a\u00020\u000b*\u00020\u00002\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Z", "c", "e", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", "", "f", "(Ljava/lang/String;Ljava/lang/StringBuilder;)V", "", "", "a", "Ljava/util/Set;", "HeaderFieldValueSeparators", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HeaderValueWithParametersKt {

    /* JADX INFO: renamed from: a */
    private static final Set f167784a = SetsKt.m151246i('(', ')', '<', '>', '@', ',', ';', ':', '\\', '\"', '/', '[', ']', '?', Character.valueOf(C13832nb.f102278T), '{', '}', ' ', '\t', '\n', '\r');

    /* JADX INFO: renamed from: b */
    public static final String m146968b(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m146970d(str) ? m146971e(str) : str;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m146969c(String str) {
        if (str.length() < 2 || StringsKt.m158079x1(str) != '\"' || StringsKt.m158065A1(str) != '\"') {
            return false;
        }
        int i3 = 1;
        do {
            int iJ0 = StringsKt.m158033j0(str, '\"', i3, false, 4, null);
            if (iJ0 == StringsKt.m158023e0(str)) {
                break;
            }
            int i4 = 0;
            for (int i5 = iJ0 - 1; str.charAt(i5) == '\\'; i5--) {
                i4++;
            }
            if (i4 % 2 == 0) {
                return false;
            }
            i3 = iJ0 + 1;
        } while (i3 < str.length());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m146970d(String str) {
        if (str.length() == 0) {
            return true;
        }
        if (m146969c(str)) {
            return false;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (f167784a.contains(Character.valueOf(str.charAt(i3)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final String m146971e(String str) {
        Intrinsics.m151744j(str, "<this>");
        StringBuilder sb = new StringBuilder();
        m146972f(str, sb);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: f */
    private static final void m146972f(String str, StringBuilder sb) {
        sb.append("\"");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append("\"");
    }
}
