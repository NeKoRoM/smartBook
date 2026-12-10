package ru.yoomoney.sdk.auth.passport.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/UnbindSocialAccountCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/UnbindSocialAccountCommand;", "socialAccountRepository", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/UnbindSocialAccountCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UnbindSocialAccountCommandExecutor<ACTION> implements CommandExecutor<ACTION, UnbindSocialAccountCommand<ACTION>> {

    @NotNull
    private final SocialAccountRepository socialAccountRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.UnbindSocialAccountCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.UnbindSocialAccountCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {268}, m151443m = "execute")
    public static final class C26567a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public UnbindSocialAccountCommand f189163a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f189164b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ UnbindSocialAccountCommandExecutor<ACTION> f189165c;

        /* JADX INFO: renamed from: d */
        public int f189166d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26567a(UnbindSocialAccountCommandExecutor<ACTION> unbindSocialAccountCommandExecutor, Continuation<? super C26567a> continuation) {
            super(continuation);
            this.f189165c = unbindSocialAccountCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189164b = obj;
            this.f189166d |= Integer.MIN_VALUE;
            return this.f189165c.execute((UnbindSocialAccountCommand) null, (Continuation) this);
        }
    }

    public UnbindSocialAccountCommandExecutor(@NotNull SocialAccountRepository socialAccountRepository) {
        Intrinsics.m151744j(socialAccountRepository, "socialAccountRepository");
        this.socialAccountRepository = socialAccountRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull UnbindSocialAccountCommand<ACTION> unbindSocialAccountCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26567a c26567a;
        if (continuation instanceof C26567a) {
            c26567a = (C26567a) continuation;
            int i3 = c26567a.f189166d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26567a.f189166d = i3 - Integer.MIN_VALUE;
            } else {
                c26567a = new C26567a(this, continuation);
            }
        } else {
            c26567a = new C26567a(this, continuation);
        }
        Object objDeleteSocialAccount = c26567a.f189164b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26567a.f189166d;
        if (i4 == 0) {
            ResultKt.m150695b(objDeleteSocialAccount);
            SocialAccountRepository socialAccountRepository = this.socialAccountRepository;
            OauthServiceProvider serviceProvider = unbindSocialAccountCommand.getServiceProvider();
            c26567a.f189163a = unbindSocialAccountCommand;
            c26567a.f189166d = 1;
            objDeleteSocialAccount = socialAccountRepository.deleteSocialAccount(serviceProvider, c26567a);
            if (objDeleteSocialAccount == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            unbindSocialAccountCommand = c26567a.f189163a;
            ResultKt.m150695b(objDeleteSocialAccount);
        }
        return unbindSocialAccountCommand.getTransform().invoke(TuplesKt.m150704a((Result) objDeleteSocialAccount, unbindSocialAccountCommand.getServiceProvider()));
    }
}
