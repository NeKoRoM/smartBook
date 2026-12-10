package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", m151441f = "AnchoredDraggable.kt", m151442l = {1117}, m151443m = "emit")
final class AnchoredDraggableKt$restartable$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6245l;

    /* JADX INFO: renamed from: m */
    Object f6246m;

    /* JADX INFO: renamed from: n */
    Object f6247n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6248o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableKt$restartable$2.C06141 f6249p;

    /* JADX INFO: renamed from: q */
    int f6250q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$restartable$2$1$emit$1(AnchoredDraggableKt$restartable$2.C06141 c06141, Continuation continuation) {
        super(continuation);
        this.f6249p = c06141;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6248o = obj;
        this.f6250q |= Integer.MIN_VALUE;
        return this.f6249p.emit(null, this);
    }
}
