package io.ktor.client.request.forms;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.request.forms.MultiPartFormDataContent", m151441f = "FormDataContent.kt", m151442l = {BuildConfig.API_LEVEL, 116, 117, 122, WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133}, m151443m = "writeTo")
final class MultiPartFormDataContent$writeTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167516l;

    /* JADX INFO: renamed from: m */
    Object f167517m;

    /* JADX INFO: renamed from: n */
    Object f167518n;

    /* JADX INFO: renamed from: o */
    Object f167519o;

    /* JADX INFO: renamed from: p */
    int f167520p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f167521q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MultiPartFormDataContent f167522r;

    /* JADX INFO: renamed from: s */
    int f167523s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultiPartFormDataContent$writeTo$1(MultiPartFormDataContent multiPartFormDataContent, Continuation continuation) {
        super(continuation);
        this.f167522r = multiPartFormDataContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167521q = obj;
        this.f167523s |= Integer.MIN_VALUE;
        return this.f167522r.mo146788d(null, this);
    }
}
