package ru.yoomoney.sdk.auth.email.enter.commands;

import com.json.sdk.controller.InterfaceC14040f;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/commands/EnrollmentSetEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/enter/commands/EnrollmentSetEmailCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/enter/commands/EnrollmentSetEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentSetEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentSetEmailCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.commands.EnrollmentSetEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.enter.commands.EnrollmentSetEmailCommandExecutor", m151441f = "EmailEnterCommands.kt", m151442l = {C24020c9.f164484K, 45}, m151443m = "execute")
    public static final class C26400a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentSetEmailCommandExecutor f188912a;

        /* JADX INFO: renamed from: b */
        public EnrollmentSetEmailCommand f188913b;

        /* JADX INFO: renamed from: c */
        public int f188914c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188915d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnrollmentSetEmailCommandExecutor<ACTION> f188916e;

        /* JADX INFO: renamed from: f */
        public int f188917f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26400a(EnrollmentSetEmailCommandExecutor<ACTION> enrollmentSetEmailCommandExecutor, Continuation<? super C26400a> continuation) {
            super(continuation);
            this.f188916e = enrollmentSetEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188915d = obj;
            this.f188917f |= Integer.MIN_VALUE;
            return this.f188916e.execute((EnrollmentSetEmailCommand) null, (Continuation) this);
        }
    }

    public EnrollmentSetEmailCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        this.enrollmentRepository = enrollmentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:41:0x00ac). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.email.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentSetEmailCommand<ACTION> enrollmentSetEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26400a c26400a;
        EnrollmentSetEmailCommandExecutor<ACTION> enrollmentSetEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentSetEmailResponse>, ACTION> transform;
        int i4;
        EnrollmentSetEmailCommandExecutor<ACTION> enrollmentSetEmailCommandExecutor2;
        EnrollmentSetEmailCommand<ACTION> enrollmentSetEmailCommand2;
        Object objValue;
        EnrollmentSetEmailErrorResponse enrollmentSetEmailErrorResponse;
        ProcessError error;
        Object email;
        if (continuation instanceof C26400a) {
            c26400a = (C26400a) continuation;
            int i5 = c26400a.f188917f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26400a.f188917f = i5 - Integer.MIN_VALUE;
            } else {
                c26400a = new C26400a(this, continuation);
            }
        } else {
            c26400a = new C26400a(this, continuation);
        }
        Object obj = c26400a.f188915d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26400a.f188917f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentSetEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentSetEmailCommandExecutor.enrollmentRepository;
                String processId = enrollmentSetEmailCommand.getProcessId();
                EnrollmentSetEmailRequest enrollmentSetEmailRequest = new EnrollmentSetEmailRequest(enrollmentSetEmailCommand.getValue());
                c26400a.f188912a = enrollmentSetEmailCommandExecutor;
                c26400a.f188913b = enrollmentSetEmailCommand;
                c26400a.f188914c = i3;
                c26400a.f188917f = 1;
                email = enrollmentRepository.setEmail(processId, enrollmentSetEmailRequest, c26400a);
                if (email == objF) {
                    return objF;
                }
                EnrollmentSetEmailCommandExecutor<ACTION> enrollmentSetEmailCommandExecutor3 = enrollmentSetEmailCommandExecutor;
                enrollmentSetEmailCommand2 = enrollmentSetEmailCommand;
                i4 = i3;
                obj = email;
                enrollmentSetEmailCommandExecutor2 = enrollmentSetEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentSetEmailErrorResponse) {
                    enrollmentSetEmailErrorResponse = (EnrollmentSetEmailErrorResponse) objValue;
                } else {
                    enrollmentSetEmailErrorResponse = null;
                }
                if (enrollmentSetEmailErrorResponse != null) {
                    error = enrollmentSetEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = enrollmentSetEmailCommand2.getTransform();
            } else {
                transform = enrollmentSetEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26400a.f188914c;
            enrollmentSetEmailCommand2 = c26400a.f188913b;
            enrollmentSetEmailCommandExecutor2 = c26400a.f188912a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSetEmailErrorResponse) {
                enrollmentSetEmailErrorResponse = (EnrollmentSetEmailErrorResponse) objValue;
            } else {
                enrollmentSetEmailErrorResponse = null;
            }
            if (enrollmentSetEmailErrorResponse != null) {
                error = enrollmentSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = enrollmentSetEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26400a.f188912a = enrollmentSetEmailCommandExecutor2;
                c26400a.f188913b = enrollmentSetEmailCommand2;
                c26400a.f188914c = i4;
                c26400a.f188917f = 2;
                if (DelayKt.m158438b(iIntValue, c26400a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26400a.f188914c;
        enrollmentSetEmailCommand2 = c26400a.f188913b;
        enrollmentSetEmailCommandExecutor2 = c26400a.f188912a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        enrollmentSetEmailCommand = enrollmentSetEmailCommand2;
        enrollmentSetEmailCommandExecutor = enrollmentSetEmailCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentSetEmailCommandExecutor.enrollmentRepository;
            String processId2 = enrollmentSetEmailCommand.getProcessId();
            EnrollmentSetEmailRequest enrollmentSetEmailRequest2 = new EnrollmentSetEmailRequest(enrollmentSetEmailCommand.getValue());
            c26400a.f188912a = enrollmentSetEmailCommandExecutor;
            c26400a.f188913b = enrollmentSetEmailCommand;
            c26400a.f188914c = i3;
            c26400a.f188917f = 1;
            email = enrollmentRepository2.setEmail(processId2, enrollmentSetEmailRequest2, c26400a);
            if (email == objF) {
                return objF;
            }
            EnrollmentSetEmailCommandExecutor<ACTION> enrollmentSetEmailCommandExecutor4 = enrollmentSetEmailCommandExecutor;
            enrollmentSetEmailCommand2 = enrollmentSetEmailCommand;
            i4 = i3;
            obj = email;
            enrollmentSetEmailCommandExecutor2 = enrollmentSetEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSetEmailErrorResponse) {
                enrollmentSetEmailErrorResponse = (EnrollmentSetEmailErrorResponse) objValue;
            } else {
                enrollmentSetEmailErrorResponse = null;
            }
            if (enrollmentSetEmailErrorResponse != null) {
                error = enrollmentSetEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = enrollmentSetEmailCommand2.getTransform();
        } else {
            transform = enrollmentSetEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
