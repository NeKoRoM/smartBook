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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnterIdentifierCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/EnterIdentifierCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/EnterIdentifierCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnterIdentifierCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnterIdentifierCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {209, 216}, m151443m = "execute")
    public static final class C26484a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnterIdentifierCommandExecutor f189011a;

        /* JADX INFO: renamed from: b */
        public EnterIdentifierCommand f189012b;

        /* JADX INFO: renamed from: c */
        public int f189013c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189014d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnterIdentifierCommandExecutor<ACTION> f189015e;

        /* JADX INFO: renamed from: f */
        public int f189016f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26484a(EnterIdentifierCommandExecutor<ACTION> enterIdentifierCommandExecutor, Continuation<? super C26484a> continuation) {
            super(continuation);
            this.f189015e = enterIdentifierCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189014d = obj;
            this.f189016f |= Integer.MIN_VALUE;
            return this.f189015e.execute((EnterIdentifierCommand) null, (Continuation) this);
        }
    }

    public EnterIdentifierCommandExecutor(@NotNull LoginRepository loginRepository) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        this.loginRepository = loginRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a6 -> B:39:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @org.jetbrains.annotations.Nullable
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommand<ACTION> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ACTION> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor.C26484a
            if (r0 == 0) goto L13
            r0 = r13
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor$a r0 = (ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor.C26484a) r0
            int r1 = r0.f189016f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f189016f = r1
            goto L18
        L13:
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor$a r0 = new ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor$a
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f189014d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f189016f
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3c
            if (r2 != r3) goto L34
            int r12 = r0.f189013c
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommand r2 = r0.f189012b
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor r6 = r0.f189011a
            kotlin.ResultKt.m150695b(r13)
            goto La9
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3c:
            int r12 = r0.f189013c
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommand r2 = r0.f189012b
            ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor r6 = r0.f189011a
            kotlin.ResultKt.m150695b(r13)
            goto L71
        L46:
            kotlin.ResultKt.m150695b(r13)
            r2 = r11
            r13 = 1
        L4b:
            r6 = 6
            if (r13 >= r6) goto Lb7
            ru.yoomoney.sdk.auth.api.login.LoginRepository r6 = r2.loginRepository
            java.lang.String r7 = r12.getProcessId()
            ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierRequest r8 = new ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierRequest
            java.lang.String r9 = r12.getValue()
            r8.<init>(r9)
            r0.f189011a = r2
            r0.f189012b = r12
            r0.f189013c = r13
            r0.f189016f = r5
            java.lang.Object r6 = r6.enterIdentifier(r7, r8, r0)
            if (r6 != r1) goto L6c
            return r1
        L6c:
            r10 = r2
            r2 = r12
            r12 = r13
            r13 = r6
            r6 = r10
        L71:
            ru.yoomoney.sdk.auth.api.Result r13 = (ru.yoomoney.sdk.auth.api.Result) r13
            java.lang.Object r7 = r13.value()
            boolean r8 = r7 instanceof ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierErrorResponse
            if (r8 == 0) goto L7e
            ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierErrorResponse r7 = (ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierErrorResponse) r7
            goto L7f
        L7e:
            r7 = r4
        L7f:
            if (r7 == 0) goto L86
            ru.yoomoney.sdk.auth.api.model.ProcessError r7 = r7.getError()
            goto L87
        L86:
            r7 = r4
        L87:
            boolean r8 = r7 instanceof ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest
            if (r8 == 0) goto Lae
            ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest r7 = (ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest) r7
            java.lang.Integer r13 = r7.getRetryAfter()
            if (r13 == 0) goto L98
            int r13 = r13.intValue()
            goto L99
        L98:
            r13 = 0
        L99:
            long r7 = (long) r13
            r0.f189011a = r6
            r0.f189012b = r2
            r0.f189013c = r12
            r0.f189016f = r3
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.m158438b(r7, r0)
            if (r13 != r1) goto La9
            return r1
        La9:
            int r13 = r12 + 1
            r12 = r2
            r2 = r6
            goto L4b
        Lae:
            kotlin.jvm.functions.Function1 r12 = r2.getTransform()
        Lb2:
            java.lang.Object r12 = r12.invoke(r13)
            return r12
        Lb7:
            kotlin.jvm.functions.Function1 r12 = r12.getTransform()
            ru.yoomoney.sdk.auth.api.Result$Fail r13 = new ru.yoomoney.sdk.auth.api.Result$Fail
            ru.yoomoney.sdk.auth.api.model.TechnicalFailure r0 = new ru.yoomoney.sdk.auth.api.model.TechnicalFailure
            r0.<init>(r4, r5, r4)
            r13.<init>(r0)
            goto Lb2
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor.execute(ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommand, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
