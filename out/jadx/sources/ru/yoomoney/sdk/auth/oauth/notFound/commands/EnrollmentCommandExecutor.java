package ru.yoomoney.sdk.auth.oauth.notFound.commands;

import com.json.sdk.controller.InterfaceC14040f;
import io.appmetrica.analytics.impl.C24020c9;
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
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentLoginOauthRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/oauth/notFound/commands/EnrollmentCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/oauth/notFound/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/oauth/notFound/commands/EnrollmentCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/oauth/notFound/commands/EnrollmentCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    @NotNull
    private final YooProfiler profiler;

    @NotNull
    private final ResultData resultData;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.notFound.commands.EnrollmentCommandExecutor$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.oauth.notFound.commands.EnrollmentCommandExecutor", m151441f = "OauthNotFoundCommands.kt", m151442l = {C24020c9.f164483J, 36}, m151443m = "execute")
    public static final class C26532a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentCommandExecutor f189086a;

        /* JADX INFO: renamed from: b */
        public EnrollmentCommand f189087b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189088c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentCommandExecutor<ACTION> f189089d;

        /* JADX INFO: renamed from: e */
        public int f189090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26532a(EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor, Continuation<? super C26532a> continuation) {
            super(continuation);
            this.f189089d = enrollmentCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189088c = obj;
            this.f189090e |= Integer.MIN_VALUE;
            return this.f189089d.execute((EnrollmentCommand) null, (Continuation) this);
        }
    }

    public EnrollmentCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.enrollmentRepository = enrollmentRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.oauth.notFound.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentCommand<ACTION> enrollmentCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26532a c26532a;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor2;
        Result result;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26532a) {
            c26532a = (C26532a) continuation;
            int i3 = c26532a.f189090e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26532a.f189090e = i3 - Integer.MIN_VALUE;
            } else {
                c26532a = new C26532a(this, continuation);
            }
        } else {
            c26532a = new C26532a(this, continuation);
        }
        Object objEnrollment = c26532a.f189088c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26532a.f189090e;
        if (i4 != 0) {
            if (i4 == 1) {
                enrollmentCommand = c26532a.f189087b;
                enrollmentCommandExecutor = c26532a.f189086a;
                ResultKt.m150695b(objEnrollment);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentCommand = c26532a.f189087b;
                enrollmentCommandExecutor2 = c26532a.f189086a;
                ResultKt.m150695b(objEnrollment);
            }
            result = (Result) objEnrollment;
            if ((result instanceof Result.Success) && (tmxSessionId = ((EnrollmentResponse) ((Result.Success) result).getValue()).getTmxSessionId()) != null) {
                resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(enrollmentCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
                ResultData resultData = enrollmentCommandExecutor2.resultData;
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                resultData.setTmxSessionId(tmxSessionId);
                enrollmentCommandExecutor2.resultData.setOauthLinkStatus(OauthResult.OauthLinkStatus.ACCOUNT_CREATED);
            }
            return enrollmentCommand.getTransform().invoke(result);
        }
        ResultKt.m150695b(objEnrollment);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26532a.f189086a = this;
        c26532a.f189087b = enrollmentCommand;
        c26532a.f189090e = 1;
        if (serverTimeRepository.init(c26532a) == objF) {
            return objF;
        }
        enrollmentCommandExecutor = this;
        EnrollmentRepository enrollmentRepository = enrollmentCommandExecutor.enrollmentRepository;
        EnrollmentLoginOauthRequest enrollmentLoginOauthRequest = new EnrollmentLoginOauthRequest(enrollmentCommand.getProcessId());
        c26532a.f189086a = enrollmentCommandExecutor;
        c26532a.f189087b = enrollmentCommand;
        c26532a.f189090e = 2;
        objEnrollment = enrollmentRepository.enrollment(enrollmentLoginOauthRequest, c26532a);
        if (objEnrollment == objF) {
            return objF;
        }
        enrollmentCommandExecutor2 = enrollmentCommandExecutor;
        result = (Result) objEnrollment;
        if (result instanceof Result.Success) {
            resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(enrollmentCommandExecutor2.profiler, tmxSessionId, ProfileEventType.LOGIN, null, null, 12, null);
            ResultData resultData2 = enrollmentCommandExecutor2.resultData;
            if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
            } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            resultData2.setTmxSessionId(tmxSessionId);
            enrollmentCommandExecutor2.resultData.setOauthLinkStatus(OauthResult.OauthLinkStatus.ACCOUNT_CREATED);
        }
        return enrollmentCommand.getTransform().invoke(result);
    }
}
