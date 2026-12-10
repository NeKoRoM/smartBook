package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m151441f = "TextFieldSelectionState.kt", m151442l = {423}, m151443m = "observeChanges")
final class TextFieldSelectionState$observeChanges$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11245l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f11246m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextFieldSelectionState f11247n;

    /* JADX INFO: renamed from: o */
    int f11248o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$observeChanges$1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(continuation);
        this.f11247n = textFieldSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11246m = obj;
        this.f11248o |= Integer.MIN_VALUE;
        return this.f11247n.m8284l0(this);
    }
}
