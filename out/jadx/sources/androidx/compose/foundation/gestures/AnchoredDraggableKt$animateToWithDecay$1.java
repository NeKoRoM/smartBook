package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", m151441f = "AnchoredDraggable.kt", m151442l = {1049}, m151443m = "animateToWithDecay")
final class AnchoredDraggableKt$animateToWithDecay$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    float f6217l;

    /* JADX INFO: renamed from: m */
    Object f6218m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6219n;

    /* JADX INFO: renamed from: o */
    int f6220o;

    AnchoredDraggableKt$animateToWithDecay$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6219n = obj;
        this.f6220o |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.m4423i(null, null, 0.0f, this);
    }
}
