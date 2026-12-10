package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m151441f = "TextFieldSelectionState.kt", m151442l = {980}, m151443m = "detectSelectionHandleDragGestures")
final class TextFieldSelectionState$detectSelectionHandleDragGestures$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11194l;

    /* JADX INFO: renamed from: m */
    Object f11195m;

    /* JADX INFO: renamed from: n */
    Object f11196n;

    /* JADX INFO: renamed from: o */
    Object f11197o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f11198p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TextFieldSelectionState f11199q;

    /* JADX INFO: renamed from: r */
    int f11200r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectSelectionHandleDragGestures$1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(continuation);
        this.f11199q = textFieldSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11198p = obj;
        this.f11200r |= Integer.MIN_VALUE;
        return this.f11199q.m8215L(null, false, this);
    }
}
