package ru.yoomoney.sdk.auth.email.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/MigrationConfirmEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationConfirmEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationConfirmEmailCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {121, 128}, m151443m = "execute")
    public static final class C26364a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationConfirmEmailCommandExecutor f188862a;

        /* JADX INFO: renamed from: b */
        public MigrationConfirmEmailCommand f188863b;

        /* JADX INFO: renamed from: c */
        public int f188864c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188865d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MigrationConfirmEmailCommandExecutor<ACTION> f188866e;

        /* JADX INFO: renamed from: f */
        public int f188867f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26364a(MigrationConfirmEmailCommandExecutor<ACTION> migrationConfirmEmailCommandExecutor, Continuation<? super C26364a> continuation) {
            super(continuation);
            this.f188866e = migrationConfirmEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188865d = obj;
            this.f188867f |= Integer.MIN_VALUE;
            return this.f188866e.execute((MigrationConfirmEmailCommand) null, (Continuation) this);
        }
    }

    public MigrationConfirmEmailCommandExecutor(@NotNull MigrationRepository migrationRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationConfirmEmailCommand<ACTION> migrationConfirmEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26364a c26364a;
        MigrationConfirmEmailCommandExecutor<ACTION> migrationConfirmEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationConfirmEmailResponse>, ACTION> transform;
        int i4;
        MigrationConfirmEmailCommandExecutor<ACTION> migrationConfirmEmailCommandExecutor2;
        MigrationConfirmEmailCommand<ACTION> migrationConfirmEmailCommand2;
        Object objValue;
        MigrationConfirmEmailErrorResponse migrationConfirmEmailErrorResponse;
        ProcessError error;
        Object objConfirmEmail;
        if (continuation instanceof C26364a) {
            c26364a = (C26364a) continuation;
            int i5 = c26364a.f188867f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26364a.f188867f = i5 - Integer.MIN_VALUE;
            } else {
                c26364a = new C26364a(this, continuation);
            }
        } else {
            c26364a = new C26364a(this, continuation);
        }
        Object obj = c26364a.f188865d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26364a.f188867f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationConfirmEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationConfirmEmailCommandExecutor.migrationRepository;
                String processId = migrationConfirmEmailCommand.getProcessId();
                MigrationConfirmEmailRequest migrationConfirmEmailRequest = new MigrationConfirmEmailRequest(migrationConfirmEmailCommand.getCode());
                c26364a.f188862a = migrationConfirmEmailCommandExecutor;
                c26364a.f188863b = migrationConfirmEmailCommand;
                c26364a.f188864c = i3;
                c26364a.f188867f = 1;
                objConfirmEmail = migrationRepository.confirmEmail(processId, migrationConfirmEmailRequest, c26364a);
                if (objConfirmEmail == objF) {
                    return objF;
                }
                MigrationConfirmEmailCommandExecutor<ACTION> migrationConfirmEmailCommandExecutor3 = migrationConfirmEmailCommandExecutor;
                migrationConfirmEmailCommand2 = migrationConfirmEmailCommand;
                i4 = i3;
                obj = objConfirmEmail;
                migrationConfirmEmailCommandExecutor2 = migrationConfirmEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationConfirmEmailErrorResponse) {
                    migrationConfirmEmailErrorResponse = (MigrationConfirmEmailErrorResponse) objValue;
                } else {
                    migrationConfirmEmailErrorResponse = null;
                }
                if (migrationConfirmEmailErrorResponse != null) {
                    error = migrationConfirmEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationConfirmEmailCommand2.getTransform();
            } else {
                transform = migrationConfirmEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26364a.f188864c;
            migrationConfirmEmailCommand2 = c26364a.f188863b;
            migrationConfirmEmailCommandExecutor2 = c26364a.f188862a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationConfirmEmailErrorResponse) {
                migrationConfirmEmailErrorResponse = (MigrationConfirmEmailErrorResponse) objValue;
            } else {
                migrationConfirmEmailErrorResponse = null;
            }
            if (migrationConfirmEmailErrorResponse != null) {
                error = migrationConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationConfirmEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26364a.f188862a = migrationConfirmEmailCommandExecutor2;
                c26364a.f188863b = migrationConfirmEmailCommand2;
                c26364a.f188864c = i4;
                c26364a.f188867f = 2;
                if (DelayKt.m158438b(iIntValue, c26364a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26364a.f188864c;
        migrationConfirmEmailCommand2 = c26364a.f188863b;
        migrationConfirmEmailCommandExecutor2 = c26364a.f188862a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        migrationConfirmEmailCommand = migrationConfirmEmailCommand2;
        migrationConfirmEmailCommandExecutor = migrationConfirmEmailCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationConfirmEmailCommandExecutor.migrationRepository;
            String processId2 = migrationConfirmEmailCommand.getProcessId();
            MigrationConfirmEmailRequest migrationConfirmEmailRequest2 = new MigrationConfirmEmailRequest(migrationConfirmEmailCommand.getCode());
            c26364a.f188862a = migrationConfirmEmailCommandExecutor;
            c26364a.f188863b = migrationConfirmEmailCommand;
            c26364a.f188864c = i3;
            c26364a.f188867f = 1;
            objConfirmEmail = migrationRepository2.confirmEmail(processId2, migrationConfirmEmailRequest2, c26364a);
            if (objConfirmEmail == objF) {
                return objF;
            }
            MigrationConfirmEmailCommandExecutor<ACTION> migrationConfirmEmailCommandExecutor4 = migrationConfirmEmailCommandExecutor;
            migrationConfirmEmailCommand2 = migrationConfirmEmailCommand;
            i4 = i3;
            obj = objConfirmEmail;
            migrationConfirmEmailCommandExecutor2 = migrationConfirmEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationConfirmEmailErrorResponse) {
                migrationConfirmEmailErrorResponse = (MigrationConfirmEmailErrorResponse) objValue;
            } else {
                migrationConfirmEmailErrorResponse = null;
            }
            if (migrationConfirmEmailErrorResponse != null) {
                error = migrationConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationConfirmEmailCommand2.getTransform();
        } else {
            transform = migrationConfirmEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
