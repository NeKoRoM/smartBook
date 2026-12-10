package ru.yoomoney.sdk.auth.yandexAcquire.webView.impl;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenResponse;
import ru.yoomoney.sdk.auth.api.model.IllegalParametersFailure;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.YandexAcquireWebView;
import ru.yoomoney.sdk.auth.yandexAcquire.webView.commands.SetYandexTokenCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/webView/impl/YandexAcquireWebViewBusinessLogic;", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/impl/YandexAcquireWebViewAnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/yandexAcquire/webView/impl/YandexAcquireWebViewAnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Action;", "Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireWebViewBusinessLogic implements YandexAcquireWebView.BusinessLogic {

    @Nullable
    private final YandexAcquireWebViewAnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.webView.impl.YandexAcquireWebViewBusinessLogic$a */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26925a extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetYandexTokenResponse>, YandexAcquireWebView.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26925a f189648a = new C26925a();

        public C26925a() {
            super(1, YandexAcquireWebViewBusinessLogicKt.class, "transformAcquire", "transformAcquire(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return YandexAcquireWebViewBusinessLogicKt.transformAcquire(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.webView.impl.YandexAcquireWebViewBusinessLogic$b */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26926b extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetYandexTokenResponse>, YandexAcquireWebView.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26926b f189649a = new C26926b();

        public C26926b() {
            super(1, YandexAcquireWebViewBusinessLogicKt.class, "transformAcquire", "transformAcquire(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return YandexAcquireWebViewBusinessLogicKt.transformAcquire(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.webView.impl.YandexAcquireWebViewBusinessLogic$c */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26927c extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetYandexTokenResponse>, YandexAcquireWebView.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26927c f189650a = new C26927c();

        public C26927c() {
            super(1, YandexAcquireWebViewBusinessLogicKt.class, "transformAcquire", "transformAcquire(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/yandexAcquire/webView/YandexAcquireWebView$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return YandexAcquireWebViewBusinessLogicKt.transformAcquire(p2);
        }
    }

    public YandexAcquireWebViewBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable YandexAcquireWebViewAnalyticsLogger yandexAcquireWebViewAnalyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = yandexAcquireWebViewAnalyticsLogger;
    }

    @Override // ru.yoomoney.sdk.auth.yandexAcquire.webView.YandexAcquireWebView.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<YandexAcquireWebView.State, Command<?, YandexAcquireWebView.Action>, YandexAcquireWebView.Effect> invoke(@NotNull YandexAcquireWebView.State state, @NotNull YandexAcquireWebView.Action action) {
        Object obj;
        YandexAcquireWebView.State.Loading loading;
        SetYandexTokenCommand setYandexTokenCommand;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        YandexAcquireWebViewAnalyticsLogger yandexAcquireWebViewAnalyticsLogger = this.analyticsLogger;
        if (yandexAcquireWebViewAnalyticsLogger != null) {
            yandexAcquireWebViewAnalyticsLogger.invoke(state, action);
        }
        if (state instanceof YandexAcquireWebView.State.Init) {
            if (action instanceof YandexAcquireWebView.Action.PageLoaded) {
                state = YandexAcquireWebView.State.Content.INSTANCE;
            } else if (action instanceof YandexAcquireWebView.Action.SetYandexToken) {
                YandexAcquireWebView.Action.SetYandexToken setYandexToken = (YandexAcquireWebView.Action.SetYandexToken) action;
                loading = new YandexAcquireWebView.State.Loading(setYandexToken.getToken());
                setYandexTokenCommand = new SetYandexTokenCommand(setYandexToken.getProcessId(), setYandexToken.getToken(), C26925a.f189648a);
                return TripleBuildersKt.m167278c(loading, setYandexTokenCommand);
            }
            return TripleBuildersKt.m167276a(state);
        }
        Object error = YandexAcquireWebView.State.Content.INSTANCE;
        if (Intrinsics.m151739e(state, error)) {
            if (action instanceof YandexAcquireWebView.Action.SetYandexToken) {
                YandexAcquireWebView.Action.SetYandexToken setYandexToken2 = (YandexAcquireWebView.Action.SetYandexToken) action;
                loading = new YandexAcquireWebView.State.Loading(setYandexToken2.getToken());
                setYandexTokenCommand = new SetYandexTokenCommand(setYandexToken2.getProcessId(), setYandexToken2.getToken(), C26926b.f189649a);
                return TripleBuildersKt.m167278c(loading, setYandexTokenCommand);
            }
        } else {
            if (!(state instanceof YandexAcquireWebView.State.Loading)) {
                if (!(state instanceof YandexAcquireWebView.State.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (action instanceof YandexAcquireWebView.Action.SetYandexToken) {
                    YandexAcquireWebView.Action.SetYandexToken setYandexToken3 = (YandexAcquireWebView.Action.SetYandexToken) action;
                    if (setYandexToken3.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                        return TripleBuildersKt.m167278c(new YandexAcquireWebView.State.Loading(((YandexAcquireWebView.State.Error) state).getToken()), new SetYandexTokenCommand(setYandexToken3.getProcessId(), setYandexToken3.getToken(), C26927c.f189650a));
                    }
                    obj = YandexAcquireWebView.Effect.ShowExpireDialog.INSTANCE;
                } else if (action instanceof YandexAcquireWebView.Action.RestartProcess) {
                    obj = YandexAcquireWebView.Effect.ResetProcess.INSTANCE;
                }
                return TripleBuildersKt.m167277b(state, obj);
            }
            if (action instanceof YandexAcquireWebView.Action.AcquireSuccess) {
                return TripleBuildersKt.m167277b(state, new YandexAcquireWebView.Effect.ShowNextStep(((YandexAcquireWebView.Action.AcquireSuccess) action).getProcess()));
            }
            if (action instanceof YandexAcquireWebView.Action.AcquireFail) {
                YandexAcquireWebView.Action.AcquireFail acquireFail = (YandexAcquireWebView.Action.AcquireFail) action;
                boolean z2 = false;
                if (acquireFail.getFailure() instanceof IllegalParametersFailure) {
                    List<String> parameterNames = ((IllegalParametersFailure) acquireFail.getFailure()).getParameterNames();
                    if (parameterNames != null ? parameterNames.contains("value") : false) {
                        z2 = true;
                    }
                }
                if (!z2) {
                    error = new YandexAcquireWebView.State.Error(((YandexAcquireWebView.State.Loading) state).getToken(), acquireFail.getFailure());
                }
                return TripleBuildersKt.m167276a(error);
            }
        }
        return TripleBuildersKt.m167276a(state);
    }
}
