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
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneForgotErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneForgotCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneForgotCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneForgotCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordConfirmPhoneForgotCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneForgotCommandExecutor$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneForgotCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {405, 410}, m151443m = "execute")
    public static final class C26668a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordConfirmPhoneForgotCommandExecutor f189301a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordConfirmPhoneForgotCommand f189302b;

        /* JADX INFO: renamed from: c */
        public int f189303c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189304d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> f189305e;

        /* JADX INFO: renamed from: f */
        public int f189306f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26668a(ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> changePasswordConfirmPhoneForgotCommandExecutor, Continuation<? super C26668a> continuation) {
            super(continuation);
            this.f189305e = changePasswordConfirmPhoneForgotCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189304d = obj;
            this.f189306f |= Integer.MIN_VALUE;
            return this.f189305e.execute((ChangePasswordConfirmPhoneForgotCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordConfirmPhoneForgotCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull ChangePasswordConfirmPhoneForgotCommand<ACTION> changePasswordConfirmPhoneForgotCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26668a c26668a;
        ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> changePasswordConfirmPhoneForgotCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeConfirmPhoneForgotResponse>, ACTION> transform;
        int i4;
        ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> changePasswordConfirmPhoneForgotCommandExecutor2;
        ChangePasswordConfirmPhoneForgotCommand<ACTION> changePasswordConfirmPhoneForgotCommand2;
        Object objValue;
        PasswordChangeConfirmPhoneForgotErrorResponse passwordChangeConfirmPhoneForgotErrorResponse;
        ProcessError error;
        Object objConfirmPhoneForgot;
        if (continuation instanceof C26668a) {
            c26668a = (C26668a) continuation;
            int i5 = c26668a.f189306f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26668a.f189306f = i5 - Integer.MIN_VALUE;
            } else {
                c26668a = new C26668a(this, continuation);
            }
        } else {
            c26668a = new C26668a(this, continuation);
        }
        Object obj = c26668a.f189304d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26668a.f189306f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordConfirmPhoneForgotCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordConfirmPhoneForgotCommandExecutor.passwordChangeRepository;
                String processId = changePasswordConfirmPhoneForgotCommand.getProcessId();
                c26668a.f189301a = changePasswordConfirmPhoneForgotCommandExecutor;
                c26668a.f189302b = changePasswordConfirmPhoneForgotCommand;
                c26668a.f189303c = i3;
                c26668a.f189306f = 1;
                objConfirmPhoneForgot = passwordChangeRepository.confirmPhoneForgot(processId, c26668a);
                if (objConfirmPhoneForgot == objF) {
                    return objF;
                }
                ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> changePasswordConfirmPhoneForgotCommandExecutor3 = changePasswordConfirmPhoneForgotCommandExecutor;
                changePasswordConfirmPhoneForgotCommand2 = changePasswordConfirmPhoneForgotCommand;
                i4 = i3;
                obj = objConfirmPhoneForgot;
                changePasswordConfirmPhoneForgotCommandExecutor2 = changePasswordConfirmPhoneForgotCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeConfirmPhoneForgotErrorResponse) {
                    passwordChangeConfirmPhoneForgotErrorResponse = (PasswordChangeConfirmPhoneForgotErrorResponse) objValue;
                } else {
                    passwordChangeConfirmPhoneForgotErrorResponse = null;
                }
                if (passwordChangeConfirmPhoneForgotErrorResponse != null) {
                    error = passwordChangeConfirmPhoneForgotErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordConfirmPhoneForgotCommand2.getTransform();
            } else {
                transform = changePasswordConfirmPhoneForgotCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26668a.f189303c;
            changePasswordConfirmPhoneForgotCommand2 = c26668a.f189302b;
            changePasswordConfirmPhoneForgotCommandExecutor2 = c26668a.f189301a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneForgotErrorResponse) {
                passwordChangeConfirmPhoneForgotErrorResponse = (PasswordChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneForgotErrorResponse != null) {
                error = passwordChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordConfirmPhoneForgotCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26668a.f189301a = changePasswordConfirmPhoneForgotCommandExecutor2;
                c26668a.f189302b = changePasswordConfirmPhoneForgotCommand2;
                c26668a.f189303c = i4;
                c26668a.f189306f = 2;
                if (DelayKt.m158438b(iIntValue, c26668a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26668a.f189303c;
        changePasswordConfirmPhoneForgotCommand2 = c26668a.f189302b;
        changePasswordConfirmPhoneForgotCommandExecutor2 = c26668a.f189301a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordConfirmPhoneForgotCommand = changePasswordConfirmPhoneForgotCommand2;
        changePasswordConfirmPhoneForgotCommandExecutor = changePasswordConfirmPhoneForgotCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordConfirmPhoneForgotCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordConfirmPhoneForgotCommand.getProcessId();
            c26668a.f189301a = changePasswordConfirmPhoneForgotCommandExecutor;
            c26668a.f189302b = changePasswordConfirmPhoneForgotCommand;
            c26668a.f189303c = i3;
            c26668a.f189306f = 1;
            objConfirmPhoneForgot = passwordChangeRepository2.confirmPhoneForgot(processId2, c26668a);
            if (objConfirmPhoneForgot == objF) {
                return objF;
            }
            ChangePasswordConfirmPhoneForgotCommandExecutor<ACTION> changePasswordConfirmPhoneForgotCommandExecutor4 = changePasswordConfirmPhoneForgotCommandExecutor;
            changePasswordConfirmPhoneForgotCommand2 = changePasswordConfirmPhoneForgotCommand;
            i4 = i3;
            obj = objConfirmPhoneForgot;
            changePasswordConfirmPhoneForgotCommandExecutor2 = changePasswordConfirmPhoneForgotCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneForgotErrorResponse) {
                passwordChangeConfirmPhoneForgotErrorResponse = (PasswordChangeConfirmPhoneForgotErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneForgotErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneForgotErrorResponse != null) {
                error = passwordChangeConfirmPhoneForgotErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordConfirmPhoneForgotCommand2.getTransform();
        } else {
            transform = changePasswordConfirmPhoneForgotCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
