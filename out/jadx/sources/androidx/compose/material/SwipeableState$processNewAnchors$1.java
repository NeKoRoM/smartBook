package androidx.compose.material;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableState", m151441f = "Swipeable.kt", m151442l = {165, PsExtractor.PRIVATE_STREAM_1, PsExtractor.AUDIO_STREAM}, m151443m = "processNewAnchors$material_release")
final class SwipeableState$processNewAnchors$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f14694l;

    /* JADX INFO: renamed from: m */
    Object f14695m;

    /* JADX INFO: renamed from: n */
    float f14696n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f14697o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SwipeableState f14698p;

    /* JADX INFO: renamed from: q */
    int f14699q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableState$processNewAnchors$1(SwipeableState swipeableState, Continuation continuation) {
        super(continuation);
        this.f14698p = swipeableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14697o = obj;
        this.f14699q |= Integer.MIN_VALUE;
        return this.f14698p.m10241A(null, null, this);
    }
}
