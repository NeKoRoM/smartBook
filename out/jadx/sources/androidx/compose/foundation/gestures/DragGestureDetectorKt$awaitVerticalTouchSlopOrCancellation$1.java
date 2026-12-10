package androidx.compose.foundation.gestures;

import com.json.C14244x8;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", m151441f = "DragGestureDetector.kt", m151442l = {972, C14244x8.f104565j}, m151443m = "awaitVerticalTouchSlopOrCancellation-jO51t88")
final class DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6493l;

    /* JADX INFO: renamed from: m */
    Object f6494m;

    /* JADX INFO: renamed from: n */
    Object f6495n;

    /* JADX INFO: renamed from: o */
    Object f6496o;

    /* JADX INFO: renamed from: p */
    Object f6497p;

    /* JADX INFO: renamed from: q */
    float f6498q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f6499r;

    /* JADX INFO: renamed from: s */
    int f6500s;

    DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6499r = obj;
        this.f6500s |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m4588j(null, 0L, null, this);
    }
}
