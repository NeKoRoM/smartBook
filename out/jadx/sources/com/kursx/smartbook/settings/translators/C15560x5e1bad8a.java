package com.kursx.smartbook.settings.translators;

import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModelEffect;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.TranslatorsFragment$observeEffects$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.translators.TranslatorsFragment$observeEffects$$inlined$launchAndCollect$default$1", m151441f = "TranslatorsFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15560x5e1bad8a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116672l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f116673m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f116674n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TranslatorsFragment f116675o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15560x5e1bad8a(Flow flow, Continuation continuation, TranslatorsFragment translatorsFragment) {
        super(2, continuation);
        this.f116674n = flow;
        this.f116675o = translatorsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15560x5e1bad8a c15560x5e1bad8a = new C15560x5e1bad8a(this.f116674n, continuation, this.f116675o);
        c15560x5e1bad8a.f116673m = obj;
        return c15560x5e1bad8a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15560x5e1bad8a) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116672l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f116673m;
            Flow flow = this.f116674n;
            final TranslatorsFragment translatorsFragment = this.f116675o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.translators.TranslatorsFragment$observeEffects$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    TranslatorsViewModelEffect translatorsViewModelEffect = (TranslatorsViewModelEffect) obj2;
                    if (translatorsViewModelEffect instanceof TranslatorsViewModelEffect.OpenBrowser) {
                        Router.DefaultImpls.m108933b(translatorsFragment.m107789k0(), ((TranslatorsViewModelEffect.OpenBrowser) translatorsViewModelEffect).getLink(), null, 2, null);
                    } else if (translatorsViewModelEffect instanceof TranslatorsViewModelEffect.ShowToken) {
                        translatorsFragment.m107781u0(((TranslatorsViewModelEffect.ShowToken) translatorsViewModelEffect).getWithDialog());
                    } else if (translatorsViewModelEffect instanceof TranslatorsViewModelEffect.NotifyDataSetChanged) {
                        translatorsFragment.m107773m0();
                    } else if (translatorsViewModelEffect instanceof TranslatorsViewModelEffect.ShowStoreActivity) {
                        translatorsFragment.m107780t0(((TranslatorsViewModelEffect.ShowStoreActivity) translatorsViewModelEffect).getCom.unity3d.ads.metadata.InAppPurchaseMetaData.KEY_PRODUCT_ID java.lang.String());
                    } else if (translatorsViewModelEffect instanceof TranslatorsViewModelEffect.ShowStoreActivityForOffline) {
                        Router.DefaultImpls.m108934c(translatorsFragment.m107789k0(), new DestinationActivity.Store(Product.OFFLINE), null, false, false, null, 30, null);
                    } else {
                        if (!(translatorsViewModelEffect instanceof TranslatorsViewModelEffect.ShowStoreActivityForAutoTranslation)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Router.DefaultImpls.m108934c(translatorsFragment.m107789k0(), new DestinationActivity.Store("AUTO_TRANSLATION"), null, false, false, null, 30, null);
                    }
                    return Unit.f175455a;
                }
            };
            this.f116672l = 1;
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
