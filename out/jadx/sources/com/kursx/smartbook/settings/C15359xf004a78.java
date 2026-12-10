package com.kursx.smartbook.settings;

import android.widget.Button;
import android.widget.ProgressBar;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.QuickSettingsFragment$onViewCreated$lambda$4$$inlined$awaitFirst$default$1 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$awaitFirst$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.QuickSettingsFragment$onViewCreated$lambda$4$$inlined$awaitFirst$default$1", m151441f = "QuickSettingsFragment.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class C15359xf004a78 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115273l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f115274m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f115275n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ QuickSettingsFragment f115276o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15359xf004a78(Flow flow, Continuation continuation, QuickSettingsFragment quickSettingsFragment) {
        super(2, continuation);
        this.f115275n = flow;
        this.f115276o = quickSettingsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15359xf004a78 c15359xf004a78 = new C15359xf004a78(this.f115275n, continuation, this.f115276o);
        c15359xf004a78.f115274m = obj;
        return c15359xf004a78;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15359xf004a78) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115273l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f115274m;
            Flow flow = this.f115275n;
            final QuickSettingsFragment quickSettingsFragment = this.f115276o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.QuickSettingsFragment$onViewCreated$lambda$4$$inlined$awaitFirst$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ((Boolean) obj2).booleanValue();
                    ProgressBar progress = quickSettingsFragment.m106668i0().f116074c;
                    Intrinsics.m151743i(progress, "progress");
                    ViewExtensionsKt.m108795p(progress);
                    Button quickSettingsAds = quickSettingsFragment.m106668i0().f116075d;
                    Intrinsics.m151743i(quickSettingsAds, "quickSettingsAds");
                    ViewExtensionsKt.m108797r(quickSettingsAds);
                    quickSettingsFragment.m106672s0();
                    CoroutineScopeKt.m158412f(coroutineScope, null, 1, null);
                    return Unit.f175455a;
                }
            };
            this.f115273l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
