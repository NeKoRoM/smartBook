package ru.yoomoney.sdk.auth.email.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailForgotCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailForgotCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailForgotCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordConfirmEmailForgotCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailForgotCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailForgotCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {361, 367}, m151443m = "execute")
    public static final class C26358a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordConfirmEmailForgotCommandExecutor f188830a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordConfirmEmailForgotCommand f188831b;

        /* JADX INFO: renamed from: c */
        public int f188832c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188833d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> f188834e;

        /* JADX INFO: renamed from: f */
        public int f188835f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26358a(ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> changePasswordConfirmEmailForgotCommandExecutor, Continuation<? super C26358a> continuation) {
            super(continuation);
            this.f188834e = changePasswordConfirmEmailForgotCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188833d = obj;
            this.f188835f |= Integer.MIN_VALUE;
            return this.f188834e.execute((ChangePasswordConfirmEmailForgotCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordConfirmEmailForgotCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        this.passwordChangeRepository = passwordChangeRepository;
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
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangePasswordConfirmEmailForgotCommand<ACTION> changePasswordConfirmEmailForgotCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26358a c26358a;
        ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> changePasswordConfirmEmailForgotCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeConfirmEmailForgotResponse>, ACTION> transform;
        int i4;
        ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> changePasswordConfirmEmailForgotCommandExecutor2;
        ChangePasswordConfirmEmailForgotCommand<ACTION> changePasswordConfirmEmailForgotCommand2;
        Object objValue;
        PasswordChangeConfirmEmailForgotErrorResponse passwordChangeConfirmEmailForgotErrorResponse;
        ProcessError error;
        Object objConfirmEmailForgot;
        if (continuation instanceof C26358a) {
            c26358a = (C26358a) continuation;
            int i5 = c26358a.f188835f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26358a.f188835f = i5 - Integer.MIN_VALUE;
            } else {
                c26358a = new C26358a(this, continuation);
            }
        } else {
            c26358a = new C26358a(this, continuation);
        }
        Object obj = c26358a.f188833d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26358a.f188835f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordConfirmEmailForgotCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordConfirmEmailForgotCommandExecutor.passwordChangeRepository;
                String processId = changePasswordConfirmEmailForgotCommand.getProcessId();
                c26358a.f188830a = changePasswordConfirmEmailForgotCommandExecutor;
                c26358a.f188831b = changePasswordConfirmEmailForgotCommand;
                c26358a.f188832c = i3;
                c26358a.f188835f = 1;
                objConfirmEmailForgot = passwordChangeRepository.confirmEmailForgot(processId, c26358a);
                if (objConfirmEmailForgot == objF) {
                    return objF;
                }
                ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> changePasswordConfirmEmailForgotCommandExecutor3 = changePasswordConfirmEmailForgotCommandExecutor;
                changePasswordConfirmEmailForgotCommand2 = changePasswordConfirmEmailForgotCommand;
                i4 = i3;
                obj = objConfirmEmailForgot;
                changePasswordConfirmEmailForgotCommandExecutor2 = changePasswordConfirmEmailForgotCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeConfirmEmailForgotErrorResponse) {
                    passwordChangeConfirmEmailForgotErrorResponse = (PasswordChangeConfirmEmailForgotErrorResponse) objValue;
                } else {
                    passwordChangeConfirmEmailForgotErrorResponse = null;
                }
                if (passwordChangeConfirmEmailForgotErrorResponse != null) {
                    error = passwordChangeConfirmEmailForgotErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordConfirmEmailForgotCommand2.getTransform();
            } else {
                transform = changePasswordConfirmEmailForgotCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26358a.f188832c;
            changePasswordConfirmEmailForgotCommand2 = c26358a.f188831b;
            changePasswordConfirmEmailForgotCommandExecutor2 = c26358a.f188830a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmEmailForgotErrorResponse) {
                passwordChangeConfirmEmailForgotErrorResponse = (PasswordChangeConfirmEmailForgotErrorResponse) objValue;
            } else {
                passwordChangeConfirmEmailForgotErrorResponse = null;
            }
            if (passwordChangeConfirmEmailForgotErrorResponse != null) {
                error = passwordChangeConfirmEmailForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordConfirmEmailForgotCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26358a.f188830a = changePasswordConfirmEmailForgotCommandExecutor2;
                c26358a.f188831b = changePasswordConfirmEmailForgotCommand2;
                c26358a.f188832c = i4;
                c26358a.f188835f = 2;
                if (DelayKt.m158438b(iIntValue, c26358a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26358a.f188832c;
        changePasswordConfirmEmailForgotCommand2 = c26358a.f188831b;
        changePasswordConfirmEmailForgotCommandExecutor2 = c26358a.f188830a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordConfirmEmailForgotCommand = changePasswordConfirmEmailForgotCommand2;
        changePasswordConfirmEmailForgotCommandExecutor = changePasswordConfirmEmailForgotCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordConfirmEmailForgotCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordConfirmEmailForgotCommand.getProcessId();
            c26358a.f188830a = changePasswordConfirmEmailForgotCommandExecutor;
            c26358a.f188831b = changePasswordConfirmEmailForgotCommand;
            c26358a.f188832c = i3;
            c26358a.f188835f = 1;
            objConfirmEmailForgot = passwordChangeRepository2.confirmEmailForgot(processId2, c26358a);
            if (objConfirmEmailForgot == objF) {
                return objF;
            }
            ChangePasswordConfirmEmailForgotCommandExecutor<ACTION> changePasswordConfirmEmailForgotCommandExecutor4 = changePasswordConfirmEmailForgotCommandExecutor;
            changePasswordConfirmEmailForgotCommand2 = changePasswordConfirmEmailForgotCommand;
            i4 = i3;
            obj = objConfirmEmailForgot;
            changePasswordConfirmEmailForgotCommandExecutor2 = changePasswordConfirmEmailForgotCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmEmailForgotErrorResponse) {
                passwordChangeConfirmEmailForgotErrorResponse = (PasswordChangeConfirmEmailForgotErrorResponse) objValue;
            } else {
                passwordChangeConfirmEmailForgotErrorResponse = null;
            }
            if (passwordChangeConfirmEmailForgotErrorResponse != null) {
                error = passwordChangeConfirmEmailForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordConfirmEmailForgotCommand2.getTransform();
        } else {
            transform = changePasswordConfirmEmailForgotCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
