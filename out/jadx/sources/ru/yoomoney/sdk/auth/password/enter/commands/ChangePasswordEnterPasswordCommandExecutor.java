package ru.yoomoney.sdk.auth.password.enter.commands;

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
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/commands/ChangePasswordEnterPasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/enter/commands/ChangePasswordEnterPasswordCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/enter/commands/ChangePasswordEnterPasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordEnterPasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordEnterPasswordCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.enter.commands.ChangePasswordEnterPasswordCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.enter.commands.ChangePasswordEnterPasswordCommandExecutor", m151441f = "PasswordEnterCommands.kt", m151442l = {143, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED}, m151443m = "execute")
    public static final class C26627a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordEnterPasswordCommandExecutor f189238a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordEnterPasswordCommand f189239b;

        /* JADX INFO: renamed from: c */
        public int f189240c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189241d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordEnterPasswordCommandExecutor<ACTION> f189242e;

        /* JADX INFO: renamed from: f */
        public int f189243f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26627a(ChangePasswordEnterPasswordCommandExecutor<ACTION> changePasswordEnterPasswordCommandExecutor, Continuation<? super C26627a> continuation) {
            super(continuation);
            this.f189242e = changePasswordEnterPasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189241d = obj;
            this.f189243f |= Integer.MIN_VALUE;
            return this.f189242e.execute((ChangePasswordEnterPasswordCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordEnterPasswordCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        this.passwordChangeRepository = passwordChangeRepository;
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
    @Override // ru.yoomoney.sdk.auth.password.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangePasswordEnterPasswordCommand<ACTION> changePasswordEnterPasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26627a c26627a;
        ChangePasswordEnterPasswordCommandExecutor<ACTION> changePasswordEnterPasswordCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeEnterPasswordResponse>, ACTION> transform;
        int i4;
        ChangePasswordEnterPasswordCommandExecutor<ACTION> changePasswordEnterPasswordCommandExecutor2;
        ChangePasswordEnterPasswordCommand<ACTION> changePasswordEnterPasswordCommand2;
        Object objValue;
        PasswordChangeEnterPasswordErrorResponse passwordChangeEnterPasswordErrorResponse;
        ProcessError error;
        Object objEnterPassword;
        if (continuation instanceof C26627a) {
            c26627a = (C26627a) continuation;
            int i5 = c26627a.f189243f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26627a.f189243f = i5 - Integer.MIN_VALUE;
            } else {
                c26627a = new C26627a(this, continuation);
            }
        } else {
            c26627a = new C26627a(this, continuation);
        }
        Object obj = c26627a.f189241d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26627a.f189243f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordEnterPasswordCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordEnterPasswordCommandExecutor.passwordChangeRepository;
                String processId = changePasswordEnterPasswordCommand.getProcessId();
                PasswordChangeEnterPasswordRequest passwordChangeEnterPasswordRequest = new PasswordChangeEnterPasswordRequest(changePasswordEnterPasswordCommand.getPassword());
                c26627a.f189238a = changePasswordEnterPasswordCommandExecutor;
                c26627a.f189239b = changePasswordEnterPasswordCommand;
                c26627a.f189240c = i3;
                c26627a.f189243f = 1;
                objEnterPassword = passwordChangeRepository.enterPassword(processId, passwordChangeEnterPasswordRequest, c26627a);
                if (objEnterPassword == objF) {
                    return objF;
                }
                ChangePasswordEnterPasswordCommandExecutor<ACTION> changePasswordEnterPasswordCommandExecutor3 = changePasswordEnterPasswordCommandExecutor;
                changePasswordEnterPasswordCommand2 = changePasswordEnterPasswordCommand;
                i4 = i3;
                obj = objEnterPassword;
                changePasswordEnterPasswordCommandExecutor2 = changePasswordEnterPasswordCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeEnterPasswordErrorResponse) {
                    passwordChangeEnterPasswordErrorResponse = (PasswordChangeEnterPasswordErrorResponse) objValue;
                } else {
                    passwordChangeEnterPasswordErrorResponse = null;
                }
                if (passwordChangeEnterPasswordErrorResponse != null) {
                    error = passwordChangeEnterPasswordErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordEnterPasswordCommand2.getTransform();
            } else {
                transform = changePasswordEnterPasswordCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26627a.f189240c;
            changePasswordEnterPasswordCommand2 = c26627a.f189239b;
            changePasswordEnterPasswordCommandExecutor2 = c26627a.f189238a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeEnterPasswordErrorResponse) {
                passwordChangeEnterPasswordErrorResponse = (PasswordChangeEnterPasswordErrorResponse) objValue;
            } else {
                passwordChangeEnterPasswordErrorResponse = null;
            }
            if (passwordChangeEnterPasswordErrorResponse != null) {
                error = passwordChangeEnterPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordEnterPasswordCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26627a.f189238a = changePasswordEnterPasswordCommandExecutor2;
                c26627a.f189239b = changePasswordEnterPasswordCommand2;
                c26627a.f189240c = i4;
                c26627a.f189243f = 2;
                if (DelayKt.m158438b(iIntValue, c26627a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26627a.f189240c;
        changePasswordEnterPasswordCommand2 = c26627a.f189239b;
        changePasswordEnterPasswordCommandExecutor2 = c26627a.f189238a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordEnterPasswordCommand = changePasswordEnterPasswordCommand2;
        changePasswordEnterPasswordCommandExecutor = changePasswordEnterPasswordCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordEnterPasswordCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordEnterPasswordCommand.getProcessId();
            PasswordChangeEnterPasswordRequest passwordChangeEnterPasswordRequest2 = new PasswordChangeEnterPasswordRequest(changePasswordEnterPasswordCommand.getPassword());
            c26627a.f189238a = changePasswordEnterPasswordCommandExecutor;
            c26627a.f189239b = changePasswordEnterPasswordCommand;
            c26627a.f189240c = i3;
            c26627a.f189243f = 1;
            objEnterPassword = passwordChangeRepository2.enterPassword(processId2, passwordChangeEnterPasswordRequest2, c26627a);
            if (objEnterPassword == objF) {
                return objF;
            }
            ChangePasswordEnterPasswordCommandExecutor<ACTION> changePasswordEnterPasswordCommandExecutor4 = changePasswordEnterPasswordCommandExecutor;
            changePasswordEnterPasswordCommand2 = changePasswordEnterPasswordCommand;
            i4 = i3;
            obj = objEnterPassword;
            changePasswordEnterPasswordCommandExecutor2 = changePasswordEnterPasswordCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeEnterPasswordErrorResponse) {
                passwordChangeEnterPasswordErrorResponse = (PasswordChangeEnterPasswordErrorResponse) objValue;
            } else {
                passwordChangeEnterPasswordErrorResponse = null;
            }
            if (passwordChangeEnterPasswordErrorResponse != null) {
                error = passwordChangeEnterPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordEnterPasswordCommand2.getTransform();
        } else {
            transform = changePasswordEnterPasswordCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
