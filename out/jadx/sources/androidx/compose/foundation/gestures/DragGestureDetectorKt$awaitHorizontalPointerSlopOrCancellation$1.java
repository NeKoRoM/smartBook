package androidx.compose.foundation.gestures;

import com.json.C14244x8;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {972, C14244x8.f104565j}, m151443m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE")
final class DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6447l;

    /* JADX INFO: renamed from: m */
    Object f6448m;

    /* JADX INFO: renamed from: n */
    Object f6449n;

    /* JADX INFO: renamed from: o */
    Object f6450o;

    /* JADX INFO: renamed from: p */
    Object f6451p;

    /* JADX INFO: renamed from: q */
    float f6452q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f6453r;

    /* JADX INFO: renamed from: s */
    int f6454s;

    DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6453r = obj;
        this.f6454s |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4582d(null, 0L, 0, null, this);
    }
}
