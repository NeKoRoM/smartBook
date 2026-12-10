package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m151441f = "TapGestureDetector.kt", m151442l = {305, 320}, m151443m = "waitForUpOrCancellation")
final class TapGestureDetectorKt$waitForUpOrCancellation$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6978l;

    /* JADX INFO: renamed from: m */
    Object f6979m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6980n;

    /* JADX INFO: renamed from: o */
    int f6981o;

    TapGestureDetectorKt$waitForUpOrCancellation$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6980n = obj;
        this.f6981o |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.m4807k(null, null, this);
    }
}
