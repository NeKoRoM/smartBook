package io.ktor.client.plugins.cache;

import com.json.C13371cr;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.DateKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\n*\u00020\u00002\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "Lio/ktor/client/plugins/cache/HttpCacheEntry;", "a", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "e", "(Lio/ktor/client/statement/HttpResponse;)Ljava/util/Map;", "Lkotlin/Function0;", "Lio/ktor/util/date/GMTDate;", "fallback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/statement/HttpResponse;Lkotlin/jvm/functions/Function0;)Lio/ktor/util/date/GMTDate;", "cacheExpires", "Lio/ktor/http/Headers;", "responseHeaders", "Lio/ktor/http/HeadersBuilder;", "requestHeaders", "Lio/ktor/client/plugins/cache/ValidateStatus;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/util/date/GMTDate;Lio/ktor/http/Headers;Lio/ktor/http/HeadersBuilder;)Lio/ktor/client/plugins/cache/ValidateStatus;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCacheEntryKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m146514a(HttpResponse httpResponse, Continuation continuation) {
        HttpCacheEntryKt$HttpCacheEntry$1 httpCacheEntryKt$HttpCacheEntry$1;
        if (continuation instanceof HttpCacheEntryKt$HttpCacheEntry$1) {
            httpCacheEntryKt$HttpCacheEntry$1 = (HttpCacheEntryKt$HttpCacheEntry$1) continuation;
            int i3 = httpCacheEntryKt$HttpCacheEntry$1.f167059n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCacheEntryKt$HttpCacheEntry$1.f167059n = i3 - Integer.MIN_VALUE;
            } else {
                httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuation);
            }
        } else {
            httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuation);
        }
        HttpCacheEntryKt$HttpCacheEntry$1 httpCacheEntryKt$HttpCacheEntry$2 = httpCacheEntryKt$HttpCacheEntry$1;
        Object objM148607a = httpCacheEntryKt$HttpCacheEntry$2.f167058m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCacheEntryKt$HttpCacheEntry$2.f167059n;
        if (i4 == 0) {
            ResultKt.m150695b(objM148607a);
            ByteReadChannel content = httpResponse.getContent();
            httpCacheEntryKt$HttpCacheEntry$2.f167057l = httpResponse;
            httpCacheEntryKt$HttpCacheEntry$2.f167059n = 1;
            objM148607a = ByteReadChannel.DefaultImpls.m148607a(content, 0L, httpCacheEntryKt$HttpCacheEntry$2, 1, null);
            if (objM148607a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpResponse = (HttpResponse) httpCacheEntryKt$HttpCacheEntry$2.f167057l;
            ResultKt.m150695b(objM148607a);
        }
        byte[] bArrM148965d = StringsKt.m148965d((ByteReadPacket) objM148607a, 0, 1, null);
        HttpResponseKt.m146803d(httpResponse);
        return new HttpCacheEntry(m146516c(httpResponse, null, 1, null), m146518e(httpResponse), httpResponse, bArrM148965d);
    }

    /* JADX INFO: renamed from: b */
    public static final GMTDate m146515b(HttpResponse httpResponse, Function0 fallback) {
        Integer numValueOf;
        Object next;
        String value;
        List listO0;
        String str;
        Intrinsics.m151744j(httpResponse, "<this>");
        Intrinsics.m151744j(fallback, "fallback");
        List listM147028a = HttpMessagePropertiesKt.m147028a(httpResponse);
        String str2 = listM147028a.contains(CacheControl.f167006a.m146476e()) ? "s-max-age" : "max-age";
        Iterator it = listM147028a.iterator();
        do {
            numValueOf = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.text.StringsKt.m157971R(((HeaderValue) next).getValue(), str2, false, 2, null));
        HeaderValue headerValue = (HeaderValue) next;
        if (headerValue != null && (value = headerValue.getValue()) != null && (listO0 = kotlin.text.StringsKt.m157995O0(value, new String[]{C14170v8.i.f104242b}, false, 0, 6, null)) != null && (str = (String) listO0.get(1)) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        }
        if (numValueOf != null) {
            return DateKt.m148203a(httpResponse.getCall().m146110f().getRequestTime(), ((long) numValueOf.intValue()) * 1000);
        }
        String str3 = httpResponse.getHeaders().get(HttpHeaders.f167841a.m147014o());
        if (str3 == null) {
            return (GMTDate) fallback.invoke();
        }
        if (Intrinsics.m151739e(str3, "0") || kotlin.text.StringsKt.m158041n0(str3)) {
            return (GMTDate) fallback.invoke();
        }
        try {
            return DateUtilsKt.m146949b(str3);
        } catch (Throwable unused) {
            return (GMTDate) fallback.invoke();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ GMTDate m146516c(HttpResponse httpResponse, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = new Function0<GMTDate>() { // from class: io.ktor.client.plugins.cache.HttpCacheEntryKt$cacheExpires$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final GMTDate invoke() {
                    return DateJvmKt.m148200c(null, 1, null);
                }
            };
        }
        return m146515b(httpResponse, function0);
    }

    /* JADX INFO: renamed from: d */
    public static final ValidateStatus m146517d(GMTDate cacheExpires, Headers responseHeaders, HeadersBuilder requestHeaders) {
        int iIntValue;
        Object obj;
        Object next;
        Integer numValueOf;
        String value;
        Integer numN;
        String value2;
        List listO0;
        String str;
        Intrinsics.m151744j(cacheExpires, "cacheExpires");
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        List listM146981b = HttpHeaderValueParserKt.m146981b(responseHeaders.get(httpHeaders.m147005f()));
        List listM146981b2 = HttpHeaderValueParserKt.m146981b(requestHeaders.m148149j(httpHeaders.m147005f()));
        if (listM146981b2.contains(CacheControl.f167006a.m146473b())) {
            return ValidateStatus.ShouldValidate;
        }
        List list = listM146981b2;
        Iterator it = list.iterator();
        do {
            iIntValue = 0;
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.text.StringsKt.m157971R(((HeaderValue) next).getValue(), "max-age=", false, 2, null));
        HeaderValue headerValue = (HeaderValue) next;
        if (headerValue == null || (value2 = headerValue.getValue()) == null || (listO0 = kotlin.text.StringsKt.m157995O0(value2, new String[]{C14170v8.i.f104242b}, false, 0, 6, null)) == null || (str = (String) listO0.get(1)) == null) {
            numValueOf = null;
        } else {
            Integer numN2 = kotlin.text.StringsKt.m157950n(str);
            numValueOf = Integer.valueOf(numN2 != null ? numN2.intValue() : 0);
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return ValidateStatus.ShouldValidate;
        }
        long timestamp = cacheExpires.getTimestamp() - DateJvmKt.m148201d();
        CacheControl cacheControl = CacheControl.f167006a;
        if (listM146981b.contains(cacheControl.m146473b())) {
            return ValidateStatus.ShouldValidate;
        }
        if (timestamp > 0) {
            return ValidateStatus.ShouldNotValidate;
        }
        if (listM146981b.contains(cacheControl.m146472a())) {
            return ValidateStatus.ShouldValidate;
        }
        for (Object obj2 : list) {
            if (kotlin.text.StringsKt.m157971R(((HeaderValue) obj2).getValue(), "max-stale=", false, 2, null)) {
                obj = obj2;
                break;
            }
        }
        HeaderValue headerValue2 = (HeaderValue) obj;
        if (headerValue2 != null && (value = headerValue2.getValue()) != null) {
            String strSubstring = value.substring(10);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (strSubstring != null && (numN = kotlin.text.StringsKt.m157950n(strSubstring)) != null) {
                iIntValue = numN.intValue();
            }
        }
        return timestamp + (((long) iIntValue) * 1000) > 0 ? ValidateStatus.ShouldWarn : ValidateStatus.ShouldValidate;
    }

    /* JADX INFO: renamed from: e */
    public static final Map m146518e(HttpResponse httpResponse) {
        Intrinsics.m151744j(httpResponse, "<this>");
        List<String> listM147035h = HttpMessagePropertiesKt.m147035h(httpResponse);
        if (listM147035h == null) {
            return MapsKt.m151206k();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers headers = httpResponse.getCall().m146109e().getHeaders();
        for (String str : listM147035h) {
            String str2 = headers.get(str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put(str, str2);
        }
        return linkedHashMap;
    }
}
