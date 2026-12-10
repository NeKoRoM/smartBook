package p000a;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.g6 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {PsExtractor.VIDEO_STREAM_MASK, 261, 264}, m151443m = "handleState")
public final class C0072g6 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C0038d3 f446l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f447m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0038d3 f448n;

    /* JADX INFO: renamed from: o */
    public int f449o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0072g6(C0038d3 c0038d3, Continuation continuation) {
        super(continuation);
        this.f448n = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f447m = obj;
        this.f449o |= Integer.MIN_VALUE;
        return C0038d3.m32g(this.f448n, null, this);
    }
}
