package com.kursx.smartbook.auth;

import androidx.p504lifecycle.ViewModel;
import com.kursx.smartbook.auth.usecase.GoogleAuthUseCase;
import com.kursx.smartbook.auth.usecase.LoginUseCase;
import com.kursx.smartbook.auth.usecase.ResetPasswordUseCase;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001dB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0011\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/auth/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/auth/usecase/GoogleAuthUseCase;", "googleAuth", "Lcom/kursx/smartbook/auth/usecase/LoginUseCase;", "loginUseCase", "Lcom/kursx/smartbook/auth/usecase/ResetPasswordUseCase;", "resetPasswordUseCase", "<init>", "(Lcom/kursx/smartbook/auth/usecase/GoogleAuthUseCase;Lcom/kursx/smartbook/auth/usecase/LoginUseCase;Lcom/kursx/smartbook/auth/usecase/ResetPasswordUseCase;)V", "", "email", "password", "Lkotlin/Result;", "Lcom/kursx/smartbook/shared/dto/UserResponse;", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "token", "Lcom/kursx/smartbook/common/UserDto;", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "i", "c", "Lcom/kursx/smartbook/auth/usecase/GoogleAuthUseCase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/auth/usecase/LoginUseCase;", "f", "Lcom/kursx/smartbook/auth/usecase/ResetPasswordUseCase;", "Factory", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LoginViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final GoogleAuthUseCase googleAuth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LoginUseCase loginUseCase;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ResetPasswordUseCase resetPasswordUseCase;

    /* JADX INFO: loaded from: classes7.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/auth/LoginViewModel$Factory;", "", "Lcom/kursx/smartbook/auth/LoginViewModel;", "a", "()Lcom/kursx/smartbook/auth/LoginViewModel;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        LoginViewModel mo99713a();
    }

    public LoginViewModel(GoogleAuthUseCase googleAuth, LoginUseCase loginUseCase, ResetPasswordUseCase resetPasswordUseCase) {
        Intrinsics.m151744j(googleAuth, "googleAuth");
        Intrinsics.m151744j(loginUseCase, "loginUseCase");
        Intrinsics.m151744j(resetPasswordUseCase, "resetPasswordUseCase");
        this.googleAuth = googleAuth;
        this.loginUseCase = loginUseCase;
        this.resetPasswordUseCase = resetPasswordUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m100135g(String str, Continuation continuation) {
        LoginViewModel$google$1 loginViewModel$google$1;
        if (continuation instanceof LoginViewModel$google$1) {
            loginViewModel$google$1 = (LoginViewModel$google$1) continuation;
            int i3 = loginViewModel$google$1.f105770n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$google$1.f105770n = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$google$1 = new LoginViewModel$google$1(this, continuation);
            }
        } else {
            loginViewModel$google$1 = new LoginViewModel$google$1(this, continuation);
        }
        Object objInvoke = loginViewModel$google$1.f105768l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = loginViewModel$google$1.f105770n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objInvoke);
                Result.Companion companion = Result.INSTANCE;
                GoogleAuthUseCase googleAuthUseCase = this.googleAuth;
                loginViewModel$google$1.f105770n = 1;
                objInvoke = googleAuthUseCase.invoke(str, loginViewModel$google$1);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            return Result.m150685b((UserDto) objInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m100136h(String str, String str2, Continuation continuation) {
        LoginViewModel$login$1 loginViewModel$login$1;
        if (continuation instanceof LoginViewModel$login$1) {
            loginViewModel$login$1 = (LoginViewModel$login$1) continuation;
            int i3 = loginViewModel$login$1.f105773n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$login$1.f105773n = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$login$1 = new LoginViewModel$login$1(this, continuation);
            }
        } else {
            loginViewModel$login$1 = new LoginViewModel$login$1(this, continuation);
        }
        Object objInvoke = loginViewModel$login$1.f105771l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = loginViewModel$login$1.f105773n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objInvoke);
                Result.Companion companion = Result.INSTANCE;
                LoginUseCase loginUseCase = this.loginUseCase;
                loginViewModel$login$1.f105773n = 1;
                objInvoke = loginUseCase.invoke(str, str2, loginViewModel$login$1);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m100137i(String str, Continuation continuation) {
        LoginViewModel$resetPassword$1 loginViewModel$resetPassword$1;
        if (continuation instanceof LoginViewModel$resetPassword$1) {
            loginViewModel$resetPassword$1 = (LoginViewModel$resetPassword$1) continuation;
            int i3 = loginViewModel$resetPassword$1.f105776n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loginViewModel$resetPassword$1.f105776n = i3 - Integer.MIN_VALUE;
            } else {
                loginViewModel$resetPassword$1 = new LoginViewModel$resetPassword$1(this, continuation);
            }
        } else {
            loginViewModel$resetPassword$1 = new LoginViewModel$resetPassword$1(this, continuation);
        }
        Object obj = loginViewModel$resetPassword$1.f105774l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = loginViewModel$resetPassword$1.f105776n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                Result.Companion companion = Result.INSTANCE;
                ResetPasswordUseCase resetPasswordUseCase = this.resetPasswordUseCase;
                loginViewModel$resetPassword$1.f105776n = 1;
                if (resetPasswordUseCase.invoke(str, loginViewModel$resetPassword$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(th));
        }
    }
}
