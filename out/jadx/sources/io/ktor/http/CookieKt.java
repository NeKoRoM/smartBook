package io.ktor.http;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.Base64Kt;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0015\u001a\u00020\u0005*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006!"}, m150671d2 = {"", "cookiesHeader", "Lio/ktor/http/Cookie;", "e", "(Ljava/lang/String;)Lio/ktor/http/Cookie;", "", "skipEscaped", "", "c", "(Ljava/lang/String;Z)Ljava/util/Map;", "cookie", "f", "(Lio/ktor/http/Cookie;)Ljava/lang/String;", "value", "Lio/ktor/http/CookieEncoding;", "encoding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lio/ktor/http/CookieEncoding;)Ljava/lang/String;", "encodedValue", "a", "", "g", "(C)Z", "", "h", "(Ljava/lang/String;)I", "", "Ljava/util/Set;", "loweredPartNames", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "clientCookieHeaderPattern", "cookieCharsShouldBeEscaped", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CookieKt {

    /* JADX INFO: renamed from: a */
    private static final Set f167742a = SetsKt.m151246i("max-age", "expires", C14170v8.i.f104218D, "path", "secure", "httponly", "$x-enc");

    /* JADX INFO: renamed from: b */
    private static final Regex f167743b = new Regex("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");

    /* JADX INFO: renamed from: c */
    private static final Set f167744c = SetsKt.m151246i(';', ',', '\"');

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f167745a;

        static {
            int[] iArr = new int[CookieEncoding.values().length];
            try {
                iArr[CookieEncoding.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CookieEncoding.DQUOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CookieEncoding.BASE64_ENCODING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CookieEncoding.URI_ENCODING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f167745a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m146913a(String encodedValue, CookieEncoding encoding) {
        Intrinsics.m151744j(encodedValue, "encodedValue");
        Intrinsics.m151744j(encoding, "encoding");
        int i3 = WhenMappings.f167745a[encoding.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return (StringsKt.m157971R(StringsKt.m158052s1(encodedValue).toString(), "\"", false, 2, null) && StringsKt.m157980z(StringsKt.m158048q1(encodedValue).toString(), "\"", false, 2, null)) ? StringsKt.m157987G0(StringsKt.m158044o1(encodedValue).toString(), "\"") : encodedValue;
        }
        if (i3 == 3) {
            return Base64Kt.m148052d(encodedValue);
        }
        if (i3 == 4) {
            return CodecsKt.m146851k(encodedValue, 0, 0, true, null, 11, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static final String m146914b(String value, CookieEncoding encoding) {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(encoding, "encoding");
        int i3 = WhenMappings.f167745a[encoding.ordinal()];
        int i4 = 0;
        if (i3 == 1) {
            while (i4 < value.length()) {
                if (m146919g(value.charAt(i4))) {
                    throw new IllegalArgumentException("The cookie value contains characters that cannot be encoded in RAW format.  Consider URL_ENCODING mode");
                }
                i4++;
            }
            return value;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return Base64Kt.m148054f(value);
            }
            if (i3 == 4) {
                return CodecsKt.m146852l(value, true);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (StringsKt.m158005V(value, '\"', false, 2, null)) {
            throw new IllegalArgumentException("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
        }
        while (i4 < value.length()) {
            if (m146919g(value.charAt(i4))) {
                return '\"' + value + '\"';
            }
            i4++;
        }
        return value;
    }

    /* JADX INFO: renamed from: c */
    public static final Map m146915c(String cookiesHeader, final boolean z2) {
        Intrinsics.m151744j(cookiesHeader, "cookiesHeader");
        return MapsKt.m151202C(SequencesKt.m157796D(SequencesKt.m157815r(SequencesKt.m157796D(Regex.m157906f(f167743b, cookiesHeader, 0, 2, null), new Function1<MatchResult, Pair<? extends String, ? extends String>>() { // from class: io.ktor.http.CookieKt$parseClientCookiesHeader$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pair invoke(MatchResult it) {
                String value;
                String value2;
                Intrinsics.m151744j(it, "it");
                MatchGroup matchGroup = it.getGroups().get(2);
                String str = "";
                if (matchGroup == null || (value = matchGroup.getValue()) == null) {
                    value = "";
                }
                MatchGroup matchGroup2 = it.getGroups().get(4);
                if (matchGroup2 != null && (value2 = matchGroup2.getValue()) != null) {
                    str = value2;
                }
                return TuplesKt.m150704a(value, str);
            }
        }), new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: io.ktor.http.CookieKt$parseClientCookiesHeader$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:6:0x001a  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Pair it) {
                boolean z3;
                Intrinsics.m151744j(it, "it");
                if (z2) {
                    z3 = StringsKt.m157971R((String) it.m150681e(), "$", false, 2, null) ? false : true;
                }
                return Boolean.valueOf(z3);
            }
        }), new Function1<Pair<? extends String, ? extends String>, Pair<? extends String, ? extends String>>() { // from class: io.ktor.http.CookieKt$parseClientCookiesHeader$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pair invoke(Pair cookie) {
                Intrinsics.m151744j(cookie, "cookie");
                return (StringsKt.m157971R((String) cookie.m150682f(), "\"", false, 2, null) && StringsKt.m157980z((String) cookie.m150682f(), "\"", false, 2, null)) ? Pair.m150677d(cookie, null, StringsKt.m157987G0((String) cookie.m150682f(), "\""), 1, null) : cookie;
            }
        }));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Map m146916d(String str, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return m146915c(str, z2);
    }

    /* JADX INFO: renamed from: e */
    public static final Cookie m146917e(String cookiesHeader) {
        CookieEncoding cookieEncodingValueOf;
        Intrinsics.m151744j(cookiesHeader, "cookiesHeader");
        Map mapM146915c = m146915c(cookiesHeader, false);
        for (Map.Entry entry : mapM146915c.entrySet()) {
            if (!StringsKt.m157971R((String) entry.getKey(), "$", false, 2, null)) {
                String str = (String) mapM146915c.get("$x-enc");
                if (str == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str)) == null) {
                    cookieEncodingValueOf = CookieEncoding.RAW;
                }
                CookieEncoding cookieEncoding = cookieEncodingValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapM146915c.size()));
                for (Map.Entry entry2 : mapM146915c.entrySet()) {
                    linkedHashMap.put(TextKt.m148170c((String) entry2.getKey()), entry2.getValue());
                }
                String str2 = (String) entry.getKey();
                String strM146913a = m146913a((String) entry.getValue(), cookieEncoding);
                String str3 = (String) linkedHashMap.get("max-age");
                int iM146920h = str3 != null ? m146920h(str3) : 0;
                String str4 = (String) linkedHashMap.get("expires");
                GMTDate gMTDateM146948a = str4 != null ? DateUtilsKt.m146948a(str4) : null;
                String str5 = (String) linkedHashMap.get(C14170v8.i.f104218D);
                String str6 = (String) linkedHashMap.get("path");
                boolean zContainsKey = linkedHashMap.containsKey("secure");
                boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry3 : mapM146915c.entrySet()) {
                    String str7 = (String) entry3.getKey();
                    if (!f167742a.contains(TextKt.m148170c(str7)) && !Intrinsics.m151739e(str7, entry.getKey())) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                return new Cookie(str2, strM146913a, cookieEncoding, iM146920h, gMTDateM146948a, str5, str6, zContainsKey, zContainsKey2, linkedHashMap2);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public static final String m146918f(Cookie cookie) {
        Intrinsics.m151744j(cookie, "cookie");
        return cookie.getName() + C13832nb.f102278T + m146914b(cookie.getValue(), cookie.getEncoding());
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m146919g(char c3) {
        return CharsKt.m157862c(c3) || Intrinsics.m151746l(c3, 32) < 0 || f167744c.contains(Character.valueOf(c3));
    }

    /* JADX INFO: renamed from: h */
    private static final int m146920h(String str) {
        return (int) kotlin.ranges.RangesKt.m151914o(Long.parseLong(str), 0L, 2147483647L);
    }
}
