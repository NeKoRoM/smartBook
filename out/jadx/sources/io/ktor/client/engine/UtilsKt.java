package io.ktor.client.engine;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.ktor.client.utils.HeadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.PlatformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0003\u001aW\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000226\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000eH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u001a\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/http/Headers;", "requestHeaders", "Lio/ktor/http/content/OutgoingContent;", "content", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", C14170v8.h.f104159W, "value", "", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/http/Headers;Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "()Z", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getKTOR_DEFAULT_USER_AGENT$annotations", "()V", "KTOR_DEFAULT_USER_AGENT", "", "Ljava/util/Set;", "DATE_HEADERS", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: a */
    private static final String f166481a = "Ktor client";

    /* JADX INFO: renamed from: b */
    private static final Set f166482b;

    static {
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        f166482b = SetsKt.m151246i(httpHeaders.m147012m(), httpHeaders.m147014o(), httpHeaders.m147019t(), httpHeaders.m147016q(), httpHeaders.m147018s());
    }

    /* JADX INFO: renamed from: b */
    public static final Object m146170b(Continuation continuation) {
        CoroutineContext.Element element = continuation.getContext().get(KtorCallContextElement.INSTANCE);
        Intrinsics.m151741g(element);
        return ((KtorCallContextElement) element).getCallContext();
    }

    /* JADX INFO: renamed from: c */
    public static final String m146171c() {
        return f166481a;
    }

    /* JADX INFO: renamed from: d */
    public static final void m146172d(final Headers requestHeaders, final OutgoingContent content, final Function2 block) {
        String string;
        String string2;
        Intrinsics.m151744j(requestHeaders, "requestHeaders");
        Intrinsics.m151744j(content, "content");
        Intrinsics.m151744j(block, "block");
        HeadersKt.m146832a(new Function1<HeadersBuilder, Unit>() { // from class: io.ktor.client.engine.UtilsKt$mergeHeaders$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m146174b(HeadersBuilder buildHeaders) {
                Intrinsics.m151744j(buildHeaders, "$this$buildHeaders");
                buildHeaders.mo147283e(requestHeaders);
                buildHeaders.mo147283e(content.getHeaders());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m146174b((HeadersBuilder) obj);
                return Unit.f175455a;
            }
        }).mo146953d(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.client.engine.UtilsKt$mergeHeaders$2
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m146175b(String key, List values) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(values, "values");
                HttpHeaders httpHeaders = HttpHeaders.f167841a;
                if (Intrinsics.m151739e(httpHeaders.m147009j(), key) || Intrinsics.m151739e(httpHeaders.m147010k(), key)) {
                    return;
                }
                if (!UtilsKt.f166482b.contains(key)) {
                    block.invoke(key, CollectionsKt.m151091E0(values, StringUtils.COMMA, null, null, 0, null, null, 62, null));
                    return;
                }
                Function2 function2 = block;
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    function2.invoke(key, (String) it.next());
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m146175b((String) obj, (List) obj2);
                return Unit.f175455a;
            }
        });
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        if (requestHeaders.get(httpHeaders.m146997F()) == null && content.getHeaders().get(httpHeaders.m146997F()) == null && m146173e()) {
            block.invoke(httpHeaders.m146997F(), f166481a);
        }
        ContentType contentType = content.getContentType();
        if ((contentType == null || (string = contentType.toString()) == null) && (string = content.getHeaders().get(httpHeaders.m147010k())) == null) {
            string = requestHeaders.get(httpHeaders.m147010k());
        }
        Long contentLength = content.getContentLength();
        if ((contentLength == null || (string2 = contentLength.toString()) == null) && (string2 = content.getHeaders().get(httpHeaders.m147009j())) == null) {
            string2 = requestHeaders.get(httpHeaders.m147009j());
        }
        if (string != null) {
            block.invoke(httpHeaders.m147010k(), string);
        }
        if (string2 != null) {
            block.invoke(httpHeaders.m147009j(), string2);
        }
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m146173e() {
        return !PlatformUtils.f169227a.m148138a();
    }
}
