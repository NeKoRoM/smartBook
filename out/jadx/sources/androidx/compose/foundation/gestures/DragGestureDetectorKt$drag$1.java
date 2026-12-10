package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {108}, m151443m = "drag-jO51t88")
final class DragGestureDetectorKt$drag$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6558l;

    /* JADX INFO: renamed from: m */
    Object f6559m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6560n;

    /* JADX INFO: renamed from: o */
    int f6561o;

    DragGestureDetectorKt$drag$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6560n = obj;
        this.f6561o |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4593o(null, 0L, null, this);
    }
}
