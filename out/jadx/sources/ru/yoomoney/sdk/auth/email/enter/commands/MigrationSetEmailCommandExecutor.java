package ru.yoomoney.sdk.auth.email.enter.commands;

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
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailRawRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/commands/MigrationSetEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/enter/commands/MigrationSetEmailCommand;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/enter/commands/MigrationSetEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationSetEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationSetEmailCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.commands.MigrationSetEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.enter.commands.MigrationSetEmailCommandExecutor", m151441f = "EmailEnterCommands.kt", m151442l = {67, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "execute")
    public static final class C26401a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationSetEmailCommandExecutor f188918a;

        /* JADX INFO: renamed from: b */
        public MigrationSetEmailCommand f188919b;

        /* JADX INFO: renamed from: c */
        public int f188920c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188921d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MigrationSetEmailCommandExecutor<ACTION> f188922e;

        /* JADX INFO: renamed from: f */
        public int f188923f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26401a(MigrationSetEmailCommandExecutor<ACTION> migrationSetEmailCommandExecutor, Continuation<? super C26401a> continuation) {
            super(continuation);
            this.f188922e = migrationSetEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188921d = obj;
            this.f188923f |= Integer.MIN_VALUE;
            return this.f188922e.execute((MigrationSetEmailCommand) null, (Continuation) this);
        }
    }

    public MigrationSetEmailCommandExecutor(@NotNull MigrationRepository migrationRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationSetEmailCommand<ACTION> migrationSetEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26401a c26401a;
        MigrationSetEmailCommandExecutor<ACTION> migrationSetEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends MigrationSetEmailResponse>, ACTION> transform;
        int i4;
        MigrationSetEmailCommandExecutor<ACTION> migrationSetEmailCommandExecutor2;
        MigrationSetEmailCommand<ACTION> migrationSetEmailCommand2;
        Object objValue;
        MigrationSetEmailErrorResponse migrationSetEmailErrorResponse;
        ProcessError error;
        Object email;
        if (continuation instanceof C26401a) {
            c26401a = (C26401a) continuation;
            int i5 = c26401a.f188923f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26401a.f188923f = i5 - Integer.MIN_VALUE;
            } else {
                c26401a = new C26401a(this, continuation);
            }
        } else {
            c26401a = new C26401a(this, continuation);
        }
        Object obj = c26401a.f188921d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26401a.f188923f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            migrationSetEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                MigrationRepository migrationRepository = migrationSetEmailCommandExecutor.migrationRepository;
                String processId = migrationSetEmailCommand.getProcessId();
                MigrationSetEmailRawRequest migrationSetEmailRawRequest = new MigrationSetEmailRawRequest(migrationSetEmailCommand.getValue());
                c26401a.f188918a = migrationSetEmailCommandExecutor;
                c26401a.f188919b = migrationSetEmailCommand;
                c26401a.f188920c = i3;
                c26401a.f188923f = 1;
                email = migrationRepository.setEmail(processId, migrationSetEmailRawRequest, c26401a);
                if (email == objF) {
                    return objF;
                }
                MigrationSetEmailCommandExecutor<ACTION> migrationSetEmailCommandExecutor3 = migrationSetEmailCommandExecutor;
                migrationSetEmailCommand2 = migrationSetEmailCommand;
                i4 = i3;
                obj = email;
                migrationSetEmailCommandExecutor2 = migrationSetEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof MigrationSetEmailErrorResponse) {
                    migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
                } else {
                    migrationSetEmailErrorResponse = null;
                }
                if (migrationSetEmailErrorResponse != null) {
                    error = migrationSetEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = migrationSetEmailCommand2.getTransform();
            } else {
                transform = migrationSetEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26401a.f188920c;
            migrationSetEmailCommand2 = c26401a.f188919b;
            migrationSetEmailCommandExecutor2 = c26401a.f188918a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetEmailErrorResponse) {
                migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
            } else {
                migrationSetEmailErrorResponse = null;
            }
            if (migrationSetEmailErrorResponse != null) {
                error = migrationSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = migrationSetEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26401a.f188918a = migrationSetEmailCommandExecutor2;
                c26401a.f188919b = migrationSetEmailCommand2;
                c26401a.f188920c = i4;
                c26401a.f188923f = 2;
                if (DelayKt.m158438b(iIntValue, c26401a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26401a.f188920c;
        migrationSetEmailCommand2 = c26401a.f188919b;
        migrationSetEmailCommandExecutor2 = c26401a.f188918a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        migrationSetEmailCommand = migrationSetEmailCommand2;
        migrationSetEmailCommandExecutor = migrationSetEmailCommandExecutor2;
        if (i3 < 6) {
            MigrationRepository migrationRepository2 = migrationSetEmailCommandExecutor.migrationRepository;
            String processId2 = migrationSetEmailCommand.getProcessId();
            MigrationSetEmailRawRequest migrationSetEmailRawRequest2 = new MigrationSetEmailRawRequest(migrationSetEmailCommand.getValue());
            c26401a.f188918a = migrationSetEmailCommandExecutor;
            c26401a.f188919b = migrationSetEmailCommand;
            c26401a.f188920c = i3;
            c26401a.f188923f = 1;
            email = migrationRepository2.setEmail(processId2, migrationSetEmailRawRequest2, c26401a);
            if (email == objF) {
                return objF;
            }
            MigrationSetEmailCommandExecutor<ACTION> migrationSetEmailCommandExecutor4 = migrationSetEmailCommandExecutor;
            migrationSetEmailCommand2 = migrationSetEmailCommand;
            i4 = i3;
            obj = email;
            migrationSetEmailCommandExecutor2 = migrationSetEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof MigrationSetEmailErrorResponse) {
                migrationSetEmailErrorResponse = (MigrationSetEmailErrorResponse) objValue;
            } else {
                migrationSetEmailErrorResponse = null;
            }
            if (migrationSetEmailErrorResponse != null) {
                error = migrationSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = migrationSetEmailCommand2.getTransform();
        } else {
            transform = migrationSetEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
