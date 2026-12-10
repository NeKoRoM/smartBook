package ru.yoomoney.sdk.auth.email.confirm.commands;

import com.json.sdk.controller.InterfaceC14040f;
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
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/email/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/email/confirm/commands/EnrollmentConfirmEmailCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentConfirmEmailCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentConfirmEmailCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailCommandExecutor$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailCommandExecutor", m151441f = "EmailConfirmCommands.kt", m151442l = {92, 99}, m151443m = "execute")
    public static final class C26360a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentConfirmEmailCommandExecutor f188842a;

        /* JADX INFO: renamed from: b */
        public EnrollmentConfirmEmailCommand f188843b;

        /* JADX INFO: renamed from: c */
        public int f188844c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188845d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnrollmentConfirmEmailCommandExecutor<ACTION> f188846e;

        /* JADX INFO: renamed from: f */
        public int f188847f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26360a(EnrollmentConfirmEmailCommandExecutor<ACTION> enrollmentConfirmEmailCommandExecutor, Continuation<? super C26360a> continuation) {
            super(continuation);
            this.f188846e = enrollmentConfirmEmailCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188845d = obj;
            this.f188847f |= Integer.MIN_VALUE;
            return this.f188846e.execute((EnrollmentConfirmEmailCommand) null, (Continuation) this);
        }
    }

    public EnrollmentConfirmEmailCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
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
    @Override // ru.yoomoney.sdk.auth.email.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentConfirmEmailCommand<ACTION> enrollmentConfirmEmailCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26360a c26360a;
        EnrollmentConfirmEmailCommandExecutor<ACTION> enrollmentConfirmEmailCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentConfirmEmailResponse>, ACTION> transform;
        int i4;
        EnrollmentConfirmEmailCommandExecutor<ACTION> enrollmentConfirmEmailCommandExecutor2;
        EnrollmentConfirmEmailCommand<ACTION> enrollmentConfirmEmailCommand2;
        Object objValue;
        EnrollmentConfirmEmailErrorResponse enrollmentConfirmEmailErrorResponse;
        ProcessError error;
        Object objConfirmEmail;
        if (continuation instanceof C26360a) {
            c26360a = (C26360a) continuation;
            int i5 = c26360a.f188847f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26360a.f188847f = i5 - Integer.MIN_VALUE;
            } else {
                c26360a = new C26360a(this, continuation);
            }
        } else {
            c26360a = new C26360a(this, continuation);
        }
        Object obj = c26360a.f188845d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26360a.f188847f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentConfirmEmailCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentConfirmEmailCommandExecutor.enrollmentRepository;
                String processId = enrollmentConfirmEmailCommand.getProcessId();
                EnrollmentConfirmEmailRequest enrollmentConfirmEmailRequest = new EnrollmentConfirmEmailRequest(enrollmentConfirmEmailCommand.getCode());
                c26360a.f188842a = enrollmentConfirmEmailCommandExecutor;
                c26360a.f188843b = enrollmentConfirmEmailCommand;
                c26360a.f188844c = i3;
                c26360a.f188847f = 1;
                objConfirmEmail = enrollmentRepository.confirmEmail(processId, enrollmentConfirmEmailRequest, c26360a);
                if (objConfirmEmail == objF) {
                    return objF;
                }
                EnrollmentConfirmEmailCommandExecutor<ACTION> enrollmentConfirmEmailCommandExecutor3 = enrollmentConfirmEmailCommandExecutor;
                enrollmentConfirmEmailCommand2 = enrollmentConfirmEmailCommand;
                i4 = i3;
                obj = objConfirmEmail;
                enrollmentConfirmEmailCommandExecutor2 = enrollmentConfirmEmailCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentConfirmEmailErrorResponse) {
                    enrollmentConfirmEmailErrorResponse = (EnrollmentConfirmEmailErrorResponse) objValue;
                } else {
                    enrollmentConfirmEmailErrorResponse = null;
                }
                if (enrollmentConfirmEmailErrorResponse != null) {
                    error = enrollmentConfirmEmailErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = enrollmentConfirmEmailCommand2.getTransform();
            } else {
                transform = enrollmentConfirmEmailCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26360a.f188844c;
            enrollmentConfirmEmailCommand2 = c26360a.f188843b;
            enrollmentConfirmEmailCommandExecutor2 = c26360a.f188842a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentConfirmEmailErrorResponse) {
                enrollmentConfirmEmailErrorResponse = (EnrollmentConfirmEmailErrorResponse) objValue;
            } else {
                enrollmentConfirmEmailErrorResponse = null;
            }
            if (enrollmentConfirmEmailErrorResponse != null) {
                error = enrollmentConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = enrollmentConfirmEmailCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26360a.f188842a = enrollmentConfirmEmailCommandExecutor2;
                c26360a.f188843b = enrollmentConfirmEmailCommand2;
                c26360a.f188844c = i4;
                c26360a.f188847f = 2;
                if (DelayKt.m158438b(iIntValue, c26360a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26360a.f188844c;
        enrollmentConfirmEmailCommand2 = c26360a.f188843b;
        enrollmentConfirmEmailCommandExecutor2 = c26360a.f188842a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        enrollmentConfirmEmailCommand = enrollmentConfirmEmailCommand2;
        enrollmentConfirmEmailCommandExecutor = enrollmentConfirmEmailCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentConfirmEmailCommandExecutor.enrollmentRepository;
            String processId2 = enrollmentConfirmEmailCommand.getProcessId();
            EnrollmentConfirmEmailRequest enrollmentConfirmEmailRequest2 = new EnrollmentConfirmEmailRequest(enrollmentConfirmEmailCommand.getCode());
            c26360a.f188842a = enrollmentConfirmEmailCommandExecutor;
            c26360a.f188843b = enrollmentConfirmEmailCommand;
            c26360a.f188844c = i3;
            c26360a.f188847f = 1;
            objConfirmEmail = enrollmentRepository2.confirmEmail(processId2, enrollmentConfirmEmailRequest2, c26360a);
            if (objConfirmEmail == objF) {
                return objF;
            }
            EnrollmentConfirmEmailCommandExecutor<ACTION> enrollmentConfirmEmailCommandExecutor4 = enrollmentConfirmEmailCommandExecutor;
            enrollmentConfirmEmailCommand2 = enrollmentConfirmEmailCommand;
            i4 = i3;
            obj = objConfirmEmail;
            enrollmentConfirmEmailCommandExecutor2 = enrollmentConfirmEmailCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentConfirmEmailErrorResponse) {
                enrollmentConfirmEmailErrorResponse = (EnrollmentConfirmEmailErrorResponse) objValue;
            } else {
                enrollmentConfirmEmailErrorResponse = null;
            }
            if (enrollmentConfirmEmailErrorResponse != null) {
                error = enrollmentConfirmEmailErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = enrollmentConfirmEmailCommand2.getTransform();
        } else {
            transform = enrollmentConfirmEmailCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
