package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {276, 315}, m151443m = "touchSelectionSubsequentPress")
final class SelectionGesturesKt$touchSelectionSubsequentPress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11680l;

    /* JADX INFO: renamed from: m */
    Object f11681m;

    /* JADX INFO: renamed from: n */
    Object f11682n;

    /* JADX INFO: renamed from: o */
    Object f11683o;

    /* JADX INFO: renamed from: p */
    long f11684p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f11685q;

    /* JADX INFO: renamed from: r */
    int f11686r;

    SelectionGesturesKt$touchSelectionSubsequentPress$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11685q = obj;
        this.f11686r |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8729q(null, null, null, this);
    }
}
