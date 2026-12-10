package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {351, 377}, m151443m = "mouseSelectionBtf2")
final class SelectionGesturesKt$mouseSelectionBtf2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11647l;

    /* JADX INFO: renamed from: m */
    Object f11648m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f11649n;

    /* JADX INFO: renamed from: o */
    int f11650o;

    SelectionGesturesKt$mouseSelectionBtf2$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11649n = obj;
        this.f11650o |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8724l(null, null, null, null, this);
    }
}
