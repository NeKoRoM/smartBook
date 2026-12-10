package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0005\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0011\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"", "query", "", "startIndex", "limit", "", "decode", "Lio/ktor/http/Parameters;", "c", "(Ljava/lang/String;IIZ)Lio/ktor/http/Parameters;", "Lio/ktor/http/ParametersBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/ParametersBuilder;Ljava/lang/String;IIZ)V", "nameIndex", "equalIndex", "endIndex", "a", "(Lio/ktor/http/ParametersBuilder;Ljava/lang/String;IIIZ)V", "start", TtmlNode.END, "", "text", "e", "(IILjava/lang/CharSequence;)I", "f", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QueryKt {
    /* JADX INFO: renamed from: a */
    private static final void m147167a(ParametersBuilder parametersBuilder, String str, int i3, int i4, int i5, boolean z2) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        if (i4 == -1) {
            int iM147172f = m147172f(i3, i5, str);
            int iM147171e = m147171e(iM147172f, i5, str);
            if (iM147171e > iM147172f) {
                if (z2) {
                    strSubstring3 = CodecsKt.m146851k(str, iM147172f, iM147171e, false, null, 12, null);
                } else {
                    strSubstring3 = str.substring(iM147172f, iM147171e);
                    Intrinsics.m151743i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                parametersBuilder.mo147282d(strSubstring3, CollectionsKt.m151042n());
                return;
            }
            return;
        }
        int iM147172f2 = m147172f(i3, i4, str);
        int iM147171e2 = m147171e(iM147172f2, i4, str);
        if (iM147171e2 > iM147172f2) {
            if (z2) {
                strSubstring = CodecsKt.m146851k(str, iM147172f2, iM147171e2, false, null, 12, null);
            } else {
                strSubstring = str.substring(iM147172f2, iM147171e2);
                Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            int iM147172f3 = m147172f(i4 + 1, i5, str);
            int iM147171e3 = m147171e(iM147172f3, i5, str);
            if (z2) {
                strSubstring2 = CodecsKt.m146851k(str, iM147172f3, iM147171e3, true, null, 8, null);
            } else {
                strSubstring2 = str.substring(iM147172f3, iM147171e3);
                Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            parametersBuilder.mo147284f(strSubstring, strSubstring2);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m147168b(ParametersBuilder parametersBuilder, String str, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        int iE0 = StringsKt.m158023e0(str);
        int i7 = 0;
        if (i3 <= iE0) {
            int i8 = i3;
            int i9 = i8;
            int i10 = -1;
            int i11 = 0;
            while (i11 != i4) {
                char cCharAt = str.charAt(i8);
                if (cCharAt == '&') {
                    m147167a(parametersBuilder, str, i9, i10, i8, z2);
                    i11++;
                    i9 = i8 + 1;
                    i10 = -1;
                } else if (cCharAt == '=' && i10 == -1) {
                    i10 = i8;
                }
                if (i8 != iE0) {
                    i8++;
                } else {
                    i5 = i9;
                    i6 = i10;
                    i7 = i11;
                }
            }
            return;
        }
        i5 = i3;
        i6 = -1;
        if (i7 == i4) {
            return;
        }
        m147167a(parametersBuilder, str, i5, i6, str.length(), z2);
    }

    /* JADX INFO: renamed from: c */
    public static final Parameters m147169c(String query, int i3, int i4, boolean z2) {
        Intrinsics.m151744j(query, "query");
        if (i3 > StringsKt.m158023e0(query)) {
            return Parameters.INSTANCE.m147163a();
        }
        Parameters.Companion companion = Parameters.INSTANCE;
        ParametersBuilder parametersBuilderM147166b = ParametersKt.m147166b(0, 1, null);
        m147168b(parametersBuilderM147166b, query, i3, i4, z2);
        return parametersBuilderM147166b.build();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Parameters m147170d(String str, int i3, int i4, boolean z2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = 1000;
        }
        if ((i5 & 8) != 0) {
            z2 = true;
        }
        return m147169c(str, i3, i4, z2);
    }

    /* JADX INFO: renamed from: e */
    private static final int m147171e(int i3, int i4, CharSequence charSequence) {
        while (i4 > i3 && CharsKt.m157862c(charSequence.charAt(i4 - 1))) {
            i4--;
        }
        return i4;
    }

    /* JADX INFO: renamed from: f */
    private static final int m147172f(int i3, int i4, CharSequence charSequence) {
        while (i3 < i4 && CharsKt.m157862c(charSequence.charAt(i3))) {
            i3++;
        }
        return i3;
    }
}
