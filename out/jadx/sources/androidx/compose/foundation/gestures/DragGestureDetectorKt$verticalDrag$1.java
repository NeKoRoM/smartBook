package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {973}, m151443m = "verticalDrag-jO51t88")
final class DragGestureDetectorKt$verticalDrag$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6577l;

    /* JADX INFO: renamed from: m */
    Object f6578m;

    /* JADX INFO: renamed from: n */
    Object f6579n;

    /* JADX INFO: renamed from: o */
    Object f6580o;

    /* JADX INFO: renamed from: p */
    Object f6581p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f6582q;

    /* JADX INFO: renamed from: r */
    int f6583r;

    DragGestureDetectorKt$verticalDrag$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6582q = obj;
        this.f6583r |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4597s(null, 0L, null, this);
    }
}
