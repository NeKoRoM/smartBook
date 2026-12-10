package ru.yoomoney.sdk.auth.auxToken.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueContract;
import ru.yoomoney.sdk.auth.auxToken.commands.AuxAuthorizationInfoCommand;
import ru.yoomoney.sdk.auth.auxToken.commands.AuxTokenIssueCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/impl/AuxTokenIssueBusinessLogic;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueBusinessLogic implements AuxTokenIssueContract.BusinessLogic {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.impl.AuxTokenIssueBusinessLogic$a */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26321a extends FunctionReferenceImpl implements Function1<Result<? extends Pair<? extends UserAccount, ? extends ApplicationInfo>>, AuxTokenIssueContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26321a f188780a = new C26321a();

        public C26321a() {
            super(1, AuxTokenIssueBusinessLogicKt.class, "transformAuxAuthorizationInfo", "transformAuxAuthorizationInfo(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuxTokenIssueBusinessLogicKt.transformAuxAuthorizationInfo(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.impl.AuxTokenIssueBusinessLogic$b */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26322b extends FunctionReferenceImpl implements Function1<Result<? extends AuxToken>, AuxTokenIssueContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26322b f188781a = new C26322b();

        public C26322b() {
            super(1, AuxTokenIssueBusinessLogicKt.class, "transformAuxTokenIssue", "transformAuxTokenIssue(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuxTokenIssueBusinessLogicKt.transformAuxTokenIssue(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.impl.AuxTokenIssueBusinessLogic$c */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26323c extends FunctionReferenceImpl implements Function1<Result<? extends Pair<? extends UserAccount, ? extends ApplicationInfo>>, AuxTokenIssueContract.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26323c f188782a = new C26323c();

        public C26323c() {
            super(1, AuxTokenIssueBusinessLogicKt.class, "transformAuxAuthorizationInfo", "transformAuxAuthorizationInfo(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuxTokenIssueBusinessLogicKt.transformAuxAuthorizationInfo(p2);
        }
    }

    @Override // ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueContract.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<AuxTokenIssueContract.State, Command<?, AuxTokenIssueContract.Action>, AuxTokenIssueContract.Effect> invoke(@NotNull AuxTokenIssueContract.State state, @NotNull AuxTokenIssueContract.Action action) {
        AuxAuthorizationInfoCommand auxAuthorizationInfoCommand;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AuxTokenIssueContract.State.LoadingAuxAuthorizationInfo) {
            if (action instanceof AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo) {
                AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo loadAuxAuthorizationInfo = (AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo) action;
                auxAuthorizationInfoCommand = new AuxAuthorizationInfoCommand(loadAuxAuthorizationInfo.getToken(), loadAuxAuthorizationInfo.getScopes(), loadAuxAuthorizationInfo.getAuthCenterClientId(), C26321a.f188780a);
                return TripleBuildersKt.m167278c(state, auxAuthorizationInfoCommand);
            }
            if (action instanceof AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoSuccess) {
                AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoSuccess loadAuxAuthorizationInfoSuccess = (AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoSuccess) action;
                state = new AuxTokenIssueContract.State.AuxAuthorizationInfo(loadAuxAuthorizationInfoSuccess.getAccount(), loadAuxAuthorizationInfoSuccess.getApplicationInfo());
            } else if (action instanceof AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoFailed) {
                state = new AuxTokenIssueContract.State.AuxAuthorizationInfoError(((AuxTokenIssueContract.Action.LoadAuxAuthorizationInfoFailed) action).getFailure());
            }
            return TripleBuildersKt.m167276a(state);
        }
        if (state instanceof AuxTokenIssueContract.State.AuxAuthorizationInfo) {
            if (action instanceof AuxTokenIssueContract.Action.IssueAuxToken) {
                AuxTokenIssueContract.State.AuxAuthorizationInfo auxAuthorizationInfo = (AuxTokenIssueContract.State.AuxAuthorizationInfo) state;
                AuxTokenIssueContract.Action.IssueAuxToken issueAuxToken = (AuxTokenIssueContract.Action.IssueAuxToken) action;
                return TripleBuildersKt.m167278c(new AuxTokenIssueContract.State.IssuingToken(auxAuthorizationInfo.getAccount(), auxAuthorizationInfo.getApplicationInfo()), new AuxTokenIssueCommand(issueAuxToken.getToken(), issueAuxToken.getScopes(), issueAuxToken.getAuthCenterClientId(), C26322b.f188781a));
            }
        } else if (state instanceof AuxTokenIssueContract.State.AuxAuthorizationInfoError) {
            if (action instanceof AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo) {
                state = AuxTokenIssueContract.State.LoadingAuxAuthorizationInfo.INSTANCE;
                AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo loadAuxAuthorizationInfo2 = (AuxTokenIssueContract.Action.LoadAuxAuthorizationInfo) action;
                auxAuthorizationInfoCommand = new AuxAuthorizationInfoCommand(loadAuxAuthorizationInfo2.getToken(), loadAuxAuthorizationInfo2.getScopes(), loadAuxAuthorizationInfo2.getAuthCenterClientId(), C26323c.f188782a);
                return TripleBuildersKt.m167278c(state, auxAuthorizationInfoCommand);
            }
        } else {
            if (!(state instanceof AuxTokenIssueContract.State.IssuingToken)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof AuxTokenIssueContract.Action.AuxTokenIssued) {
                return TripleBuildersKt.m167277b(state, new AuxTokenIssueContract.Effect.AuxTokenIssued(((AuxTokenIssueContract.Action.AuxTokenIssued) action).getAuxToken().getAccessToken()));
            }
            if (action instanceof AuxTokenIssueContract.Action.AuxTokenIssueFailed) {
                AuxTokenIssueContract.State.IssuingToken issuingToken = (AuxTokenIssueContract.State.IssuingToken) state;
                return TripleBuildersKt.m167277b(new AuxTokenIssueContract.State.AuxAuthorizationInfo(issuingToken.getAccount(), issuingToken.getApplicationInfo()), new AuxTokenIssueContract.Effect.AuxTokenIssueFailed(((AuxTokenIssueContract.Action.AuxTokenIssueFailed) action).getFailure()));
            }
        }
        return TripleBuildersKt.m167276a(state);
    }
}
