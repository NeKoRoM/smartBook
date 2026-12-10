package ru.yoomoney.sdk.auth.api.migration.softMigration.commands;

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
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSoffRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/softMigration/commands/SoftMigrationCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/migration/softMigration/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/migration/softMigration/commands/SoftMigrationCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/migration/softMigration/commands/SoftMigrationCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SoftMigrationCommandExecutor<ACTION> implements CommandExecutor<ACTION, SoftMigrationCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.softMigration.commands.SoftMigrationCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.softMigration.commands.SoftMigrationCommandExecutor", m151441f = "SoftMigrationCommand.kt", m151442l = {30}, m151443m = "execute")
    public static final class C26283a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public SoftMigrationCommandExecutor f188687a;

        /* JADX INFO: renamed from: b */
        public SoftMigrationCommand f188688b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f188689c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SoftMigrationCommandExecutor<ACTION> f188690d;

        /* JADX INFO: renamed from: e */
        public int f188691e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26283a(SoftMigrationCommandExecutor<ACTION> softMigrationCommandExecutor, Continuation<? super C26283a> continuation) {
            super(continuation);
            this.f188690d = softMigrationCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188689c = obj;
            this.f188691e |= Integer.MIN_VALUE;
            return this.f188690d.execute((SoftMigrationCommand) null, (Continuation) this);
        }
    }

    public SoftMigrationCommandExecutor(@NotNull Origin origin, @NotNull MigrationRepository migrationRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.origin = origin;
        this.migrationRepository = migrationRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.api.migration.softMigration.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull SoftMigrationCommand<ACTION> softMigrationCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26283a c26283a;
        SoftMigrationCommandExecutor<ACTION> softMigrationCommandExecutor;
        if (continuation instanceof C26283a) {
            c26283a = (C26283a) continuation;
            int i3 = c26283a.f188691e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26283a.f188691e = i3 - Integer.MIN_VALUE;
            } else {
                c26283a = new C26283a(this, continuation);
            }
        } else {
            c26283a = new C26283a(this, continuation);
        }
        Object objMigration = c26283a.f188689c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26283a.f188691e;
        if (i4 == 0) {
            ResultKt.m150695b(objMigration);
            MigrationRepository migrationRepository = this.migrationRepository;
            MigrationSoffRequest migrationSoffRequest = new MigrationSoffRequest(this.origin);
            c26283a.f188687a = this;
            c26283a.f188688b = softMigrationCommand;
            c26283a.f188691e = 1;
            objMigration = migrationRepository.migration(migrationSoffRequest, c26283a);
            if (objMigration == objF) {
                return objF;
            }
            softMigrationCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            softMigrationCommand = c26283a.f188688b;
            softMigrationCommandExecutor = c26283a.f188687a;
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
                    YooProfiler.Result resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(softMigrationCommandExecutor.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                    ResultData resultData = softMigrationCommandExecutor.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData.setTmxSessionId(tmxSessionId);
                }
            }
        }
        return softMigrationCommand.getTransform().invoke(result);
    }
}
