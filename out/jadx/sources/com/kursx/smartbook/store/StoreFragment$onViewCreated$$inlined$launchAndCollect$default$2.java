package com.kursx.smartbook.store;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.store.p223vm.StoreViewModelEffect;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2", m151441f = "StoreFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119163l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f119164m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f119165n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ StoreFragment f119166o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2(Flow flow, Continuation continuation, StoreFragment storeFragment) {
        super(2, continuation);
        this.f119165n = flow;
        this.f119166o = storeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2 storeFragment$onViewCreated$$inlined$launchAndCollect$default$2 = new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2(this.f119165n, continuation, this.f119166o);
        storeFragment$onViewCreated$$inlined$launchAndCollect$default$2.f119164m = obj;
        return storeFragment$onViewCreated$$inlined$launchAndCollect$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119163l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f119164m;
            Flow flow = this.f119165n;
            final StoreFragment storeFragment = this.f119166o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    StoreViewModelEffect storeViewModelEffect = (StoreViewModelEffect) obj2;
                    if (storeViewModelEffect instanceof StoreViewModelEffect.ShowStoreSite) {
                        storeFragment.m109402J0(((StoreViewModelEffect.ShowStoreSite) storeViewModelEffect).getCom.applovin.sdk.AppLovinEventParameters.PRODUCT_IDENTIFIER java.lang.String());
                    } else if (storeViewModelEffect instanceof StoreViewModelEffect.RefreshScreen) {
                        Object objM109400H0 = storeFragment.m109400H0(continuation);
                        if (objM109400H0 == IntrinsicsKt.m151432f()) {
                            return objM109400H0;
                        }
                    } else if (storeViewModelEffect instanceof StoreViewModelEffect.ShowUserDialog) {
                        UserDialog userDialogM109444z0 = storeFragment.m109444z0();
                        FragmentActivity fragmentActivityRequireActivity = storeFragment.requireActivity();
                        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                        UserDialog.m100145d(userDialogM109444z0, fragmentActivityRequireActivity, null, 2, null);
                    } else {
                        if (!(storeViewModelEffect instanceof StoreViewModelEffect.ShowSuccess)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        storeFragment.m109405M0(((StoreViewModelEffect.ShowSuccess) storeViewModelEffect).getCom.applovin.sdk.AppLovinEventTypes.USER_VIEWED_PRODUCT java.lang.String());
                    }
                    return Unit.f175455a;
                }
            };
            this.f119163l = 1;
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
