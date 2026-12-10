package io.ktor.client.plugins.cache;

import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.http.content.OutgoingContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aU\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/http/content/OutgoingContent;", "content", "Lkotlin/Function1;", "", "headerExtractor", "", "allHeadersExtractor", "c", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lio/ktor/http/URLProtocol;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/URLProtocol;)Z", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCacheKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m146521b(URLProtocol uRLProtocol) {
        return Intrinsics.m151739e(uRLProtocol.getName(), "http") || Intrinsics.m151739e(uRLProtocol.getName(), HttpRequest.DEFAULT_SCHEME);
    }

    /* JADX INFO: renamed from: c */
    public static final Function1 m146522c(final OutgoingContent content, final Function1 headerExtractor, final Function1 allHeadersExtractor) {
        Intrinsics.m151744j(content, "content");
        Intrinsics.m151744j(headerExtractor, "headerExtractor");
        Intrinsics.m151744j(allHeadersExtractor, "allHeadersExtractor");
        return new Function1<String, String>() { // from class: io.ktor.client.plugins.cache.HttpCacheKt$mergedHeadersLookup$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String header) {
                String string;
                Intrinsics.m151744j(header, "header");
                HttpHeaders httpHeaders = HttpHeaders.f167841a;
                if (Intrinsics.m151739e(header, httpHeaders.m147009j())) {
                    Long lMo146129a = content.mo146129a();
                    if (lMo146129a == null || (string = lMo146129a.toString()) == null) {
                        return "";
                    }
                } else {
                    if (!Intrinsics.m151739e(header, httpHeaders.m147010k())) {
                        if (Intrinsics.m151739e(header, httpHeaders.m146997F())) {
                            String str = content.mo146132c().get(httpHeaders.m146997F());
                            if (str != null) {
                                return str;
                            }
                            String str2 = (String) headerExtractor.invoke(httpHeaders.m146997F());
                            return str2 == null ? UtilsKt.m146171c() : str2;
                        }
                        List listMo146950a = content.mo146132c().mo146950a(header);
                        if (listMo146950a == null && (listMo146950a = (List) allHeadersExtractor.invoke(header)) == null) {
                            listMo146950a = CollectionsKt.m151042n();
                        }
                        return CollectionsKt.m151091E0(listMo146950a, Word.TAGS_SPLITTER, null, null, 0, null, null, 62, null);
                    }
                    ContentType contentType = content.getContentType();
                    if (contentType == null || (string = contentType.toString()) == null) {
                        return "";
                    }
                }
                return string;
            }
        };
    }
}
