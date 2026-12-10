package androidx.compose.foundation.gestures;

import com.json.C14244x8;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {972, C14244x8.f104565j}, m151443m = "awaitTouchSlopOrCancellation-jO51t88")
final class DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6473l;

    /* JADX INFO: renamed from: m */
    Object f6474m;

    /* JADX INFO: renamed from: n */
    Object f6475n;

    /* JADX INFO: renamed from: o */
    Object f6476o;

    /* JADX INFO: renamed from: p */
    Object f6477p;

    /* JADX INFO: renamed from: q */
    float f6478q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f6479r;

    /* JADX INFO: renamed from: s */
    int f6480s;

    DragGestureDetectorKt$awaitTouchSlopOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6479r = obj;
        this.f6480s |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4585g(null, 0L, null, this);
    }
}
