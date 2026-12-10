package ru.yoomoney.sdk.auth.yandexAcquire.login.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginIdentifierRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/login/commands/LoginCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/yandexAcquire/login/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/commands/LoginCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/yandexAcquire/login/commands/LoginCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginCommandExecutor<ACTION> implements CommandExecutor<ACTION, LoginCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.commands.LoginCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.yandexAcquire.login.commands.LoginCommandExecutor", m151441f = "YandexAcquireLoginCommands.kt", m151442l = {27}, m151443m = "execute")
    public static final class C26902a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public LoginCommandExecutor f189627a;

        /* JADX INFO: renamed from: b */
        public LoginCommand f189628b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189629c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginCommandExecutor<ACTION> f189630d;

        /* JADX INFO: renamed from: e */
        public int f189631e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26902a(LoginCommandExecutor<ACTION> loginCommandExecutor, Continuation<? super C26902a> continuation) {
            super(continuation);
            this.f189630d = loginCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189629c = obj;
            this.f189631e |= Integer.MIN_VALUE;
            return this.f189630d.execute((LoginCommand) null, (Continuation) this);
        }
    }

    public LoginCommandExecutor(@NotNull Origin origin, @NotNull LoginRepository loginRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(profiler, "profiler");
        this.origin = origin;
        this.loginRepository = loginRepository;
        this.profiler = profiler;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.yandexAcquire.login.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull LoginCommand<ACTION> loginCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26902a c26902a;
        LoginCommandExecutor<ACTION> loginCommandExecutor;
        Function1<Result<? extends LoginResponse>, ACTION> transform;
        if (continuation instanceof C26902a) {
            c26902a = (C26902a) continuation;
            int i3 = c26902a.f189631e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26902a.f189631e = i3 - Integer.MIN_VALUE;
            } else {
                c26902a = new C26902a(this, continuation);
            }
        } else {
            c26902a = new C26902a(this, continuation);
        }
        Object objLogin = c26902a.f189629c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26902a.f189631e;
        if (i4 == 0) {
            ResultKt.m150695b(objLogin);
            LoginRepository loginRepository = this.loginRepository;
            LoginIdentifierRequest loginIdentifierRequest = new LoginIdentifierRequest(this.origin, null);
            c26902a.f189627a = this;
            c26902a.f189628b = loginCommand;
            c26902a.f189631e = 1;
            objLogin = loginRepository.login(loginIdentifierRequest, c26902a);
            if (objLogin == objF) {
                return objF;
            }
            loginCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loginCommand = c26902a.f189628b;
            loginCommandExecutor = c26902a.f189627a;
            ResultKt.m150695b(objLogin);
        }
        Object objCopy = (Result) objLogin;
        if (objCopy instanceof Result.Success) {
            Result.Success success = (Result.Success) objCopy;
            if (success.getValue() instanceof LoginSuccessResponse) {
                Object value = success.getValue();
                Intrinsics.m151742h(value, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                String tmxSessionId = ((LoginSuccessResponse) value).getTmxSessionId();
                if (tmxSessionId != null) {
                    YooProfiler.Result resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(loginCommandExecutor.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                    if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                        tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                    } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    transform = loginCommand.getTransform();
                    Object value2 = success.getValue();
                    Intrinsics.m151742h(value2, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.login.method.LoginSuccessResponse");
                    objCopy = success.copy(LoginSuccessResponse.copy$default((LoginSuccessResponse) value2, null, tmxSessionId, 1, null));
                } else {
                    transform = loginCommand.getTransform();
                }
            } else {
                transform = loginCommand.getTransform();
            }
        } else {
            transform = loginCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
