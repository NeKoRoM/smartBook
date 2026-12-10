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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailForgotCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailForgotCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailForgotCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmEmailForgotCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailForgotCommandExecutor$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailForgotCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {280, 286}, m151443m = "execute")
    public static final class C26355a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmEmailForgotCommandExecutor f188812a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmEmailForgotCommand f188813b;

        /* JADX INFO: renamed from: c */
        public int f188814c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188815d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> f188816e;

        /* JADX INFO: renamed from: f */
        public int f188817f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26355a(ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> changeEmailConfirmEmailForgotCommandExecutor, Continuation<? super C26355a> continuation) {
            super(continuation);
            this.f188816e = changeEmailConfirmEmailForgotCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188815d = obj;
            this.f188817f |= Integer.MIN_VALUE;
            return this.f188816e.execute((ChangeEmailConfirmEmailForgotCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmEmailForgotCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    public Object execute(@NotNull ChangeEmailConfirmEmailForgotCommand<ACTION> changeEmailConfirmEmailForgotCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26355a c26355a;
        ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> changeEmailConfirmEmailForgotCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmEmailForgotResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> changeEmailConfirmEmailForgotCommandExecutor2;
        ChangeEmailConfirmEmailForgotCommand<ACTION> changeEmailConfirmEmailForgotCommand2;
        Object objValue;
        EmailChangeConfirmEmailForgotErrorResponse emailChangeConfirmEmailForgotErrorResponse;
        ProcessError error;
        Object objConfirmEmailForgot;
        if (continuation instanceof C26355a) {
            c26355a = (C26355a) continuation;
            int i5 = c26355a.f188817f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26355a.f188817f = i5 - Integer.MIN_VALUE;
            } else {
                c26355a = new C26355a(this, continuation);
            }
        } else {
            c26355a = new C26355a(this, continuation);
        }
        Object obj = c26355a.f188815d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26355a.f188817f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmEmailForgotCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmEmailForgotCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmEmailForgotCommand.getProcessId();
                c26355a.f188812a = changeEmailConfirmEmailForgotCommandExecutor;
                c26355a.f188813b = changeEmailConfirmEmailForgotCommand;
                c26355a.f188814c = i3;
                c26355a.f188817f = 1;
                objConfirmEmailForgot = emailChangeRepository.confirmEmailForgot(processId, c26355a);
                if (objConfirmEmailForgot == objF) {
                    return objF;
                }
                ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> changeEmailConfirmEmailForgotCommandExecutor3 = changeEmailConfirmEmailForgotCommandExecutor;
                changeEmailConfirmEmailForgotCommand2 = changeEmailConfirmEmailForgotCommand;
                i4 = i3;
                obj = objConfirmEmailForgot;
                changeEmailConfirmEmailForgotCommandExecutor2 = changeEmailConfirmEmailForgotCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmEmailForgotErrorResponse) {
                    emailChangeConfirmEmailForgotErrorResponse = (EmailChangeConfirmEmailForgotErrorResponse) objValue;
                } else {
                    emailChangeConfirmEmailForgotErrorResponse = null;
                }
                if (emailChangeConfirmEmailForgotErrorResponse != null) {
                    error = emailChangeConfirmEmailForgotErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmEmailForgotCommand2.getTransform();
            } else {
                transform = changeEmailConfirmEmailForgotCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26355a.f188814c;
            changeEmailConfirmEmailForgotCommand2 = c26355a.f188813b;
            changeEmailConfirmEmailForgotCommandExecutor2 = c26355a.f188812a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailForgotErrorResponse) {
                emailChangeConfirmEmailForgotErrorResponse = (EmailChangeConfirmEmailForgotErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailForgotErrorResponse = null;
            }
            if (emailChangeConfirmEmailForgotErrorResponse != null) {
                error = emailChangeConfirmEmailForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmEmailForgotCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26355a.f188812a = changeEmailConfirmEmailForgotCommandExecutor2;
                c26355a.f188813b = changeEmailConfirmEmailForgotCommand2;
                c26355a.f188814c = i4;
                c26355a.f188817f = 2;
                if (DelayKt.m158438b(iIntValue, c26355a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26355a.f188814c;
        changeEmailConfirmEmailForgotCommand2 = c26355a.f188813b;
        changeEmailConfirmEmailForgotCommandExecutor2 = c26355a.f188812a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmEmailForgotCommand = changeEmailConfirmEmailForgotCommand2;
        changeEmailConfirmEmailForgotCommandExecutor = changeEmailConfirmEmailForgotCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmEmailForgotCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmEmailForgotCommand.getProcessId();
            c26355a.f188812a = changeEmailConfirmEmailForgotCommandExecutor;
            c26355a.f188813b = changeEmailConfirmEmailForgotCommand;
            c26355a.f188814c = i3;
            c26355a.f188817f = 1;
            objConfirmEmailForgot = emailChangeRepository2.confirmEmailForgot(processId2, c26355a);
            if (objConfirmEmailForgot == objF) {
                return objF;
            }
            ChangeEmailConfirmEmailForgotCommandExecutor<ACTION> changeEmailConfirmEmailForgotCommandExecutor4 = changeEmailConfirmEmailForgotCommandExecutor;
            changeEmailConfirmEmailForgotCommand2 = changeEmailConfirmEmailForgotCommand;
            i4 = i3;
            obj = objConfirmEmailForgot;
            changeEmailConfirmEmailForgotCommandExecutor2 = changeEmailConfirmEmailForgotCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailForgotErrorResponse) {
                emailChangeConfirmEmailForgotErrorResponse = (EmailChangeConfirmEmailForgotErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailForgotErrorResponse = null;
            }
            if (emailChangeConfirmEmailForgotErrorResponse != null) {
                error = emailChangeConfirmEmailForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmEmailForgotCommand2.getTransform();
        } else {
            transform = changeEmailConfirmEmailForgotCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
