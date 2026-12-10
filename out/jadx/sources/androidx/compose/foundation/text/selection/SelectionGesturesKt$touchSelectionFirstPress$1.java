package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {238, 241}, m151443m = "touchSelectionFirstPress")
final class SelectionGesturesKt$touchSelectionFirstPress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11674l;

    /* JADX INFO: renamed from: m */
    Object f11675m;

    /* JADX INFO: renamed from: n */
    Object f11676n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f11677o;

    /* JADX INFO: renamed from: p */
    int f11678p;

    SelectionGesturesKt$touchSelectionFirstPress$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11677o = obj;
        this.f11678p |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8728p(null, null, null, this);
    }
}
