package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b*\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b*\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000e\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b*\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000e\u001a\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/http/HttpMessageBuilder;", "Lio/ktor/http/ContentType;", "e", "(Lio/ktor/http/HttpMessageBuilder;)Lio/ktor/http/ContentType;", "Lio/ktor/http/HttpMessage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/http/HttpMessage;)Lio/ktor/http/ContentType;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/HttpMessage;)Ljava/nio/charset/Charset;", "", "", "h", "(Lio/ktor/http/HttpMessage;)Ljava/util/List;", "", "c", "(Lio/ktor/http/HttpMessage;)Ljava/lang/Long;", "Lio/ktor/http/Cookie;", "f", "Lio/ktor/http/HeaderValue;", "a", "g", "(Ljava/lang/String;)Ljava/util/List;", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpMessagePropertiesKt {
    /* JADX INFO: renamed from: a */
    public static final List m147028a(HttpMessage httpMessage) {
        List listM146981b;
        Intrinsics.m151744j(httpMessage, "<this>");
        String str = httpMessage.getHeaders().get(HttpHeaders.f167841a.m147005f());
        return (str == null || (listM146981b = HttpHeaderValueParserKt.m146981b(str)) == null) ? CollectionsKt.m151042n() : listM146981b;
    }

    /* JADX INFO: renamed from: b */
    public static final Charset m147029b(HttpMessage httpMessage) {
        Intrinsics.m151744j(httpMessage, "<this>");
        ContentType contentTypeM147031d = m147031d(httpMessage);
        if (contentTypeM147031d != null) {
            return ContentTypesKt.m146876a(contentTypeM147031d);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Long m147030c(HttpMessage httpMessage) {
        Intrinsics.m151744j(httpMessage, "<this>");
        String str = httpMessage.getHeaders().get(HttpHeaders.f167841a.m147009j());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final ContentType m147031d(HttpMessage httpMessage) {
        Intrinsics.m151744j(httpMessage, "<this>");
        String str = httpMessage.getHeaders().get(HttpHeaders.f167841a.m147010k());
        if (str != null) {
            return ContentType.INSTANCE.m146874b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final ContentType m147032e(HttpMessageBuilder httpMessageBuilder) {
        Intrinsics.m151744j(httpMessageBuilder, "<this>");
        String strM148149j = httpMessageBuilder.getHeaders().m148149j(HttpHeaders.f167841a.m147010k());
        if (strM148149j != null) {
            return ContentType.INSTANCE.m146874b(strM148149j);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final List m147033f(HttpMessage httpMessage) {
        Intrinsics.m151744j(httpMessage, "<this>");
        List listMo146950a = httpMessage.getHeaders().mo146950a(HttpHeaders.f167841a.m146993B());
        if (listMo146950a == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo146950a.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, m147034g((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(CookieKt.m146917e((String) it2.next()));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g */
    public static final List m147034g(String str) {
        int i3;
        Intrinsics.m151744j(str, "<this>");
        int iJ0 = StringsKt.m158033j0(str, ',', 0, false, 6, null);
        if (iJ0 == -1) {
            return CollectionsKt.m151033e(str);
        }
        ArrayList arrayList = new ArrayList();
        int iJ1 = StringsKt.m158033j0(str, C13832nb.f102278T, iJ0, false, 4, null);
        int iJ2 = StringsKt.m158033j0(str, ';', iJ0, false, 4, null);
        int i4 = 0;
        while (i4 < str.length() && iJ0 > 0) {
            if (iJ1 < iJ0) {
                iJ1 = StringsKt.m158033j0(str, C13832nb.f102278T, iJ0, false, 4, null);
            }
            int iJ3 = StringsKt.m158033j0(str, ',', iJ0 + 1, false, 4, null);
            while (true) {
                i3 = iJ0;
                iJ0 = iJ3;
                if (iJ0 < 0 || iJ0 >= iJ1) {
                    break;
                }
                iJ3 = StringsKt.m158033j0(str, ',', iJ0 + 1, false, 4, null);
            }
            if (iJ2 < i3) {
                iJ2 = StringsKt.m158033j0(str, ';', i3, false, 4, null);
            }
            if (iJ1 < 0) {
                String strSubstring = str.substring(i4);
                Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                arrayList.add(strSubstring);
                return arrayList;
            }
            if (iJ2 == -1 || iJ2 > iJ1) {
                String strSubstring2 = str.substring(i4, i3);
                Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                i4 = i3 + 1;
            }
        }
        if (i4 < str.length()) {
            String strSubstring3 = str.substring(i4);
            Intrinsics.m151743i(strSubstring3, "this as java.lang.String).substring(startIndex)");
            arrayList.add(strSubstring3);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final List m147035h(HttpMessage httpMessage) {
        List listO0;
        Intrinsics.m151744j(httpMessage, "<this>");
        String str = httpMessage.getHeaders().get(HttpHeaders.f167841a.m146998G());
        if (str == null || (listO0 = StringsKt.m157995O0(str, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) {
            return null;
        }
        List list = listO0;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m158044o1((String) it.next()).toString());
        }
        return arrayList;
    }
}
