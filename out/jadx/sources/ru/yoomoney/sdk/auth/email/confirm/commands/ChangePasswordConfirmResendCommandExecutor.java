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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailResendCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/ChangePasswordConfirmEmailResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordConfirmResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordConfirmEmailResendCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmResendCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {335, 341}, m151443m = "execute")
    public static final class C26359a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordConfirmResendCommandExecutor f188836a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordConfirmEmailResendCommand f188837b;

        /* JADX INFO: renamed from: c */
        public int f188838c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188839d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordConfirmResendCommandExecutor<ACTION> f188840e;

        /* JADX INFO: renamed from: f */
        public int f188841f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26359a(ChangePasswordConfirmResendCommandExecutor<ACTION> changePasswordConfirmResendCommandExecutor, Continuation<? super C26359a> continuation) {
            super(continuation);
            this.f188840e = changePasswordConfirmResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188839d = obj;
            this.f188841f |= Integer.MIN_VALUE;
            return this.f188840e.execute((ChangePasswordConfirmEmailResendCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordConfirmResendCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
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
    public Object execute(@NotNull ChangePasswordConfirmEmailResendCommand<ACTION> changePasswordConfirmEmailResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26359a c26359a;
        ChangePasswordConfirmResendCommandExecutor<ACTION> changePasswordConfirmResendCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeConfirmEmailResendResponse>, ACTION> transform;
        int i4;
        ChangePasswordConfirmResendCommandExecutor<ACTION> changePasswordConfirmResendCommandExecutor2;
        ChangePasswordConfirmEmailResendCommand<ACTION> changePasswordConfirmEmailResendCommand2;
        Object objValue;
        PasswordChangeConfirmEmailResendErrorResponse passwordChangeConfirmEmailResendErrorResponse;
        ProcessError error;
        Object objConfirmEmailResend;
        if (continuation instanceof C26359a) {
            c26359a = (C26359a) continuation;
            int i5 = c26359a.f188841f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26359a.f188841f = i5 - Integer.MIN_VALUE;
            } else {
                c26359a = new C26359a(this, continuation);
            }
        } else {
            c26359a = new C26359a(this, continuation);
        }
        Object obj = c26359a.f188839d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26359a.f188841f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordConfirmResendCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordConfirmResendCommandExecutor.passwordChangeRepository;
                String processId = changePasswordConfirmEmailResendCommand.getProcessId();
                c26359a.f188836a = changePasswordConfirmResendCommandExecutor;
                c26359a.f188837b = changePasswordConfirmEmailResendCommand;
                c26359a.f188838c = i3;
                c26359a.f188841f = 1;
                objConfirmEmailResend = passwordChangeRepository.confirmEmailResend(processId, c26359a);
                if (objConfirmEmailResend == objF) {
                    return objF;
                }
                ChangePasswordConfirmResendCommandExecutor<ACTION> changePasswordConfirmResendCommandExecutor3 = changePasswordConfirmResendCommandExecutor;
                changePasswordConfirmEmailResendCommand2 = changePasswordConfirmEmailResendCommand;
                i4 = i3;
                obj = objConfirmEmailResend;
                changePasswordConfirmResendCommandExecutor2 = changePasswordConfirmResendCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeConfirmEmailResendErrorResponse) {
                    passwordChangeConfirmEmailResendErrorResponse = (PasswordChangeConfirmEmailResendErrorResponse) objValue;
                } else {
                    passwordChangeConfirmEmailResendErrorResponse = null;
                }
                if (passwordChangeConfirmEmailResendErrorResponse != null) {
                    error = passwordChangeConfirmEmailResendErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordConfirmEmailResendCommand2.getTransform();
            } else {
                transform = changePasswordConfirmEmailResendCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26359a.f188838c;
            changePasswordConfirmEmailResendCommand2 = c26359a.f188837b;
            changePasswordConfirmResendCommandExecutor2 = c26359a.f188836a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmEmailResendErrorResponse) {
                passwordChangeConfirmEmailResendErrorResponse = (PasswordChangeConfirmEmailResendErrorResponse) objValue;
            } else {
                passwordChangeConfirmEmailResendErrorResponse = null;
            }
            if (passwordChangeConfirmEmailResendErrorResponse != null) {
                error = passwordChangeConfirmEmailResendErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordConfirmEmailResendCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26359a.f188836a = changePasswordConfirmResendCommandExecutor2;
                c26359a.f188837b = changePasswordConfirmEmailResendCommand2;
                c26359a.f188838c = i4;
                c26359a.f188841f = 2;
                if (DelayKt.m158438b(iIntValue, c26359a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26359a.f188838c;
        changePasswordConfirmEmailResendCommand2 = c26359a.f188837b;
        changePasswordConfirmResendCommandExecutor2 = c26359a.f188836a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordConfirmEmailResendCommand = changePasswordConfirmEmailResendCommand2;
        changePasswordConfirmResendCommandExecutor = changePasswordConfirmResendCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordConfirmResendCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordConfirmEmailResendCommand.getProcessId();
            c26359a.f188836a = changePasswordConfirmResendCommandExecutor;
            c26359a.f188837b = changePasswordConfirmEmailResendCommand;
            c26359a.f188838c = i3;
            c26359a.f188841f = 1;
            objConfirmEmailResend = passwordChangeRepository2.confirmEmailResend(processId2, c26359a);
            if (objConfirmEmailResend == objF) {
                return objF;
            }
            ChangePasswordConfirmResendCommandExecutor<ACTION> changePasswordConfirmResendCommandExecutor4 = changePasswordConfirmResendCommandExecutor;
            changePasswordConfirmEmailResendCommand2 = changePasswordConfirmEmailResendCommand;
            i4 = i3;
            obj = objConfirmEmailResend;
            changePasswordConfirmResendCommandExecutor2 = changePasswordConfirmResendCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmEmailResendErrorResponse) {
                passwordChangeConfirmEmailResendErrorResponse = (PasswordChangeConfirmEmailResendErrorResponse) objValue;
            } else {
                passwordChangeConfirmEmailResendErrorResponse = null;
            }
            if (passwordChangeConfirmEmailResendErrorResponse != null) {
                error = passwordChangeConfirmEmailResendErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordConfirmEmailResendCommand2.getTransform();
        } else {
            transform = changePasswordConfirmEmailResendCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
