package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/ProduceStateScope;", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", m151441f = "AnimatedVisibility.kt", m151442l = {756}, m151443m = "invokeSuspend")
final class C0522xd7829780 extends SuspendLambda implements Function2<ProduceStateScope<Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f4327l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f4328m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Transition f4329n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ State f4330o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0522xd7829780(Transition transition, State state, Continuation continuation) {
        super(2, continuation);
        this.f4329n = transition;
        this.f4330o = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0522xd7829780 c0522xd7829780 = new C0522xd7829780(this.f4329n, this.f4330o, continuation);
        c0522xd7829780.f4328m = obj;
        return c0522xd7829780;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ProduceStateScope produceStateScope, Continuation continuation) {
        return ((C0522xd7829780) create(produceStateScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f4327l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ProduceStateScope produceStateScope = (ProduceStateScope) this.f4328m;
            final Transition transition = this.f4329n;
            Flow flowM15833p = SnapshotStateKt.m15833p(new Function0<Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(AnimatedVisibilityKt.m2761n(transition));
                }
            });
            final Transition transition2 = this.f4329n;
            final State state = this.f4330o;
            FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1.2
                /* JADX INFO: renamed from: a */
                public final Object m2767a(boolean z2, Continuation continuation) {
                    produceStateScope.setValue(Boxing.m151433a(z2 ? ((Boolean) AnimatedVisibilityKt.m2749b(state).invoke(transition2.m3604i(), transition2.m3612q())).booleanValue() : false));
                    return Unit.f175455a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return m2767a(((Boolean) obj2).booleanValue(), continuation);
                }
            };
            this.f4327l = 1;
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
