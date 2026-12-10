package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", m151441f = "AnchoredDraggable.kt", m151442l = {743}, m151443m = "emit")
final class AnchoredDraggableKt$restartable$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11981l;

    /* JADX INFO: renamed from: m */
    Object f11982m;

    /* JADX INFO: renamed from: n */
    Object f11983n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f11984o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableKt$restartable$2.C10071 f11985p;

    /* JADX INFO: renamed from: q */
    int f11986q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$restartable$2$1$emit$1(AnchoredDraggableKt$restartable$2.C10071 c10071, Continuation continuation) {
        super(continuation);
        this.f11985p = c10071;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11984o = obj;
        this.f11986q |= Integer.MIN_VALUE;
        return this.f11985p.emit(null, this);
    }
}
