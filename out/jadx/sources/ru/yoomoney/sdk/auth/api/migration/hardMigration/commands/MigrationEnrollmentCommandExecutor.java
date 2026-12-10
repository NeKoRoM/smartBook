package ru.yoomoney.sdk.auth.api.migration.hardMigration.commands;

import com.google.protobuf.DescriptorProtos;
import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationEnrollmentRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/hardMigration/commands/MigrationEnrollmentCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/commands/MigrationEnrollmentCommand;", "migrationApiRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/migration/hardMigration/commands/MigrationEnrollmentCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationEnrollmentCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationEnrollmentCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationApiRepository;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.commands.MigrationEnrollmentCommandExecutor$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.hardMigration.commands.MigrationEnrollmentCommandExecutor", m151441f = "HardMigrationCommands.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "execute")
    public static final class C26273a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationEnrollmentCommandExecutor f188661a;

        /* JADX INFO: renamed from: b */
        public MigrationEnrollmentCommand f188662b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f188663c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationEnrollmentCommandExecutor<ACTION> f188664d;

        /* JADX INFO: renamed from: e */
        public int f188665e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26273a(MigrationEnrollmentCommandExecutor<ACTION> migrationEnrollmentCommandExecutor, Continuation<? super C26273a> continuation) {
            super(continuation);
            this.f188664d = migrationEnrollmentCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188663c = obj;
            this.f188665e |= Integer.MIN_VALUE;
            return this.f188664d.execute((MigrationEnrollmentCommand) null, (Continuation) this);
        }
    }

    public MigrationEnrollmentCommandExecutor(@NotNull MigrationRepository migrationApiRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(migrationApiRepository, "migrationApiRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.migrationApiRepository = migrationApiRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.api.migration.hardMigration.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationEnrollmentCommand<ACTION> migrationEnrollmentCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26273a c26273a;
        MigrationEnrollmentCommandExecutor<ACTION> migrationEnrollmentCommandExecutor;
        if (continuation instanceof C26273a) {
            c26273a = (C26273a) continuation;
            int i3 = c26273a.f188665e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26273a.f188665e = i3 - Integer.MIN_VALUE;
            } else {
                c26273a = new C26273a(this, continuation);
            }
        } else {
            c26273a = new C26273a(this, continuation);
        }
        Object objMigration = c26273a.f188663c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26273a.f188665e;
        if (i4 == 0) {
            ResultKt.m150695b(objMigration);
            MigrationEnrollmentRequest migrationEnrollmentRequest = new MigrationEnrollmentRequest(migrationEnrollmentCommand.getProcessId(), migrationEnrollmentCommand.getUid());
            MigrationRepository migrationRepository = this.migrationApiRepository;
            c26273a.f188661a = this;
            c26273a.f188662b = migrationEnrollmentCommand;
            c26273a.f188665e = 1;
            objMigration = migrationRepository.migration(migrationEnrollmentRequest, c26273a);
            if (objMigration == objF) {
                return objF;
            }
            migrationEnrollmentCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            migrationEnrollmentCommand = c26273a.f188662b;
            migrationEnrollmentCommandExecutor = c26273a.f188661a;
            ResultKt.m150695b(objMigration);
        }
        Result result = (Result) objMigration;
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            if (success.getValue() instanceof MigrationSuccessResponse) {
                Object value = success.getValue();
                Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse");
                String tmxSessionId = ((MigrationSuccessResponse) value).getTmxSessionId();
                if (tmxSessionId != null) {
                    YooProfiler.Result resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(migrationEnrollmentCommandExecutor.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, migrationEnrollmentCommand.getUid(), null, 8, null);
                    ResultData resultData = migrationEnrollmentCommandExecutor.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData.setTmxSessionId(tmxSessionId);
                }
            }
        }
        return migrationEnrollmentCommand.getTransform().invoke(result);
    }
}
