package ru.yoomoney.sdk.auth.passport.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.SocialAccountRequest;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/passport/commands/StartBindingSocialAccountCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/passport/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/passport/commands/StartBindingSocialAccountCommand;", "socialAccountRepository", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "applicationId", "", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/ClientAppParams;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/passport/commands/StartBindingSocialAccountCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StartBindingSocialAccountCommandExecutor<ACTION> implements CommandExecutor<ACTION, StartBindingSocialAccountCommand<ACTION>> {

    @NotNull
    private final String applicationId;

    @NotNull
    private final ClientAppParams clientAppParams;

    @NotNull
    private final SocialAccountRepository socialAccountRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommandExecutor", m151441f = "PassportProfileCommands.kt", m151442l = {164, 168}, m151443m = "execute")
    public static final class C26566a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public StartBindingSocialAccountCommandExecutor f189156a;

        /* JADX INFO: renamed from: b */
        public StartBindingSocialAccountCommand f189157b;

        /* JADX INFO: renamed from: c */
        public SocialAccountRequest f189158c;

        /* JADX INFO: renamed from: d */
        public int f189159d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189160e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ StartBindingSocialAccountCommandExecutor<ACTION> f189161f;

        /* JADX INFO: renamed from: g */
        public int f189162g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26566a(StartBindingSocialAccountCommandExecutor<ACTION> startBindingSocialAccountCommandExecutor, Continuation<? super C26566a> continuation) {
            super(continuation);
            this.f189161f = startBindingSocialAccountCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189160e = obj;
            this.f189162g |= Integer.MIN_VALUE;
            return this.f189161f.execute((StartBindingSocialAccountCommand) null, (Continuation) this);
        }
    }

    public StartBindingSocialAccountCommandExecutor(@NotNull SocialAccountRepository socialAccountRepository, @NotNull String applicationId, @NotNull ClientAppParams clientAppParams) {
        Intrinsics.m151744j(socialAccountRepository, "socialAccountRepository");
        Intrinsics.m151744j(applicationId, "applicationId");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        this.socialAccountRepository = socialAccountRepository;
        this.applicationId = applicationId;
        this.clientAppParams = clientAppParams;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b4 -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.passport.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommand<ACTION> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r13) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommandExecutor.execute(ru.yoomoney.sdk.auth.passport.commands.StartBindingSocialAccountCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
