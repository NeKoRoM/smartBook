package ru.yoomoney.sdk.auth.passport.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeSberIdCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeSberIdCommand;", "socialAccountRepository", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeSberIdCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterOauthCodeSberIdCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnterOauthCodeSberIdCommand<ACTION>> {

    @NotNull
    private final SocialAccountRepository socialAccountRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {198, 209}, m151443m = "execute")
    public static final class C26564a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnterOauthCodeSberIdCommandExecutor f189142a;

        /* JADX INFO: renamed from: b */
        public EnterOauthCodeSberIdCommand f189143b;

        /* JADX INFO: renamed from: c */
        public String f189144c;

        /* JADX INFO: renamed from: d */
        public String f189145d;

        /* JADX INFO: renamed from: e */
        public int f189146e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f189147f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EnterOauthCodeSberIdCommandExecutor<ACTION> f189148g;

        /* JADX INFO: renamed from: h */
        public int f189149h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26564a(EnterOauthCodeSberIdCommandExecutor<ACTION> enterOauthCodeSberIdCommandExecutor, Continuation<? super C26564a> continuation) {
            super(continuation);
            this.f189148g = enterOauthCodeSberIdCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189147f = obj;
            this.f189149h |= Integer.MIN_VALUE;
            return this.f189148g.execute((EnterOauthCodeSberIdCommand) null, (Continuation) this);
        }
    }

    public EnterOauthCodeSberIdCommandExecutor(@NotNull SocialAccountRepository socialAccountRepository) {
        Intrinsics.m151744j(socialAccountRepository, "socialAccountRepository");
        this.socialAccountRepository = socialAccountRepository;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00de -> B:13:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommand<ACTION> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r15) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommandExecutor.execute(ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeSberIdCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
