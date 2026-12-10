package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {199, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD}, m151443m = "execute")
    public static final class C26664a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmPhoneCommandExecutor f189277a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmPhoneCommand f189278b;

        /* JADX INFO: renamed from: c */
        public int f189279c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189280d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmPhoneCommandExecutor<ACTION> f189281e;

        /* JADX INFO: renamed from: f */
        public int f189282f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26664a(ChangeEmailConfirmPhoneCommandExecutor<ACTION> changeEmailConfirmPhoneCommandExecutor, Continuation<? super C26664a> continuation) {
            super(continuation);
            this.f189281e = changeEmailConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189280d = obj;
            this.f189282f |= Integer.MIN_VALUE;
            return this.f189281e.execute((ChangeEmailConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmPhoneCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangeEmailConfirmPhoneCommand<ACTION> changeEmailConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26664a c26664a;
        ChangeEmailConfirmPhoneCommandExecutor<ACTION> changeEmailConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmPhoneResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmPhoneCommandExecutor<ACTION> changeEmailConfirmPhoneCommandExecutor2;
        ChangeEmailConfirmPhoneCommand<ACTION> changeEmailConfirmPhoneCommand2;
        Object objValue;
        EmailChangeConfirmPhoneErrorResponse emailChangeConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26664a) {
            c26664a = (C26664a) continuation;
            int i5 = c26664a.f189282f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26664a.f189282f = i5 - Integer.MIN_VALUE;
            } else {
                c26664a = new C26664a(this, continuation);
            }
        } else {
            c26664a = new C26664a(this, continuation);
        }
        Object obj = c26664a.f189280d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26664a.f189282f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmPhoneCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmPhoneCommand.getProcessId();
                EmailChangeConfirmPhoneRequest emailChangeConfirmPhoneRequest = new EmailChangeConfirmPhoneRequest(changeEmailConfirmPhoneCommand.getCode());
                c26664a.f189277a = changeEmailConfirmPhoneCommandExecutor;
                c26664a.f189278b = changeEmailConfirmPhoneCommand;
                c26664a.f189279c = i3;
                c26664a.f189282f = 1;
                objConfirmPhone = emailChangeRepository.confirmPhone(processId, emailChangeConfirmPhoneRequest, c26664a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                ChangeEmailConfirmPhoneCommandExecutor<ACTION> changeEmailConfirmPhoneCommandExecutor3 = changeEmailConfirmPhoneCommandExecutor;
                changeEmailConfirmPhoneCommand2 = changeEmailConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                changeEmailConfirmPhoneCommandExecutor2 = changeEmailConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmPhoneErrorResponse) {
                    emailChangeConfirmPhoneErrorResponse = (EmailChangeConfirmPhoneErrorResponse) objValue;
                } else {
                    emailChangeConfirmPhoneErrorResponse = null;
                }
                if (emailChangeConfirmPhoneErrorResponse != null) {
                    error = emailChangeConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmPhoneCommand2.getTransform();
            } else {
                transform = changeEmailConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26664a.f189279c;
            changeEmailConfirmPhoneCommand2 = c26664a.f189278b;
            changeEmailConfirmPhoneCommandExecutor2 = c26664a.f189277a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneErrorResponse) {
                emailChangeConfirmPhoneErrorResponse = (EmailChangeConfirmPhoneErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneErrorResponse = null;
            }
            if (emailChangeConfirmPhoneErrorResponse != null) {
                error = emailChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26664a.f189277a = changeEmailConfirmPhoneCommandExecutor2;
                c26664a.f189278b = changeEmailConfirmPhoneCommand2;
                c26664a.f189279c = i4;
                c26664a.f189282f = 2;
                if (DelayKt.m158438b(iIntValue, c26664a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26664a.f189279c;
        changeEmailConfirmPhoneCommand2 = c26664a.f189278b;
        changeEmailConfirmPhoneCommandExecutor2 = c26664a.f189277a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmPhoneCommand = changeEmailConfirmPhoneCommand2;
        changeEmailConfirmPhoneCommandExecutor = changeEmailConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmPhoneCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmPhoneCommand.getProcessId();
            EmailChangeConfirmPhoneRequest emailChangeConfirmPhoneRequest2 = new EmailChangeConfirmPhoneRequest(changeEmailConfirmPhoneCommand.getCode());
            c26664a.f189277a = changeEmailConfirmPhoneCommandExecutor;
            c26664a.f189278b = changeEmailConfirmPhoneCommand;
            c26664a.f189279c = i3;
            c26664a.f189282f = 1;
            objConfirmPhone = emailChangeRepository2.confirmPhone(processId2, emailChangeConfirmPhoneRequest2, c26664a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            ChangeEmailConfirmPhoneCommandExecutor<ACTION> changeEmailConfirmPhoneCommandExecutor4 = changeEmailConfirmPhoneCommandExecutor;
            changeEmailConfirmPhoneCommand2 = changeEmailConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            changeEmailConfirmPhoneCommandExecutor2 = changeEmailConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneErrorResponse) {
                emailChangeConfirmPhoneErrorResponse = (EmailChangeConfirmPhoneErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneErrorResponse = null;
            }
            if (emailChangeConfirmPhoneErrorResponse != null) {
                error = emailChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmPhoneCommand2.getTransform();
        } else {
            transform = changeEmailConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
