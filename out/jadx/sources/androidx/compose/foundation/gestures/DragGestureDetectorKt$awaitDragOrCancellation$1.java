package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {967}, m151443m = "awaitDragOrCancellation-rnUCldI")
final class DragGestureDetectorKt$awaitDragOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6439l;

    /* JADX INFO: renamed from: m */
    Object f6440m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6441n;

    /* JADX INFO: renamed from: o */
    int f6442o;

    DragGestureDetectorKt$awaitDragOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6441n = obj;
        this.f6442o |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4580b(null, 0L, this);
    }
}
