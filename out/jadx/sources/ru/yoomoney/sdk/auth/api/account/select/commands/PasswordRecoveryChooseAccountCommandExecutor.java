package ru.yoomoney.sdk.auth.api.account.select.commands;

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
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryChooseAccountRequest;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/commands/PasswordRecoveryChooseAccountCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/account/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/account/select/commands/PasswordRecoveryChooseAccountCommand;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/account/select/commands/PasswordRecoveryChooseAccountCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryChooseAccountCommandExecutor<ACTION> implements CommandExecutor<ACTION, PasswordRecoveryChooseAccountCommand<ACTION>> {

    @NotNull
    private final PasswordRecoveryRepository passwordRecoveryRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.commands.PasswordRecoveryChooseAccountCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.select.commands.PasswordRecoveryChooseAccountCommandExecutor", m151441f = "SelectAccountCommands.kt", m151442l = {107}, m151443m = "execute")
    public static final class C26179a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public PasswordRecoveryChooseAccountCommand f188325a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188326b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PasswordRecoveryChooseAccountCommandExecutor<ACTION> f188327c;

        /* JADX INFO: renamed from: d */
        public int f188328d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26179a(PasswordRecoveryChooseAccountCommandExecutor<ACTION> passwordRecoveryChooseAccountCommandExecutor, Continuation<? super C26179a> continuation) {
            super(continuation);
            this.f188327c = passwordRecoveryChooseAccountCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188326b = obj;
            this.f188328d |= Integer.MIN_VALUE;
            return this.f188327c.execute((PasswordRecoveryChooseAccountCommand) null, (Continuation) this);
        }
    }

    public PasswordRecoveryChooseAccountCommandExecutor(@NotNull PasswordRecoveryRepository passwordRecoveryRepository) {
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        this.passwordRecoveryRepository = passwordRecoveryRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.api.account.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull PasswordRecoveryChooseAccountCommand<ACTION> passwordRecoveryChooseAccountCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26179a c26179a;
        if (continuation instanceof C26179a) {
            c26179a = (C26179a) continuation;
            int i3 = c26179a.f188328d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26179a.f188328d = i3 - Integer.MIN_VALUE;
            } else {
                c26179a = new C26179a(this, continuation);
            }
        } else {
            c26179a = new C26179a(this, continuation);
        }
        Object objChooseAccount = c26179a.f188326b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26179a.f188328d;
        if (i4 == 0) {
            ResultKt.m150695b(objChooseAccount);
            PasswordRecoveryRepository passwordRecoveryRepository = this.passwordRecoveryRepository;
            String processId = passwordRecoveryChooseAccountCommand.getProcessId();
            PasswordRecoveryChooseAccountRequest passwordRecoveryChooseAccountRequest = new PasswordRecoveryChooseAccountRequest(passwordRecoveryChooseAccountCommand.getUid());
            c26179a.f188325a = passwordRecoveryChooseAccountCommand;
            c26179a.f188328d = 1;
            objChooseAccount = passwordRecoveryRepository.chooseAccount(processId, passwordRecoveryChooseAccountRequest, c26179a);
            if (objChooseAccount == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            passwordRecoveryChooseAccountCommand = c26179a.f188325a;
            ResultKt.m150695b(objChooseAccount);
        }
        return passwordRecoveryChooseAccountCommand.getTransform().invoke((Result) objChooseAccount);
    }
}
