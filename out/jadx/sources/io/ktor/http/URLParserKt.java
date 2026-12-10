package io.ktor.http;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import io.ktor.util.CharsetKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a3\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0011\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000e\u001a+\u0010\u0012\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0014\" \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lio/ktor/http/URLBuilder;", "", "urlString", "j", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;)Lio/ktor/http/URLBuilder;", CampaignEx.JSON_KEY_AD_K, "", "startIndex", "endIndex", "slashCount", "", "f", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;III)V", "h", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;II)V", "i", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;II)I", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(Ljava/lang/String;II)I", "", "char", "a", "(Ljava/lang/String;IIC)I", "e", "", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "ROOT_PATH", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class URLParserKt {

    /* JADX INFO: renamed from: a */
    private static final List f168007a = CollectionsKt.m151033e("");

    /* JADX INFO: renamed from: a */
    private static final int m147222a(String str, int i3, int i4, char c3) {
        int i5 = 0;
        while (true) {
            int i6 = i3 + i5;
            if (i6 >= i4 || str.charAt(i6) != c3) {
                break;
            }
            i5++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: b */
    private static final void m147223b(URLBuilder uRLBuilder, String str, int i3, int i4) {
        Integer numValueOf = Integer.valueOf(m147226e(str, i3, i4));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i4;
        String strSubstring = str.substring(i3, iIntValue);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        uRLBuilder.m147205w(strSubstring);
        int i5 = iIntValue + 1;
        if (i5 >= i4) {
            uRLBuilder.m147206x(0);
            return;
        }
        String strSubstring2 = str.substring(i5, i4);
        Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        uRLBuilder.m147206x(Integer.parseInt(strSubstring2));
    }

    /* JADX INFO: renamed from: c */
    private static final int m147224c(String str, int i3, int i4) {
        int i5;
        int i6;
        char cCharAt = str.charAt(i3);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i5 = i3;
            i6 = i5;
        } else {
            i5 = i3;
            i6 = -1;
        }
        while (i5 < i4) {
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 == ':') {
                if (i6 == -1) {
                    return i5 - i3;
                }
                throw new IllegalArgumentException("Illegal character in scheme at position " + i6);
            }
            if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                break;
            }
            if (i6 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                i6 = i5;
            }
            i5++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static final List m147225d() {
        return f168007a;
    }

    /* JADX INFO: renamed from: e */
    private static final int m147226e(String str, int i3, int i4) {
        boolean z2 = false;
        while (i3 < i4) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '[') {
                z2 = true;
            } else if (cCharAt == ']') {
                z2 = false;
            } else if (cCharAt == ':' && !z2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static final void m147227f(URLBuilder uRLBuilder, String str, int i3, int i4, int i5) {
        if (i5 != 2) {
            if (i5 != 3) {
                throw new IllegalArgumentException("Invalid file url: " + str);
            }
            uRLBuilder.m147205w("");
            StringBuilder sb = new StringBuilder();
            sb.append('/');
            String strSubstring = str.substring(i3, i4);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            URLBuilderKt.m147220k(uRLBuilder, sb.toString());
            return;
        }
        int iJ0 = StringsKt.m158033j0(str, '/', i3, false, 4, null);
        if (iJ0 == -1 || iJ0 == i4) {
            String strSubstring2 = str.substring(i3, i4);
            Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            uRLBuilder.m147205w(strSubstring2);
        } else {
            String strSubstring3 = str.substring(i3, iJ0);
            Intrinsics.m151743i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            uRLBuilder.m147205w(strSubstring3);
            String strSubstring4 = str.substring(iJ0, i4);
            Intrinsics.m151743i(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
            URLBuilderKt.m147220k(uRLBuilder, strSubstring4);
        }
    }

    /* JADX INFO: renamed from: g */
    private static final void m147228g(URLBuilder uRLBuilder, String str, int i3, int i4) {
        if (i3 >= i4 || str.charAt(i3) != '#') {
            return;
        }
        String strSubstring = str.substring(i3 + 1, i4);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        uRLBuilder.m147200r(strSubstring);
    }

    /* JADX INFO: renamed from: h */
    private static final void m147229h(URLBuilder uRLBuilder, String str, int i3, int i4) {
        int iK0 = StringsKt.m158035k0(str, "@", i3, false, 4, null);
        if (iK0 == -1) {
            throw new IllegalArgumentException("Invalid mailto url: " + str + ", it should contain '@'.");
        }
        String strSubstring = str.substring(i3, iK0);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        uRLBuilder.m147183A(CodecsKt.m146849i(strSubstring, 0, 0, null, 7, null));
        String strSubstring2 = str.substring(iK0 + 1, i4);
        Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        uRLBuilder.m147205w(strSubstring2);
    }

    /* JADX INFO: renamed from: i */
    private static final int m147230i(final URLBuilder uRLBuilder, String str, int i3, int i4) {
        int i5 = i3 + 1;
        if (i5 == i4) {
            uRLBuilder.m147208z(true);
            return i4;
        }
        Integer numValueOf = Integer.valueOf(StringsKt.m158033j0(str, '#', i5, false, 4, null));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i4 = numValueOf.intValue();
        }
        String strSubstring = str.substring(i5, i4);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        QueryKt.m147170d(strSubstring, 0, 0, false, 6, null).mo146953d(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.http.URLParserKt$parseQuery$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m147233b(String key, List values) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(values, "values");
                uRLBuilder.getEncodedParameters().mo147282d(key, values);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m147233b((String) obj, (List) obj2);
                return Unit.f175455a;
            }
        });
        return i4;
    }

    /* JADX INFO: renamed from: j */
    public static final URLBuilder m147231j(URLBuilder uRLBuilder, String urlString) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(urlString, "urlString");
        if (StringsKt.m158041n0(urlString)) {
            return uRLBuilder;
        }
        try {
            return m147232k(uRLBuilder, urlString);
        } catch (Throwable th) {
            throw new URLParserException(urlString, th);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final URLBuilder m147232k(URLBuilder uRLBuilder, String urlString) {
        int i3;
        int i4;
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(urlString, "urlString");
        int length = urlString.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (!CharsKt.m157862c(urlString.charAt(i5))) {
                break;
            }
            i5++;
        }
        int length2 = urlString.length() - 1;
        if (length2 < 0) {
            i3 = -1;
            break;
        }
        while (true) {
            int i6 = length2 - 1;
            if (!CharsKt.m157862c(urlString.charAt(length2))) {
                i3 = length2;
                break;
            }
            if (i6 < 0) {
                i3 = -1;
                break;
            }
            length2 = i6;
        }
        int i7 = i3 + 1;
        int iM147224c = m147224c(urlString, i5, i7);
        if (iM147224c > 0) {
            String strSubstring = urlString.substring(i5, i5 + iM147224c);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            uRLBuilder.m147207y(URLProtocol.INSTANCE.m147240a(strSubstring));
            i5 += iM147224c + 1;
        }
        int iM147222a = m147222a(urlString, i5, i7, '/');
        int iIntValue = i5 + iM147222a;
        if (Intrinsics.m151739e(uRLBuilder.getProtocol().getName(), C14170v8.h.f104164b)) {
            m147227f(uRLBuilder, urlString, iIntValue, i7, iM147222a);
            return uRLBuilder;
        }
        if (Intrinsics.m151739e(uRLBuilder.getProtocol().getName(), "mailto")) {
            if (iM147222a != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m147229h(uRLBuilder, urlString, iIntValue, i7);
            return uRLBuilder;
        }
        if (iM147222a >= 2) {
            int i8 = iIntValue;
            while (true) {
                i4 = i8;
                Integer numValueOf = Integer.valueOf(StringsKt.m158039m0(urlString, CharsetKt.m148077b("@/\\?#"), i8, false, 4, null));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i7;
                if (iIntValue >= i7 || urlString.charAt(iIntValue) != '@') {
                    break;
                }
                int iM147226e = m147226e(urlString, i4, iIntValue);
                if (iM147226e != -1) {
                    String strSubstring2 = urlString.substring(i4, iM147226e);
                    Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    uRLBuilder.m147204v(strSubstring2);
                    String strSubstring3 = urlString.substring(iM147226e + 1, iIntValue);
                    Intrinsics.m151743i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    uRLBuilder.m147202t(strSubstring3);
                } else {
                    String strSubstring4 = urlString.substring(i4, iIntValue);
                    Intrinsics.m151743i(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    uRLBuilder.m147204v(strSubstring4);
                }
                i8 = iIntValue + 1;
            }
            m147223b(uRLBuilder, urlString, i4, iIntValue);
        }
        int iM147230i = iIntValue;
        if (iM147230i >= i7) {
            uRLBuilder.m147203u(urlString.charAt(i3) == '/' ? f168007a : CollectionsKt.m151042n());
            return uRLBuilder;
        }
        uRLBuilder.m147203u(iM147222a == 0 ? CollectionsKt.m151134n0(uRLBuilder.getEncodedPathSegments(), 1) : CollectionsKt.m151042n());
        Integer numValueOf2 = Integer.valueOf(StringsKt.m158039m0(urlString, CharsetKt.m148077b("?#"), iM147230i, false, 4, null));
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : i7;
        if (iIntValue2 > iM147230i) {
            String strSubstring5 = urlString.substring(iM147230i, iIntValue2);
            Intrinsics.m151743i(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
            uRLBuilder.m147203u(CollectionsKt.m151106T0((uRLBuilder.getEncodedPathSegments().size() == 1 && ((CharSequence) CollectionsKt.m151148u0(uRLBuilder.getEncodedPathSegments())).length() == 0) ? CollectionsKt.m151042n() : uRLBuilder.getEncodedPathSegments(), CollectionsKt.m151106T0(iM147222a == 1 ? f168007a : CollectionsKt.m151042n(), Intrinsics.m151739e(strSubstring5, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) ? f168007a : StringsKt.m157994N0(strSubstring5, new char[]{'/'}, false, 0, 6, null))));
            iM147230i = iIntValue2;
        }
        if (iM147230i < i7 && urlString.charAt(iM147230i) == '?') {
            iM147230i = m147230i(uRLBuilder, urlString, iM147230i, i7);
        }
        m147228g(uRLBuilder, urlString, iM147230i, i7);
        return uRLBuilder;
    }
}
