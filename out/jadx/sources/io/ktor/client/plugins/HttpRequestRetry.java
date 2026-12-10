package io.ktor.client.plugins;

import androidx.core.app.NotificationCompat;
import com.json.C12918ad;
import com.json.C13371cr;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u0001:\u000656789:B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062#\u0010\u000f\u001a\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JT\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062#\u0010\u000f\u001a\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\b\u000e2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b \u0010!R1\u0010\u000f\u001a\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R1\u0010%\u001a\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R+\u0010+\u001a\u0019\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0&¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R3\u0010.\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0,\u0012\u0006\u0012\u0004\u0018\u00010\u00010&8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b-\u0010*R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R+\u00103\u001a\u0019\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f0&¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006;"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry;", "", "Lio/ktor/client/plugins/HttpRequestRetry$Configuration;", "configuration", "<init>", "(Lio/ktor/client/plugins/HttpRequestRetry$Configuration;)V", "", "retryCount", "maxRetries", "Lkotlin/Function3;", "Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;", "Lio/ktor/client/request/HttpRequest;", "Lio/ktor/client/statement/HttpResponse;", "", "Lkotlin/ExtensionFunctionType;", "shouldRetry", "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_CALL, C13832nb.f102296q, "(IILkotlin/jvm/functions/Function3;Lio/ktor/client/call/HttpClientCall;)Z", "Lio/ktor/client/request/HttpRequestBuilder;", "", "subRequest", "cause", "o", "(IILkotlin/jvm/functions/Function3;Lio/ktor/client/request/HttpRequestBuilder;Ljava/lang/Throwable;)Z", "request", "m", "(Lio/ktor/client/request/HttpRequestBuilder;)Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/HttpClient;", "client", "", "l", "(Lio/ktor/client/HttpClient;)V", "a", "Lkotlin/jvm/functions/Function3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shouldRetryOnException", "Lkotlin/Function2;", "Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;", "", "c", "Lkotlin/jvm/functions/Function2;", "delayMillis", "Lkotlin/coroutines/Continuation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "delay", "e", "I", "Lio/ktor/client/plugins/HttpRequestRetry$ModifyRequestContext;", "f", "modifyRequest", "g", "Configuration", "DelayContext", "ModifyRequestContext", "Plugin", "RetryEventData", "ShouldRetryContext", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpRequestRetry {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final AttributeKey f166843h = new AttributeKey("RetryFeature");

    /* JADX INFO: renamed from: i */
    private static final EventDefinition f166844i = new EventDefinition();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function3 shouldRetry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function3 shouldRetryOnException;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2 delayMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function2 delay;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int maxRetries;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function2 modifyRequest;

    /* JADX INFO: loaded from: classes.dex */
    @KtorDsl
    @Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b2#\u0010\u0010\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b2#\u0010\u0010\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0016\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001bJE\u0010#\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u000e2,\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0002\b\u000f¢\u0006\u0004\b#\u0010$J5\u0010(\u001a\u00020\u00112\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R?\u00100\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0002\b\u000f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R?\u00103\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0002\b\u000f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b#\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R9\u00109\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0002\b\u000f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b(\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R9\u0010>\u001a\u0019\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u001e¢\u0006\u0002\b\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u00106\"\u0004\b=\u00108RA\u0010B\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110?\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e8\u0000@\u0000X\u0080\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\b@\u00104\u001a\u0004\b@\u00106\"\u0004\bA\u00108R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006G"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$Configuration;", "", "<init>", "()V", "", "randomizationMs", CampaignEx.JSON_KEY_AD_K, "(J)J", "", "maxRetries", "Lkotlin/Function3;", "Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;", "Lio/ktor/client/request/HttpRequest;", "Lio/ktor/client/statement/HttpResponse;", "", "Lkotlin/ExtensionFunctionType;", "block", "", "l", "(ILkotlin/jvm/functions/Function3;)V", "Lio/ktor/client/request/HttpRequestBuilder;", "", "o", "retryOnTimeout", "m", "(IZ)V", CampaignEx.JSON_KEY_AD_Q, "(I)V", TtmlNode.TAG_P, "respectRetryAfterHeader", "Lkotlin/Function2;", "Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;", "Lkotlin/ParameterName;", "name", "retry", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function2;)V", "", "base", "maxDelayMs", "c", "(DJJZ)V", "a", "Lkotlin/jvm/functions/Function3;", "i", "()Lkotlin/jvm/functions/Function3;", "s", "(Lkotlin/jvm/functions/Function3;)V", "shouldRetry", "j", "t", "shouldRetryOnException", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "r", "(Lkotlin/jvm/functions/Function2;)V", "delayMillis", "Lio/ktor/client/plugins/HttpRequestRetry$ModifyRequestContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "setModifyRequest$ktor_client_core", "modifyRequest", "Lkotlin/coroutines/Continuation;", "e", "setDelay$ktor_client_core", "delay", "I", "g", "()I", "setMaxRetries", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Function3 shouldRetry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public Function3 shouldRetryOnException;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public Function2 delayMillis;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Function2 modifyRequest = new Function2<ModifyRequestContext, HttpRequestBuilder, Unit>() { // from class: io.ktor.client.plugins.HttpRequestRetry$Configuration$modifyRequest$1
            /* JADX INFO: renamed from: b */
            public final void m146391b(HttpRequestRetry.ModifyRequestContext modifyRequestContext, HttpRequestBuilder it) {
                Intrinsics.m151744j(modifyRequestContext, "$this$null");
                Intrinsics.m151744j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m146391b((HttpRequestRetry.ModifyRequestContext) obj, (HttpRequestBuilder) obj2);
                return Unit.f175455a;
            }
        };

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Function2 delay = new HttpRequestRetry$Configuration$delay$1(null);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int maxRetries;

        public Configuration() {
            m146382p(3);
            m146368d(this, 0.0d, 0L, 0L, false, 15, null);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m146368d(Configuration configuration, double d3, long j3, long j4, boolean z2, int i3, Object obj) {
            configuration.m146372c((i3 & 1) != 0 ? 2.0d : d3, (i3 & 2) != 0 ? ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS : j3, (i3 & 4) != 0 ? 1000L : j4, (i3 & 8) != 0 ? true : z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public final long m146369k(long randomizationMs) {
            if (randomizationMs == 0) {
                return 0L;
            }
            return Random.INSTANCE.mo151849n(randomizationMs);
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m146370n(Configuration configuration, int i3, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = -1;
            }
            if ((i4 & 2) != 0) {
                z2 = false;
            }
            configuration.m146380m(i3, z2);
        }

        /* JADX INFO: renamed from: b */
        public final void m146371b(final boolean respectRetryAfterHeader, final Function2 block) {
            Intrinsics.m151744j(block, "block");
            m146384r(new Function2<DelayContext, Integer, Long>() { // from class: io.ktor.client.plugins.HttpRequestRetry$Configuration$delayMillis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final Long m146389b(HttpRequestRetry.DelayContext delayContext, int i3) {
                    long jLongValue;
                    Headers headers;
                    String str;
                    Long lP;
                    Intrinsics.m151744j(delayContext, "$this$null");
                    if (respectRetryAfterHeader) {
                        HttpResponse response = delayContext.getResponse();
                        Long lValueOf = (response == null || (headers = response.getHeaders()) == null || (str = headers.get(HttpHeaders.f167841a.m147023x())) == null || (lP = StringsKt.m157952p(str)) == null) ? null : Long.valueOf(lP.longValue() * ((long) 1000));
                        jLongValue = Math.max(((Number) block.invoke(delayContext, Integer.valueOf(i3))).longValue(), lValueOf != null ? lValueOf.longValue() : 0L);
                    } else {
                        jLongValue = ((Number) block.invoke(delayContext, Integer.valueOf(i3))).longValue();
                    }
                    return Long.valueOf(jLongValue);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m146389b((HttpRequestRetry.DelayContext) obj, ((Number) obj2).intValue());
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public final void m146372c(final double base, final long maxDelayMs, final long randomizationMs, boolean respectRetryAfterHeader) {
            if (base <= 0.0d) {
                throw new IllegalStateException("Check failed.");
            }
            if (maxDelayMs <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (randomizationMs < 0) {
                throw new IllegalStateException("Check failed.");
            }
            m146371b(respectRetryAfterHeader, new Function2<DelayContext, Integer, Long>() { // from class: io.ktor.client.plugins.HttpRequestRetry$Configuration$exponentialDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final Long m146390b(HttpRequestRetry.DelayContext delayMillis, int i3) {
                    Intrinsics.m151744j(delayMillis, "$this$delayMillis");
                    return Long.valueOf(Math.min(((long) Math.pow(base, i3)) * 1000, maxDelayMs) + this.m146369k(randomizationMs));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m146390b((HttpRequestRetry.DelayContext) obj, ((Number) obj2).intValue());
                }
            });
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Function2 getDelay() {
            return this.delay;
        }

        /* JADX INFO: renamed from: f */
        public final Function2 m146374f() {
            Function2 function2 = this.delayMillis;
            if (function2 != null) {
                return function2;
            }
            Intrinsics.m151734B("delayMillis");
            return null;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getMaxRetries() {
            return this.maxRetries;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Function2 getModifyRequest() {
            return this.modifyRequest;
        }

        /* JADX INFO: renamed from: i */
        public final Function3 m146377i() {
            Function3 function3 = this.shouldRetry;
            if (function3 != null) {
                return function3;
            }
            Intrinsics.m151734B("shouldRetry");
            return null;
        }

        /* JADX INFO: renamed from: j */
        public final Function3 m146378j() {
            Function3 function3 = this.shouldRetryOnException;
            if (function3 != null) {
                return function3;
            }
            Intrinsics.m151734B("shouldRetryOnException");
            return null;
        }

        /* JADX INFO: renamed from: l */
        public final void m146379l(int maxRetries, Function3 block) {
            Intrinsics.m151744j(block, "block");
            if (maxRetries != -1) {
                this.maxRetries = maxRetries;
            }
            m146385s(block);
        }

        /* JADX INFO: renamed from: m */
        public final void m146380m(int maxRetries, final boolean retryOnTimeout) {
            m146381o(maxRetries, new Function3<ShouldRetryContext, HttpRequestBuilder, Throwable, Boolean>() { // from class: io.ktor.client.plugins.HttpRequestRetry$Configuration$retryOnException$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(HttpRequestRetry.ShouldRetryContext retryOnExceptionIf, HttpRequestBuilder httpRequestBuilder, Throwable cause) {
                    boolean z2;
                    Intrinsics.m151744j(retryOnExceptionIf, "$this$retryOnExceptionIf");
                    Intrinsics.m151744j(httpRequestBuilder, "<anonymous parameter 0>");
                    Intrinsics.m151744j(cause, "cause");
                    if (cause instanceof CancellationException) {
                        z2 = false;
                    } else {
                        if (cause instanceof HttpRequestTimeoutException) {
                            boolean z3 = retryOnTimeout;
                        }
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            });
        }

        /* JADX INFO: renamed from: o */
        public final void m146381o(int maxRetries, Function3 block) {
            Intrinsics.m151744j(block, "block");
            if (maxRetries != -1) {
                this.maxRetries = maxRetries;
            }
            m146386t(block);
        }

        /* JADX INFO: renamed from: p */
        public final void m146382p(int maxRetries) {
            m146383q(maxRetries);
            m146370n(this, maxRetries, false, 2, null);
        }

        /* JADX INFO: renamed from: q */
        public final void m146383q(int maxRetries) {
            m146379l(maxRetries, new Function3<ShouldRetryContext, HttpRequest, HttpResponse, Boolean>() { // from class: io.ktor.client.plugins.HttpRequestRetry$Configuration$retryOnServerErrors$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(HttpRequestRetry.ShouldRetryContext retryIf, HttpRequest httpRequest, HttpResponse response) {
                    Intrinsics.m151744j(retryIf, "$this$retryIf");
                    Intrinsics.m151744j(httpRequest, "<anonymous parameter 0>");
                    Intrinsics.m151744j(response, "response");
                    int value = response.getStatus().getValue();
                    boolean z2 = false;
                    if (500 <= value && value < 600) {
                        z2 = true;
                    }
                    return Boolean.valueOf(z2);
                }
            });
        }

        /* JADX INFO: renamed from: r */
        public final void m146384r(Function2 function2) {
            Intrinsics.m151744j(function2, "<set-?>");
            this.delayMillis = function2;
        }

        /* JADX INFO: renamed from: s */
        public final void m146385s(Function3 function3) {
            Intrinsics.m151744j(function3, "<set-?>");
            this.shouldRetry = function3;
        }

        /* JADX INFO: renamed from: t */
        public final void m146386t(Function3 function3) {
            Intrinsics.m151744j(function3, "<set-?>");
            this.shouldRetryOnException = function3;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "request", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "", "cause", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/client/statement/HttpResponse;Ljava/lang/Throwable;)V", "a", "Lio/ktor/client/request/HttpRequestBuilder;", "getRequest", "()Lio/ktor/client/request/HttpRequestBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/statement/HttpResponse;", "()Lio/ktor/client/statement/HttpResponse;", "c", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DelayContext {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final HttpRequestBuilder request;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final HttpResponse response;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Throwable cause;

        public DelayContext(HttpRequestBuilder request, HttpResponse httpResponse, Throwable th) {
            Intrinsics.m151744j(request, "request");
            this.request = request;
            this.response = httpResponse;
            this.cause = th;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HttpResponse getResponse() {
            return this.response;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$ModifyRequestContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "request", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "", "cause", "", "retryCount", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/client/statement/HttpResponse;Ljava/lang/Throwable;I)V", "a", "Lio/ktor/client/request/HttpRequestBuilder;", "getRequest", "()Lio/ktor/client/request/HttpRequestBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/statement/HttpResponse;", "getResponse", "()Lio/ktor/client/statement/HttpResponse;", "c", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getRetryCount", "()I", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ModifyRequestContext {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final HttpRequestBuilder request;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final HttpResponse response;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Throwable cause;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int retryCount;

        public ModifyRequestContext(HttpRequestBuilder request, HttpResponse httpResponse, Throwable th, int i3) {
            Intrinsics.m151744j(request, "request");
            this.request = request;
            this.response = httpResponse;
            this.cause = th;
            this.retryCount = i3;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.HttpRequestRetry$Plugin, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/HttpRequestRetry$Configuration;", "Lio/ktor/client/plugins/HttpRequestRetry;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/HttpRequestRetry;", C12918ad.f95393E, "Lio/ktor/client/HttpClient;", "scope", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/plugins/HttpRequestRetry;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", C14170v8.h.f104159W, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/events/EventDefinition;", "Lio/ktor/client/plugins/HttpRequestRetry$RetryEventData;", "HttpRequestRetryEvent", "Lio/ktor/events/EventDefinition;", "c", "()Lio/ktor/events/EventDefinition;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion implements HttpClientPlugin<Configuration, HttpRequestRetry> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final EventDefinition m146397c() {
            return HttpRequestRetry.f166844i;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo146260b(HttpRequestRetry plugin, HttpClient scope) {
            Intrinsics.m151744j(plugin, "plugin");
            Intrinsics.m151744j(scope, "scope");
            plugin.m146366l(scope);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public HttpRequestRetry mo146259a(Function1 block) {
            Intrinsics.m151744j(block, "block");
            Configuration configuration = new Configuration();
            block.invoke(configuration);
            return new HttpRequestRetry(configuration);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return HttpRequestRetry.f166843h;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$RetryEventData;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "request", "", "retryCount", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "", "cause", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;ILio/ktor/client/statement/HttpResponse;Ljava/lang/Throwable;)V", "a", "Lio/ktor/client/request/HttpRequestBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/client/request/HttpRequestBuilder;", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "c", "Lio/ktor/client/statement/HttpResponse;", "()Lio/ktor/client/statement/HttpResponse;", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class RetryEventData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final HttpRequestBuilder request;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int retryCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final HttpResponse response;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Throwable cause;

        public RetryEventData(HttpRequestBuilder request, int i3, HttpResponse httpResponse, Throwable th) {
            Intrinsics.m151744j(request, "request");
            this.request = request;
            this.retryCount = i3;
            this.response = httpResponse;
            this.cause = th;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final HttpRequestBuilder getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final HttpResponse getResponse() {
            return this.response;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;", "", "", "retryCount", "<init>", "(I)V", "a", "I", "getRetryCount", "()I", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ShouldRetryContext {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int retryCount;

        public ShouldRetryContext(int i3) {
            this.retryCount = i3;
        }
    }

    public HttpRequestRetry(Configuration configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        this.shouldRetry = configuration.m146377i();
        this.shouldRetryOnException = configuration.m146378j();
        this.delayMillis = configuration.m146374f();
        this.delay = configuration.getDelay();
        this.maxRetries = configuration.getMaxRetries();
        this.modifyRequest = configuration.getModifyRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final HttpRequestBuilder m146363m(HttpRequestBuilder request) {
        HttpRequestBuilder httpRequestBuilderM146733o = new HttpRequestBuilder().m146733o(request);
        httpRequestBuilderM146733o.m146731m(JobKt.m158522a(request.getExecutionContext()));
        return httpRequestBuilderM146733o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final boolean m146364n(int retryCount, int maxRetries, Function3 shouldRetry, HttpClientCall call) {
        return retryCount < maxRetries && ((Boolean) shouldRetry.invoke(new ShouldRetryContext(retryCount + 1), call.m146109e(), call.m146110f())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final boolean m146365o(int retryCount, int maxRetries, Function3 shouldRetry, HttpRequestBuilder subRequest, Throwable cause) {
        return retryCount < maxRetries && ((Boolean) shouldRetry.invoke(new ShouldRetryContext(retryCount + 1), subRequest, cause)).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final void m146366l(HttpClient client) {
        Intrinsics.m151744j(client, "client");
        ((HttpSend) HttpClientPluginKt.m146316b(client, HttpSend.INSTANCE)).m146413d(new HttpRequestRetry$intercept$1(this, client, null));
    }
}
