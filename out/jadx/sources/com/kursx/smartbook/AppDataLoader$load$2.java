package com.kursx.smartbook;

import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.store.SendPaymentsUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.AppDataLoader$load$2", m151441f = "AppDataLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
final class AppDataLoader$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105109l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f105110m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AppDataLoader f105111n;

    /* JADX INFO: renamed from: com.kursx.smartbook.AppDataLoader$load$2$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/common/UserDto;", "payments", "", "", Scopes.PROFILE}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.AppDataLoader$load$2$1", m151441f = "AppDataLoader.kt", m151442l = {141}, m151443m = "invokeSuspend")
    static final class C143491 extends SuspendLambda implements Function3<List<? extends String>, UserDto, Continuation<? super Result<? extends UserDto>>, Object> {

        /* JADX INFO: renamed from: l */
        int f105112l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f105113m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f105114n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AppDataLoader f105115o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C143491(AppDataLoader appDataLoader, Continuation continuation) {
            super(3, continuation);
            this.f105115o = appDataLoader;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List list, UserDto userDto, Continuation continuation) {
            C143491 c143491 = new C143491(this.f105115o, continuation);
            c143491.f105113m = list;
            c143491.f105114n = userDto;
            return c143491.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f105112l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                List list = (List) this.f105113m;
                UserDto userDto = (UserDto) this.f105114n;
                SendPaymentsUseCase sendPaymentsUseCase = (SendPaymentsUseCase) this.f105115o.sendPaymentsUseCase.get();
                this.f105113m = null;
                this.f105112l = 1;
                obj = sendPaymentsUseCase.invoke(list, userDto, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppDataLoader$load$2(AppDataLoader appDataLoader, Continuation continuation) {
        super(2, continuation);
        this.f105111n = appDataLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppDataLoader$load$2 appDataLoader$load$2 = new AppDataLoader$load$2(this.f105111n, continuation);
        appDataLoader$load$2.f105110m = obj;
        return appDataLoader$load$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppDataLoader$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f105109l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        FlowKt.m159080L(FlowKt.m159111l(FlowKt.m159125z(((PurchasesChecker) this.f105111n.purchasesChecker.get()).getPurchasesJson()), FlowKt.m159125z(((Profile) this.f105111n.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).getUser()), new C143491(this.f105111n, null)), (CoroutineScope) this.f105110m);
        return Unit.f175455a;
    }
}
