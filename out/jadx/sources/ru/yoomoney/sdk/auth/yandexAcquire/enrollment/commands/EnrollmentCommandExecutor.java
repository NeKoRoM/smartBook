package ru.yoomoney.sdk.auth.yandexAcquire.enrollment.commands;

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
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentIdentifierRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/commands/EnrollmentCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/commands/EnrollmentCommand;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "(Lru/yoomoney/sdk/auth/api/Origin;Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;Lru/yoomoney/sdk/yooprofiler/YooProfiler;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/yandexAcquire/enrollment/commands/EnrollmentCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    @NotNull
    private final Origin origin;

    @NotNull
    private final YooProfiler profiler;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.enrollment.commands.EnrollmentCommandExecutor$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.yandexAcquire.enrollment.commands.EnrollmentCommandExecutor", m151441f = "YandexAcquireEnrollmentCommands.kt", m151442l = {26}, m151443m = "execute")
    public static final class C26893a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentCommandExecutor f189618a;

        /* JADX INFO: renamed from: b */
        public EnrollmentCommand f189619b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f189620c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentCommandExecutor<ACTION> f189621d;

        /* JADX INFO: renamed from: e */
        public int f189622e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26893a(EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor, Continuation<? super C26893a> continuation) {
            super(continuation);
            this.f189621d = enrollmentCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189620c = obj;
            this.f189622e |= Integer.MIN_VALUE;
            return this.f189621d.execute((EnrollmentCommand) null, (Continuation) this);
        }
    }

    public EnrollmentCommandExecutor(@NotNull Origin origin, @NotNull EnrollmentRepository enrollmentRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(origin, "origin");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(profiler, "profiler");
        this.origin = origin;
        this.enrollmentRepository = enrollmentRepository;
        this.profiler = profiler;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.auth.yandexAcquire.enrollment.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentCommand<ACTION> enrollmentCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26893a c26893a;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor;
        Function1<Result<EnrollmentResponse>, ACTION> transform;
        if (continuation instanceof C26893a) {
            c26893a = (C26893a) continuation;
            int i3 = c26893a.f189622e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26893a.f189622e = i3 - Integer.MIN_VALUE;
            } else {
                c26893a = new C26893a(this, continuation);
            }
        } else {
            c26893a = new C26893a(this, continuation);
        }
        Object objEnrollment = c26893a.f189620c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26893a.f189622e;
        if (i4 == 0) {
            ResultKt.m150695b(objEnrollment);
            EnrollmentRepository enrollmentRepository = this.enrollmentRepository;
            EnrollmentIdentifierRequest enrollmentIdentifierRequest = new EnrollmentIdentifierRequest(this.origin);
            c26893a.f189618a = this;
            c26893a.f189619b = enrollmentCommand;
            c26893a.f189622e = 1;
            objEnrollment = enrollmentRepository.enrollment(enrollmentIdentifierRequest, c26893a);
            if (objEnrollment == objF) {
                return objF;
            }
            enrollmentCommandExecutor = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enrollmentCommand = c26893a.f189619b;
            enrollmentCommandExecutor = c26893a.f189618a;
            ResultKt.m150695b(objEnrollment);
        }
        Object objCopy = (Result) objEnrollment;
        if (objCopy instanceof Result.Success) {
            Result.Success success = (Result.Success) objCopy;
            String tmxSessionId = ((EnrollmentResponse) success.getValue()).getTmxSessionId();
            if (tmxSessionId != null) {
                YooProfiler.Result resultProfileWithSessionId$default = YooProfiler.DefaultImpls.profileWithSessionId$default(enrollmentCommandExecutor.profiler, tmxSessionId, ProfileEventType.REGISTRATION, null, null, 12, null);
                if (resultProfileWithSessionId$default instanceof YooProfiler.Result.Success) {
                    tmxSessionId = ((YooProfiler.Result.Success) resultProfileWithSessionId$default).getSessionId();
                } else if (!(resultProfileWithSessionId$default instanceof YooProfiler.Result.Fail)) {
                    throw new NoWhenBranchMatchedException();
                }
                transform = enrollmentCommand.getTransform();
                objCopy = success.copy(EnrollmentResponse.copy$default((EnrollmentResponse) success.getValue(), null, tmxSessionId, 1, null));
            } else {
                transform = enrollmentCommand.getTransform();
            }
        } else {
            transform = enrollmentCommand.getTransform();
        }
        return transform.invoke(objCopy);
    }
}
