package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.DragGestureDetectorCopyKt", m151441f = "DragGestureDetectorCopy.kt", m151442l = {145, 183}, m151443m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE")
final class C1338x2966ccbb extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22373l;

    /* JADX INFO: renamed from: m */
    Object f22374m;

    /* JADX INFO: renamed from: n */
    Object f22375n;

    /* JADX INFO: renamed from: o */
    Object f22376o;

    /* JADX INFO: renamed from: p */
    float f22377p;

    /* JADX INFO: renamed from: q */
    float f22378q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f22379r;

    /* JADX INFO: renamed from: s */
    int f22380s;

    C1338x2966ccbb(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22379r = obj;
        this.f22380s |= Integer.MIN_VALUE;
        return DragGestureDetectorCopyKt.m13767a(null, 0L, 0, null, this);
    }
}
