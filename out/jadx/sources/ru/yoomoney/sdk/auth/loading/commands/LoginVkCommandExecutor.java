package ru.yoomoney.sdk.auth.loading.commands;

import com.json.sdk.controller.InterfaceC14040f;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginOauthRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse;
import ru.yoomoney.sdk.auth.api.model.SocialAccountAuthFailure;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/LoginVkCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/LoginVkCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;Ljava/lang/String;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/LoginVkCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginVkCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginVkCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    @NotNull
    private final Origin origin;

    @Nullable
    private final String packageName;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.LoginVkCommandExecutor$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.LoginVkCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {326, 327}, m151443m = "execute")
    public static final class C26489a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginVkCommandExecutor f189041a;

        /* JADX INFO: renamed from: b */
        public LoginVkCommand f189042b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189043c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginVkCommandExecutor<ACTION> f189044d;

        /* JADX INFO: renamed from: e */
        public int f189045e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26489a(LoginVkCommandExecutor<ACTION> loginVkCommandExecutor, Continuation<? super C26489a> continuation) {
            super(continuation);
            this.f189044d = loginVkCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189043c = obj;
            this.f189045e |= Integer.MIN_VALUE;
            return this.f189044d.execute((LoginVkCommand) null, (Continuation) this);
        }
    }

    public LoginVkCommandExecutor(@NotNull Origin origin, @NotNull LoginRepository loginRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData, @Nullable String str) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.origin = origin;
        this.loginRepository = loginRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.resultData = resultData;
        this.packageName = str;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginVkCommand<ACTION> loginVkCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26489a c26489a;
        Function1<Result<? extends LoginResponse>, ACTION> transform;
        Object fail;
        LoginVkCommandExecutor<ACTION> loginVkCommandExecutor;
        LoginVkCommandExecutor<ACTION> loginVkCommandExecutor2;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26489a) {
            c26489a = (C26489a) continuation;
            int i3 = c26489a.f189045e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26489a.f189045e = i3 - Integer.MIN_VALUE;
            } else {
                c26489a = new C26489a(this, continuation);
            }
        } else {
            c26489a = new C26489a(this, continuation);
        }
        Object objLogin = c26489a.f189043c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26489a.f189045e;
        if (i4 == 0) {
            ResultKt.m150695b(objLogin);
            String str = this.packageName;
            if (str == null || StringsKt.m158041n0(str)) {
                transform = loginVkCommand.getTransform();
                fail = new Result.Fail(SocialAccountAuthFailure.INSTANCE);
            } else {
                ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
                c26489a.f189041a = this;
                c26489a.f189042b = loginVkCommand;
                c26489a.f189045e = 1;
                if (serverTimeRepository.init(c26489a) == objF) {
                    return objF;
                }
                loginVkCommandExecutor = this;
            }
            return transform.invoke(fail);
        }
        if (i4 == 1) {
            loginVkCommand = c26489a.f189042b;
            loginVkCommandExecutor = c26489a.f189041a;
            ResultKt.m150695b(objLogin);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loginVkCommand = c26489a.f189042b;
            loginVkCommandExecutor2 = c26489a.f189041a;
            ResultKt.m150695b(objLogin);
        }
        fail = (Result) objLogin;
        if (fail instanceof Result.Success) {
            success = (Result.Success) fail;
            if (success.getValue() instanceof LoginSuccessResponse) {
                Object value = success.getValue();
                Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                tmxSessionId = ((LoginSuccessResponse) value).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginVkCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    ResultData resultData = loginVkCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData.setTmxSessionId(tmxSessionId);
                }
            }
        }
        transform = loginVkCommand.getTransform();
        return transform.invoke(fail);
        LoginRepository loginRepository = loginVkCommandExecutor.loginRepository;
        LoginOauthRequest loginOauthRequest = new LoginOauthRequest(loginVkCommandExecutor.origin, OauthServiceProvider.VK, loginVkCommandExecutor.packageName);
        c26489a.f189041a = loginVkCommandExecutor;
        c26489a.f189042b = loginVkCommand;
        c26489a.f189045e = 2;
        objLogin = loginRepository.login(loginOauthRequest, c26489a);
        if (objLogin == objF) {
            return objF;
        }
        loginVkCommandExecutor2 = loginVkCommandExecutor;
        fail = (Result) objLogin;
        if (fail instanceof Result.Success) {
            success = (Result.Success) fail;
            if (success.getValue() instanceof LoginSuccessResponse) {
                Object value2 = success.getValue();
                Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                tmxSessionId = ((LoginSuccessResponse) value2).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginVkCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    ResultData resultData2 = loginVkCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData2.setTmxSessionId(tmxSessionId);
                }
            }
        }
        transform = loginVkCommand.getTransform();
        return transform.invoke(fail);
    }
}
