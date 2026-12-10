package ru.yoomoney.sdk.auth.email.confirm.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/LoginConfirmEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/LoginConfirmEmailCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/LoginConfirmEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginConfirmEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginConfirmEmailCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {63, IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "execute")
    public static final class C26362a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginConfirmEmailCommandExecutor f188852a;

        /* JADX INFO: renamed from: b */
        public LoginConfirmEmailCommand f188853b;

        /* JADX INFO: renamed from: c */
        public int f188854c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188855d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LoginConfirmEmailCommandExecutor<ACTION> f188856e;

        /* JADX INFO: renamed from: f */
        public int f188857f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26362a(LoginConfirmEmailCommandExecutor<ACTION> loginConfirmEmailCommandExecutor, Continuation<? super C26362a> continuation) {
            super(continuation);
            this.f188856e = loginConfirmEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188855d = obj;
            this.f188857f |= Integer.MIN_VALUE;
            return this.f188856e.execute((LoginConfirmEmailCommand) null, (Continuation) this);
        }
    }

    public LoginConfirmEmailCommandExecutor(@NotNull LoginRepository loginRepository) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        this.loginRepository = loginRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:41:0x00ac). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginConfirmEmailCommand<ACTION> loginConfirmEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26362a c26362a;
        LoginConfirmEmailCommandExecutor<ACTION> loginConfirmEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends LoginConfirmEmailResponse>, ACTION> transform;
        int i4;
        LoginConfirmEmailCommandExecutor<ACTION> loginConfirmEmailCommandExecutor2;
        LoginConfirmEmailCommand<ACTION> loginConfirmEmailCommand2;
        Object objValue;
        LoginConfirmEmailErrorResponse loginConfirmEmailErrorResponse;
        ProcessError error;
        Object objConfirmEmail;
        if (continuation instanceof C26362a) {
            c26362a = (C26362a) continuation;
            int i5 = c26362a.f188857f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26362a.f188857f = i5 - Integer.MIN_VALUE;
            } else {
                c26362a = new C26362a(this, continuation);
            }
        } else {
            c26362a = new C26362a(this, continuation);
        }
        Object obj = c26362a.f188855d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26362a.f188857f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            loginConfirmEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                LoginRepository loginRepository = loginConfirmEmailCommandExecutor.loginRepository;
                String processId = loginConfirmEmailCommand.getProcessId();
                LoginConfirmEmailRequest loginConfirmEmailRequest = new LoginConfirmEmailRequest(loginConfirmEmailCommand.getCode());
                c26362a.f188852a = loginConfirmEmailCommandExecutor;
                c26362a.f188853b = loginConfirmEmailCommand;
                c26362a.f188854c = i3;
                c26362a.f188857f = 1;
                objConfirmEmail = loginRepository.confirmEmail(processId, loginConfirmEmailRequest, c26362a);
                if (objConfirmEmail == objF) {
                    return objF;
                }
                LoginConfirmEmailCommandExecutor<ACTION> loginConfirmEmailCommandExecutor3 = loginConfirmEmailCommandExecutor;
                loginConfirmEmailCommand2 = loginConfirmEmailCommand;
                i4 = i3;
                obj = objConfirmEmail;
                loginConfirmEmailCommandExecutor2 = loginConfirmEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof LoginConfirmEmailErrorResponse) {
                    loginConfirmEmailErrorResponse = (LoginConfirmEmailErrorResponse) objValue;
                } else {
                    loginConfirmEmailErrorResponse = null;
                }
                if (loginConfirmEmailErrorResponse != null) {
                    error = loginConfirmEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = loginConfirmEmailCommand2.getTransform();
            } else {
                transform = loginConfirmEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26362a.f188854c;
            loginConfirmEmailCommand2 = c26362a.f188853b;
            loginConfirmEmailCommandExecutor2 = c26362a.f188852a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginConfirmEmailErrorResponse) {
                loginConfirmEmailErrorResponse = (LoginConfirmEmailErrorResponse) objValue;
            } else {
                loginConfirmEmailErrorResponse = null;
            }
            if (loginConfirmEmailErrorResponse != null) {
                error = loginConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = loginConfirmEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26362a.f188852a = loginConfirmEmailCommandExecutor2;
                c26362a.f188853b = loginConfirmEmailCommand2;
                c26362a.f188854c = i4;
                c26362a.f188857f = 2;
                if (DelayKt.m158438b(iIntValue, c26362a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26362a.f188854c;
        loginConfirmEmailCommand2 = c26362a.f188853b;
        loginConfirmEmailCommandExecutor2 = c26362a.f188852a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        loginConfirmEmailCommand = loginConfirmEmailCommand2;
        loginConfirmEmailCommandExecutor = loginConfirmEmailCommandExecutor2;
        if (i3 < 6) {
            LoginRepository loginRepository2 = loginConfirmEmailCommandExecutor.loginRepository;
            String processId2 = loginConfirmEmailCommand.getProcessId();
            LoginConfirmEmailRequest loginConfirmEmailRequest2 = new LoginConfirmEmailRequest(loginConfirmEmailCommand.getCode());
            c26362a.f188852a = loginConfirmEmailCommandExecutor;
            c26362a.f188853b = loginConfirmEmailCommand;
            c26362a.f188854c = i3;
            c26362a.f188857f = 1;
            objConfirmEmail = loginRepository2.confirmEmail(processId2, loginConfirmEmailRequest2, c26362a);
            if (objConfirmEmail == objF) {
                return objF;
            }
            LoginConfirmEmailCommandExecutor<ACTION> loginConfirmEmailCommandExecutor4 = loginConfirmEmailCommandExecutor;
            loginConfirmEmailCommand2 = loginConfirmEmailCommand;
            i4 = i3;
            obj = objConfirmEmail;
            loginConfirmEmailCommandExecutor2 = loginConfirmEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginConfirmEmailErrorResponse) {
                loginConfirmEmailErrorResponse = (LoginConfirmEmailErrorResponse) objValue;
            } else {
                loginConfirmEmailErrorResponse = null;
            }
            if (loginConfirmEmailErrorResponse != null) {
                error = loginConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = loginConfirmEmailCommand2.getTransform();
        } else {
            transform = loginConfirmEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
