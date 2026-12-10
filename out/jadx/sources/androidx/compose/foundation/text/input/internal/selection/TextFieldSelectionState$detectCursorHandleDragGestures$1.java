package androidx.compose.foundation.text.input.internal.selection;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m151441f = "TextFieldSelectionState.kt", m151442l = {IronSourceError.ERROR_BN_RELOAD_SKIP_BACKGROUND}, m151443m = "detectCursorHandleDragGestures")
final class TextFieldSelectionState$detectCursorHandleDragGestures$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11176l;

    /* JADX INFO: renamed from: m */
    Object f11177m;

    /* JADX INFO: renamed from: n */
    Object f11178n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f11179o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextFieldSelectionState f11180p;

    /* JADX INFO: renamed from: q */
    int f11181q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$detectCursorHandleDragGestures$1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(continuation);
        this.f11180p = textFieldSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11179o = obj;
        this.f11181q |= Integer.MIN_VALUE;
        return this.f11180p.m8213J(null, this);
    }
}
