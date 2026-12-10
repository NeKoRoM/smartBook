package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpRequestRetry$intercept$1", m151441f = "HttpRequestRetry.kt", m151442l = {291, 307}, m151443m = "invokeSuspend")
final class HttpRequestRetry$intercept$1 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {

    /* JADX INFO: renamed from: l */
    Object f166885l;

    /* JADX INFO: renamed from: m */
    Object f166886m;

    /* JADX INFO: renamed from: n */
    Object f166887n;

    /* JADX INFO: renamed from: o */
    Object f166888o;

    /* JADX INFO: renamed from: p */
    Object f166889p;

    /* JADX INFO: renamed from: q */
    int f166890q;

    /* JADX INFO: renamed from: r */
    int f166891r;

    /* JADX INFO: renamed from: s */
    int f166892s;

    /* JADX INFO: renamed from: t */
    private /* synthetic */ Object f166893t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f166894u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ HttpRequestRetry f166895v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ HttpClient f166896w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRequestRetry$intercept$1(HttpRequestRetry httpRequestRetry, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f166895v = httpRequestRetry;
        this.f166896w = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpRequestRetry$intercept$1 httpRequestRetry$intercept$1 = new HttpRequestRetry$intercept$1(this.f166895v, this.f166896w, continuation);
        httpRequestRetry$intercept$1.f166893t = sender;
        httpRequestRetry$intercept$1.f166894u = httpRequestBuilder;
        return httpRequestRetry$intercept$1.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010a A[Catch: all -> 0x0078, TRY_ENTER, TryCatch #0 {all -> 0x0078, blocks: (B:34:0x010a, B:35:0x011e, B:38:0x0139, B:41:0x0144, B:11:0x0071), top: B:53:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0144 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {all -> 0x0078, blocks: (B:34:0x010a, B:35:0x011e, B:38:0x0139, B:41:0x0144, B:11:0x0071), top: B:53:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x01ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01ca -> B:7:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetry$intercept$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
