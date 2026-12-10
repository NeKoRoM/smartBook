package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneForgotCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneForgotCommand;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangeEmailConfirmPhoneForgotCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangeEmailConfirmPhoneForgotCommand<ACTION>> {

    @NotNull
    private final EmailChangeRepository emailChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneForgotCommandExecutor$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneForgotCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 255}, m151443m = "execute")
    public static final class C26665a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangeEmailConfirmPhoneForgotCommandExecutor f189283a;

        /* JADX INFO: renamed from: b */
        public ChangeEmailConfirmPhoneForgotCommand f189284b;

        /* JADX INFO: renamed from: c */
        public int f189285c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189286d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> f189287e;

        /* JADX INFO: renamed from: f */
        public int f189288f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26665a(ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> changeEmailConfirmPhoneForgotCommandExecutor, Continuation<? super C26665a> continuation) {
            super(continuation);
            this.f189287e = changeEmailConfirmPhoneForgotCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189286d = obj;
            this.f189288f |= Integer.MIN_VALUE;
            return this.f189287e.execute((ChangeEmailConfirmPhoneForgotCommand) null, (Continuation) this);
        }
    }

    public ChangeEmailConfirmPhoneForgotCommandExecutor(@NotNull EmailChangeRepository emailChangeRepository) {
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
    public Object execute(@NotNull ChangeEmailConfirmPhoneForgotCommand<ACTION> changeEmailConfirmPhoneForgotCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26665a c26665a;
        ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> changeEmailConfirmPhoneForgotCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EmailChangeConfirmPhoneForgotResponse>, ACTION> transform;
        int i4;
        ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> changeEmailConfirmPhoneForgotCommandExecutor2;
        ChangeEmailConfirmPhoneForgotCommand<ACTION> changeEmailConfirmPhoneForgotCommand2;
        Object objValue;
        EmailChangeConfirmPhoneForgotErrorResponse emailChangeConfirmPhoneForgotErrorResponse;
        ProcessError error;
        Object objConfirmPhoneForgot;
        if (continuation instanceof C26665a) {
            c26665a = (C26665a) continuation;
            int i5 = c26665a.f189288f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26665a.f189288f = i5 - Integer.MIN_VALUE;
            } else {
                c26665a = new C26665a(this, continuation);
            }
        } else {
            c26665a = new C26665a(this, continuation);
        }
        Object obj = c26665a.f189286d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26665a.f189288f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changeEmailConfirmPhoneForgotCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EmailChangeRepository emailChangeRepository = changeEmailConfirmPhoneForgotCommandExecutor.emailChangeRepository;
                String processId = changeEmailConfirmPhoneForgotCommand.getProcessId();
                c26665a.f189283a = changeEmailConfirmPhoneForgotCommandExecutor;
                c26665a.f189284b = changeEmailConfirmPhoneForgotCommand;
                c26665a.f189285c = i3;
                c26665a.f189288f = 1;
                objConfirmPhoneForgot = emailChangeRepository.confirmPhoneForgot(processId, c26665a);
                if (objConfirmPhoneForgot == objF) {
                    return objF;
                }
                ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> changeEmailConfirmPhoneForgotCommandExecutor3 = changeEmailConfirmPhoneForgotCommandExecutor;
                changeEmailConfirmPhoneForgotCommand2 = changeEmailConfirmPhoneForgotCommand;
                i4 = i3;
                obj = objConfirmPhoneForgot;
                changeEmailConfirmPhoneForgotCommandExecutor2 = changeEmailConfirmPhoneForgotCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EmailChangeConfirmPhoneForgotErrorResponse) {
                    emailChangeConfirmPhoneForgotErrorResponse = (EmailChangeConfirmPhoneForgotErrorResponse) objValue;
                } else {
                    emailChangeConfirmPhoneForgotErrorResponse = null;
                }
                if (emailChangeConfirmPhoneForgotErrorResponse != null) {
                    error = emailChangeConfirmPhoneForgotErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changeEmailConfirmPhoneForgotCommand2.getTransform();
            } else {
                transform = changeEmailConfirmPhoneForgotCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26665a.f189285c;
            changeEmailConfirmPhoneForgotCommand2 = c26665a.f189284b;
            changeEmailConfirmPhoneForgotCommandExecutor2 = c26665a.f189283a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneForgotErrorResponse) {
                emailChangeConfirmPhoneForgotErrorResponse = (EmailChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (emailChangeConfirmPhoneForgotErrorResponse != null) {
                error = emailChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changeEmailConfirmPhoneForgotCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26665a.f189283a = changeEmailConfirmPhoneForgotCommandExecutor2;
                c26665a.f189284b = changeEmailConfirmPhoneForgotCommand2;
                c26665a.f189285c = i4;
                c26665a.f189288f = 2;
                if (DelayKt.m158438b(iIntValue, c26665a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26665a.f189285c;
        changeEmailConfirmPhoneForgotCommand2 = c26665a.f189284b;
        changeEmailConfirmPhoneForgotCommandExecutor2 = c26665a.f189283a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changeEmailConfirmPhoneForgotCommand = changeEmailConfirmPhoneForgotCommand2;
        changeEmailConfirmPhoneForgotCommandExecutor = changeEmailConfirmPhoneForgotCommandExecutor2;
        if (i3 < 6) {
            EmailChangeRepository emailChangeRepository2 = changeEmailConfirmPhoneForgotCommandExecutor.emailChangeRepository;
            String processId2 = changeEmailConfirmPhoneForgotCommand.getProcessId();
            c26665a.f189283a = changeEmailConfirmPhoneForgotCommandExecutor;
            c26665a.f189284b = changeEmailConfirmPhoneForgotCommand;
            c26665a.f189285c = i3;
            c26665a.f189288f = 1;
            objConfirmPhoneForgot = emailChangeRepository2.confirmPhoneForgot(processId2, c26665a);
            if (objConfirmPhoneForgot == objF) {
                return objF;
            }
            ChangeEmailConfirmPhoneForgotCommandExecutor<ACTION> changeEmailConfirmPhoneForgotCommandExecutor4 = changeEmailConfirmPhoneForgotCommandExecutor;
            changeEmailConfirmPhoneForgotCommand2 = changeEmailConfirmPhoneForgotCommand;
            i4 = i3;
            obj = objConfirmPhoneForgot;
            changeEmailConfirmPhoneForgotCommandExecutor2 = changeEmailConfirmPhoneForgotCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EmailChangeConfirmPhoneForgotErrorResponse) {
                emailChangeConfirmPhoneForgotErrorResponse = (EmailChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                emailChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (emailChangeConfirmPhoneForgotErrorResponse != null) {
                error = emailChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changeEmailConfirmPhoneForgotCommand2.getTransform();
        } else {
            transform = changeEmailConfirmPhoneForgotCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
