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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/ChangeEmailConfirmEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmEmailCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmCommandExecutor$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {179, 186}, m151443m = "execute")
    public static final class C26354a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmCommandExecutor f188806a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmEmailCommand f188807b;

        /* JADX INFO: renamed from: c */
        public int f188808c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188809d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmCommandExecutor<ACTION> f188810e;

        /* JADX INFO: renamed from: f */
        public int f188811f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26354a(ChangeEmailConfirmCommandExecutor<ACTION> changeEmailConfirmCommandExecutor, Continuation<? super C26354a> continuation) {
            super(continuation);
            this.f188810e = changeEmailConfirmCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188809d = obj;
            this.f188811f |= Integer.MIN_VALUE;
            return this.f188810e.execute((ChangeEmailConfirmEmailCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangeEmailConfirmEmailCommand<ACTION> changeEmailConfirmEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26354a c26354a;
        ChangeEmailConfirmCommandExecutor<ACTION> changeEmailConfirmCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmEmailResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmCommandExecutor<ACTION> changeEmailConfirmCommandExecutor2;
        ChangeEmailConfirmEmailCommand<ACTION> changeEmailConfirmEmailCommand2;
        Object objValue;
        EmailChangeConfirmEmailErrorResponse emailChangeConfirmEmailErrorResponse;
        ProcessError error;
        Object objConfirmEmail;
        if (continuation instanceof C26354a) {
            c26354a = (C26354a) continuation;
            int i5 = c26354a.f188811f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26354a.f188811f = i5 - Integer.MIN_VALUE;
            } else {
                c26354a = new C26354a(this, continuation);
            }
        } else {
            c26354a = new C26354a(this, continuation);
        }
        Object obj = c26354a.f188809d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26354a.f188811f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmEmailCommand.getProcessId();
                EmailChangeConfirmEmailRequest emailChangeConfirmEmailRequest = new EmailChangeConfirmEmailRequest(changeEmailConfirmEmailCommand.getCode());
                c26354a.f188806a = changeEmailConfirmCommandExecutor;
                c26354a.f188807b = changeEmailConfirmEmailCommand;
                c26354a.f188808c = i3;
                c26354a.f188811f = 1;
                objConfirmEmail = emailChangeRepository.confirmEmail(processId, emailChangeConfirmEmailRequest, c26354a);
                if (objConfirmEmail == objF) {
                    return objF;
                }
                ChangeEmailConfirmCommandExecutor<ACTION> changeEmailConfirmCommandExecutor3 = changeEmailConfirmCommandExecutor;
                changeEmailConfirmEmailCommand2 = changeEmailConfirmEmailCommand;
                i4 = i3;
                obj = objConfirmEmail;
                changeEmailConfirmCommandExecutor2 = changeEmailConfirmCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmEmailErrorResponse) {
                    emailChangeConfirmEmailErrorResponse = (EmailChangeConfirmEmailErrorResponse) objValue;
                } else {
                    emailChangeConfirmEmailErrorResponse = null;
                }
                if (emailChangeConfirmEmailErrorResponse != null) {
                    error = emailChangeConfirmEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmEmailCommand2.getTransform();
            } else {
                transform = changeEmailConfirmEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26354a.f188808c;
            changeEmailConfirmEmailCommand2 = c26354a.f188807b;
            changeEmailConfirmCommandExecutor2 = c26354a.f188806a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailErrorResponse) {
                emailChangeConfirmEmailErrorResponse = (EmailChangeConfirmEmailErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailErrorResponse = null;
            }
            if (emailChangeConfirmEmailErrorResponse != null) {
                error = emailChangeConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26354a.f188806a = changeEmailConfirmCommandExecutor2;
                c26354a.f188807b = changeEmailConfirmEmailCommand2;
                c26354a.f188808c = i4;
                c26354a.f188811f = 2;
                if (DelayKt.m158438b(iIntValue, c26354a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26354a.f188808c;
        changeEmailConfirmEmailCommand2 = c26354a.f188807b;
        changeEmailConfirmCommandExecutor2 = c26354a.f188806a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmEmailCommand = changeEmailConfirmEmailCommand2;
        changeEmailConfirmCommandExecutor = changeEmailConfirmCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmEmailCommand.getProcessId();
            EmailChangeConfirmEmailRequest emailChangeConfirmEmailRequest2 = new EmailChangeConfirmEmailRequest(changeEmailConfirmEmailCommand.getCode());
            c26354a.f188806a = changeEmailConfirmCommandExecutor;
            c26354a.f188807b = changeEmailConfirmEmailCommand;
            c26354a.f188808c = i3;
            c26354a.f188811f = 1;
            objConfirmEmail = emailChangeRepository2.confirmEmail(processId2, emailChangeConfirmEmailRequest2, c26354a);
            if (objConfirmEmail == objF) {
                return objF;
            }
            ChangeEmailConfirmCommandExecutor<ACTION> changeEmailConfirmCommandExecutor4 = changeEmailConfirmCommandExecutor;
            changeEmailConfirmEmailCommand2 = changeEmailConfirmEmailCommand;
            i4 = i3;
            obj = objConfirmEmail;
            changeEmailConfirmCommandExecutor2 = changeEmailConfirmCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmEmailErrorResponse) {
                emailChangeConfirmEmailErrorResponse = (EmailChangeConfirmEmailErrorResponse) objValue;
            } else {
                emailChangeConfirmEmailErrorResponse = null;
            }
            if (emailChangeConfirmEmailErrorResponse != null) {
                error = emailChangeConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmEmailCommand2.getTransform();
        } else {
            transform = changeEmailConfirmEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
