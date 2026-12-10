package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.p005ui.text.input.ImeOptions;
import androidx.compose.p005ui.text.input.TextInputService;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1", m151441f = "CoreTextField.kt", m151442l = {357}, m151443m = "invokeSuspend")
final class CoreTextFieldKt$CoreTextField$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9942l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LegacyTextFieldState f9943m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ State f9944n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TextInputService f9945o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextFieldSelectionManager f9946p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ImeOptions f9947q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoreTextFieldKt$CoreTextField$2$1(LegacyTextFieldState legacyTextFieldState, State state, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, Continuation continuation) {
        super(2, continuation);
        this.f9943m = legacyTextFieldState;
        this.f9944n = state;
        this.f9945o = textInputService;
        this.f9946p = textFieldSelectionManager;
        this.f9947q = imeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$2$1(this.f9943m, this.f9944n, this.f9945o, this.f9946p, this.f9947q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CoreTextFieldKt$CoreTextField$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9942l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final State state = this.f9944n;
                Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(CoreTextFieldKt.m7025b(state));
                    }
                });
                final LegacyTextFieldState legacyTextFieldState = this.f9943m;
                final TextInputService textInputService = this.f9945o;
                final TextFieldSelectionManager textFieldSelectionManager = this.f9946p;
                final ImeOptions imeOptions = this.f9947q;
                FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1.2
                    /* JADX INFO: renamed from: a */
                    public final Object m7043a(boolean z2, Continuation continuation) {
                        if (z2 && legacyTextFieldState.m7141e()) {
                            CoreTextFieldKt.m7040q(textInputService, legacyTextFieldState, textFieldSelectionManager.m8968O(), imeOptions, textFieldSelectionManager.getOffsetMapping());
                        } else {
                            CoreTextFieldKt.m7037n(legacyTextFieldState);
                        }
                        return Unit.f175455a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return m7043a(((Boolean) obj2).booleanValue(), continuation);
                    }
                };
                this.f9942l = 1;
                if (flowM15833p.collect(flowCollector, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            CoreTextFieldKt.m7037n(this.f9943m);
            return Unit.f175455a;
        } catch (Throwable th) {
            CoreTextFieldKt.m7037n(this.f9943m);
            throw th;
        }
    }
}
