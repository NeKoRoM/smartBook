package androidx.compose.material;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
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
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwitchKt$Switch$1$1", m151441f = "Switch.kt", m151442l = {127}, m151443m = "invokeSuspend")
final class SwitchKt$Switch$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14729l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnchoredDraggableState f14730m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ State f14731n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ State f14732o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableState f14733p;

    /* JADX INFO: renamed from: androidx.compose.material.SwitchKt$Switch$1$1$2 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "newValue", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.SwitchKt$Switch$1$1$2", m151441f = "Switch.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C11152 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f14735l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ boolean f14736m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ State f14737n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ State f14738o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ MutableState f14739p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11152(State state, State state2, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.f14737n = state;
            this.f14738o = state2;
            this.f14739p = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11152 c11152 = new C11152(this.f14737n, this.f14738o, this.f14739p, continuation);
            c11152.f14736m = ((Boolean) obj).booleanValue();
            return c11152;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
        }

        public final Object invoke(boolean z2, Continuation continuation) {
            return ((C11152) create(Boolean.valueOf(z2), continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f14735l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            boolean z2 = this.f14736m;
            if (SwitchKt.m10279e(this.f14737n) != z2) {
                Function1 function1M10278d = SwitchKt.m10278d(this.f14738o);
                if (function1M10278d != null) {
                    function1M10278d.invoke(Boxing.m151433a(z2));
                }
                MutableState mutableState = this.f14739p;
                SwitchKt.m10277c(mutableState, !SwitchKt.m10276b(mutableState));
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwitchKt$Switch$1$1(AnchoredDraggableState anchoredDraggableState, State state, State state2, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.f14730m = anchoredDraggableState;
        this.f14731n = state;
        this.f14732o = state2;
        this.f14733p = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SwitchKt$Switch$1$1(this.f14730m, this.f14731n, this.f14732o, this.f14733p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SwitchKt$Switch$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f14729l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDraggableState anchoredDraggableState = this.f14730m;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Boolean>() { // from class: androidx.compose.material.SwitchKt$Switch$1$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return (Boolean) anchoredDraggableState.m9090s();
                }
            });
            C11152 c11152 = new C11152(this.f14731n, this.f14732o, this.f14733p, null);
            this.f14729l = 1;
            if (FlowKt.m159110k(flowM15833p, c11152, this) == objF) {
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
