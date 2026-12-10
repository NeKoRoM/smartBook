package ru.yoomoney.sdk.auth.finishing.success.commands;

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
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/commands/LoginAcquireAuthorizationCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/finishing/success/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/finishing/success/commands/LoginAcquireAuthorizationCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/finishing/success/commands/LoginAcquireAuthorizationCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginAcquireAuthorizationCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginAcquireAuthorizationCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.commands.LoginAcquireAuthorizationCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.finishing.success.commands.LoginAcquireAuthorizationCommandExecutor", m151441f = "AuthFinishingSuccessCommands.kt", m151442l = {IronSourceConstants.RETRY_LIMIT, 66}, m151443m = "execute")
    public static final class C26461a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginAcquireAuthorizationCommandExecutor f188974a;

        /* JADX INFO: renamed from: b */
        public LoginAcquireAuthorizationCommand f188975b;

        /* JADX INFO: renamed from: c */
        public int f188976c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188977d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LoginAcquireAuthorizationCommandExecutor<ACTION> f188978e;

        /* JADX INFO: renamed from: f */
        public int f188979f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26461a(LoginAcquireAuthorizationCommandExecutor<ACTION> loginAcquireAuthorizationCommandExecutor, Continuation<? super C26461a> continuation) {
            super(continuation);
            this.f188978e = loginAcquireAuthorizationCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188977d = obj;
            this.f188979f |= Integer.MIN_VALUE;
            return this.f188978e.execute((LoginAcquireAuthorizationCommand) null, (Continuation) this);
        }
    }

    public LoginAcquireAuthorizationCommandExecutor(@NotNull LoginRepository loginRepository) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        this.loginRepository = loginRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:41:0x00a3). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.finishing.success.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginAcquireAuthorizationCommand<ACTION> loginAcquireAuthorizationCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26461a c26461a;
        LoginAcquireAuthorizationCommandExecutor<ACTION> loginAcquireAuthorizationCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends LoginAcquireAuthorizationResponse>, ACTION> transform;
        int i4;
        LoginAcquireAuthorizationCommandExecutor<ACTION> loginAcquireAuthorizationCommandExecutor2;
        LoginAcquireAuthorizationCommand<ACTION> loginAcquireAuthorizationCommand2;
        Object objValue;
        LoginAcquireAuthorizationErrorResponse loginAcquireAuthorizationErrorResponse;
        ProcessError error;
        Object objAcquireAuthorization;
        if (continuation instanceof C26461a) {
            c26461a = (C26461a) continuation;
            int i5 = c26461a.f188979f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26461a.f188979f = i5 - Integer.MIN_VALUE;
            } else {
                c26461a = new C26461a(this, continuation);
            }
        } else {
            c26461a = new C26461a(this, continuation);
        }
        Object obj = c26461a.f188977d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26461a.f188979f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            loginAcquireAuthorizationCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                LoginRepository loginRepository = loginAcquireAuthorizationCommandExecutor.loginRepository;
                String processId = loginAcquireAuthorizationCommand.getProcessId();
                c26461a.f188974a = loginAcquireAuthorizationCommandExecutor;
                c26461a.f188975b = loginAcquireAuthorizationCommand;
                c26461a.f188976c = i3;
                c26461a.f188979f = 1;
                objAcquireAuthorization = loginRepository.acquireAuthorization(processId, c26461a);
                if (objAcquireAuthorization == objF) {
                    return objF;
                }
                LoginAcquireAuthorizationCommandExecutor<ACTION> loginAcquireAuthorizationCommandExecutor3 = loginAcquireAuthorizationCommandExecutor;
                loginAcquireAuthorizationCommand2 = loginAcquireAuthorizationCommand;
                i4 = i3;
                obj = objAcquireAuthorization;
                loginAcquireAuthorizationCommandExecutor2 = loginAcquireAuthorizationCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof LoginAcquireAuthorizationErrorResponse) {
                    loginAcquireAuthorizationErrorResponse = (LoginAcquireAuthorizationErrorResponse) objValue;
                } else {
                    loginAcquireAuthorizationErrorResponse = null;
                }
                if (loginAcquireAuthorizationErrorResponse != null) {
                    error = loginAcquireAuthorizationErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = loginAcquireAuthorizationCommand2.getTransform();
            } else {
                transform = loginAcquireAuthorizationCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26461a.f188976c;
            loginAcquireAuthorizationCommand2 = c26461a.f188975b;
            loginAcquireAuthorizationCommandExecutor2 = c26461a.f188974a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginAcquireAuthorizationErrorResponse) {
                loginAcquireAuthorizationErrorResponse = (LoginAcquireAuthorizationErrorResponse) objValue;
            } else {
                loginAcquireAuthorizationErrorResponse = null;
            }
            if (loginAcquireAuthorizationErrorResponse != null) {
                error = loginAcquireAuthorizationErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = loginAcquireAuthorizationCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26461a.f188974a = loginAcquireAuthorizationCommandExecutor2;
                c26461a.f188975b = loginAcquireAuthorizationCommand2;
                c26461a.f188976c = i4;
                c26461a.f188979f = 2;
                if (DelayKt.m158438b(iIntValue, c26461a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26461a.f188976c;
        loginAcquireAuthorizationCommand2 = c26461a.f188975b;
        loginAcquireAuthorizationCommandExecutor2 = c26461a.f188974a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        loginAcquireAuthorizationCommand = loginAcquireAuthorizationCommand2;
        loginAcquireAuthorizationCommandExecutor = loginAcquireAuthorizationCommandExecutor2;
        if (i3 < 6) {
            LoginRepository loginRepository2 = loginAcquireAuthorizationCommandExecutor.loginRepository;
            String processId2 = loginAcquireAuthorizationCommand.getProcessId();
            c26461a.f188974a = loginAcquireAuthorizationCommandExecutor;
            c26461a.f188975b = loginAcquireAuthorizationCommand;
            c26461a.f188976c = i3;
            c26461a.f188979f = 1;
            objAcquireAuthorization = loginRepository2.acquireAuthorization(processId2, c26461a);
            if (objAcquireAuthorization == objF) {
                return objF;
            }
            LoginAcquireAuthorizationCommandExecutor<ACTION> loginAcquireAuthorizationCommandExecutor4 = loginAcquireAuthorizationCommandExecutor;
            loginAcquireAuthorizationCommand2 = loginAcquireAuthorizationCommand;
            i4 = i3;
            obj = objAcquireAuthorization;
            loginAcquireAuthorizationCommandExecutor2 = loginAcquireAuthorizationCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginAcquireAuthorizationErrorResponse) {
                loginAcquireAuthorizationErrorResponse = (LoginAcquireAuthorizationErrorResponse) objValue;
            } else {
                loginAcquireAuthorizationErrorResponse = null;
            }
            if (loginAcquireAuthorizationErrorResponse != null) {
                error = loginAcquireAuthorizationErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = loginAcquireAuthorizationCommand2.getTransform();
        } else {
            transform = loginAcquireAuthorizationCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
