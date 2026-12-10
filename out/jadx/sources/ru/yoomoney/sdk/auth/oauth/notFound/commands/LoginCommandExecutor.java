package ru.yoomoney.sdk.auth.oauth.notFound.commands;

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
import ru.yoomoney.sdk.auth.OauthResult;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginIdentifierRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B-\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00028\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/oauth/notFound/commands/LoginCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/oauth/notFound/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/oauth/notFound/commands/LoginCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/oauth/notFound/commands/LoginCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.notFound.commands.LoginCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.oauth.notFound.commands.LoginCommandExecutor", m151441f = "OauthNotFoundCommands.kt", m151442l = {66, 67}, m151443m = "execute")
    public static final class C26533a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginCommandExecutor f189091a;

        /* JADX INFO: renamed from: b */
        public LoginCommand f189092b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189093c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginCommandExecutor<ACTION> f189094d;

        /* JADX INFO: renamed from: e */
        public int f189095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26533a(LoginCommandExecutor<ACTION> loginCommandExecutor, Continuation<? super C26533a> continuation) {
            super(continuation);
            this.f189094d = loginCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189093c = obj;
            this.f189095e |= Integer.MIN_VALUE;
            return this.f189094d.execute((LoginCommand) null, (Continuation) this);
        }
    }

    public LoginCommandExecutor(@NotNull Origin origin, @NotNull LoginRepository loginRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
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
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.oauth.notFound.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginCommand<ACTION> loginCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26533a c26533a;
        LoginCommandExecutor<ACTION> loginCommandExecutor;
        LoginCommandExecutor<ACTION> loginCommandExecutor2;
        Result result;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26533a) {
            c26533a = (C26533a) continuation;
            int i3 = c26533a.f189095e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26533a.f189095e = i3 - Integer.MIN_VALUE;
            } else {
                c26533a = new C26533a(this, continuation);
            }
        } else {
            c26533a = new C26533a(this, continuation);
        }
        Object objLogin = c26533a.f189093c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26533a.f189095e;
        if (i4 != 0) {
            if (i4 == 1) {
                loginCommand = c26533a.f189092b;
                loginCommandExecutor = c26533a.f189091a;
                ResultKt.m150695b(objLogin);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                loginCommand = c26533a.f189092b;
                loginCommandExecutor2 = c26533a.f189091a;
                ResultKt.m150695b(objLogin);
            }
            result = (Result) objLogin;
            if (result instanceof Result.Success) {
                success = (Result.Success) result;
                if (success.getValue() instanceof LoginSuccessResponse) {
                    Object value = success.getValue();
                    Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                    tmxSessionId = ((LoginSuccessResponse) value).getTmxSessionId();
                    if (tmxSessionId != null) {
                        resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                        ResultData resultData = loginCommandExecutor2.resultData;
                        if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                            tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                        } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        resultData.setTmxSessionId(tmxSessionId);
                        loginCommandExecutor2.resultData.setOauthLinkStatus(OauthResult.OauthLinkStatus.ACCOUNT_LINKED);
                    }
                }
            }
            return loginCommand.getTransform().invoke(result);
        }
        ResultKt.m150695b(objLogin);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26533a.f189091a = this;
        c26533a.f189092b = loginCommand;
        c26533a.f189095e = 1;
        if (serverTimeRepository.init(c26533a) == objF) {
            return objF;
        }
        loginCommandExecutor = this;
        LoginRepository loginRepository = loginCommandExecutor.loginRepository;
        LoginIdentifierRequest loginIdentifierRequest = new LoginIdentifierRequest(loginCommandExecutor.origin, loginCommand.getProcessId());
        c26533a.f189091a = loginCommandExecutor;
        c26533a.f189092b = loginCommand;
        c26533a.f189095e = 2;
        objLogin = loginRepository.login(loginIdentifierRequest, c26533a);
        if (objLogin == objF) {
            return objF;
        }
        loginCommandExecutor2 = loginCommandExecutor;
        result = (Result) objLogin;
        if (result instanceof Result.Success) {
            success = (Result.Success) result;
            if (success.getValue() instanceof LoginSuccessResponse) {
                Object value2 = success.getValue();
                Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                tmxSessionId = ((LoginSuccessResponse) value2).getTmxSessionId();
                if (tmxSessionId != null) {
                    resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    ResultData resultData2 = loginCommandExecutor2.resultData;
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    resultData2.setTmxSessionId(tmxSessionId);
                    loginCommandExecutor2.resultData.setOauthLinkStatus(OauthResult.OauthLinkStatus.ACCOUNT_LINKED);
                }
            }
        }
        return loginCommand.getTransform().invoke(result);
    }
}
