package ru.yoomoney.sdk.auth.loading.commands;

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
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00028\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/MigrationCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/MigrationCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/MigrationCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationCommandExecutor<ACTION> implements CommandExecutor<ACTION, MigrationCommand<ACTION>> {

    @NotNull
    private final MigrationRepository migrationRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.MigrationCommandExecutor$a */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.MigrationCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {146, 147}, m151443m = "execute")
    public static final class C26490a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public MigrationCommandExecutor f189046a;

        /* JADX INFO: renamed from: b */
        public MigrationCommand f189047b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189048c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationCommandExecutor<ACTION> f189049d;

        /* JADX INFO: renamed from: e */
        public int f189050e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26490a(MigrationCommandExecutor<ACTION> migrationCommandExecutor, Continuation<? super C26490a> continuation) {
            super(continuation);
            this.f189049d = migrationCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189048c = obj;
            this.f189050e |= Integer.MIN_VALUE;
            return this.f189049d.execute((MigrationCommand) null, (Continuation) this);
        }
    }

    public MigrationCommandExecutor(@NotNull Origin origin, @NotNull MigrationRepository migrationRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.origin = origin;
        this.migrationRepository = migrationRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull MigrationCommand<ACTION> migrationCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26490a c26490a;
        MigrationCommandExecutor<ACTION> migrationCommandExecutor;
        MigrationCommandExecutor<ACTION> migrationCommandExecutor2;
        Result result;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26490a) {
            c26490a = (C26490a) continuation;
            int i3 = c26490a.f189050e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26490a.f189050e = i3 - Integer.MIN_VALUE;
            } else {
                c26490a = new C26490a(this, continuation);
            }
        } else {
            c26490a = new C26490a(this, continuation);
        }
        Object objMigration = c26490a.f189048c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26490a.f189050e;
        if (i4 != 0) {
            if (i4 == 1) {
                migrationCommand = c26490a.f189047b;
                migrationCommandExecutor = c26490a.f189046a;
                ResultKt.m150695b(objMigration);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                migrationCommand = c26490a.f189047b;
                migrationCommandExecutor2 = c26490a.f189046a;
                ResultKt.m150695b(objMigration);
            }
            result = (Result) objMigration;
            if (result instanceof Result.Success) {
                success = (Result.Success) result;
                if (success.getValue() instanceof MigrationSuccessResponse) {
                    Object value = success.getValue();
                    Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse");
                    tmxSessionId = ((MigrationSuccessResponse) value).getTmxSessionId();
                    if (tmxSessionId != null) {
                        resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(migrationCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                        ResultData resultData = migrationCommandExecutor2.resultData;
                        if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                            tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                        } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        resultData.setTmxSessionId(tmxSessionId);
                    }
                }
            }
            return migrationCommand.getTransform().invoke(result);
        }
        ResultKt.m150695b(objMigration);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26490a.f189046a = this;
        c26490a.f189047b = migrationCommand;
        c26490a.f189050e = 1;
        if (serverTimeRepository.init(c26490a) == objF) {
            return objF;
        }
        migrationCommandExecutor = this;
        MigrationRepository migrationRepository = migrationCommandExecutor.migrationRepository;
        MigrationSoffRequest migrationSoffRequest = new MigrationSoffRequest(migrationCommandExecutor.origin);
        c26490a.f189046a = migrationCommandExecutor;
        c26490a.f189047b = migrationCommand;
        c26490a.f189050e = 2;
        objMigration = migrationRepository.migration(migrationSoffRequest, c26490a);
        if (objMigration == objF) {
            return objF;
        }
        migrationCommandExecutor2 = migrationCommandExecutor;
        result = (Result) objMigration;
        if (result instanceof Result.Success) {
            success = (Result.Success) result;
            if (success.getValue() instanceof MigrationSuccessResponse) {
                Object value2 = success.getValue();
                Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.migration.method.MigrationSuccessResponse");
                tmxSessionId = ((MigrationSuccessResponse) value2).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(migrationCommandExecutor2.profiler, tmxSessionId, ProfileEventType.DETAILS_CHANGE, null, null, 12, null);
                    ResultData resultData2 = migrationCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData2.setTmxSessionId(tmxSessionId);
                }
            }
        }
        return migrationCommand.getTransform().invoke(result);
    }
}
