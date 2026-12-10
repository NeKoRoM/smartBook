package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {967}, m151443m = "awaitVerticalDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitVerticalDragOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6481l;

    /* JADX INFO: renamed from: m */
    Object f6482m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6483n;

    /* JADX INFO: renamed from: o */
    int f6484o;

    DragGestureDetectorKt$awaitVerticalDragOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6483n = obj;
        this.f6484o |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4586h(null, 0L, this);
    }
}
