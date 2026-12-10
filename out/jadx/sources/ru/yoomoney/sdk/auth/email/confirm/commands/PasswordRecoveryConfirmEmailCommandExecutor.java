package ru.yoomoney.sdk.auth.email.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailResponse;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryConfirmEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryConfirmEmailCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 157}, m151443m = "execute")
    public static final class C26366a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryConfirmEmailCommandExecutor f188872a;

        /* JADX INFO: renamed from: b */
        public PasswordRecoveryConfirmEmailCommand f188873b;

        /* JADX INFO: renamed from: c */
        public int f188874c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188875d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PasswordRecoveryConfirmEmailCommandExecutor<ACTION> f188876e;

        /* JADX INFO: renamed from: f */
        public int f188877f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26366a(PasswordRecoveryConfirmEmailCommandExecutor<ACTION> passwordRecoveryConfirmEmailCommandExecutor, Continuation<? super C26366a> continuation) {
            super(continuation);
            this.f188876e = passwordRecoveryConfirmEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188875d = obj;
            this.f188877f |= Integer.MIN_VALUE;
            return this.f188876e.execute((PasswordRecoveryConfirmEmailCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryConfirmEmailCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoveryConfirmEmailCommand<ACTION> passwordRecoveryConfirmEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26366a c26366a;
        PasswordRecoveryConfirmEmailCommandExecutor<ACTION> passwordRecoveryConfirmEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends PasswordRecoveryConfirmEmailResponse>, ACTION> transform;
        int i4;
        PasswordRecoveryConfirmEmailCommandExecutor<ACTION> passwordRecoveryConfirmEmailCommandExecutor2;
        PasswordRecoveryConfirmEmailCommand<ACTION> passwordRecoveryConfirmEmailCommand2;
        Object objValue;
        PasswordRecoveryConfirmEmailErrorResponse passwordRecoveryConfirmEmailErrorResponse;
        ProcessError error;
        Object objConfirmEmail;
        if (continuation instanceof C26366a) {
            c26366a = (C26366a) continuation;
            int i5 = c26366a.f188877f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26366a.f188877f = i5 - Integer.MIN_VALUE;
            } else {
                c26366a = new C26366a(this, continuation);
            }
        } else {
            c26366a = new C26366a(this, continuation);
        }
        Object obj = c26366a.f188875d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26366a.f188877f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            passwordRecoveryConfirmEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                PasswordRecoveryRepository passwordRecoveryRepository = passwordRecoveryConfirmEmailCommandExecutor.passwordRecoveryRepository;
                String processId = passwordRecoveryConfirmEmailCommand.getProcessId();
                PasswordRecoveryConfirmEmailRequest passwordRecoveryConfirmEmailRequest = new PasswordRecoveryConfirmEmailRequest(passwordRecoveryConfirmEmailCommand.getCode());
                c26366a.f188872a = passwordRecoveryConfirmEmailCommandExecutor;
                c26366a.f188873b = passwordRecoveryConfirmEmailCommand;
                c26366a.f188874c = i3;
                c26366a.f188877f = 1;
                objConfirmEmail = passwordRecoveryRepository.confirmEmail(processId, passwordRecoveryConfirmEmailRequest, c26366a);
                if (objConfirmEmail == objF) {
                    return objF;
                }
                PasswordRecoveryConfirmEmailCommandExecutor<ACTION> passwordRecoveryConfirmEmailCommandExecutor3 = passwordRecoveryConfirmEmailCommandExecutor;
                passwordRecoveryConfirmEmailCommand2 = passwordRecoveryConfirmEmailCommand;
                i4 = i3;
                obj = objConfirmEmail;
                passwordRecoveryConfirmEmailCommandExecutor2 = passwordRecoveryConfirmEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof PasswordRecoveryConfirmEmailErrorResponse) {
                    passwordRecoveryConfirmEmailErrorResponse = (PasswordRecoveryConfirmEmailErrorResponse) objValue;
                } else {
                    passwordRecoveryConfirmEmailErrorResponse = null;
                }
                if (passwordRecoveryConfirmEmailErrorResponse != null) {
                    error = passwordRecoveryConfirmEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = passwordRecoveryConfirmEmailCommand2.getTransform();
            } else {
                transform = passwordRecoveryConfirmEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26366a.f188874c;
            passwordRecoveryConfirmEmailCommand2 = c26366a.f188873b;
            passwordRecoveryConfirmEmailCommandExecutor2 = c26366a.f188872a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoveryConfirmEmailErrorResponse) {
                passwordRecoveryConfirmEmailErrorResponse = (PasswordRecoveryConfirmEmailErrorResponse) objValue;
            } else {
                passwordRecoveryConfirmEmailErrorResponse = null;
            }
            if (passwordRecoveryConfirmEmailErrorResponse != null) {
                error = passwordRecoveryConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = passwordRecoveryConfirmEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26366a.f188872a = passwordRecoveryConfirmEmailCommandExecutor2;
                c26366a.f188873b = passwordRecoveryConfirmEmailCommand2;
                c26366a.f188874c = i4;
                c26366a.f188877f = 2;
                if (DelayKt.m158438b(iIntValue, c26366a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26366a.f188874c;
        passwordRecoveryConfirmEmailCommand2 = c26366a.f188873b;
        passwordRecoveryConfirmEmailCommandExecutor2 = c26366a.f188872a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        passwordRecoveryConfirmEmailCommand = passwordRecoveryConfirmEmailCommand2;
        passwordRecoveryConfirmEmailCommandExecutor = passwordRecoveryConfirmEmailCommandExecutor2;
        if (i3 < 6) {
            PasswordRecoveryRepository passwordRecoveryRepository2 = passwordRecoveryConfirmEmailCommandExecutor.passwordRecoveryRepository;
            String processId2 = passwordRecoveryConfirmEmailCommand.getProcessId();
            PasswordRecoveryConfirmEmailRequest passwordRecoveryConfirmEmailRequest2 = new PasswordRecoveryConfirmEmailRequest(passwordRecoveryConfirmEmailCommand.getCode());
            c26366a.f188872a = passwordRecoveryConfirmEmailCommandExecutor;
            c26366a.f188873b = passwordRecoveryConfirmEmailCommand;
            c26366a.f188874c = i3;
            c26366a.f188877f = 1;
            objConfirmEmail = passwordRecoveryRepository2.confirmEmail(processId2, passwordRecoveryConfirmEmailRequest2, c26366a);
            if (objConfirmEmail == objF) {
                return objF;
            }
            PasswordRecoveryConfirmEmailCommandExecutor<ACTION> passwordRecoveryConfirmEmailCommandExecutor4 = passwordRecoveryConfirmEmailCommandExecutor;
            passwordRecoveryConfirmEmailCommand2 = passwordRecoveryConfirmEmailCommand;
            i4 = i3;
            obj = objConfirmEmail;
            passwordRecoveryConfirmEmailCommandExecutor2 = passwordRecoveryConfirmEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof PasswordRecoveryConfirmEmailErrorResponse) {
                passwordRecoveryConfirmEmailErrorResponse = (PasswordRecoveryConfirmEmailErrorResponse) objValue;
            } else {
                passwordRecoveryConfirmEmailErrorResponse = null;
            }
            if (passwordRecoveryConfirmEmailErrorResponse != null) {
                error = passwordRecoveryConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = passwordRecoveryConfirmEmailCommand2.getTransform();
        } else {
            transform = passwordRecoveryConfirmEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
