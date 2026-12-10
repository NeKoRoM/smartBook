package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.AnchoredDraggableKt", m151441f = "AnchoredDraggable.kt", m151442l = {737}, m151443m = "restartable")
final class AnchoredDraggableKt$restartable$1<I> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f11968l;

    /* JADX INFO: renamed from: m */
    int f11969m;

    AnchoredDraggableKt$restartable$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11968l = obj;
        this.f11969m |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.m9056j(null, null, this);
    }
}
