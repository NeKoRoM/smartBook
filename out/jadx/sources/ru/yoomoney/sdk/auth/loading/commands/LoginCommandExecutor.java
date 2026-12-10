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
import ru.yoomoney.sdk.auth.PhoneIdentifier;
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
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/LoginCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/LoginCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "phoneIdentifier", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/PhoneIdentifier;Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/LoginCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    @NotNull
    private final Origin origin;

    @Nullable
    private final PhoneIdentifier phoneIdentifier;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.LoginCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.LoginCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {105, 106}, m151443m = "execute")
    public static final class C26487a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginCommandExecutor f189031a;

        /* JADX INFO: renamed from: b */
        public LoginCommand f189032b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189033c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginCommandExecutor<ACTION> f189034d;

        /* JADX INFO: renamed from: e */
        public int f189035e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26487a(LoginCommandExecutor<ACTION> loginCommandExecutor, Continuation<? super C26487a> continuation) {
            super(continuation);
            this.f189034d = loginCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189033c = obj;
            this.f189035e |= Integer.MIN_VALUE;
            return this.f189034d.execute((LoginCommand) null, (Continuation) this);
        }
    }

    public LoginCommandExecutor(@NotNull Origin origin, @Nullable PhoneIdentifier phoneIdentifier, @NotNull LoginRepository loginRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.origin = origin;
        this.phoneIdentifier = phoneIdentifier;
        this.loginRepository = loginRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginCommand<ACTION> loginCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26487a c26487a;
        LoginCommandExecutor<ACTION> loginCommandExecutor;
        LoginCommandExecutor<ACTION> loginCommandExecutor2;
        Result result;
        Result.Success success;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26487a) {
            c26487a = (C26487a) continuation;
            int i3 = c26487a.f189035e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26487a.f189035e = i3 - Integer.MIN_VALUE;
            } else {
                c26487a = new C26487a(this, continuation);
            }
        } else {
            c26487a = new C26487a(this, continuation);
        }
        Object objLogin = c26487a.f189033c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26487a.f189035e;
        if (i4 != 0) {
            if (i4 == 1) {
                loginCommand = c26487a.f189032b;
                loginCommandExecutor = c26487a.f189031a;
                ResultKt.m150695b(objLogin);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                loginCommand = c26487a.f189032b;
                loginCommandExecutor2 = c26487a.f189031a;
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
                    }
                }
            }
            return loginCommand.getTransform().invoke(new LoginCommandResult(loginCommandExecutor2.phoneIdentifier, result));
        }
        ResultKt.m150695b(objLogin);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26487a.f189031a = this;
        c26487a.f189032b = loginCommand;
        c26487a.f189035e = 1;
        if (serverTimeRepository.init(c26487a) == objF) {
            return objF;
        }
        loginCommandExecutor = this;
        LoginRepository loginRepository = loginCommandExecutor.loginRepository;
        LoginIdentifierRequest loginIdentifierRequest = new LoginIdentifierRequest(loginCommandExecutor.origin, null);
        c26487a.f189031a = loginCommandExecutor;
        c26487a.f189032b = loginCommand;
        c26487a.f189035e = 2;
        objLogin = loginRepository.login(loginIdentifierRequest, c26487a);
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
                }
            }
        }
        return loginCommand.getTransform().invoke(new LoginCommandResult(loginCommandExecutor2.phoneIdentifier, result));
    }
}
