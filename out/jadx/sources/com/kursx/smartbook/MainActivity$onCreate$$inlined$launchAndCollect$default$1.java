package com.kursx.smartbook;

import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.routing.Router;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.MainActivity$onCreate$$inlined$launchAndCollect$default$1", m151441f = "MainActivity.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class MainActivity$onCreate$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105467l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f105468m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f105469n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MainActivity f105470o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$onCreate$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, MainActivity mainActivity) {
        super(2, continuation);
        this.f105469n = flow;
        this.f105470o = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MainActivity$onCreate$$inlined$launchAndCollect$default$1 mainActivity$onCreate$$inlined$launchAndCollect$default$1 = new MainActivity$onCreate$$inlined$launchAndCollect$default$1(this.f105469n, continuation, this.f105470o);
        mainActivity$onCreate$$inlined$launchAndCollect$default$1.f105468m = obj;
        return mainActivity$onCreate$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MainActivity$onCreate$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105467l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f105468m;
            Flow flow = this.f105469n;
            final MainActivity mainActivity = this.f105470o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    StoreViewModelEffect storeViewModelEffect = (StoreViewModelEffect) obj2;
                    if (!(storeViewModelEffect instanceof StoreViewModelEffect.RefreshScreen)) {
                        if (storeViewModelEffect instanceof StoreViewModelEffect.ShowStoreSite) {
                            Router routerM99958O0 = mainActivity.m99958O0();
                            String url = mainActivity.m99957N0().getUrl();
                            UserDto userDto = (UserDto) mainActivity.m99953J0().getUser().getValue();
                            Router.DefaultImpls.m108933b(routerM99958O0, url + "/payments/donate?email=" + (userDto != null ? userDto.getEmail() : null), null, 2, null);
                        } else if (storeViewModelEffect instanceof StoreViewModelEffect.ShowSuccess) {
                            DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                            MainActivity mainActivity2 = mainActivity;
                            String string = mainActivity2.getString(com.kursx.smartbook.shared.R.string.f117919y5);
                            Intrinsics.m151743i(string, "getString(...)");
                            dialogBuilder.m108238l(mainActivity2, string);
                            mainActivity.m99956M0().m109373g();
                        } else {
                            if (!(storeViewModelEffect instanceof StoreViewModelEffect.ShowUserDialog)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            UserDialog.m100145d(mainActivity.m99962S0(), mainActivity, null, 2, null);
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f105467l = 1;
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
