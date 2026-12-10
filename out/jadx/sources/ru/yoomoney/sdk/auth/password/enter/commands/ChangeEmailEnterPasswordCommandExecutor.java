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
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeEnterPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeEnterPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/commands/ChangeEmailEnterPasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/enter/commands/ChangeEmailEnterPasswordCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/enter/commands/ChangeEmailEnterPasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailEnterPasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailEnterPasswordCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.enter.commands.ChangeEmailEnterPasswordCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.enter.commands.ChangeEmailEnterPasswordCommandExecutor", m151441f = "PasswordEnterCommands.kt", m151442l = {75, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "execute")
    public static final class C26626a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailEnterPasswordCommandExecutor f189232a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailEnterPasswordCommand f189233b;

        /* JADX INFO: renamed from: c */
        public int f189234c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189235d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailEnterPasswordCommandExecutor<ACTION> f189236e;

        /* JADX INFO: renamed from: f */
        public int f189237f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26626a(ChangeEmailEnterPasswordCommandExecutor<ACTION> changeEmailEnterPasswordCommandExecutor, Continuation<? super C26626a> continuation) {
            super(continuation);
            this.f189236e = changeEmailEnterPasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189235d = obj;
            this.f189237f |= Integer.MIN_VALUE;
            return this.f189236e.execute((ChangeEmailEnterPasswordCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailEnterPasswordCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        this.emailChangeRepository = emailChangeRepository;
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
    public Object execute(@NotNull ChangeEmailEnterPasswordCommand<ACTION> changeEmailEnterPasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26626a c26626a;
        ChangeEmailEnterPasswordCommandExecutor<ACTION> changeEmailEnterPasswordCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeEnterPasswordResponse>, ACTION> transform;
        int i4;
        ChangeEmailEnterPasswordCommandExecutor<ACTION> changeEmailEnterPasswordCommandExecutor2;
        ChangeEmailEnterPasswordCommand<ACTION> changeEmailEnterPasswordCommand2;
        Object objValue;
        EmailChangeEnterPasswordErrorResponse emailChangeEnterPasswordErrorResponse;
        ProcessError error;
        Object objEnterPassword;
        if (continuation instanceof C26626a) {
            c26626a = (C26626a) continuation;
            int i5 = c26626a.f189237f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26626a.f189237f = i5 - Integer.MIN_VALUE;
            } else {
                c26626a = new C26626a(this, continuation);
            }
        } else {
            c26626a = new C26626a(this, continuation);
        }
        Object obj = c26626a.f189235d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26626a.f189237f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailEnterPasswordCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailEnterPasswordCommandExecutor.emailChangeRepository;
                String processId = changeEmailEnterPasswordCommand.getProcessId();
                EmailChangeEnterPasswordRequest emailChangeEnterPasswordRequest = new EmailChangeEnterPasswordRequest(changeEmailEnterPasswordCommand.getPassword());
                c26626a.f189232a = changeEmailEnterPasswordCommandExecutor;
                c26626a.f189233b = changeEmailEnterPasswordCommand;
                c26626a.f189234c = i3;
                c26626a.f189237f = 1;
                objEnterPassword = emailChangeRepository.enterPassword(processId, emailChangeEnterPasswordRequest, c26626a);
                if (objEnterPassword == objF) {
                    return objF;
                }
                ChangeEmailEnterPasswordCommandExecutor<ACTION> changeEmailEnterPasswordCommandExecutor3 = changeEmailEnterPasswordCommandExecutor;
                changeEmailEnterPasswordCommand2 = changeEmailEnterPasswordCommand;
                i4 = i3;
                obj = objEnterPassword;
                changeEmailEnterPasswordCommandExecutor2 = changeEmailEnterPasswordCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeEnterPasswordErrorResponse) {
                    emailChangeEnterPasswordErrorResponse = (EmailChangeEnterPasswordErrorResponse) objValue;
                } else {
                    emailChangeEnterPasswordErrorResponse = null;
                }
                if (emailChangeEnterPasswordErrorResponse != null) {
                    error = emailChangeEnterPasswordErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailEnterPasswordCommand2.getTransform();
            } else {
                transform = changeEmailEnterPasswordCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26626a.f189234c;
            changeEmailEnterPasswordCommand2 = c26626a.f189233b;
            changeEmailEnterPasswordCommandExecutor2 = c26626a.f189232a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeEnterPasswordErrorResponse) {
                emailChangeEnterPasswordErrorResponse = (EmailChangeEnterPasswordErrorResponse) objValue;
            } else {
                emailChangeEnterPasswordErrorResponse = null;
            }
            if (emailChangeEnterPasswordErrorResponse != null) {
                error = emailChangeEnterPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailEnterPasswordCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26626a.f189232a = changeEmailEnterPasswordCommandExecutor2;
                c26626a.f189233b = changeEmailEnterPasswordCommand2;
                c26626a.f189234c = i4;
                c26626a.f189237f = 2;
                if (DelayKt.m158438b(iIntValue, c26626a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26626a.f189234c;
        changeEmailEnterPasswordCommand2 = c26626a.f189233b;
        changeEmailEnterPasswordCommandExecutor2 = c26626a.f189232a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailEnterPasswordCommand = changeEmailEnterPasswordCommand2;
        changeEmailEnterPasswordCommandExecutor = changeEmailEnterPasswordCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailEnterPasswordCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailEnterPasswordCommand.getProcessId();
            EmailChangeEnterPasswordRequest emailChangeEnterPasswordRequest2 = new EmailChangeEnterPasswordRequest(changeEmailEnterPasswordCommand.getPassword());
            c26626a.f189232a = changeEmailEnterPasswordCommandExecutor;
            c26626a.f189233b = changeEmailEnterPasswordCommand;
            c26626a.f189234c = i3;
            c26626a.f189237f = 1;
            objEnterPassword = emailChangeRepository2.enterPassword(processId2, emailChangeEnterPasswordRequest2, c26626a);
            if (objEnterPassword == objF) {
                return objF;
            }
            ChangeEmailEnterPasswordCommandExecutor<ACTION> changeEmailEnterPasswordCommandExecutor4 = changeEmailEnterPasswordCommandExecutor;
            changeEmailEnterPasswordCommand2 = changeEmailEnterPasswordCommand;
            i4 = i3;
            obj = objEnterPassword;
            changeEmailEnterPasswordCommandExecutor2 = changeEmailEnterPasswordCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeEnterPasswordErrorResponse) {
                emailChangeEnterPasswordErrorResponse = (EmailChangeEnterPasswordErrorResponse) objValue;
            } else {
                emailChangeEnterPasswordErrorResponse = null;
            }
            if (emailChangeEnterPasswordErrorResponse != null) {
                error = emailChangeEnterPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailEnterPasswordCommand2.getTransform();
        } else {
            transform = changeEmailEnterPasswordCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
