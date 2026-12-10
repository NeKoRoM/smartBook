package com.kursx.smartbook.store.p223vm;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.store.RefreshPaymentTokens;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.vm.StoreViewModel$refreshUser$1", m151441f = "StoreViewModel.kt", m151442l = {118, 119}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class StoreViewModel$refreshUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f119470l;

    /* JADX INFO: renamed from: m */
    Object f119471m;

    /* JADX INFO: renamed from: n */
    int f119472n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ StoreViewModel f119473o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreViewModel$refreshUser$1(StoreViewModel storeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f119473o = storeViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final StoreViewModelEffect m109620i() {
        return StoreViewModelEffect.RefreshScreen.f119480a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StoreViewModel$refreshUser$1(this.f119473o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreViewModel$refreshUser$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StoreViewModel storeViewModel;
        Object value;
        Throwable thM150688e;
        UserDto userDto;
        String email;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119472n;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                storeViewModel = (StoreViewModel) this.f119471m;
                ResultKt.m150695b(obj);
            }
            value = ((Result) obj).getValue();
            if (Result.m150691i(value)) {
                storeViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.store.vm.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoreViewModel$refreshUser$1.m109620i();
                    }
                });
            }
            thM150688e = Result.m150688e(value);
            if (thM150688e != null) {
                if (thM150688e instanceof HttpException) {
                    HttpException httpException = (HttpException) thM150688e;
                    userDto = (UserDto) storeViewModel.com.google.android.gms.common.Scopes.PROFILE java.lang.String.getUser().getValue();
                    if (userDto != null) {
                        email = userDto.getEmail();
                    } else {
                        email = null;
                    }
                    LoggerKt.m108356c(new SmartBookHttpException(httpException, "refreshUser " + email), null, 2, null);
                } else if (thM150688e instanceof IOException) {
                    thM150688e.printStackTrace();
                } else {
                    LoggerKt.m108356c(thM150688e, null, 2, null);
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        RefreshPaymentTokens refreshPaymentTokens = this.f119473o.refreshPaymentTokens;
        this.f119472n = 1;
        obj = refreshPaymentTokens.invoke(this);
        if (obj == objF) {
            return objF;
        }
        Object value2 = ((Result) obj).getValue();
        StoreViewModel storeViewModel2 = this.f119473o;
        if (Result.m150691i(value2)) {
            ((Boolean) value2).booleanValue();
            RefreshUserUseCase refreshUserUseCase = storeViewModel2.refreshUserUseCase;
            this.f119470l = value2;
            this.f119471m = storeViewModel2;
            this.f119472n = 2;
            obj = refreshUserUseCase.invoke(this);
            if (obj == objF) {
                return objF;
            }
            storeViewModel = storeViewModel2;
            value = ((Result) obj).getValue();
            if (Result.m150691i(value)) {
                storeViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.store.vm.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoreViewModel$refreshUser$1.m109620i();
                    }
                });
            }
            thM150688e = Result.m150688e(value);
            if (thM150688e != null) {
                if (thM150688e instanceof HttpException) {
                    HttpException httpException2 = (HttpException) thM150688e;
                    userDto = (UserDto) storeViewModel.com.google.android.gms.common.Scopes.PROFILE java.lang.String.getUser().getValue();
                    if (userDto != null) {
                        email = userDto.getEmail();
                    } else {
                        email = null;
                    }
                    LoggerKt.m108356c(new SmartBookHttpException(httpException2, "refreshUser " + email), null, 2, null);
                } else if (thM150688e instanceof IOException) {
                    thM150688e.printStackTrace();
                } else {
                    LoggerKt.m108356c(thM150688e, null, 2, null);
                }
            }
        }
        return Unit.f175455a;
    }
}
