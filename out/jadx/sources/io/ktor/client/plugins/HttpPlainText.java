package io.ktor.client.plugins;

import androidx.core.app.NotificationCompat;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.TextContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import io.ktor.utils.p391io.charsets.CharsetJVMKt;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00172\u00020\u0001:\u0002$%BO\b\u0000\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\n\u0010\n\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\n\u001a\u00060\u0003j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u00060\u0003j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010#\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"¨\u0006&"}, m150671d2 = {"Lio/ktor/client/plugins/HttpPlainText;", "", "", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "charsets", "", "", "charsetQuality", "sendCharset", "responseCharsetFallback", "<init>", "(Ljava/util/Set;Ljava/util/Map;Ljava/nio/charset/Charset;Ljava/nio/charset/Charset;)V", "", "content", "Lio/ktor/http/ContentType;", "requestContentType", "e", "(Ljava/lang/String;Lio/ktor/http/ContentType;)Ljava/lang/Object;", "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_CALL, "Lio/ktor/utils/io/core/Input;", "body", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/utils/io/core/Input;)Ljava/lang/String;", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "", "c", "(Lio/ktor/client/request/HttpRequestBuilder;)V", "a", "Ljava/nio/charset/Charset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "requestCharset", "Ljava/lang/String;", "acceptCharsetHeader", "Config", "Plugin", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpPlainText {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final AttributeKey f166794e = new AttributeKey("HttpPlainText");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Charset responseCharsetFallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Charset requestCharset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String acceptCharsetHeader;

    /* JADX INFO: loaded from: classes11.dex */
    @KtorDsl
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR*\u0010\u0010\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0007\u0010\u000fR*\u0010\u0017\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\u0019\u001a\u00060\u0005j\u0002`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lio/ktor/client/plugins/HttpPlainText$Config;", "", "<init>", "()V", "", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "a", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Set;", "charsets", "", "", "Ljava/util/Map;", "()Ljava/util/Map;", "charsetQuality", "c", "Ljava/nio/charset/Charset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/nio/charset/Charset;", "setSendCharset", "(Ljava/nio/charset/Charset;)V", "sendCharset", "setResponseCharsetFallback", "responseCharsetFallback", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Config {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Charset sendCharset;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Set charsets = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Map charsetQuality = new LinkedHashMap();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Charset responseCharsetFallback = Charsets.UTF_8;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Map getCharsetQuality() {
            return this.charsetQuality;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Set getCharsets() {
            return this.charsets;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Charset getResponseCharsetFallback() {
            return this.responseCharsetFallback;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Charset getSendCharset() {
            return this.sendCharset;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.HttpPlainText$Plugin, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/plugins/HttpPlainText$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/HttpPlainText$Config;", "Lio/ktor/client/plugins/HttpPlainText;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/HttpPlainText;", C12918ad.f95393E, "Lio/ktor/client/HttpClient;", "scope", "c", "(Lio/ktor/client/plugins/HttpPlainText;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", C14170v8.h.f104159W, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpPlainText> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo146260b(HttpPlainText plugin, HttpClient scope) {
            Intrinsics.m151744j(plugin, "plugin");
            Intrinsics.m151744j(scope, "scope");
            scope.getRequestPipeline().m148260l(HttpRequestPipeline.INSTANCE.m146757b(), new HttpPlainText$Plugin$install$1(plugin, null));
            scope.getResponsePipeline().m148260l(HttpResponsePipeline.INSTANCE.m146810c(), new HttpPlainText$Plugin$install$2(plugin, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public HttpPlainText mo146259a(Function1 block) {
            Intrinsics.m151744j(block, "block");
            Config config = new Config();
            block.invoke(config);
            return new HttpPlainText(config.getCharsets(), config.getCharsetQuality(), config.getSendCharset(), config.getResponseCharsetFallback());
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return HttpPlainText.f166794e;
        }
    }

    public HttpPlainText(Set charsets, Map charsetQuality, Charset charset, Charset responseCharsetFallback) {
        Intrinsics.m151744j(charsets, "charsets");
        Intrinsics.m151744j(charsetQuality, "charsetQuality");
        Intrinsics.m151744j(responseCharsetFallback, "responseCharsetFallback");
        this.responseCharsetFallback = responseCharsetFallback;
        List<Pair> listD1 = CollectionsKt.m151116d1(MapsKt.m151223H(charsetQuality), new Comparator() { // from class: io.ktor.client.plugins.HttpPlainText$special$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d((Float) ((Pair) obj2).m150682f(), (Float) ((Pair) obj).m150682f());
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : charsets) {
            if (!charsetQuality.containsKey((Charset) obj)) {
                arrayList.add(obj);
            }
        }
        List<Charset> listD2 = CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: io.ktor.client.plugins.HttpPlainText$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ComparisonsKt.m151394d(CharsetJVMKt.m148733i((Charset) obj2), CharsetJVMKt.m148733i((Charset) obj3));
            }
        });
        StringBuilder sb = new StringBuilder();
        for (Charset charset2 : listD2) {
            if (sb.length() > 0) {
                sb.append(StringUtils.COMMA);
            }
            sb.append(CharsetJVMKt.m148733i(charset2));
        }
        for (Pair pair : listD1) {
            Charset charset3 = (Charset) pair.getFirst();
            float fFloatValue = ((Number) pair.getSecond()).floatValue();
            if (sb.length() > 0) {
                sb.append(StringUtils.COMMA);
            }
            double d3 = fFloatValue;
            if (0.0d > d3 || d3 > 1.0d) {
                throw new IllegalStateException("Check failed.");
            }
            sb.append(CharsetJVMKt.m148733i(charset3) + ";q=" + (((double) MathKt.m151831d(100 * fFloatValue)) / 100.0d));
        }
        if (sb.length() == 0) {
            sb.append(CharsetJVMKt.m148733i(this.responseCharsetFallback));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        this.acceptCharsetHeader = string;
        if (charset == null && (charset = (Charset) CollectionsKt.m151152w0(listD2)) == null) {
            Pair pair2 = (Pair) CollectionsKt.m151152w0(listD1);
            charset = pair2 != null ? (Charset) pair2.m150681e() : null;
            if (charset == null) {
                charset = Charsets.UTF_8;
            }
        }
        this.requestCharset = charset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final Object m146320e(String content, ContentType requestContentType) {
        Charset charsetM146876a;
        ContentType contentTypeM146875a = requestContentType == null ? ContentType.Text.f167696a.m146875a() : requestContentType;
        if (requestContentType == null || (charsetM146876a = ContentTypesKt.m146876a(requestContentType)) == null) {
            charsetM146876a = this.requestCharset;
        }
        return new TextContent(content, ContentTypesKt.m146877b(contentTypeM146875a, charsetM146876a), null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m146321c(HttpRequestBuilder context) {
        Intrinsics.m151744j(context, "context");
        HeadersBuilder headers = context.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        if (headers.m148149j(httpHeaders.m147003d()) != null) {
            return;
        }
        context.getHeaders().m148152m(httpHeaders.m147003d(), this.acceptCharsetHeader);
    }

    /* JADX INFO: renamed from: d */
    public final String m146322d(HttpClientCall call, Input body) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(body, "body");
        Charset charsetM147029b = HttpMessagePropertiesKt.m147029b(call.m146110f());
        if (charsetM147029b == null) {
            charsetM147029b = this.responseCharsetFallback;
        }
        return StringsKt.m148969h(body, charsetM147029b, 0, 2, null);
    }
}
