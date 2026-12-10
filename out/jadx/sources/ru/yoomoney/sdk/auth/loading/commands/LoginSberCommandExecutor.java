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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/LoginSberCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/LoginSberCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;Ljava/lang/String;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/LoginSberCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginSberCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginSberCommand<ACTION>> {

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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.LoginSberCommandExecutor$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.LoginSberCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {243, 244}, m151443m = "execute")
    public static final class C26488a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginSberCommandExecutor f189036a;

        /* JADX INFO: renamed from: b */
        public LoginSberCommand f189037b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189038c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginSberCommandExecutor<ACTION> f189039d;

        /* JADX INFO: renamed from: e */
        public int f189040e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26488a(LoginSberCommandExecutor<ACTION> loginSberCommandExecutor, Continuation<? super C26488a> continuation) {
            super(continuation);
            this.f189039d = loginSberCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189038c = obj;
            this.f189040e |= Integer.MIN_VALUE;
            return this.f189039d.execute((LoginSberCommand) null, (Continuation) this);
        }
    }

    public LoginSberCommandExecutor(@NotNull Origin origin, @NotNull LoginRepository loginRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData, @Nullable String str) {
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
    public Object execute(@NotNull LoginSberCommand<ACTION> loginSberCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26488a c26488a;
        Function1<Result<? extends LoginResponse>, ACTION> transform;
        Object fail;
        LoginSberCommandExecutor<ACTION> loginSberCommandExecutor;
        LoginSberCommandExecutor<ACTION> loginSberCommandExecutor2;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26488a) {
            c26488a = (C26488a) continuation;
            int i3 = c26488a.f189040e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26488a.f189040e = i3 - Integer.MIN_VALUE;
            } else {
                c26488a = new C26488a(this, continuation);
            }
        } else {
            c26488a = new C26488a(this, continuation);
        }
        Object objLogin = c26488a.f189038c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26488a.f189040e;
        if (i4 == 0) {
            ResultKt.m150695b(objLogin);
            String str = this.packageName;
            if (str == null || StringsKt.m158041n0(str)) {
                transform = loginSberCommand.getTransform();
                fail = new Result.Fail(SocialAccountAuthFailure.INSTANCE);
            } else {
                ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
                c26488a.f189036a = this;
                c26488a.f189037b = loginSberCommand;
                c26488a.f189040e = 1;
                if (serverTimeRepository.init(c26488a) == objF) {
                    return objF;
                }
                loginSberCommandExecutor = this;
            }
            return transform.invoke(fail);
        }
        if (i4 == 1) {
            loginSberCommand = c26488a.f189037b;
            loginSberCommandExecutor = c26488a.f189036a;
            ResultKt.m150695b(objLogin);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loginSberCommand = c26488a.f189037b;
            loginSberCommandExecutor2 = c26488a.f189036a;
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
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginSberCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    ResultData resultData = loginSberCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData.setTmxSessionId(tmxSessionId);
                }
            }
        }
        transform = loginSberCommand.getTransform();
        return transform.invoke(fail);
        LoginRepository loginRepository = loginSberCommandExecutor.loginRepository;
        LoginOauthRequest loginOauthRequest = new LoginOauthRequest(loginSberCommandExecutor.origin, OauthServiceProvider.SBER, loginSberCommandExecutor.packageName);
        c26488a.f189036a = loginSberCommandExecutor;
        c26488a.f189037b = loginSberCommand;
        c26488a.f189040e = 2;
        objLogin = loginRepository.login(loginOauthRequest, c26488a);
        if (objLogin == objF) {
            return objF;
        }
        loginSberCommandExecutor2 = loginSberCommandExecutor;
        fail = (Result) objLogin;
        if (fail instanceof Result.Success) {
            success = (Result.Success) fail;
            if (success.getValue() instanceof LoginSuccessResponse) {
                Object value2 = success.getValue();
                Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                tmxSessionId = ((LoginSuccessResponse) value2).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginSberCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    ResultData resultData2 = loginSberCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData2.setTmxSessionId(tmxSessionId);
                }
            }
        }
        transform = loginSberCommand.getTransform();
        return transform.invoke(fail);
    }
}
