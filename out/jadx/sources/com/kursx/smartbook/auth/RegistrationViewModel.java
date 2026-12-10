package com.kursx.smartbook.auth;

import androidx.p504lifecycle.ViewModel;
import com.kursx.smartbook.auth.usecase.RegistrationUseCase;
import com.kursx.smartbook.shared.dto.UserResponse;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/auth/RegistrationViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/auth/usecase/RegistrationUseCase;", "registrationUseCase", "<init>", "(Lcom/kursx/smartbook/auth/usecase/RegistrationUseCase;)V", "", "email", "password", "Lkotlin/Result;", "Lcom/kursx/smartbook/shared/dto/UserResponse;", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/kursx/smartbook/auth/usecase/RegistrationUseCase;", "Factory", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RegistrationViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RegistrationUseCase registrationUseCase;

    /* JADX INFO: loaded from: classes7.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/auth/RegistrationViewModel$Factory;", "", "Lcom/kursx/smartbook/auth/RegistrationViewModel;", "a", "()Lcom/kursx/smartbook/auth/RegistrationViewModel;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        RegistrationViewModel mo99720a();
    }

    public RegistrationViewModel(RegistrationUseCase registrationUseCase) {
        Intrinsics.m151744j(registrationUseCase, "registrationUseCase");
        this.registrationUseCase = registrationUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m100140g(String str, String str2, Continuation continuation) {
        RegistrationViewModel$register$1 registrationViewModel$register$1;
        if (continuation instanceof RegistrationViewModel$register$1) {
            registrationViewModel$register$1 = (RegistrationViewModel$register$1) continuation;
            int i3 = registrationViewModel$register$1.f105816n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                registrationViewModel$register$1.f105816n = i3 - Integer.MIN_VALUE;
            } else {
                registrationViewModel$register$1 = new RegistrationViewModel$register$1(this, continuation);
            }
        } else {
            registrationViewModel$register$1 = new RegistrationViewModel$register$1(this, continuation);
        }
        Object objInvoke = registrationViewModel$register$1.f105814l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = registrationViewModel$register$1.f105816n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objInvoke);
                Result.Companion companion = Result.INSTANCE;
                RegistrationUseCase registrationUseCase = this.registrationUseCase;
                registrationViewModel$register$1.f105816n = 1;
                objInvoke = registrationUseCase.invoke(str, str2, registrationViewModel$register$1);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            return Result.m150685b((UserResponse) objInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }
}
