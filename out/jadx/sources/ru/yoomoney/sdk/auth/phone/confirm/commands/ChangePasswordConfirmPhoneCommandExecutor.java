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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/ChangePasswordConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ChangePasswordConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, ChangePasswordConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {354, 361}, m151443m = "execute")
    public static final class C26667a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public ChangePasswordConfirmPhoneCommandExecutor f189295a;

        /* JADX INFO: renamed from: b */
        public ChangePasswordConfirmPhoneCommand f189296b;

        /* JADX INFO: renamed from: c */
        public int f189297c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189298d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ChangePasswordConfirmPhoneCommandExecutor<ACTION> f189299e;

        /* JADX INFO: renamed from: f */
        public int f189300f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26667a(ChangePasswordConfirmPhoneCommandExecutor<ACTION> changePasswordConfirmPhoneCommandExecutor, Continuation<? super C26667a> continuation) {
            super(continuation);
            this.f189299e = changePasswordConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189298d = obj;
            this.f189300f |= Integer.MIN_VALUE;
            return this.f189299e.execute((ChangePasswordConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public ChangePasswordConfirmPhoneCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        this.passwordChangeRepository = passwordChangeRepository;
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
    public Object execute(@NotNull ChangePasswordConfirmPhoneCommand<ACTION> changePasswordConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26667a c26667a;
        ChangePasswordConfirmPhoneCommandExecutor<ACTION> changePasswordConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeConfirmPhoneResponse>, ACTION> transform;
        int i4;
        ChangePasswordConfirmPhoneCommandExecutor<ACTION> changePasswordConfirmPhoneCommandExecutor2;
        ChangePasswordConfirmPhoneCommand<ACTION> changePasswordConfirmPhoneCommand2;
        Object objValue;
        PasswordChangeConfirmPhoneErrorResponse passwordChangeConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26667a) {
            c26667a = (C26667a) continuation;
            int i5 = c26667a.f189300f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26667a.f189300f = i5 - Integer.MIN_VALUE;
            } else {
                c26667a = new C26667a(this, continuation);
            }
        } else {
            c26667a = new C26667a(this, continuation);
        }
        Object obj = c26667a.f189298d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26667a.f189300f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            changePasswordConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = changePasswordConfirmPhoneCommandExecutor.passwordChangeRepository;
                String processId = changePasswordConfirmPhoneCommand.getProcessId();
                PasswordChangeConfirmPhoneRequest passwordChangeConfirmPhoneRequest = new PasswordChangeConfirmPhoneRequest(changePasswordConfirmPhoneCommand.getCode());
                c26667a.f189295a = changePasswordConfirmPhoneCommandExecutor;
                c26667a.f189296b = changePasswordConfirmPhoneCommand;
                c26667a.f189297c = i3;
                c26667a.f189300f = 1;
                objConfirmPhone = passwordChangeRepository.confirmPhone(processId, passwordChangeConfirmPhoneRequest, c26667a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                ChangePasswordConfirmPhoneCommandExecutor<ACTION> changePasswordConfirmPhoneCommandExecutor3 = changePasswordConfirmPhoneCommandExecutor;
                changePasswordConfirmPhoneCommand2 = changePasswordConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                changePasswordConfirmPhoneCommandExecutor2 = changePasswordConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeConfirmPhoneErrorResponse) {
                    passwordChangeConfirmPhoneErrorResponse = (PasswordChangeConfirmPhoneErrorResponse) objValue;
                } else {
                    passwordChangeConfirmPhoneErrorResponse = null;
                }
                if (passwordChangeConfirmPhoneErrorResponse != null) {
                    error = passwordChangeConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = changePasswordConfirmPhoneCommand2.getTransform();
            } else {
                transform = changePasswordConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26667a.f189297c;
            changePasswordConfirmPhoneCommand2 = c26667a.f189296b;
            changePasswordConfirmPhoneCommandExecutor2 = c26667a.f189295a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneErrorResponse) {
                passwordChangeConfirmPhoneErrorResponse = (PasswordChangeConfirmPhoneErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneErrorResponse != null) {
                error = passwordChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = changePasswordConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26667a.f189295a = changePasswordConfirmPhoneCommandExecutor2;
                c26667a.f189296b = changePasswordConfirmPhoneCommand2;
                c26667a.f189297c = i4;
                c26667a.f189300f = 2;
                if (DelayKt.m158438b(iIntValue, c26667a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26667a.f189297c;
        changePasswordConfirmPhoneCommand2 = c26667a.f189296b;
        changePasswordConfirmPhoneCommandExecutor2 = c26667a.f189295a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        changePasswordConfirmPhoneCommand = changePasswordConfirmPhoneCommand2;
        changePasswordConfirmPhoneCommandExecutor = changePasswordConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = changePasswordConfirmPhoneCommandExecutor.passwordChangeRepository;
            String processId2 = changePasswordConfirmPhoneCommand.getProcessId();
            PasswordChangeConfirmPhoneRequest passwordChangeConfirmPhoneRequest2 = new PasswordChangeConfirmPhoneRequest(changePasswordConfirmPhoneCommand.getCode());
            c26667a.f189295a = changePasswordConfirmPhoneCommandExecutor;
            c26667a.f189296b = changePasswordConfirmPhoneCommand;
            c26667a.f189297c = i3;
            c26667a.f189300f = 1;
            objConfirmPhone = passwordChangeRepository2.confirmPhone(processId2, passwordChangeConfirmPhoneRequest2, c26667a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            ChangePasswordConfirmPhoneCommandExecutor<ACTION> changePasswordConfirmPhoneCommandExecutor4 = changePasswordConfirmPhoneCommandExecutor;
            changePasswordConfirmPhoneCommand2 = changePasswordConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            changePasswordConfirmPhoneCommandExecutor2 = changePasswordConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeConfirmPhoneErrorResponse) {
                passwordChangeConfirmPhoneErrorResponse = (PasswordChangeConfirmPhoneErrorResponse) objValue;
            } else {
                passwordChangeConfirmPhoneErrorResponse = null;
            }
            if (passwordChangeConfirmPhoneErrorResponse != null) {
                error = passwordChangeConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = changePasswordConfirmPhoneCommand2.getTransform();
        } else {
            transform = changePasswordConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
