package androidx.compose.material3;

import androidx.compose.p005ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1", m151441f = "TimePicker.kt", m151442l = {}, m151443m = "invokeSuspend")
final class TimePickerKt$TimePickerTextField$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f21659l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TimePickerState f21660m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f21661n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FocusRequester f21662o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerKt$TimePickerTextField$2$1(TimePickerState timePickerState, int i3, FocusRequester focusRequester, Continuation continuation) {
        super(2, continuation);
        this.f21660m = timePickerState;
        this.f21661n = i3;
        this.f21662o = focusRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TimePickerKt$TimePickerTextField$2$1(this.f21660m, this.f21661n, this.f21662o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TimePickerKt$TimePickerTextField$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f21659l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (TimePickerSelectionMode.m13357f(this.f21660m.mo10751e(), this.f21661n)) {
            this.f21662o.m17307f();
        }
        return Unit.f175455a;
    }
}
