package ru.yoomoney.sdk.auth.email.enter.commands;

import com.json.InterfaceC13347c3;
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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/commands/ChangeEmailSetEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/enter/commands/ChangeEmailSetEmailCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/enter/commands/ChangeEmailSetEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailSetEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailSetEmailCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.commands.ChangeEmailSetEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.enter.commands.ChangeEmailSetEmailCommandExecutor", m151441f = "EmailEnterCommands.kt", m151442l = {96, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "execute")
    public static final class C26399a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailSetEmailCommandExecutor f188906a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailSetEmailCommand f188907b;

        /* JADX INFO: renamed from: c */
        public int f188908c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188909d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailSetEmailCommandExecutor<ACTION> f188910e;

        /* JADX INFO: renamed from: f */
        public int f188911f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26399a(ChangeEmailSetEmailCommandExecutor<ACTION> changeEmailSetEmailCommandExecutor, Continuation<? super C26399a> continuation) {
            super(continuation);
            this.f188910e = changeEmailSetEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188909d = obj;
            this.f188911f |= Integer.MIN_VALUE;
            return this.f188910e.execute((ChangeEmailSetEmailCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailSetEmailCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangeEmailSetEmailCommand<ACTION> changeEmailSetEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26399a c26399a;
        ChangeEmailSetEmailCommandExecutor<ACTION> changeEmailSetEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeSetEmailResponse>, ACTION> transform;
        int i4;
        ChangeEmailSetEmailCommandExecutor<ACTION> changeEmailSetEmailCommandExecutor2;
        ChangeEmailSetEmailCommand<ACTION> changeEmailSetEmailCommand2;
        Object objValue;
        EmailChangeSetEmailErrorResponse emailChangeSetEmailErrorResponse;
        ProcessError error;
        Object email;
        if (continuation instanceof C26399a) {
            c26399a = (C26399a) continuation;
            int i5 = c26399a.f188911f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26399a.f188911f = i5 - Integer.MIN_VALUE;
            } else {
                c26399a = new C26399a(this, continuation);
            }
        } else {
            c26399a = new C26399a(this, continuation);
        }
        Object obj = c26399a.f188909d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26399a.f188911f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailSetEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailSetEmailCommandExecutor.emailChangeRepository;
                String processId = changeEmailSetEmailCommand.getProcessId();
                EmailChangeSetEmailRequest emailChangeSetEmailRequest = new EmailChangeSetEmailRequest(changeEmailSetEmailCommand.getValue());
                c26399a.f188906a = changeEmailSetEmailCommandExecutor;
                c26399a.f188907b = changeEmailSetEmailCommand;
                c26399a.f188908c = i3;
                c26399a.f188911f = 1;
                email = emailChangeRepository.setEmail(processId, emailChangeSetEmailRequest, c26399a);
                if (email == objF) {
                    return objF;
                }
                ChangeEmailSetEmailCommandExecutor<ACTION> changeEmailSetEmailCommandExecutor3 = changeEmailSetEmailCommandExecutor;
                changeEmailSetEmailCommand2 = changeEmailSetEmailCommand;
                i4 = i3;
                obj = email;
                changeEmailSetEmailCommandExecutor2 = changeEmailSetEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeSetEmailErrorResponse) {
                    emailChangeSetEmailErrorResponse = (EmailChangeSetEmailErrorResponse) objValue;
                } else {
                    emailChangeSetEmailErrorResponse = null;
                }
                if (emailChangeSetEmailErrorResponse != null) {
                    error = emailChangeSetEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailSetEmailCommand2.getTransform();
            } else {
                transform = changeEmailSetEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26399a.f188908c;
            changeEmailSetEmailCommand2 = c26399a.f188907b;
            changeEmailSetEmailCommandExecutor2 = c26399a.f188906a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeSetEmailErrorResponse) {
                emailChangeSetEmailErrorResponse = (EmailChangeSetEmailErrorResponse) objValue;
            } else {
                emailChangeSetEmailErrorResponse = null;
            }
            if (emailChangeSetEmailErrorResponse != null) {
                error = emailChangeSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailSetEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26399a.f188906a = changeEmailSetEmailCommandExecutor2;
                c26399a.f188907b = changeEmailSetEmailCommand2;
                c26399a.f188908c = i4;
                c26399a.f188911f = 2;
                if (DelayKt.m158438b(iIntValue, c26399a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26399a.f188908c;
        changeEmailSetEmailCommand2 = c26399a.f188907b;
        changeEmailSetEmailCommandExecutor2 = c26399a.f188906a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailSetEmailCommand = changeEmailSetEmailCommand2;
        changeEmailSetEmailCommandExecutor = changeEmailSetEmailCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailSetEmailCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailSetEmailCommand.getProcessId();
            EmailChangeSetEmailRequest emailChangeSetEmailRequest2 = new EmailChangeSetEmailRequest(changeEmailSetEmailCommand.getValue());
            c26399a.f188906a = changeEmailSetEmailCommandExecutor;
            c26399a.f188907b = changeEmailSetEmailCommand;
            c26399a.f188908c = i3;
            c26399a.f188911f = 1;
            email = emailChangeRepository2.setEmail(processId2, emailChangeSetEmailRequest2, c26399a);
            if (email == objF) {
                return objF;
            }
            ChangeEmailSetEmailCommandExecutor<ACTION> changeEmailSetEmailCommandExecutor4 = changeEmailSetEmailCommandExecutor;
            changeEmailSetEmailCommand2 = changeEmailSetEmailCommand;
            i4 = i3;
            obj = email;
            changeEmailSetEmailCommandExecutor2 = changeEmailSetEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeSetEmailErrorResponse) {
                emailChangeSetEmailErrorResponse = (EmailChangeSetEmailErrorResponse) objValue;
            } else {
                emailChangeSetEmailErrorResponse = null;
            }
            if (emailChangeSetEmailErrorResponse != null) {
                error = emailChangeSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailSetEmailCommand2.getTransform();
        } else {
            transform = changeEmailSetEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
