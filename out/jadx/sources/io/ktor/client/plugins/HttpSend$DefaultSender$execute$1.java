package io.ktor.client.plugins;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpSend$DefaultSender", m151441f = "HttpSend.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "execute")
final class HttpSend$DefaultSender$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166911l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f166912m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HttpSend.DefaultSender f166913n;

    /* JADX INFO: renamed from: o */
    int f166914o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpSend$DefaultSender$execute$1(HttpSend.DefaultSender defaultSender, Continuation continuation) {
        super(continuation);
        this.f166913n = defaultSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166912m = obj;
        this.f166914o |= Integer.MIN_VALUE;
        return this.f166913n.mo146415a(null, this);
    }
}
