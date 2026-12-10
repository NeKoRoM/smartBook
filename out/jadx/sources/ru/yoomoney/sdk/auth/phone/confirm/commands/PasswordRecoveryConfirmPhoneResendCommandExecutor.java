package ru.yoomoney.sdk.auth.phone.confirm.commands;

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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneResendCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/PasswordRecoveryConfirmPhoneResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryConfirmPhoneResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryConfirmPhoneResendCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {458}, m151443m = "execute")
    public static final class C26680a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryConfirmPhoneResendCommand f189367a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189368b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PasswordRecoveryConfirmPhoneResendCommandExecutor<ACTION> f189369c;

        /* JADX INFO: renamed from: d */
        public int f189370d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26680a(PasswordRecoveryConfirmPhoneResendCommandExecutor<ACTION> passwordRecoveryConfirmPhoneResendCommandExecutor, Continuation<? super C26680a> continuation) {
            super(continuation);
            this.f189369c = passwordRecoveryConfirmPhoneResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189368b = obj;
            this.f189370d |= Integer.MIN_VALUE;
            return this.f189369c.execute((PasswordRecoveryConfirmPhoneResendCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryConfirmPhoneResendCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        this.passwordRecoveryRepository = passwordRecoveryRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoveryConfirmPhoneResendCommand<ACTION> passwordRecoveryConfirmPhoneResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26680a c26680a;
        if (continuation instanceof C26680a) {
            c26680a = (C26680a) continuation;
            int i3 = c26680a.f189370d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26680a.f189370d = i3 - Integer.MIN_VALUE;
            } else {
                c26680a = new C26680a(this, continuation);
            }
        } else {
            c26680a = new C26680a(this, continuation);
        }
        Object objConfirmPhoneResend = c26680a.f189368b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26680a.f189370d;
        if (i4 == 0) {
            ResultKt.m150695b(objConfirmPhoneResend);
            PasswordRecoveryRepository passwordRecoveryRepository = this.passwordRecoveryRepository;
            String processId = passwordRecoveryConfirmPhoneResendCommand.getProcessId();
            c26680a.f189367a = passwordRecoveryConfirmPhoneResendCommand;
            c26680a.f189370d = 1;
            objConfirmPhoneResend = passwordRecoveryRepository.confirmPhoneResend(processId, c26680a);
            if (objConfirmPhoneResend == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            passwordRecoveryConfirmPhoneResendCommand = c26680a.f189367a;
            ResultKt.m150695b(objConfirmPhoneResend);
        }
        return passwordRecoveryConfirmPhoneResendCommand.getTransform().invoke((Result) objConfirmPhoneResend);
    }
}
