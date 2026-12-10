package io.ktor.http;

import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import io.ktor.util.StringValuesKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0019\u001a\u00020\u0018*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001d\u001a\u00020\u0018*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001e\u001a+\u0010#\u001a\u00020\u0018*\u00060\u001fj\u0002` 2\b\u0010!\u001a\u0004\u0018\u00010\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b#\u0010$\"\u0015\u0010'\u001a\u00020\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u0015\u0010)\u001a\u00020\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010&¨\u0006*"}, m150671d2 = {"", "urlString", "Lio/ktor/http/Url;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Lio/ktor/http/Url;", "Lio/ktor/http/URLBuilder;", "builder", "c", "(Lio/ktor/http/URLBuilder;)Lio/ktor/http/Url;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/http/URLBuilder;", "url", "a", "(Lio/ktor/http/Url;)Lio/ktor/http/URLBuilder;", "j", "(Lio/ktor/http/URLBuilder;Lio/ktor/http/URLBuilder;)Lio/ktor/http/URLBuilder;", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/http/URLBuilder;Lio/ktor/http/Url;)Lio/ktor/http/URLBuilder;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "encodedPath", "encodedQuery", "", "trailingQuery", "", "f", "(Ljava/lang/Appendable;Ljava/lang/String;Ljava/lang/String;Z)V", "Lio/ktor/http/ParametersBuilder;", "encodedQueryParameters", "e", "(Ljava/lang/Appendable;Ljava/lang/String;Lio/ktor/http/ParametersBuilder;Z)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "encodedUser", "encodedPassword", "g", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V", "h", "(Lio/ktor/http/Url;)Ljava/lang/String;", "fullPath", "i", "hostWithPort", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class URLUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final URLBuilder m147247a(Url url) {
        Intrinsics.m151744j(url, "url");
        return m147257k(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), url);
    }

    /* JADX INFO: renamed from: b */
    public static final URLBuilder m147248b(String urlString) {
        Intrinsics.m151744j(urlString, "urlString");
        return URLParserKt.m147231j(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), urlString);
    }

    /* JADX INFO: renamed from: c */
    public static final Url m147249c(URLBuilder builder) {
        Intrinsics.m151744j(builder, "builder");
        return m147256j(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), builder).m147184b();
    }

    /* JADX INFO: renamed from: d */
    public static final Url m147250d(String urlString) {
        Intrinsics.m151744j(urlString, "urlString");
        return m147248b(urlString).m147184b();
    }

    /* JADX INFO: renamed from: e */
    public static final void m147251e(Appendable appendable, String encodedPath, ParametersBuilder encodedQueryParameters, boolean z2) {
        List listE;
        Intrinsics.m151744j(appendable, "<this>");
        Intrinsics.m151744j(encodedPath, "encodedPath");
        Intrinsics.m151744j(encodedQueryParameters, "encodedQueryParameters");
        if (!StringsKt.m158041n0(encodedPath) && !StringsKt.m157971R(encodedPath, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 2, null)) {
            appendable.append('/');
        }
        appendable.append(encodedPath);
        if (!encodedQueryParameters.isEmpty() || z2) {
            appendable.append("?");
        }
        Set<Map.Entry> setMo147280b = encodedQueryParameters.mo147280b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setMo147280b) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listE = CollectionsKt.m151033e(TuplesKt.m150704a(str, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(TuplesKt.m150704a(str, (String) it.next()));
                }
                listE = arrayList2;
            }
            CollectionsKt.m151060E(arrayList, listE);
        }
        CollectionsKt___CollectionsKt.m151088B0(arrayList, appendable, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : C14170v8.i.f104244c, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? null : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: io.ktor.http.URLUtilsKt$appendUrlFullPath$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Pair it2) {
                Intrinsics.m151744j(it2, "it");
                String str2 = (String) it2.m150681e();
                if (it2.m150682f() == null) {
                    return str2;
                }
                return str2 + C13832nb.f102278T + String.valueOf(it2.m150682f());
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final void m147252f(Appendable appendable, String encodedPath, String encodedQuery, boolean z2) throws IOException {
        Intrinsics.m151744j(appendable, "<this>");
        Intrinsics.m151744j(encodedPath, "encodedPath");
        Intrinsics.m151744j(encodedQuery, "encodedQuery");
        if (!StringsKt.m158041n0(encodedPath) && !StringsKt.m157971R(encodedPath, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 2, null)) {
            appendable.append('/');
        }
        appendable.append(encodedPath);
        if (encodedQuery.length() > 0 || z2) {
            appendable.append("?");
        }
        appendable.append(encodedQuery);
    }

    /* JADX INFO: renamed from: g */
    public static final void m147253g(StringBuilder sb, String str, String str2) {
        Intrinsics.m151744j(sb, "<this>");
        if (str == null) {
            return;
        }
        sb.append(str);
        if (str2 != null) {
            sb.append(':');
            sb.append(str2);
        }
        sb.append("@");
    }

    /* JADX INFO: renamed from: h */
    public static final String m147254h(Url url) throws IOException {
        Intrinsics.m151744j(url, "<this>");
        StringBuilder sb = new StringBuilder();
        m147252f(sb, url.m147262d(), url.m147263e(), url.getTrailingQuery());
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: i */
    public static final String m147255i(Url url) {
        Intrinsics.m151744j(url, "<this>");
        return url.getHost() + ':' + url.m147268j();
    }

    /* JADX INFO: renamed from: j */
    public static final URLBuilder m147256j(URLBuilder uRLBuilder, URLBuilder url) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(url, "url");
        uRLBuilder.m147207y(url.getProtocol());
        uRLBuilder.m147205w(url.getHost());
        uRLBuilder.m147206x(url.getPort());
        uRLBuilder.m147203u(url.getEncodedPathSegments());
        uRLBuilder.m147204v(url.getEncodedUser());
        uRLBuilder.m147202t(url.getEncodedPassword());
        ParametersBuilder parametersBuilderM147166b = ParametersKt.m147166b(0, 1, null);
        StringValuesKt.m148158c(parametersBuilderM147166b, url.getEncodedParameters());
        uRLBuilder.m147201s(parametersBuilderM147166b);
        uRLBuilder.m147200r(url.getEncodedFragment());
        uRLBuilder.m147208z(url.getTrailingQuery());
        return uRLBuilder;
    }

    /* JADX INFO: renamed from: k */
    public static final URLBuilder m147257k(URLBuilder uRLBuilder, Url url) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(url, "url");
        uRLBuilder.m147207y(url.getProtocol());
        uRLBuilder.m147205w(url.getHost());
        uRLBuilder.m147206x(url.m147268j());
        URLBuilderKt.m147220k(uRLBuilder, url.m147262d());
        uRLBuilder.m147204v(url.m147264f());
        uRLBuilder.m147202t(url.m147261c());
        ParametersBuilder parametersBuilderM147166b = ParametersKt.m147166b(0, 1, null);
        parametersBuilderM147166b.mo147283e(QueryKt.m147170d(url.m147263e(), 0, 0, false, 6, null));
        uRLBuilder.m147201s(parametersBuilderM147166b);
        uRLBuilder.m147200r(url.m147260b());
        uRLBuilder.m147208z(url.getTrailingQuery());
        return uRLBuilder;
    }
}
