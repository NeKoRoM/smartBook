package ru.yoomoney.sdk.auth.api.migration.hardMigration.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigration;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.commands.MigrationEnrollmentCommand;
import ru.yoomoney.sdk.auth.api.migration.hardMigration.commands.MigrationLoginCommand;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002J\u001a\u0010\u000f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/hardMigration/impl/HardMigrationBusinessLogic;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Action;", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Effect;", "state", "action", "migrationCommand", "Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Action$Confirm;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HardMigrationBusinessLogic implements HardMigration.BusinessLogic {

    @Nullable
    private final HardMigration.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.ENROLLMENT.ordinal()] = 1;
            iArr[ProcessType.LOGIN.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.impl.HardMigrationBusinessLogic$a */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26276a extends FunctionReferenceImpl implements Function1<Result<? extends MigrationResponse>, HardMigration.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26276a f188671a = new C26276a();

        public C26276a() {
            super(1, HardMigrationBusinessLogicKt.class, "migrationTransform", "migrationTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return HardMigrationBusinessLogicKt.migrationTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.hardMigration.impl.HardMigrationBusinessLogic$b */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26277b extends FunctionReferenceImpl implements Function1<Result<? extends MigrationResponse>, HardMigration.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26277b f188672a = new C26277b();

        public C26277b() {
            super(1, HardMigrationBusinessLogicKt.class, "migrationTransform", "migrationTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/migration/hardMigration/HardMigration$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return HardMigrationBusinessLogicKt.migrationTransform(p2);
        }
    }

    public HardMigrationBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable HardMigration.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final Command<?, HardMigration.Action> migrationCommand(HardMigration.Action.Confirm action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 1) {
            return new MigrationEnrollmentCommand(action.getUid(), action.getProcessId(), C26276a.f188671a);
        }
        if (i3 == 2) {
            return new MigrationLoginCommand(action.getUid(), action.getProcessId(), C26277b.f188672a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.hardMigration.HardMigration.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<HardMigration.State, Command<?, HardMigration.Action>, HardMigration.Effect> invoke(@NotNull HardMigration.State state, @NotNull HardMigration.Action action) {
        Object obj;
        HardMigration.State.Content content;
        Object showFailure;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        HardMigration.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (!(state instanceof HardMigration.State.Content)) {
            throw new NoWhenBranchMatchedException();
        }
        if (!(action instanceof HardMigration.Action.Confirm)) {
            if (action instanceof HardMigration.Action.MigrationSuccess) {
                content = new HardMigration.State.Content(false, 1, null);
                showFailure = new HardMigration.Effect.ShowNextStep(((HardMigration.Action.MigrationSuccess) action).getMigrationProcess());
            } else if (action instanceof HardMigration.Action.ShowFailure) {
                content = new HardMigration.State.Content(false, 1, null);
                showFailure = new HardMigration.Effect.ShowFailure(((HardMigration.Action.ShowFailure) action).getFailure());
            } else {
                if (!Intrinsics.m151739e(action, HardMigration.Action.RestartProcess.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                state = new HardMigration.State.Content(false, 1, null);
                obj = HardMigration.Effect.ResetProcess.INSTANCE;
            }
            return TripleBuildersKt.m167277b(content, showFailure);
        }
        HardMigration.Action.Confirm confirm = (HardMigration.Action.Confirm) action;
        if (confirm.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
            return TripleBuildersKt.m167278c(new HardMigration.State.Content(true), migrationCommand(confirm));
        }
        obj = HardMigration.Effect.ShowExpireDialog.INSTANCE;
        return TripleBuildersKt.m167277b(state, obj);
    }
}
