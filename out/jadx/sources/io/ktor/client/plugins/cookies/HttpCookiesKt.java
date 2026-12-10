package io.ktor.client.plugins.cookies;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"", "Lio/ktor/http/Cookie;", "cookies", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)Ljava/lang/String;", "Lio/ktor/client/HttpClient;", "Lio/ktor/http/Url;", "url", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/HttpClient;Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urlString", "c", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCookiesKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m146601b(HttpClient httpClient, Url url, Continuation continuation) {
        HttpCookiesKt$cookies$1 httpCookiesKt$cookies$1;
        if (continuation instanceof HttpCookiesKt$cookies$1) {
            httpCookiesKt$cookies$1 = (HttpCookiesKt$cookies$1) continuation;
            int i3 = httpCookiesKt$cookies$1.f167269m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookiesKt$cookies$1.f167269m = i3 - Integer.MIN_VALUE;
            } else {
                httpCookiesKt$cookies$1 = new HttpCookiesKt$cookies$1(continuation);
            }
        } else {
            httpCookiesKt$cookies$1 = new HttpCookiesKt$cookies$1(continuation);
        }
        Object objM146590P0 = httpCookiesKt$cookies$1.f167268l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookiesKt$cookies$1.f167269m;
        if (i4 == 0) {
            ResultKt.m150695b(objM146590P0);
            HttpCookies httpCookies = (HttpCookies) HttpClientPluginKt.m146317c(httpClient, HttpCookies.f167227f);
            if (httpCookies != null) {
                httpCookiesKt$cookies$1.f167269m = 1;
                objM146590P0 = httpCookies.m146590P0(url, httpCookiesKt$cookies$1);
                if (objM146590P0 == objF) {
                    return objF;
                }
            }
            return CollectionsKt.m151042n();
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objM146590P0);
        List list = (List) objM146590P0;
        if (list != null) {
            return list;
        }
        return CollectionsKt.m151042n();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m146602c(HttpClient httpClient, String str, Continuation continuation) {
        HttpCookiesKt$cookies$2 httpCookiesKt$cookies$2;
        if (continuation instanceof HttpCookiesKt$cookies$2) {
            httpCookiesKt$cookies$2 = (HttpCookiesKt$cookies$2) continuation;
            int i3 = httpCookiesKt$cookies$2.f167271m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookiesKt$cookies$2.f167271m = i3 - Integer.MIN_VALUE;
            } else {
                httpCookiesKt$cookies$2 = new HttpCookiesKt$cookies$2(continuation);
            }
        } else {
            httpCookiesKt$cookies$2 = new HttpCookiesKt$cookies$2(continuation);
        }
        Object objM146590P0 = httpCookiesKt$cookies$2.f167270l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookiesKt$cookies$2.f167271m;
        if (i4 == 0) {
            ResultKt.m150695b(objM146590P0);
            HttpCookies httpCookies = (HttpCookies) HttpClientPluginKt.m146317c(httpClient, HttpCookies.f167227f);
            if (httpCookies != null) {
                Url urlM147250d = URLUtilsKt.m147250d(str);
                httpCookiesKt$cookies$2.f167271m = 1;
                objM146590P0 = httpCookies.m146590P0(urlM147250d, httpCookiesKt$cookies$2);
                if (objM146590P0 == objF) {
                    return objF;
                }
            }
            return CollectionsKt.m151042n();
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objM146590P0);
        List list = (List) objM146590P0;
        if (list != null) {
            return list;
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final String m146603d(List list) {
        return CollectionsKt.m151091E0(list, "; ", null, null, 0, null, HttpCookiesKt$renderClientCookies$1.f167272b, 30, null);
    }
}
