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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeVkIdCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeVkIdCommand;", "socialAccountRepository", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/EnterOauthCodeVkIdCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterOauthCodeVkIdCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnterOauthCodeVkIdCommand<ACTION>> {

    @NotNull
    private final SocialAccountRepository socialAccountRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {237, 249}, m151443m = "execute")
    public static final class C26565a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnterOauthCodeVkIdCommandExecutor f189150a;

        /* JADX INFO: renamed from: b */
        public EnterOauthCodeVkIdCommand f189151b;

        /* JADX INFO: renamed from: c */
        public int f189152c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189153d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnterOauthCodeVkIdCommandExecutor<ACTION> f189154e;

        /* JADX INFO: renamed from: f */
        public int f189155f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26565a(EnterOauthCodeVkIdCommandExecutor<ACTION> enterOauthCodeVkIdCommandExecutor, Continuation<? super C26565a> continuation) {
            super(continuation);
            this.f189154e = enterOauthCodeVkIdCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189153d = obj;
            this.f189155f |= Integer.MIN_VALUE;
            return this.f189154e.execute((EnterOauthCodeVkIdCommand) null, (Continuation) this);
        }
    }

    public EnterOauthCodeVkIdCommandExecutor(@NotNull SocialAccountRepository socialAccountRepository) {
        Intrinsics.m151744j(socialAccountRepository, "socialAccountRepository");
        this.socialAccountRepository = socialAccountRepository;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00d1 -> B:13:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommand<ACTION> r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r19) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommandExecutor.execute(ru.yoomoney.sdk.auth.passport.commands.EnterOauthCodeVkIdCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
