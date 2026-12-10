package ru.yoomoney.sdk.auth.oauth.notFound.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFound;
import ru.yoomoney.sdk.auth.oauth.notFound.commands.EnrollmentCommand;
import ru.yoomoney.sdk.auth.oauth.notFound.commands.LoginCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/oauth/notFound/impl/OauthNotFoundBusinessLogic;", "Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$Action;", "Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OauthNotFoundBusinessLogic implements OauthNotFound.BusinessLogic {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.notFound.impl.OauthNotFoundBusinessLogic$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26535a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentResponse>, OauthNotFound.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26535a f189096a = new C26535a();

        public C26535a() {
            super(1, OauthNotFoundBusinessLogicKt.class, "transformEnrollment", "transformEnrollment(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return OauthNotFoundBusinessLogicKt.transformEnrollment(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.notFound.impl.OauthNotFoundBusinessLogic$b */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26536b extends FunctionReferenceImpl implements Function1<Result<? extends LoginResponse>, OauthNotFound.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26536b f189097a = new C26536b();

        public C26536b() {
            super(1, OauthNotFoundBusinessLogicKt.class, "transformLogin", "transformLogin(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/oauth/notFound/OauthNotFound$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return OauthNotFoundBusinessLogicKt.transformLogin(p2);
        }
    }

    @Override // ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFound.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<OauthNotFound.State, Command<?, OauthNotFound.Action>, OauthNotFound.Effect> invoke(@NotNull OauthNotFound.State state, @NotNull OauthNotFound.Action action) {
        OauthNotFound.State.Content content;
        Object showFailure;
        Object obj;
        Command loginCommand;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof OauthNotFound.State.Content) {
            if (action instanceof OauthNotFound.Action.StartEnrollment) {
                obj = OauthNotFound.State.ProgressEnrollment.INSTANCE;
                loginCommand = new EnrollmentCommand(((OauthNotFound.Action.StartEnrollment) action).getProcessId(), C26535a.f189096a);
            } else if (action instanceof OauthNotFound.Action.StartLogin) {
                obj = OauthNotFound.State.ProgressLogin.INSTANCE;
                loginCommand = new LoginCommand(((OauthNotFound.Action.StartLogin) action).getProcessId(), C26536b.f189097a);
            }
            return TripleBuildersKt.m167278c(obj, loginCommand);
        }
        if (Intrinsics.m151739e(state, OauthNotFound.State.ProgressEnrollment.INSTANCE)) {
            if (action instanceof OauthNotFound.Action.EnrollmentSuccess) {
                content = OauthNotFound.State.Content.INSTANCE;
                showFailure = new OauthNotFound.Effect.ShowNextStep(((OauthNotFound.Action.EnrollmentSuccess) action).getProcess());
            } else if (action instanceof OauthNotFound.Action.EnrollmentFailure) {
                content = OauthNotFound.State.Content.INSTANCE;
                showFailure = new OauthNotFound.Effect.ShowFailure(((OauthNotFound.Action.EnrollmentFailure) action).getFailure());
            }
            return TripleBuildersKt.m167277b(content, showFailure);
        }
        if (!Intrinsics.m151739e(state, OauthNotFound.State.ProgressLogin.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (action instanceof OauthNotFound.Action.LoginSuccess) {
            content = OauthNotFound.State.Content.INSTANCE;
            showFailure = new OauthNotFound.Effect.ShowNextStep(((OauthNotFound.Action.LoginSuccess) action).getProcess());
        } else if (action instanceof OauthNotFound.Action.LoginFailure) {
            content = OauthNotFound.State.Content.INSTANCE;
            showFailure = new OauthNotFound.Effect.ShowFailure(((OauthNotFound.Action.LoginFailure) action).getFailure());
        }
        return TripleBuildersKt.m167277b(content, showFailure);
        return TripleBuildersKt.m167276a(state);
    }
}
