package ru.yoomoney.sdk.auth.api.account.select.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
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
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnrollmentRequest;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentLoginCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/account/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentLoginCommand;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/login/LoginRepository;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentLoginCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentLoginCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentLoginCommand<ACTION>> {

    @NotNull
    private final LoginRepository loginRepository;

    @NotNull
    private final ResultData resultData;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentLoginCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentLoginCommandExecutor", m151441f = "SelectAccountCommands.kt", m151442l = {91}, m151443m = "execute")
    public static final class C26178a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentLoginCommandExecutor f188320a;

        /* JADX INFO: renamed from: b */
        public EnrollmentLoginCommand f188321b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f188322c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentLoginCommandExecutor<ACTION> f188323d;

        /* JADX INFO: renamed from: e */
        public int f188324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26178a(EnrollmentLoginCommandExecutor<ACTION> enrollmentLoginCommandExecutor, Continuation<? super C26178a> continuation) {
            super(continuation);
            this.f188323d = enrollmentLoginCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188322c = obj;
            this.f188324e |= Integer.MIN_VALUE;
            return this.f188323d.execute((EnrollmentLoginCommand) null, (Continuation) this);
        }
    }

    public EnrollmentLoginCommandExecutor(@NotNull LoginRepository loginRepository, @NotNull ResultData resultData) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(resultData, "resultData");
        this.loginRepository = loginRepository;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.api.account.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentLoginCommand<ACTION> enrollmentLoginCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26178a c26178a;
        EnrollmentLoginCommandExecutor<ACTION> enrollmentLoginCommandExecutor;
        if (continuation instanceof C26178a) {
            c26178a = (C26178a) continuation;
            int i3 = c26178a.f188324e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26178a.f188324e = i3 - Integer.MIN_VALUE;
            } else {
                c26178a = new C26178a(this, continuation);
            }
        } else {
            c26178a = new C26178a(this, continuation);
        }
        Object objLogin = c26178a.f188322c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26178a.f188324e;
        if (i4 == 0) {
            ResultKt.m150695b(objLogin);
            LoginRepository loginRepository = this.loginRepository;
            LoginEnrollmentRequest loginEnrollmentRequest = new LoginEnrollmentRequest(enrollmentLoginCommand.getProcessId(), enrollmentLoginCommand.getUid());
            c26178a.f188320a = this;
            c26178a.f188321b = enrollmentLoginCommand;
            c26178a.f188324e = 1;
            objLogin = loginRepository.login(loginEnrollmentRequest, c26178a);
            if (objLogin == objF) {
                return objF;
            }
            enrollmentLoginCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enrollmentLoginCommand = c26178a.f188321b;
            enrollmentLoginCommandExecutor = c26178a.f188320a;
            ResultKt.m150695b(objLogin);
        }
        enrollmentLoginCommandExecutor.resultData.setOauthLinkStatus(OauthResult.OauthLinkStatus.ACCOUNT_LINKED);
        return enrollmentLoginCommand.getTransform().invoke((Result) objLogin);
    }
}
