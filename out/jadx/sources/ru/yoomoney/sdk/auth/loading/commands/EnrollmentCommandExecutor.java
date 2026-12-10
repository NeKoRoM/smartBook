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
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentIdentifierRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00028\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/loading/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "phoneIdentifier", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/PhoneIdentifier;Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.commands.EnrollmentCommandExecutor$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.loading.commands.EnrollmentCommandExecutor", m151441f = "AuthLoadingCommands.kt", m151442l = {63, 64}, m151443m = "execute")
    public static final class C26482a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentCommandExecutor f188999a;

        /* JADX INFO: renamed from: b */
        public EnrollmentCommand f189000b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189001c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentCommandExecutor<ACTION> f189002d;

        /* JADX INFO: renamed from: e */
        public int f189003e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26482a(EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor, Continuation<? super C26482a> continuation) {
            super(continuation);
            this.f189002d = enrollmentCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189001c = obj;
            this.f189003e |= Integer.MIN_VALUE;
            return this.f189002d.execute((EnrollmentCommand) null, (Continuation) this);
        }
    }

    public EnrollmentCommandExecutor(@NotNull Origin origin, @Nullable PhoneIdentifier phoneIdentifier, @NotNull EnrollmentRepository enrollmentRepository, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        this.origin = origin;
        this.phoneIdentifier = phoneIdentifier;
        this.enrollmentRepository = enrollmentRepository;
        this.serverTimeRepository = serverTimeRepository;
        this.profiler = profiler;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.loading.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentCommand<ACTION> enrollmentCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26482a c26482a;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor2;
        Result result;
        String tmxSessionId;
        YooProfiler.Result resultProfileWithSessionId$default;
        if (continuation instanceof C26482a) {
            c26482a = (C26482a) continuation;
            int i3 = c26482a.f189003e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26482a.f189003e = i3 - Integer.MIN_VALUE;
            } else {
                c26482a = new C26482a(this, continuation);
            }
        } else {
            c26482a = new C26482a(this, continuation);
        }
        Object objEnrollment = c26482a.f189001c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26482a.f189003e;
        if (i4 != 0) {
            if (i4 == 1) {
                enrollmentCommand = c26482a.f189000b;
                enrollmentCommandExecutor = c26482a.f188999a;
                ResultKt.m150695b(objEnrollment);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentCommand = c26482a.f189000b;
                enrollmentCommandExecutor2 = c26482a.f188999a;
                ResultKt.m150695b(objEnrollment);
            }
            result = (Result) objEnrollment;
            if ((result instanceof Result.Success) && (tmxSessionId = ((EnrollmentResponse) ((Result.Success) result).getValue()).getTmxSessionId()) != null) {
                resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(enrollmentCommandExecutor2.profiler, tmxSessionId, ProfileEventType.REGISTRATION, null, null, 12, null);
                ResultData resultData = enrollmentCommandExecutor2.resultData;
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                resultData.setTmxSessionId(tmxSessionId);
            }
            return enrollmentCommand.getTransform().invoke(new EnrollmentCommandResult(enrollmentCommandExecutor2.phoneIdentifier, result));
        }
        ResultKt.m150695b(objEnrollment);
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        c26482a.f188999a = this;
        c26482a.f189000b = enrollmentCommand;
        c26482a.f189003e = 1;
        if (serverTimeRepository.init(c26482a) == objF) {
            return objF;
        }
        enrollmentCommandExecutor = this;
        EnrollmentRepository enrollmentRepository = enrollmentCommandExecutor.enrollmentRepository;
        EnrollmentIdentifierRequest enrollmentIdentifierRequest = new EnrollmentIdentifierRequest(enrollmentCommandExecutor.origin);
        c26482a.f188999a = enrollmentCommandExecutor;
        c26482a.f189000b = enrollmentCommand;
        c26482a.f189003e = 2;
        objEnrollment = enrollmentRepository.enrollment(enrollmentIdentifierRequest, c26482a);
        if (objEnrollment == objF) {
            return objF;
        }
        enrollmentCommandExecutor2 = enrollmentCommandExecutor;
        result = (Result) objEnrollment;
        if (result instanceof Result.Success) {
            resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(enrollmentCommandExecutor2.profiler, tmxSessionId, ProfileEventType.REGISTRATION, null, null, 12, null);
            ResultData resultData2 = enrollmentCommandExecutor2.resultData;
            if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
            } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                throw new NoWhenBranchMatchedException();
            }
            resultData2.setTmxSessionId(tmxSessionId);
        }
        return enrollmentCommand.getTransform().invoke(new EnrollmentCommandResult(enrollmentCommandExecutor2.phoneIdentifier, result));
    }
}
