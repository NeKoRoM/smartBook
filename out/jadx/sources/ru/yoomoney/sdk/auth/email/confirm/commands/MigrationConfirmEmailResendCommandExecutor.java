package ru.yoomoney.sdk.auth.email.confirm.commands;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailResendCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailResendCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailResendCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationConfirmEmailResendCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationConfirmEmailResendCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailResendCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailResendCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {237}, m151443m = "execute")
    public static final class C26365a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationConfirmEmailResendCommand f188868a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f188869b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MigrationConfirmEmailResendCommandExecutor<ACTION> f188870c;

        /* JADX INFO: renamed from: d */
        public int f188871d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26365a(MigrationConfirmEmailResendCommandExecutor<ACTION> migrationConfirmEmailResendCommandExecutor, Continuation<? super C26365a> continuation) {
            super(continuation);
            this.f188870c = migrationConfirmEmailResendCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188869b = obj;
            this.f188871d |= Integer.MIN_VALUE;
            return this.f188870c.execute((MigrationConfirmEmailResendCommand) null, (Continuation) this);
        }
    }

    public MigrationConfirmEmailResendCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationConfirmEmailResendCommand<ACTION> migrationConfirmEmailResendCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26365a c26365a;
        if (continuation instanceof C26365a) {
            c26365a = (C26365a) continuation;
            int i3 = c26365a.f188871d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26365a.f188871d = i3 - Integer.MIN_VALUE;
            } else {
                c26365a = new C26365a(this, continuation);
            }
        } else {
            c26365a = new C26365a(this, continuation);
        }
        Object objConfirmEmailResend = c26365a.f188869b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26365a.f188871d;
        if (i4 == 0) {
            ResultKt.m150695b(objConfirmEmailResend);
            MigrationRepository migrationRepository = this.migrationRepository;
            String processId = migrationConfirmEmailResendCommand.getProcessId();
            c26365a.f188868a = migrationConfirmEmailResendCommand;
            c26365a.f188871d = 1;
            objConfirmEmailResend = migrationRepository.confirmEmailResend(processId, c26365a);
            if (objConfirmEmailResend == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            migrationConfirmEmailResendCommand = c26365a.f188868a;
            ResultKt.m150695b(objConfirmEmailResend);
        }
        return migrationConfirmEmailResendCommand.getTransform().invoke((Result) objConfirmEmailResend);
    }
}
