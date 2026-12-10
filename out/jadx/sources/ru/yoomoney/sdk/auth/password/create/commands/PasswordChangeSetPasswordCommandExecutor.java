package ru.yoomoney.sdk.auth.password.create.commands;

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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/commands/PasswordChangeSetPasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/create/commands/PasswordChangeSetPasswordCommand;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/create/commands/PasswordChangeSetPasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordChangeSetPasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordChangeSetPasswordCommand<ACTION>> {

    @NotNull
    private final PasswordChangeRepository passwordChangeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.commands.PasswordChangeSetPasswordCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.create.commands.PasswordChangeSetPasswordCommandExecutor", m151441f = "PasswordCreateCommands.kt", m151442l = {100, 107}, m151443m = "execute")
    public static final class C26605a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordChangeSetPasswordCommandExecutor f189207a;

        /* JADX INFO: renamed from: b */
        public PasswordChangeSetPasswordCommand f189208b;

        /* JADX INFO: renamed from: c */
        public int f189209c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189210d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PasswordChangeSetPasswordCommandExecutor<ACTION> f189211e;

        /* JADX INFO: renamed from: f */
        public int f189212f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26605a(PasswordChangeSetPasswordCommandExecutor<ACTION> passwordChangeSetPasswordCommandExecutor, Continuation<? super C26605a> continuation) {
            super(continuation);
            this.f189211e = passwordChangeSetPasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189210d = obj;
            this.f189212f |= Integer.MIN_VALUE;
            return this.f189211e.execute((PasswordChangeSetPasswordCommand) null, (Continuation) this);
        }
    }

    public PasswordChangeSetPasswordCommandExecutor(@NotNull PasswordChangeRepository passwordChangeRepository) {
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
    @Override // ru.yoomoney.sdk.auth.password.create.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordChangeSetPasswordCommand<ACTION> passwordChangeSetPasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26605a c26605a;
        PasswordChangeSetPasswordCommandExecutor<ACTION> passwordChangeSetPasswordCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordChangeSetPasswordResponse>, ACTION> transform;
        int i4;
        PasswordChangeSetPasswordCommandExecutor<ACTION> passwordChangeSetPasswordCommandExecutor2;
        PasswordChangeSetPasswordCommand<ACTION> passwordChangeSetPasswordCommand2;
        Object objValue;
        PasswordChangeSetPasswordErrorResponse passwordChangeSetPasswordErrorResponse;
        ProcessError error;
        Object password;
        if (continuation instanceof C26605a) {
            c26605a = (C26605a) continuation;
            int i5 = c26605a.f189212f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26605a.f189212f = i5 - Integer.MIN_VALUE;
            } else {
                c26605a = new C26605a(this, continuation);
            }
        } else {
            c26605a = new C26605a(this, continuation);
        }
        Object obj = c26605a.f189210d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26605a.f189212f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            passwordChangeSetPasswordCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordChangeRepository passwordChangeRepository = passwordChangeSetPasswordCommandExecutor.passwordChangeRepository;
                String processId = passwordChangeSetPasswordCommand.getProcessId();
                PasswordChangeSetPasswordRequest passwordChangeSetPasswordRequest = new PasswordChangeSetPasswordRequest(passwordChangeSetPasswordCommand.getPassword());
                c26605a.f189207a = passwordChangeSetPasswordCommandExecutor;
                c26605a.f189208b = passwordChangeSetPasswordCommand;
                c26605a.f189209c = i3;
                c26605a.f189212f = 1;
                password = passwordChangeRepository.setPassword(processId, passwordChangeSetPasswordRequest, c26605a);
                if (password == objF) {
                    return objF;
                }
                PasswordChangeSetPasswordCommandExecutor<ACTION> passwordChangeSetPasswordCommandExecutor3 = passwordChangeSetPasswordCommandExecutor;
                passwordChangeSetPasswordCommand2 = passwordChangeSetPasswordCommand;
                i4 = i3;
                obj = password;
                passwordChangeSetPasswordCommandExecutor2 = passwordChangeSetPasswordCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordChangeSetPasswordErrorResponse) {
                    passwordChangeSetPasswordErrorResponse = (PasswordChangeSetPasswordErrorResponse) objValue;
                } else {
                    passwordChangeSetPasswordErrorResponse = null;
                }
                if (passwordChangeSetPasswordErrorResponse != null) {
                    error = passwordChangeSetPasswordErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = passwordChangeSetPasswordCommand2.getTransform();
            } else {
                transform = passwordChangeSetPasswordCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26605a.f189209c;
            passwordChangeSetPasswordCommand2 = c26605a.f189208b;
            passwordChangeSetPasswordCommandExecutor2 = c26605a.f189207a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeSetPasswordErrorResponse) {
                passwordChangeSetPasswordErrorResponse = (PasswordChangeSetPasswordErrorResponse) objValue;
            } else {
                passwordChangeSetPasswordErrorResponse = null;
            }
            if (passwordChangeSetPasswordErrorResponse != null) {
                error = passwordChangeSetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = passwordChangeSetPasswordCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26605a.f189207a = passwordChangeSetPasswordCommandExecutor2;
                c26605a.f189208b = passwordChangeSetPasswordCommand2;
                c26605a.f189209c = i4;
                c26605a.f189212f = 2;
                if (DelayKt.m158438b(iIntValue, c26605a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26605a.f189209c;
        passwordChangeSetPasswordCommand2 = c26605a.f189208b;
        passwordChangeSetPasswordCommandExecutor2 = c26605a.f189207a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        passwordChangeSetPasswordCommand = passwordChangeSetPasswordCommand2;
        passwordChangeSetPasswordCommandExecutor = passwordChangeSetPasswordCommandExecutor2;
        if (i3 < 6) {
            PasswordChangeRepository passwordChangeRepository2 = passwordChangeSetPasswordCommandExecutor.passwordChangeRepository;
            String processId2 = passwordChangeSetPasswordCommand.getProcessId();
            PasswordChangeSetPasswordRequest passwordChangeSetPasswordRequest2 = new PasswordChangeSetPasswordRequest(passwordChangeSetPasswordCommand.getPassword());
            c26605a.f189207a = passwordChangeSetPasswordCommandExecutor;
            c26605a.f189208b = passwordChangeSetPasswordCommand;
            c26605a.f189209c = i3;
            c26605a.f189212f = 1;
            password = passwordChangeRepository2.setPassword(processId2, passwordChangeSetPasswordRequest2, c26605a);
            if (password == objF) {
                return objF;
            }
            PasswordChangeSetPasswordCommandExecutor<ACTION> passwordChangeSetPasswordCommandExecutor4 = passwordChangeSetPasswordCommandExecutor;
            passwordChangeSetPasswordCommand2 = passwordChangeSetPasswordCommand;
            i4 = i3;
            obj = password;
            passwordChangeSetPasswordCommandExecutor2 = passwordChangeSetPasswordCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordChangeSetPasswordErrorResponse) {
                passwordChangeSetPasswordErrorResponse = (PasswordChangeSetPasswordErrorResponse) objValue;
            } else {
                passwordChangeSetPasswordErrorResponse = null;
            }
            if (passwordChangeSetPasswordErrorResponse != null) {
                error = passwordChangeSetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = passwordChangeSetPasswordCommand2.getTransform();
        } else {
            transform = passwordChangeSetPasswordCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
