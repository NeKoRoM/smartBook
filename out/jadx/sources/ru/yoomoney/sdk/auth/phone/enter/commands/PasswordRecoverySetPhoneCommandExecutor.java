package ru.yoomoney.sdk.auth.phone.enter.commands;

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
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryEnterPhoneRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryEnterPhoneResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordErrorResponse;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/commands/PasswordRecoverySetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/enter/commands/PasswordRecoverySetPhoneCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/enter/commands/PasswordRecoverySetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoverySetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoverySetPhoneCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.commands.PasswordRecoverySetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.enter.commands.PasswordRecoverySetPhoneCommandExecutor", m151441f = "PhoneEnterCommands.kt", m151442l = {137, 144}, m151443m = "execute")
    public static final class C26726a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoverySetPhoneCommandExecutor f189421a;

        /* JADX INFO: renamed from: b */
        public PasswordRecoverySetPhoneCommand f189422b;

        /* JADX INFO: renamed from: c */
        public PasswordRecoveryEnterPhoneRequest f189423c;

        /* JADX INFO: renamed from: d */
        public int f189424d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189425e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ PasswordRecoverySetPhoneCommandExecutor<ACTION> f189426f;

        /* JADX INFO: renamed from: g */
        public int f189427g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26726a(PasswordRecoverySetPhoneCommandExecutor<ACTION> passwordRecoverySetPhoneCommandExecutor, Continuation<? super C26726a> continuation) {
            super(continuation);
            this.f189426f = passwordRecoverySetPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189425e = obj;
            this.f189427g |= Integer.MIN_VALUE;
            return this.f189426f.execute((PasswordRecoverySetPhoneCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoverySetPhoneCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        this.passwordRecoveryRepository = passwordRecoveryRepository;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b3 -> B:13:0x0034). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.phone.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoverySetPhoneCommand<ACTION> passwordRecoverySetPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26726a c26726a;
        PasswordRecoveryEnterPhoneRequest passwordRecoveryEnterPhoneRequest;
        PasswordRecoverySetPhoneCommandExecutor<ACTION> passwordRecoverySetPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordRecoveryEnterPhoneResponse>, ACTION> transform;
        int i4;
        PasswordRecoverySetPhoneCommandExecutor<ACTION> passwordRecoverySetPhoneCommandExecutor2;
        PasswordRecoverySetPhoneCommand<ACTION> passwordRecoverySetPhoneCommand2;
        PasswordRecoveryEnterPhoneRequest passwordRecoveryEnterPhoneRequest2;
        Object objValue;
        PasswordRecoverySetPasswordErrorResponse passwordRecoverySetPasswordErrorResponse;
        ProcessError error;
        Object objEnterPhone;
        if (continuation instanceof C26726a) {
            c26726a = (C26726a) continuation;
            int i5 = c26726a.f189427g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26726a.f189427g = i5 - Integer.MIN_VALUE;
            } else {
                c26726a = new C26726a(this, continuation);
            }
        } else {
            c26726a = new C26726a(this, continuation);
        }
        Object obj = c26726a.f189425e;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26726a.f189427g;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            passwordRecoveryEnterPhoneRequest = new PasswordRecoveryEnterPhoneRequest(passwordRecoverySetPhoneCommand.getPhone());
            passwordRecoverySetPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordRecoveryRepository passwordRecoveryRepository = passwordRecoverySetPhoneCommandExecutor.passwordRecoveryRepository;
                String processId = passwordRecoverySetPhoneCommand.getProcessId();
                c26726a.f189421a = passwordRecoverySetPhoneCommandExecutor;
                c26726a.f189422b = passwordRecoverySetPhoneCommand;
                c26726a.f189423c = passwordRecoveryEnterPhoneRequest;
                c26726a.f189424d = i3;
                c26726a.f189427g = 1;
                objEnterPhone = passwordRecoveryRepository.enterPhone(processId, passwordRecoveryEnterPhoneRequest, c26726a);
                if (objEnterPhone == objF) {
                    return objF;
                }
                PasswordRecoverySetPhoneCommandExecutor<ACTION> passwordRecoverySetPhoneCommandExecutor3 = passwordRecoverySetPhoneCommandExecutor;
                passwordRecoverySetPhoneCommand2 = passwordRecoverySetPhoneCommand;
                i4 = i3;
                passwordRecoveryEnterPhoneRequest2 = passwordRecoveryEnterPhoneRequest;
                obj = objEnterPhone;
                passwordRecoverySetPhoneCommandExecutor2 = passwordRecoverySetPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordRecoverySetPasswordErrorResponse) {
                    passwordRecoverySetPasswordErrorResponse = (PasswordRecoverySetPasswordErrorResponse) objValue;
                } else {
                    passwordRecoverySetPasswordErrorResponse = null;
                }
                if (passwordRecoverySetPasswordErrorResponse != null) {
                    error = passwordRecoverySetPasswordErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = passwordRecoverySetPhoneCommand2.getTransform();
            } else {
                transform = passwordRecoverySetPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26726a.f189424d;
            passwordRecoveryEnterPhoneRequest2 = c26726a.f189423c;
            passwordRecoverySetPhoneCommand2 = c26726a.f189422b;
            passwordRecoverySetPhoneCommandExecutor2 = c26726a.f189421a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoverySetPasswordErrorResponse) {
                passwordRecoverySetPasswordErrorResponse = (PasswordRecoverySetPasswordErrorResponse) objValue;
            } else {
                passwordRecoverySetPasswordErrorResponse = null;
            }
            if (passwordRecoverySetPasswordErrorResponse != null) {
                error = passwordRecoverySetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = passwordRecoverySetPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26726a.f189421a = passwordRecoverySetPhoneCommandExecutor2;
                c26726a.f189422b = passwordRecoverySetPhoneCommand2;
                c26726a.f189423c = passwordRecoveryEnterPhoneRequest2;
                c26726a.f189424d = i4;
                c26726a.f189427g = 2;
                if (DelayKt.m158438b(iIntValue, c26726a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26726a.f189424d;
        passwordRecoveryEnterPhoneRequest2 = c26726a.f189423c;
        passwordRecoverySetPhoneCommand2 = c26726a.f189422b;
        passwordRecoverySetPhoneCommandExecutor2 = c26726a.f189421a;
        ResultKt.m150695b(obj);
        passwordRecoveryEnterPhoneRequest = passwordRecoveryEnterPhoneRequest2;
        i3 = i4 + 1;
        passwordRecoverySetPhoneCommand = passwordRecoverySetPhoneCommand2;
        passwordRecoverySetPhoneCommandExecutor = passwordRecoverySetPhoneCommandExecutor2;
        if (i3 < 6) {
            PasswordRecoveryRepository passwordRecoveryRepository2 = passwordRecoverySetPhoneCommandExecutor.passwordRecoveryRepository;
            String processId2 = passwordRecoverySetPhoneCommand.getProcessId();
            c26726a.f189421a = passwordRecoverySetPhoneCommandExecutor;
            c26726a.f189422b = passwordRecoverySetPhoneCommand;
            c26726a.f189423c = passwordRecoveryEnterPhoneRequest;
            c26726a.f189424d = i3;
            c26726a.f189427g = 1;
            objEnterPhone = passwordRecoveryRepository2.enterPhone(processId2, passwordRecoveryEnterPhoneRequest, c26726a);
            if (objEnterPhone == objF) {
                return objF;
            }
            PasswordRecoverySetPhoneCommandExecutor<ACTION> passwordRecoverySetPhoneCommandExecutor4 = passwordRecoverySetPhoneCommandExecutor;
            passwordRecoverySetPhoneCommand2 = passwordRecoverySetPhoneCommand;
            i4 = i3;
            passwordRecoveryEnterPhoneRequest2 = passwordRecoveryEnterPhoneRequest;
            obj = objEnterPhone;
            passwordRecoverySetPhoneCommandExecutor2 = passwordRecoverySetPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoverySetPasswordErrorResponse) {
                passwordRecoverySetPasswordErrorResponse = (PasswordRecoverySetPasswordErrorResponse) objValue;
            } else {
                passwordRecoverySetPasswordErrorResponse = null;
            }
            if (passwordRecoverySetPasswordErrorResponse != null) {
                error = passwordRecoverySetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = passwordRecoverySetPhoneCommand2.getTransform();
        } else {
            transform = passwordRecoverySetPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
