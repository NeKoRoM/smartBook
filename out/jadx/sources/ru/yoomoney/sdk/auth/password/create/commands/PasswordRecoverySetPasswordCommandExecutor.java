package ru.yoomoney.sdk.auth.password.create.commands;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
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
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordResponse;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/commands/PasswordRecoverySetPasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/create/commands/PasswordRecoverySetPasswordCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/create/commands/PasswordRecoverySetPasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoverySetPasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoverySetPasswordCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommandExecutor", m151441f = "PasswordCreateCommands.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_AC3, 136}, m151443m = "execute")
    public static final class C26606a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoverySetPasswordCommandExecutor f189213a;

        /* JADX INFO: renamed from: b */
        public PasswordRecoverySetPasswordCommand f189214b;

        /* JADX INFO: renamed from: c */
        public int f189215c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189216d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PasswordRecoverySetPasswordCommandExecutor<ACTION> f189217e;

        /* JADX INFO: renamed from: f */
        public int f189218f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26606a(PasswordRecoverySetPasswordCommandExecutor<ACTION> passwordRecoverySetPasswordCommandExecutor, Continuation<? super C26606a> continuation) {
            super(continuation);
            this.f189217e = passwordRecoverySetPasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189216d = obj;
            this.f189218f |= Integer.MIN_VALUE;
            return this.f189217e.execute((PasswordRecoverySetPasswordCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoverySetPasswordCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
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
    @Override // ru.yoomoney.sdk.auth.password.create.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoverySetPasswordCommand<ACTION> passwordRecoverySetPasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26606a c26606a;
        PasswordRecoverySetPasswordCommandExecutor<ACTION> passwordRecoverySetPasswordCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordRecoverySetPasswordResponse>, ACTION> transform;
        int i4;
        PasswordRecoverySetPasswordCommandExecutor<ACTION> passwordRecoverySetPasswordCommandExecutor2;
        PasswordRecoverySetPasswordCommand<ACTION> passwordRecoverySetPasswordCommand2;
        Object objValue;
        PasswordRecoverySetPasswordErrorResponse passwordRecoverySetPasswordErrorResponse;
        ProcessError error;
        Object password;
        if (continuation instanceof C26606a) {
            c26606a = (C26606a) continuation;
            int i5 = c26606a.f189218f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26606a.f189218f = i5 - Integer.MIN_VALUE;
            } else {
                c26606a = new C26606a(this, continuation);
            }
        } else {
            c26606a = new C26606a(this, continuation);
        }
        Object obj = c26606a.f189216d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26606a.f189218f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            passwordRecoverySetPasswordCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordRecoveryRepository passwordRecoveryRepository = passwordRecoverySetPasswordCommandExecutor.passwordRecoveryRepository;
                String processId = passwordRecoverySetPasswordCommand.getProcessId();
                PasswordRecoverySetPasswordRequest passwordRecoverySetPasswordRequest = new PasswordRecoverySetPasswordRequest(passwordRecoverySetPasswordCommand.getPassword());
                c26606a.f189213a = passwordRecoverySetPasswordCommandExecutor;
                c26606a.f189214b = passwordRecoverySetPasswordCommand;
                c26606a.f189215c = i3;
                c26606a.f189218f = 1;
                password = passwordRecoveryRepository.setPassword(processId, passwordRecoverySetPasswordRequest, c26606a);
                if (password == objF) {
                    return objF;
                }
                PasswordRecoverySetPasswordCommandExecutor<ACTION> passwordRecoverySetPasswordCommandExecutor3 = passwordRecoverySetPasswordCommandExecutor;
                passwordRecoverySetPasswordCommand2 = passwordRecoverySetPasswordCommand;
                i4 = i3;
                obj = password;
                passwordRecoverySetPasswordCommandExecutor2 = passwordRecoverySetPasswordCommandExecutor3;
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
                transform = passwordRecoverySetPasswordCommand2.getTransform();
            } else {
                transform = passwordRecoverySetPasswordCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26606a.f189215c;
            passwordRecoverySetPasswordCommand2 = c26606a.f189214b;
            passwordRecoverySetPasswordCommandExecutor2 = c26606a.f189213a;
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
                transform = passwordRecoverySetPasswordCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26606a.f189213a = passwordRecoverySetPasswordCommandExecutor2;
                c26606a.f189214b = passwordRecoverySetPasswordCommand2;
                c26606a.f189215c = i4;
                c26606a.f189218f = 2;
                if (DelayKt.m158438b(iIntValue, c26606a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26606a.f189215c;
        passwordRecoverySetPasswordCommand2 = c26606a.f189214b;
        passwordRecoverySetPasswordCommandExecutor2 = c26606a.f189213a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        passwordRecoverySetPasswordCommand = passwordRecoverySetPasswordCommand2;
        passwordRecoverySetPasswordCommandExecutor = passwordRecoverySetPasswordCommandExecutor2;
        if (i3 < 6) {
            PasswordRecoveryRepository passwordRecoveryRepository2 = passwordRecoverySetPasswordCommandExecutor.passwordRecoveryRepository;
            String processId2 = passwordRecoverySetPasswordCommand.getProcessId();
            PasswordRecoverySetPasswordRequest passwordRecoverySetPasswordRequest2 = new PasswordRecoverySetPasswordRequest(passwordRecoverySetPasswordCommand.getPassword());
            c26606a.f189213a = passwordRecoverySetPasswordCommandExecutor;
            c26606a.f189214b = passwordRecoverySetPasswordCommand;
            c26606a.f189215c = i3;
            c26606a.f189218f = 1;
            password = passwordRecoveryRepository2.setPassword(processId2, passwordRecoverySetPasswordRequest2, c26606a);
            if (password == objF) {
                return objF;
            }
            PasswordRecoverySetPasswordCommandExecutor<ACTION> passwordRecoverySetPasswordCommandExecutor4 = passwordRecoverySetPasswordCommandExecutor;
            passwordRecoverySetPasswordCommand2 = passwordRecoverySetPasswordCommand;
            i4 = i3;
            obj = password;
            passwordRecoverySetPasswordCommandExecutor2 = passwordRecoverySetPasswordCommandExecutor4;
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
            transform = passwordRecoverySetPasswordCommand2.getTransform();
        } else {
            transform = passwordRecoverySetPasswordCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
