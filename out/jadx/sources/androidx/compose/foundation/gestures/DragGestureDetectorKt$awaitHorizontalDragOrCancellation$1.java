package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {967}, m151443m = "awaitHorizontalDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6443l;

    /* JADX INFO: renamed from: m */
    Object f6444m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6445n;

    /* JADX INFO: renamed from: o */
    int f6446o;

    DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6445n = obj;
        this.f6446o |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4581c(null, 0L, this);
    }
}
