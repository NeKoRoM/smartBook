package ru.yoomoney.sdk.auth.email.confirm.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailResendCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/PasswordRecoveryConfirmEmailResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryConfirmEmailResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryConfirmEmailResendCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {386}, m151443m = "execute")
    public static final class C26367a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryConfirmEmailResendCommand f188878a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188879b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PasswordRecoveryConfirmEmailResendCommandExecutor<ACTION> f188880c;

        /* JADX INFO: renamed from: d */
        public int f188881d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26367a(PasswordRecoveryConfirmEmailResendCommandExecutor<ACTION> passwordRecoveryConfirmEmailResendCommandExecutor, Continuation<? super C26367a> continuation) {
            super(continuation);
            this.f188880c = passwordRecoveryConfirmEmailResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188879b = obj;
            this.f188881d |= Integer.MIN_VALUE;
            return this.f188880c.execute((PasswordRecoveryConfirmEmailResendCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryConfirmEmailResendCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        this.passwordRecoveryRepository = passwordRecoveryRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoveryConfirmEmailResendCommand<ACTION> passwordRecoveryConfirmEmailResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26367a c26367a;
        if (continuation instanceof C26367a) {
            c26367a = (C26367a) continuation;
            int i3 = c26367a.f188881d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26367a.f188881d = i3 - Integer.MIN_VALUE;
            } else {
                c26367a = new C26367a(this, continuation);
            }
        } else {
            c26367a = new C26367a(this, continuation);
        }
        Object objConfirmEmailResend = c26367a.f188879b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26367a.f188881d;
        if (i4 == 0) {
            ResultKt.m150695b(objConfirmEmailResend);
            PasswordRecoveryRepository passwordRecoveryRepository = this.passwordRecoveryRepository;
            String processId = passwordRecoveryConfirmEmailResendCommand.getProcessId();
            c26367a.f188878a = passwordRecoveryConfirmEmailResendCommand;
            c26367a.f188881d = 1;
            objConfirmEmailResend = passwordRecoveryRepository.confirmEmailResend(processId, c26367a);
            if (objConfirmEmailResend == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            passwordRecoveryConfirmEmailResendCommand = c26367a.f188878a;
            ResultKt.m150695b(objConfirmEmailResend);
        }
        return passwordRecoveryConfirmEmailResendCommand.getTransform().invoke((Result) objConfirmEmailResend);
    }
}
