package ru.yoomoney.sdk.auth.passport.commands;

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
import ru.yoomoney.sdk.auth.api.account.AccountRepository;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/AccountCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/AccountCommand;", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "(Lru/yoomoney/sdk/auth/api/account/AccountRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/AccountCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountCommandExecutor<ACTION> implements CommandExecutor<ACTION, AccountCommand<ACTION>> {

    @NotNull
    private final AccountRepository accountRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.AccountCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.AccountCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {46}, m151443m = "execute")
    public static final class C26560a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public AccountCommand f189123a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189124b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AccountCommandExecutor<ACTION> f189125c;

        /* JADX INFO: renamed from: d */
        public int f189126d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26560a(AccountCommandExecutor<ACTION> accountCommandExecutor, Continuation<? super C26560a> continuation) {
            super(continuation);
            this.f189125c = accountCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189124b = obj;
            this.f189126d |= Integer.MIN_VALUE;
            return this.f189125c.execute((AccountCommand) null, (Continuation) this);
        }
    }

    public AccountCommandExecutor(@NotNull AccountRepository accountRepository) {
        Intrinsics.m151744j(accountRepository, "accountRepository");
        this.accountRepository = accountRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull AccountCommand<ACTION> accountCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26560a c26560a;
        if (continuation instanceof C26560a) {
            c26560a = (C26560a) continuation;
            int i3 = c26560a.f189126d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26560a.f189126d = i3 - Integer.MIN_VALUE;
            } else {
                c26560a = new C26560a(this, continuation);
            }
        } else {
            c26560a = new C26560a(this, continuation);
        }
        Object objAccount = c26560a.f189124b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26560a.f189126d;
        if (i4 == 0) {
            ResultKt.m150695b(objAccount);
            AccountRepository accountRepository = this.accountRepository;
            String accessToken = accountCommand.getAccessToken();
            c26560a.f189123a = accountCommand;
            c26560a.f189126d = 1;
            objAccount = accountRepository.account(accessToken, c26560a);
            if (objAccount == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            accountCommand = c26560a.f189123a;
            ResultKt.m150695b(objAccount);
        }
        return accountCommand.getTransform().invoke((Result) objAccount);
    }
}
