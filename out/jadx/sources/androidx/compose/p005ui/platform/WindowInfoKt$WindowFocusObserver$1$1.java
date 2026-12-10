package androidx.compose.p005ui.platform;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$1$1", m151441f = "WindowInfo.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
final class WindowInfoKt$WindowFocusObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f29332l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WindowInfo f29333m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ State f29334n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInfoKt$WindowFocusObserver$1$1(WindowInfo windowInfo, State state, Continuation continuation) {
        super(2, continuation);
        this.f29333m = windowInfo;
        this.f29334n = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WindowInfoKt$WindowFocusObserver$1$1(this.f29333m, this.f29334n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WindowInfoKt$WindowFocusObserver$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f29332l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final WindowInfo windowInfo = this.f29333m;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Boolean>() { // from class: androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$1$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(windowInfo.mo21445a());
                }
            });
            final State state = this.f29334n;
            FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$1$1.2
                /* JADX INFO: renamed from: a */
                public final Object m21449a(boolean z2, Continuation continuation) {
                    ((Function1) state.getValue()).invoke(Boxing.m151433a(z2));
                    return Unit.f175455a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return m21449a(((Boolean) obj2).booleanValue(), continuation);
                }
            };
            this.f29332l = 1;
            if (flowM15833p.collect(flowCollector, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
