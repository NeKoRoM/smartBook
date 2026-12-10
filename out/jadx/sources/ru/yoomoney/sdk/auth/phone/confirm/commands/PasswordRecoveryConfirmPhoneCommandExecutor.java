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
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResponse;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {432, 439}, m151443m = "execute")
    public static final class C26679a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryConfirmPhoneCommandExecutor f189361a;

        /* JADX INFO: renamed from: b */
        public PasswordRecoveryConfirmPhoneCommand f189362b;

        /* JADX INFO: renamed from: c */
        public int f189363c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189364d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> f189365e;

        /* JADX INFO: renamed from: f */
        public int f189366f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26679a(PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> passwordRecoveryConfirmPhoneCommandExecutor, Continuation<? super C26679a> continuation) {
            super(continuation);
            this.f189365e = passwordRecoveryConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189364d = obj;
            this.f189366f |= Integer.MIN_VALUE;
            return this.f189365e.execute((PasswordRecoveryConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryConfirmPhoneCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        this.passwordRecoveryRepository = passwordRecoveryRepository;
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
    public Object execute(@NotNull PasswordRecoveryConfirmPhoneCommand<ACTION> passwordRecoveryConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26679a c26679a;
        PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> passwordRecoveryConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordRecoveryConfirmPhoneResponse>, ACTION> transform;
        int i4;
        PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> passwordRecoveryConfirmPhoneCommandExecutor2;
        PasswordRecoveryConfirmPhoneCommand<ACTION> passwordRecoveryConfirmPhoneCommand2;
        Object objValue;
        PasswordRecoveryConfirmPhoneErrorResponse passwordRecoveryConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26679a) {
            c26679a = (C26679a) continuation;
            int i5 = c26679a.f189366f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26679a.f189366f = i5 - Integer.MIN_VALUE;
            } else {
                c26679a = new C26679a(this, continuation);
            }
        } else {
            c26679a = new C26679a(this, continuation);
        }
        Object obj = c26679a.f189364d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26679a.f189366f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            passwordRecoveryConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordRecoveryRepository passwordRecoveryRepository = passwordRecoveryConfirmPhoneCommandExecutor.passwordRecoveryRepository;
                String processId = passwordRecoveryConfirmPhoneCommand.getProcessId();
                PasswordRecoveryConfirmPhoneRequest passwordRecoveryConfirmPhoneRequest = new PasswordRecoveryConfirmPhoneRequest(passwordRecoveryConfirmPhoneCommand.getCode());
                c26679a.f189361a = passwordRecoveryConfirmPhoneCommandExecutor;
                c26679a.f189362b = passwordRecoveryConfirmPhoneCommand;
                c26679a.f189363c = i3;
                c26679a.f189366f = 1;
                objConfirmPhone = passwordRecoveryRepository.confirmPhone(processId, passwordRecoveryConfirmPhoneRequest, c26679a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> passwordRecoveryConfirmPhoneCommandExecutor3 = passwordRecoveryConfirmPhoneCommandExecutor;
                passwordRecoveryConfirmPhoneCommand2 = passwordRecoveryConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                passwordRecoveryConfirmPhoneCommandExecutor2 = passwordRecoveryConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordRecoveryConfirmPhoneErrorResponse) {
                    passwordRecoveryConfirmPhoneErrorResponse = (PasswordRecoveryConfirmPhoneErrorResponse) objValue;
                } else {
                    passwordRecoveryConfirmPhoneErrorResponse = null;
                }
                if (passwordRecoveryConfirmPhoneErrorResponse != null) {
                    error = passwordRecoveryConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = passwordRecoveryConfirmPhoneCommand2.getTransform();
            } else {
                transform = passwordRecoveryConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26679a.f189363c;
            passwordRecoveryConfirmPhoneCommand2 = c26679a.f189362b;
            passwordRecoveryConfirmPhoneCommandExecutor2 = c26679a.f189361a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoveryConfirmPhoneErrorResponse) {
                passwordRecoveryConfirmPhoneErrorResponse = (PasswordRecoveryConfirmPhoneErrorResponse) objValue;
            } else {
                passwordRecoveryConfirmPhoneErrorResponse = null;
            }
            if (passwordRecoveryConfirmPhoneErrorResponse != null) {
                error = passwordRecoveryConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = passwordRecoveryConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26679a.f189361a = passwordRecoveryConfirmPhoneCommandExecutor2;
                c26679a.f189362b = passwordRecoveryConfirmPhoneCommand2;
                c26679a.f189363c = i4;
                c26679a.f189366f = 2;
                if (DelayKt.m158438b(iIntValue, c26679a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26679a.f189363c;
        passwordRecoveryConfirmPhoneCommand2 = c26679a.f189362b;
        passwordRecoveryConfirmPhoneCommandExecutor2 = c26679a.f189361a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        passwordRecoveryConfirmPhoneCommand = passwordRecoveryConfirmPhoneCommand2;
        passwordRecoveryConfirmPhoneCommandExecutor = passwordRecoveryConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            PasswordRecoveryRepository passwordRecoveryRepository2 = passwordRecoveryConfirmPhoneCommandExecutor.passwordRecoveryRepository;
            String processId2 = passwordRecoveryConfirmPhoneCommand.getProcessId();
            PasswordRecoveryConfirmPhoneRequest passwordRecoveryConfirmPhoneRequest2 = new PasswordRecoveryConfirmPhoneRequest(passwordRecoveryConfirmPhoneCommand.getCode());
            c26679a.f189361a = passwordRecoveryConfirmPhoneCommandExecutor;
            c26679a.f189362b = passwordRecoveryConfirmPhoneCommand;
            c26679a.f189363c = i3;
            c26679a.f189366f = 1;
            objConfirmPhone = passwordRecoveryRepository2.confirmPhone(processId2, passwordRecoveryConfirmPhoneRequest2, c26679a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            PasswordRecoveryConfirmPhoneCommandExecutor<ACTION> passwordRecoveryConfirmPhoneCommandExecutor4 = passwordRecoveryConfirmPhoneCommandExecutor;
            passwordRecoveryConfirmPhoneCommand2 = passwordRecoveryConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            passwordRecoveryConfirmPhoneCommandExecutor2 = passwordRecoveryConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoveryConfirmPhoneErrorResponse) {
                passwordRecoveryConfirmPhoneErrorResponse = (PasswordRecoveryConfirmPhoneErrorResponse) objValue;
            } else {
                passwordRecoveryConfirmPhoneErrorResponse = null;
            }
            if (passwordRecoveryConfirmPhoneErrorResponse != null) {
                error = passwordRecoveryConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = passwordRecoveryConfirmPhoneCommand2.getTransform();
        } else {
            transform = passwordRecoveryConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
