package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.UpdatesManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$initUpdate$1", m151441f = "HomeViewModel.kt", m151442l = {431}, m151443m = "invokeSuspend")
final class HomeViewModel$initUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110233l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f110234m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HomeViewModel f110235n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f110236o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f110237p;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$initUpdate$1$2 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C148222 extends FunctionReferenceImpl implements Function1<HomeViewModelEvent, Unit> {
        C148222(Object obj) {
            super(1, obj, HomeViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
        }

        /* JADX INFO: renamed from: M */
        public final void m103503M(HomeViewModelEvent p2) {
            Intrinsics.m151744j(p2, "p0");
            ((HomeViewModel) this.receiver).m108184l(p2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m103503M((HomeViewModelEvent) obj);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$initUpdate$1(boolean z2, HomeViewModel homeViewModel, List list, int i3, Continuation continuation) {
        super(2, continuation);
        this.f110234m = z2;
        this.f110235n = homeViewModel;
        this.f110236o = list;
        this.f110237p = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final HomeViewModelEffect m103502i() {
        return HomeViewModelEffect.LaunchUpdateFlow.f110295a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$initUpdate$1(this.f110234m, this.f110235n, this.f110236o, this.f110237p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$initUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x006a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0087, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strE0;
        String str;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110233l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f110234m) {
                UpdatesManager updatesManager = this.f110235n.updatesManager;
                this.f110233l = 1;
                obj = updatesManager.m108564h(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                strE0 = CollectionsKt.m151091E0(CollectionsKt.m151103Q0(this.f110236o, ContextExtensionsKt.m101036h(this.f110235n.context)), StringUtils.COMMA, null, null, 0, null, null, 62, null);
                if (this.f110234m) {
                    str = ContextExtensionsKt.m101036h(this.f110235n.context) + " -> " + strE0;
                } else {
                    str = ContextExtensionsKt.m101035g(this.f110235n.context) + " -> " + this.f110237p;
                }
                this.f110235n.updateFlow.setValue(new HomeAdapterItem.AppUpdate(this.f110235n.stringResource.invoke(R.string.f117805m, str), new C148222(this.f110235n)));
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f110235n.m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel$initUpdate$1.m103502i();
                }
            });
        } else {
            strE0 = CollectionsKt.m151091E0(CollectionsKt.m151103Q0(this.f110236o, ContextExtensionsKt.m101036h(this.f110235n.context)), StringUtils.COMMA, null, null, 0, null, null, 62, null);
            if (this.f110234m) {
                str = ContextExtensionsKt.m101036h(this.f110235n.context) + " -> " + strE0;
            } else {
                str = ContextExtensionsKt.m101035g(this.f110235n.context) + " -> " + this.f110237p;
            }
            this.f110235n.updateFlow.setValue(new HomeAdapterItem.AppUpdate(this.f110235n.stringResource.invoke(R.string.f117805m, str), new C148222(this.f110235n)));
        }
        return Unit.f175455a;
    }
}
