package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneResendCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmPhoneResendCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneResendCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneResendCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {226, 230}, m151443m = "execute")
    public static final class C26666a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmPhoneResendCommandExecutor f189289a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmPhoneResendCommand f189290b;

        /* JADX INFO: renamed from: c */
        public int f189291c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189292d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> f189293e;

        /* JADX INFO: renamed from: f */
        public int f189294f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26666a(ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> changeEmailConfirmPhoneResendCommandExecutor, Continuation<? super C26666a> continuation) {
            super(continuation);
            this.f189293e = changeEmailConfirmPhoneResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189292d = obj;
            this.f189294f |= Integer.MIN_VALUE;
            return this.f189293e.execute((ChangeEmailConfirmPhoneResendCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmPhoneResendCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangeEmailConfirmPhoneResendCommand<ACTION> changeEmailConfirmPhoneResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26666a c26666a;
        ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> changeEmailConfirmPhoneResendCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmPhoneResendResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> changeEmailConfirmPhoneResendCommandExecutor2;
        ChangeEmailConfirmPhoneResendCommand<ACTION> changeEmailConfirmPhoneResendCommand2;
        Object objValue;
        EmailChangeConfirmPhoneResendErrorResponse emailChangeConfirmPhoneResendErrorResponse;
        ProcessError error;
        Object objConfirmPhoneResend;
        if (continuation instanceof C26666a) {
            c26666a = (C26666a) continuation;
            int i5 = c26666a.f189294f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26666a.f189294f = i5 - Integer.MIN_VALUE;
            } else {
                c26666a = new C26666a(this, continuation);
            }
        } else {
            c26666a = new C26666a(this, continuation);
        }
        Object obj = c26666a.f189292d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26666a.f189294f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmPhoneResendCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmPhoneResendCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmPhoneResendCommand.getProcessId();
                c26666a.f189289a = changeEmailConfirmPhoneResendCommandExecutor;
                c26666a.f189290b = changeEmailConfirmPhoneResendCommand;
                c26666a.f189291c = i3;
                c26666a.f189294f = 1;
                objConfirmPhoneResend = emailChangeRepository.confirmPhoneResend(processId, c26666a);
                if (objConfirmPhoneResend == objF) {
                    return objF;
                }
                ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> changeEmailConfirmPhoneResendCommandExecutor3 = changeEmailConfirmPhoneResendCommandExecutor;
                changeEmailConfirmPhoneResendCommand2 = changeEmailConfirmPhoneResendCommand;
                i4 = i3;
                obj = objConfirmPhoneResend;
                changeEmailConfirmPhoneResendCommandExecutor2 = changeEmailConfirmPhoneResendCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmPhoneResendErrorResponse) {
                    emailChangeConfirmPhoneResendErrorResponse = (EmailChangeConfirmPhoneResendErrorResponse) objValue;
                } else {
                    emailChangeConfirmPhoneResendErrorResponse = null;
                }
                if (emailChangeConfirmPhoneResendErrorResponse != null) {
                    error = emailChangeConfirmPhoneResendErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmPhoneResendCommand2.getTransform();
            } else {
                transform = changeEmailConfirmPhoneResendCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26666a.f189291c;
            changeEmailConfirmPhoneResendCommand2 = c26666a.f189290b;
            changeEmailConfirmPhoneResendCommandExecutor2 = c26666a.f189289a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneResendErrorResponse) {
                emailChangeConfirmPhoneResendErrorResponse = (EmailChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneResendErrorResponse = null;
            }
            if (emailChangeConfirmPhoneResendErrorResponse != null) {
                error = emailChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmPhoneResendCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26666a.f189289a = changeEmailConfirmPhoneResendCommandExecutor2;
                c26666a.f189290b = changeEmailConfirmPhoneResendCommand2;
                c26666a.f189291c = i4;
                c26666a.f189294f = 2;
                if (DelayKt.m158438b(iIntValue, c26666a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26666a.f189291c;
        changeEmailConfirmPhoneResendCommand2 = c26666a.f189290b;
        changeEmailConfirmPhoneResendCommandExecutor2 = c26666a.f189289a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmPhoneResendCommand = changeEmailConfirmPhoneResendCommand2;
        changeEmailConfirmPhoneResendCommandExecutor = changeEmailConfirmPhoneResendCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmPhoneResendCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmPhoneResendCommand.getProcessId();
            c26666a.f189289a = changeEmailConfirmPhoneResendCommandExecutor;
            c26666a.f189290b = changeEmailConfirmPhoneResendCommand;
            c26666a.f189291c = i3;
            c26666a.f189294f = 1;
            objConfirmPhoneResend = emailChangeRepository2.confirmPhoneResend(processId2, c26666a);
            if (objConfirmPhoneResend == objF) {
                return objF;
            }
            ChangeEmailConfirmPhoneResendCommandExecutor<ACTION> changeEmailConfirmPhoneResendCommandExecutor4 = changeEmailConfirmPhoneResendCommandExecutor;
            changeEmailConfirmPhoneResendCommand2 = changeEmailConfirmPhoneResendCommand;
            i4 = i3;
            obj = objConfirmPhoneResend;
            changeEmailConfirmPhoneResendCommandExecutor2 = changeEmailConfirmPhoneResendCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneResendErrorResponse) {
                emailChangeConfirmPhoneResendErrorResponse = (EmailChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneResendErrorResponse = null;
            }
            if (emailChangeConfirmPhoneResendErrorResponse != null) {
                error = emailChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmPhoneResendCommand2.getTransform();
        } else {
            transform = changeEmailConfirmPhoneResendCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
