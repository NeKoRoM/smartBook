package io.ktor.http;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\n*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0013j\b\u0012\u0004\u0012\u00020\u0003`\u00140\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a=\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0019\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00180\u0013j\b\u0012\u0004\u0012\u00020\u0018`\u00140\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u001f\u001a\u001b\u0010!\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"", "text", "", "Lio/ktor/http/HeaderValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/util/List;", "", "parametersOnly", "c", "(Ljava/lang/String;Z)Ljava/util/List;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Lazy;", "j", "(Lkotlin/Lazy;)Ljava/util/List;", "", "start", TtmlNode.END, "i", "(Ljava/lang/String;II)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "items", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/Lazy;Z)I", "Lio/ktor/http/HeaderValueParam;", "parameters", "e", "(Ljava/lang/String;ILkotlin/Lazy;)I", "value", "Lkotlin/Pair;", "g", "(Ljava/lang/String;I)Lkotlin/Pair;", "h", "a", "(Ljava/lang/String;I)Z", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpHeaderValueParserKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m146980a(String str, int i3) {
        int i4 = i3 + 1;
        while (i4 < str.length() && str.charAt(i4) == ' ') {
            i4++;
        }
        return i4 == str.length() || str.charAt(i4) == ';';
    }

    /* JADX INFO: renamed from: b */
    public static final List m146981b(String str) {
        return m146982c(str, false);
    }

    /* JADX INFO: renamed from: c */
    public static final List m146982c(String str, boolean z2) {
        if (str == null) {
            return CollectionsKt.m151042n();
        }
        Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ArrayList<HeaderValue>>() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseHeaderValue$items$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ArrayList invoke() {
                return new ArrayList();
            }
        });
        int iM146983d = 0;
        while (iM146983d <= StringsKt.m158023e0(str)) {
            iM146983d = m146983d(str, iM146983d, lazyA, z2);
        }
        return m146989j(lazyA);
    }

    /* JADX INFO: renamed from: d */
    private static final int m146983d(String str, int i3, Lazy lazy, boolean z2) {
        Lazy lazyA = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ArrayList<HeaderValueParam>>() { // from class: io.ktor.http.HttpHeaderValueParserKt$parseHeaderValueItem$parameters$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ArrayList invoke() {
                return new ArrayList();
            }
        });
        Integer numValueOf = z2 ? Integer.valueOf(i3) : null;
        int iM146984e = i3;
        while (iM146984e <= StringsKt.m158023e0(str)) {
            char cCharAt = str.charAt(iM146984e);
            if (cCharAt == ',') {
                ((ArrayList) lazy.getValue()).add(new HeaderValue(m146988i(str, i3, numValueOf != null ? numValueOf.intValue() : iM146984e), m146989j(lazyA)));
                return iM146984e + 1;
            }
            if (cCharAt == ';') {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(iM146984e);
                }
                iM146984e = m146984e(str, iM146984e + 1, lazyA);
            } else {
                iM146984e = z2 ? m146984e(str, iM146984e, lazyA) : iM146984e + 1;
            }
        }
        ((ArrayList) lazy.getValue()).add(new HeaderValue(m146988i(str, i3, numValueOf != null ? numValueOf.intValue() : iM146984e), m146989j(lazyA)));
        return iM146984e;
    }

    /* JADX INFO: renamed from: e */
    private static final int m146984e(String str, int i3, Lazy lazy) {
        int i4 = i3;
        while (i4 <= StringsKt.m158023e0(str)) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '=') {
                Pair pairM146986g = m146986g(str, i4 + 1);
                int iIntValue = ((Number) pairM146986g.getFirst()).intValue();
                m146985f(lazy, str, i3, i4, (String) pairM146986g.getSecond());
                return iIntValue;
            }
            if (cCharAt == ';' || cCharAt == ',') {
                m146985f(lazy, str, i3, i4, "");
                return i4;
            }
            i4++;
        }
        m146985f(lazy, str, i3, i4, "");
        return i4;
    }

    /* JADX INFO: renamed from: f */
    private static final void m146985f(Lazy lazy, String str, int i3, int i4, String str2) {
        String strM146988i = m146988i(str, i3, i4);
        if (strM146988i.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new HeaderValueParam(strM146988i, str2));
    }

    /* JADX INFO: renamed from: g */
    private static final Pair m146986g(String str, int i3) {
        if (str.length() == i3) {
            return TuplesKt.m150704a(Integer.valueOf(i3), "");
        }
        if (str.charAt(i3) == '\"') {
            return m146987h(str, i3 + 1);
        }
        int i4 = i3;
        while (i4 <= StringsKt.m158023e0(str)) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == ';' || cCharAt == ',') {
                return TuplesKt.m150704a(Integer.valueOf(i4), m146988i(str, i3, i4));
            }
            i4++;
        }
        return TuplesKt.m150704a(Integer.valueOf(i4), m146988i(str, i3, i4));
    }

    /* JADX INFO: renamed from: h */
    private static final Pair m146987h(String str, int i3) {
        StringBuilder sb = new StringBuilder();
        while (i3 <= StringsKt.m158023e0(str)) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\"' && m146980a(str, i3)) {
                Integer numValueOf = Integer.valueOf(i3 + 1);
                String string = sb.toString();
                Intrinsics.m151743i(string, "builder.toString()");
                return TuplesKt.m150704a(numValueOf, string);
            }
            if (cCharAt != '\\' || i3 >= StringsKt.m158023e0(str) - 2) {
                sb.append(cCharAt);
                i3++;
            } else {
                sb.append(str.charAt(i3 + 1));
                i3 += 2;
            }
        }
        Integer numValueOf2 = Integer.valueOf(i3);
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "builder.toString()");
        return TuplesKt.m150704a(numValueOf2, '\"' + string2);
    }

    /* JADX INFO: renamed from: i */
    private static final String m146988i(String str, int i3, int i4) {
        String strSubstring = str.substring(i3, i4);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return StringsKt.m158044o1(strSubstring).toString();
    }

    /* JADX INFO: renamed from: j */
    private static final List m146989j(Lazy lazy) {
        return lazy.isInitialized() ? (List) lazy.getValue() : CollectionsKt.m151042n();
    }
}
