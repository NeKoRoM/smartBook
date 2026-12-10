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
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailResendCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmEmailResendCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmResendCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {254, 260}, m151443m = "execute")
    public static final class C26356a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmResendCommandExecutor f188818a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmEmailResendCommand f188819b;

        /* JADX INFO: renamed from: c */
        public int f188820c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188821d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmResendCommandExecutor<ACTION> f188822e;

        /* JADX INFO: renamed from: f */
        public int f188823f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26356a(ChangeEmailConfirmResendCommandExecutor<ACTION> changeEmailConfirmResendCommandExecutor, Continuation<? super C26356a> continuation) {
            super(continuation);
            this.f188822e = changeEmailConfirmResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188821d = obj;
            this.f188823f |= Integer.MIN_VALUE;
            return this.f188822e.execute((ChangeEmailConfirmEmailResendCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmResendCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        this.emailChangeRepository = emailChangeRepository;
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
    public Object execute(@NotNull ChangeEmailConfirmEmailResendCommand<ACTION> changeEmailConfirmEmailResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26356a c26356a;
        ChangeEmailConfirmResendCommandExecutor<ACTION> changeEmailConfirmResendCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmEmailResendResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmResendCommandExecutor<ACTION> changeEmailConfirmResendCommandExecutor2;
        ChangeEmailConfirmEmailResendCommand<ACTION> changeEmailConfirmEmailResendCommand2;
        Object objValue;
        EmailChangeConfirmEmailResendErrorResponse emailChangeConfirmEmailResendErrorResponse;
        ProcessError error;
        Object objConfirmEmailResend;
        if (continuation instanceof C26356a) {
            c26356a = (C26356a) continuation;
            int i5 = c26356a.f188823f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26356a.f188823f = i5 - Integer.MIN_VALUE;
            } else {
                c26356a = new C26356a(this, continuation);
            }
        } else {
            c26356a = new C26356a(this, continuation);
        }
        Object obj = c26356a.f188821d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26356a.f188823f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmResendCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmResendCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmEmailResendCommand.getProcessId();
                c26356a.f188818a = changeEmailConfirmResendCommandExecutor;
                c26356a.f188819b = changeEmailConfirmEmailResendCommand;
                c26356a.f188820c = i3;
                c26356a.f188823f = 1;
                objConfirmEmailResend = emailChangeRepository.confirmEmailResend(processId, c26356a);
                if (objConfirmEmailResend == objF) {
                    return objF;
                }
                ChangeEmailConfirmResendCommandExecutor<ACTION> changeEmailConfirmResendCommandExecutor3 = changeEmailConfirmResendCommandExecutor;
                changeEmailConfirmEmailResendCommand2 = changeEmailConfirmEmailResendCommand;
                i4 = i3;
                obj = objConfirmEmailResend;
                changeEmailConfirmResendCommandExecutor2 = changeEmailConfirmResendCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmEmailResendErrorResponse) {
                    emailChangeConfirmEmailResendErrorResponse = (EmailChangeConfirmEmailResendErrorResponse) objValue;
                } else {
                    emailChangeConfirmEmailResendErrorResponse = null;
                }
                if (emailChangeConfirmEmailResendErrorResponse != null) {
                    error = emailChangeConfirmEmailResendErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmEmailResendCommand2.getTransform();
            } else {
                transform = changeEmailConfirmEmailResendCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26356a.f188820c;
            changeEmailConfirmEmailResendCommand2 = c26356a.f188819b;
            changeEmailConfirmResendCommandExecutor2 = c26356a.f188818a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailResendErrorResponse) {
                emailChangeConfirmEmailResendErrorResponse = (EmailChangeConfirmEmailResendErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailResendErrorResponse = null;
            }
            if (emailChangeConfirmEmailResendErrorResponse != null) {
                error = emailChangeConfirmEmailResendErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmEmailResendCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26356a.f188818a = changeEmailConfirmResendCommandExecutor2;
                c26356a.f188819b = changeEmailConfirmEmailResendCommand2;
                c26356a.f188820c = i4;
                c26356a.f188823f = 2;
                if (DelayKt.m158438b(iIntValue, c26356a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26356a.f188820c;
        changeEmailConfirmEmailResendCommand2 = c26356a.f188819b;
        changeEmailConfirmResendCommandExecutor2 = c26356a.f188818a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmEmailResendCommand = changeEmailConfirmEmailResendCommand2;
        changeEmailConfirmResendCommandExecutor = changeEmailConfirmResendCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmResendCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmEmailResendCommand.getProcessId();
            c26356a.f188818a = changeEmailConfirmResendCommandExecutor;
            c26356a.f188819b = changeEmailConfirmEmailResendCommand;
            c26356a.f188820c = i3;
            c26356a.f188823f = 1;
            objConfirmEmailResend = emailChangeRepository2.confirmEmailResend(processId2, c26356a);
            if (objConfirmEmailResend == objF) {
                return objF;
            }
            ChangeEmailConfirmResendCommandExecutor<ACTION> changeEmailConfirmResendCommandExecutor4 = changeEmailConfirmResendCommandExecutor;
            changeEmailConfirmEmailResendCommand2 = changeEmailConfirmEmailResendCommand;
            i4 = i3;
            obj = objConfirmEmailResend;
            changeEmailConfirmResendCommandExecutor2 = changeEmailConfirmResendCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailResendErrorResponse) {
                emailChangeConfirmEmailResendErrorResponse = (EmailChangeConfirmEmailResendErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailResendErrorResponse = null;
            }
            if (emailChangeConfirmEmailResendErrorResponse != null) {
                error = emailChangeConfirmEmailResendErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmEmailResendCommand2.getTransform();
        } else {
            transform = changeEmailConfirmEmailResendCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
