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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResendErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneResendCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordConfirmPhoneResendCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneResendCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {381, 385}, m151443m = "execute")
    public static final class C26669a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordConfirmPhoneResendCommandExecutor f189307a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordConfirmPhoneResendCommand f189308b;

        /* JADX INFO: renamed from: c */
        public int f189309c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189310d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> f189311e;

        /* JADX INFO: renamed from: f */
        public int f189312f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26669a(ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> changePasswordConfirmPhoneResendCommandExecutor, Continuation<? super C26669a> continuation) {
            super(continuation);
            this.f189311e = changePasswordConfirmPhoneResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189310d = obj;
            this.f189312f |= Integer.MIN_VALUE;
            return this.f189311e.execute((ChangePasswordConfirmPhoneResendCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordConfirmPhoneResendCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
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
    public Object execute(@NotNull ChangePasswordConfirmPhoneResendCommand<ACTION> changePasswordConfirmPhoneResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26669a c26669a;
        ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> changePasswordConfirmPhoneResendCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeConfirmPhoneResendResponse>, ACTION> transform;
        int i4;
        ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> changePasswordConfirmPhoneResendCommandExecutor2;
        ChangePasswordConfirmPhoneResendCommand<ACTION> changePasswordConfirmPhoneResendCommand2;
        Object objValue;
        PasswordChangeConfirmPhoneResendErrorResponse passwordChangeConfirmPhoneResendErrorResponse;
        ProcessError error;
        Object objConfirmPhoneResend;
        if (continuation instanceof C26669a) {
            c26669a = (C26669a) continuation;
            int i5 = c26669a.f189312f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26669a.f189312f = i5 - Integer.MIN_VALUE;
            } else {
                c26669a = new C26669a(this, continuation);
            }
        } else {
            c26669a = new C26669a(this, continuation);
        }
        Object obj = c26669a.f189310d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26669a.f189312f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordConfirmPhoneResendCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordConfirmPhoneResendCommandExecutor.passwordChangeRepository;
                String processId = changePasswordConfirmPhoneResendCommand.getProcessId();
                c26669a.f189307a = changePasswordConfirmPhoneResendCommandExecutor;
                c26669a.f189308b = changePasswordConfirmPhoneResendCommand;
                c26669a.f189309c = i3;
                c26669a.f189312f = 1;
                objConfirmPhoneResend = passwordChangeRepository.confirmPhoneResend(processId, c26669a);
                if (objConfirmPhoneResend == objF) {
                    return objF;
                }
                ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> changePasswordConfirmPhoneResendCommandExecutor3 = changePasswordConfirmPhoneResendCommandExecutor;
                changePasswordConfirmPhoneResendCommand2 = changePasswordConfirmPhoneResendCommand;
                i4 = i3;
                obj = objConfirmPhoneResend;
                changePasswordConfirmPhoneResendCommandExecutor2 = changePasswordConfirmPhoneResendCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeConfirmPhoneResendErrorResponse) {
                    passwordChangeConfirmPhoneResendErrorResponse = (PasswordChangeConfirmPhoneResendErrorResponse) objValue;
                } else {
                    passwordChangeConfirmPhoneResendErrorResponse = null;
                }
                if (passwordChangeConfirmPhoneResendErrorResponse != null) {
                    error = passwordChangeConfirmPhoneResendErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordConfirmPhoneResendCommand2.getTransform();
            } else {
                transform = changePasswordConfirmPhoneResendCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26669a.f189309c;
            changePasswordConfirmPhoneResendCommand2 = c26669a.f189308b;
            changePasswordConfirmPhoneResendCommandExecutor2 = c26669a.f189307a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneResendErrorResponse) {
                passwordChangeConfirmPhoneResendErrorResponse = (PasswordChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneResendErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneResendErrorResponse != null) {
                error = passwordChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordConfirmPhoneResendCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26669a.f189307a = changePasswordConfirmPhoneResendCommandExecutor2;
                c26669a.f189308b = changePasswordConfirmPhoneResendCommand2;
                c26669a.f189309c = i4;
                c26669a.f189312f = 2;
                if (DelayKt.m158438b(iIntValue, c26669a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26669a.f189309c;
        changePasswordConfirmPhoneResendCommand2 = c26669a.f189308b;
        changePasswordConfirmPhoneResendCommandExecutor2 = c26669a.f189307a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordConfirmPhoneResendCommand = changePasswordConfirmPhoneResendCommand2;
        changePasswordConfirmPhoneResendCommandExecutor = changePasswordConfirmPhoneResendCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordConfirmPhoneResendCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordConfirmPhoneResendCommand.getProcessId();
            c26669a.f189307a = changePasswordConfirmPhoneResendCommandExecutor;
            c26669a.f189308b = changePasswordConfirmPhoneResendCommand;
            c26669a.f189309c = i3;
            c26669a.f189312f = 1;
            objConfirmPhoneResend = passwordChangeRepository2.confirmPhoneResend(processId2, c26669a);
            if (objConfirmPhoneResend == objF) {
                return objF;
            }
            ChangePasswordConfirmPhoneResendCommandExecutor<ACTION> changePasswordConfirmPhoneResendCommandExecutor4 = changePasswordConfirmPhoneResendCommandExecutor;
            changePasswordConfirmPhoneResendCommand2 = changePasswordConfirmPhoneResendCommand;
            i4 = i3;
            obj = objConfirmPhoneResend;
            changePasswordConfirmPhoneResendCommandExecutor2 = changePasswordConfirmPhoneResendCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneResendErrorResponse) {
                passwordChangeConfirmPhoneResendErrorResponse = (PasswordChangeConfirmPhoneResendErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneResendErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneResendErrorResponse != null) {
                error = passwordChangeConfirmPhoneResendErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordConfirmPhoneResendCommand2.getTransform();
        } else {
            transform = changePasswordConfirmPhoneResendCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
