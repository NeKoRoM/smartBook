package ru.yoomoney.sdk.auth.finishing.success.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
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
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/commands/MigrationAcquireAuthorizationCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/finishing/success/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/finishing/success/commands/MigrationAcquireAuthorizationCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/finishing/success/commands/MigrationAcquireAuthorizationCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationAcquireAuthorizationCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationAcquireAuthorizationCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.commands.MigrationAcquireAuthorizationCommandExecutor$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.finishing.success.commands.MigrationAcquireAuthorizationCommandExecutor", m151441f = "AuthFinishingSuccessCommands.kt", m151442l = {IronSourceConstants.FIRST_INSTANCE_RESULT}, m151443m = "execute")
    public static final class C26462a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationAcquireAuthorizationCommand f188980a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188981b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MigrationAcquireAuthorizationCommandExecutor<ACTION> f188982c;

        /* JADX INFO: renamed from: d */
        public int f188983d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26462a(MigrationAcquireAuthorizationCommandExecutor<ACTION> migrationAcquireAuthorizationCommandExecutor, Continuation<? super C26462a> continuation) {
            super(continuation);
            this.f188982c = migrationAcquireAuthorizationCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188981b = obj;
            this.f188983d |= Integer.MIN_VALUE;
            return this.f188982c.execute((MigrationAcquireAuthorizationCommand) null, (Continuation) this);
        }
    }

    public MigrationAcquireAuthorizationCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.finishing.success.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationAcquireAuthorizationCommand<ACTION> migrationAcquireAuthorizationCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26462a c26462a;
        if (continuation instanceof C26462a) {
            c26462a = (C26462a) continuation;
            int i3 = c26462a.f188983d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26462a.f188983d = i3 - Integer.MIN_VALUE;
            } else {
                c26462a = new C26462a(this, continuation);
            }
        } else {
            c26462a = new C26462a(this, continuation);
        }
        Object objAcquireAuthorization = c26462a.f188981b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26462a.f188983d;
        if (i4 == 0) {
            ResultKt.m150695b(objAcquireAuthorization);
            MigrationRepository migrationRepository = this.migrationRepository;
            String processId = migrationAcquireAuthorizationCommand.getProcessId();
            c26462a.f188980a = migrationAcquireAuthorizationCommand;
            c26462a.f188983d = 1;
            objAcquireAuthorization = migrationRepository.acquireAuthorization(processId, c26462a);
            if (objAcquireAuthorization == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            migrationAcquireAuthorizationCommand = c26462a.f188980a;
            ResultKt.m150695b(objAcquireAuthorization);
        }
        return migrationAcquireAuthorizationCommand.getTransform().invoke((Result) objAcquireAuthorization);
    }
}
