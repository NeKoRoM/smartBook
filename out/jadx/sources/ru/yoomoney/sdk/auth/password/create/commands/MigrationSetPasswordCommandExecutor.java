package ru.yoomoney.sdk.auth.password.create.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/commands/MigrationSetPasswordCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/password/create/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/password/create/commands/MigrationSetPasswordCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/password/create/commands/MigrationSetPasswordCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationSetPasswordCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationSetPasswordCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.commands.MigrationSetPasswordCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.password.create.commands.MigrationSetPasswordCommandExecutor", m151441f = "PasswordCreateCommands.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY, 78}, m151443m = "execute")
    public static final class C26604a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationSetPasswordCommandExecutor f189201a;

        /* JADX INFO: renamed from: b */
        public MigrationSetPasswordCommand f189202b;

        /* JADX INFO: renamed from: c */
        public int f189203c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189204d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MigrationSetPasswordCommandExecutor<ACTION> f189205e;

        /* JADX INFO: renamed from: f */
        public int f189206f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26604a(MigrationSetPasswordCommandExecutor<ACTION> migrationSetPasswordCommandExecutor, Continuation<? super C26604a> continuation) {
            super(continuation);
            this.f189205e = migrationSetPasswordCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189204d = obj;
            this.f189206f |= Integer.MIN_VALUE;
            return this.f189205e.execute((MigrationSetPasswordCommand) null, (Continuation) this);
        }
    }

    public MigrationSetPasswordCommandExecutor(@NotNull MigrationRepository migrationRepository) {
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:41:0x00ac). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.password.create.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationSetPasswordCommand<ACTION> migrationSetPasswordCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26604a c26604a;
        MigrationSetPasswordCommandExecutor<ACTION> migrationSetPasswordCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationSetPasswordResponse>, ACTION> transform;
        int i4;
        MigrationSetPasswordCommandExecutor<ACTION> migrationSetPasswordCommandExecutor2;
        MigrationSetPasswordCommand<ACTION> migrationSetPasswordCommand2;
        Object objValue;
        MigrationSetPasswordErrorResponse migrationSetPasswordErrorResponse;
        ProcessError error;
        Object password;
        if (continuation instanceof C26604a) {
            c26604a = (C26604a) continuation;
            int i5 = c26604a.f189206f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26604a.f189206f = i5 - Integer.MIN_VALUE;
            } else {
                c26604a = new C26604a(this, continuation);
            }
        } else {
            c26604a = new C26604a(this, continuation);
        }
        Object obj = c26604a.f189204d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26604a.f189206f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationSetPasswordCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationSetPasswordCommandExecutor.migrationRepository;
                String processId = migrationSetPasswordCommand.getProcessId();
                MigrationSetPasswordRequest migrationSetPasswordRequest = new MigrationSetPasswordRequest(migrationSetPasswordCommand.getPassword());
                c26604a.f189201a = migrationSetPasswordCommandExecutor;
                c26604a.f189202b = migrationSetPasswordCommand;
                c26604a.f189203c = i3;
                c26604a.f189206f = 1;
                password = migrationRepository.setPassword(processId, migrationSetPasswordRequest, c26604a);
                if (password == objF) {
                    return objF;
                }
                MigrationSetPasswordCommandExecutor<ACTION> migrationSetPasswordCommandExecutor3 = migrationSetPasswordCommandExecutor;
                migrationSetPasswordCommand2 = migrationSetPasswordCommand;
                i4 = i3;
                obj = password;
                migrationSetPasswordCommandExecutor2 = migrationSetPasswordCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationSetPasswordErrorResponse) {
                    migrationSetPasswordErrorResponse = (MigrationSetPasswordErrorResponse) objValue;
                } else {
                    migrationSetPasswordErrorResponse = null;
                }
                if (migrationSetPasswordErrorResponse != null) {
                    error = migrationSetPasswordErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationSetPasswordCommand2.getTransform();
            } else {
                transform = migrationSetPasswordCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26604a.f189203c;
            migrationSetPasswordCommand2 = c26604a.f189202b;
            migrationSetPasswordCommandExecutor2 = c26604a.f189201a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetPasswordErrorResponse) {
                migrationSetPasswordErrorResponse = (MigrationSetPasswordErrorResponse) objValue;
            } else {
                migrationSetPasswordErrorResponse = null;
            }
            if (migrationSetPasswordErrorResponse != null) {
                error = migrationSetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationSetPasswordCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26604a.f189201a = migrationSetPasswordCommandExecutor2;
                c26604a.f189202b = migrationSetPasswordCommand2;
                c26604a.f189203c = i4;
                c26604a.f189206f = 2;
                if (DelayKt.m158438b(iIntValue, c26604a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26604a.f189203c;
        migrationSetPasswordCommand2 = c26604a.f189202b;
        migrationSetPasswordCommandExecutor2 = c26604a.f189201a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        migrationSetPasswordCommand = migrationSetPasswordCommand2;
        migrationSetPasswordCommandExecutor = migrationSetPasswordCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationSetPasswordCommandExecutor.migrationRepository;
            String processId2 = migrationSetPasswordCommand.getProcessId();
            MigrationSetPasswordRequest migrationSetPasswordRequest2 = new MigrationSetPasswordRequest(migrationSetPasswordCommand.getPassword());
            c26604a.f189201a = migrationSetPasswordCommandExecutor;
            c26604a.f189202b = migrationSetPasswordCommand;
            c26604a.f189203c = i3;
            c26604a.f189206f = 1;
            password = migrationRepository2.setPassword(processId2, migrationSetPasswordRequest2, c26604a);
            if (password == objF) {
                return objF;
            }
            MigrationSetPasswordCommandExecutor<ACTION> migrationSetPasswordCommandExecutor4 = migrationSetPasswordCommandExecutor;
            migrationSetPasswordCommand2 = migrationSetPasswordCommand;
            i4 = i3;
            obj = password;
            migrationSetPasswordCommandExecutor2 = migrationSetPasswordCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetPasswordErrorResponse) {
                migrationSetPasswordErrorResponse = (MigrationSetPasswordErrorResponse) objValue;
            } else {
                migrationSetPasswordErrorResponse = null;
            }
            if (migrationSetPasswordErrorResponse != null) {
                error = migrationSetPasswordErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationSetPasswordCommand2.getTransform();
        } else {
            transform = migrationSetPasswordCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
