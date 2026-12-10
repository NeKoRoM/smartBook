package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/LoginConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/LoginConfirmPhoneCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/LoginConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, 77}, m151443m = "execute")
    public static final class C26675a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginConfirmPhoneCommandExecutor f189341a;

        /* JADX INFO: renamed from: b */
        public LoginConfirmPhoneCommand f189342b;

        /* JADX INFO: renamed from: c */
        public int f189343c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189344d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LoginConfirmPhoneCommandExecutor<ACTION> f189345e;

        /* JADX INFO: renamed from: f */
        public int f189346f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26675a(LoginConfirmPhoneCommandExecutor<ACTION> loginConfirmPhoneCommandExecutor, Continuation<? super C26675a> continuation) {
            super(continuation);
            this.f189345e = loginConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189344d = obj;
            this.f189346f |= Integer.MIN_VALUE;
            return this.f189345e.execute((LoginConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public LoginConfirmPhoneCommandExecutor(@NotNull LoginRepository loginRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginConfirmPhoneCommand<ACTION> loginConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26675a c26675a;
        LoginConfirmPhoneCommandExecutor<ACTION> loginConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends LoginConfirmPhoneResponse>, ACTION> transform;
        int i4;
        LoginConfirmPhoneCommandExecutor<ACTION> loginConfirmPhoneCommandExecutor2;
        LoginConfirmPhoneCommand<ACTION> loginConfirmPhoneCommand2;
        Object objValue;
        LoginConfirmPhoneErrorResponse loginConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26675a) {
            c26675a = (C26675a) continuation;
            int i5 = c26675a.f189346f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26675a.f189346f = i5 - Integer.MIN_VALUE;
            } else {
                c26675a = new C26675a(this, continuation);
            }
        } else {
            c26675a = new C26675a(this, continuation);
        }
        Object obj = c26675a.f189344d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26675a.f189346f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            loginConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                LoginRepository loginRepository = loginConfirmPhoneCommandExecutor.loginRepository;
                String processId = loginConfirmPhoneCommand.getProcessId();
                LoginConfirmPhoneRequest loginConfirmPhoneRequest = new LoginConfirmPhoneRequest(loginConfirmPhoneCommand.getCode());
                c26675a.f189341a = loginConfirmPhoneCommandExecutor;
                c26675a.f189342b = loginConfirmPhoneCommand;
                c26675a.f189343c = i3;
                c26675a.f189346f = 1;
                objConfirmPhone = loginRepository.confirmPhone(processId, loginConfirmPhoneRequest, c26675a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                LoginConfirmPhoneCommandExecutor<ACTION> loginConfirmPhoneCommandExecutor3 = loginConfirmPhoneCommandExecutor;
                loginConfirmPhoneCommand2 = loginConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                loginConfirmPhoneCommandExecutor2 = loginConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof LoginConfirmPhoneErrorResponse) {
                    loginConfirmPhoneErrorResponse = (LoginConfirmPhoneErrorResponse) objValue;
                } else {
                    loginConfirmPhoneErrorResponse = null;
                }
                if (loginConfirmPhoneErrorResponse != null) {
                    error = loginConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = loginConfirmPhoneCommand2.getTransform();
            } else {
                transform = loginConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26675a.f189343c;
            loginConfirmPhoneCommand2 = c26675a.f189342b;
            loginConfirmPhoneCommandExecutor2 = c26675a.f189341a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginConfirmPhoneErrorResponse) {
                loginConfirmPhoneErrorResponse = (LoginConfirmPhoneErrorResponse) objValue;
            } else {
                loginConfirmPhoneErrorResponse = null;
            }
            if (loginConfirmPhoneErrorResponse != null) {
                error = loginConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = loginConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26675a.f189341a = loginConfirmPhoneCommandExecutor2;
                c26675a.f189342b = loginConfirmPhoneCommand2;
                c26675a.f189343c = i4;
                c26675a.f189346f = 2;
                if (DelayKt.m158438b(iIntValue, c26675a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26675a.f189343c;
        loginConfirmPhoneCommand2 = c26675a.f189342b;
        loginConfirmPhoneCommandExecutor2 = c26675a.f189341a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        loginConfirmPhoneCommand = loginConfirmPhoneCommand2;
        loginConfirmPhoneCommandExecutor = loginConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            LoginRepository loginRepository2 = loginConfirmPhoneCommandExecutor.loginRepository;
            String processId2 = loginConfirmPhoneCommand.getProcessId();
            LoginConfirmPhoneRequest loginConfirmPhoneRequest2 = new LoginConfirmPhoneRequest(loginConfirmPhoneCommand.getCode());
            c26675a.f189341a = loginConfirmPhoneCommandExecutor;
            c26675a.f189342b = loginConfirmPhoneCommand;
            c26675a.f189343c = i3;
            c26675a.f189346f = 1;
            objConfirmPhone = loginRepository2.confirmPhone(processId2, loginConfirmPhoneRequest2, c26675a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            LoginConfirmPhoneCommandExecutor<ACTION> loginConfirmPhoneCommandExecutor4 = loginConfirmPhoneCommandExecutor;
            loginConfirmPhoneCommand2 = loginConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            loginConfirmPhoneCommandExecutor2 = loginConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof LoginConfirmPhoneErrorResponse) {
                loginConfirmPhoneErrorResponse = (LoginConfirmPhoneErrorResponse) objValue;
            } else {
                loginConfirmPhoneErrorResponse = null;
            }
            if (loginConfirmPhoneErrorResponse != null) {
                error = loginConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = loginConfirmPhoneCommand2.getTransform();
        } else {
            transform = loginConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
