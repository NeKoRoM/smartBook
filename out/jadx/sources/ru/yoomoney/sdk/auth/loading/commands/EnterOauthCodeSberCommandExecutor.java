package ru.yoomoney.sdk.auth.loading.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnterOauthCodeSberCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/EnterOauthCodeSberCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/EnterOauthCodeSberCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterOauthCodeSberCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnterOauthCodeSberCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {288, 299}, m151443m = "execute")
    public static final class C26485a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnterOauthCodeSberCommandExecutor f189017a;

        /* JADX INFO: renamed from: b */
        public EnterOauthCodeSberCommand f189018b;

        /* JADX INFO: renamed from: c */
        public String f189019c;

        /* JADX INFO: renamed from: d */
        public String f189020d;

        /* JADX INFO: renamed from: e */
        public int f189021e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f189022f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EnterOauthCodeSberCommandExecutor<ACTION> f189023g;

        /* JADX INFO: renamed from: h */
        public int f189024h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26485a(EnterOauthCodeSberCommandExecutor<ACTION> enterOauthCodeSberCommandExecutor, Continuation<? super C26485a> continuation) {
            super(continuation);
            this.f189023g = enterOauthCodeSberCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189022f = obj;
            this.f189024h |= Integer.MIN_VALUE;
            return this.f189023g.execute((EnterOauthCodeSberCommand) null, (Continuation) this);
        }
    }

    public EnterOauthCodeSberCommandExecutor(@NotNull LoginRepository loginRepository) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        this.loginRepository = loginRepository;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d8 -> B:13:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommand<ACTION> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r15) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommandExecutor.execute(ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
