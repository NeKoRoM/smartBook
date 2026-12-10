package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableKt", m151441f = "AnchoredDraggable.kt", m151442l = {713}, m151443m = "restartable")
final class AnchoredDraggableKt$restartable$1<I> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f22176l;

    /* JADX INFO: renamed from: m */
    int f22177m;

    AnchoredDraggableKt$restartable$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22176l = obj;
        this.f22177m |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.m13655j(null, null, this);
    }
}
