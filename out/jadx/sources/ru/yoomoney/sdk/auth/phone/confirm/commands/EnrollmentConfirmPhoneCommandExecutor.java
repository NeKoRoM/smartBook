package ru.yoomoney.sdk.auth.phone.confirm.commands;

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
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/commands/EnrollmentConfirmPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/confirm/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/confirm/commands/EnrollmentConfirmPhoneCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/confirm/commands/EnrollmentConfirmPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentConfirmPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentConfirmPhoneCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneCommandExecutor", m151441f = "PhoneConfirmCommands.kt", m151442l = {113, 120}, m151443m = "execute")
    public static final class C26673a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentConfirmPhoneCommandExecutor f189331a;

        /* JADX INFO: renamed from: b */
        public EnrollmentConfirmPhoneCommand f189332b;

        /* JADX INFO: renamed from: c */
        public int f189333c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f189334d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnrollmentConfirmPhoneCommandExecutor<ACTION> f189335e;

        /* JADX INFO: renamed from: f */
        public int f189336f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26673a(EnrollmentConfirmPhoneCommandExecutor<ACTION> enrollmentConfirmPhoneCommandExecutor, Continuation<? super C26673a> continuation) {
            super(continuation);
            this.f189335e = enrollmentConfirmPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189334d = obj;
            this.f189336f |= Integer.MIN_VALUE;
            return this.f189335e.execute((EnrollmentConfirmPhoneCommand) null, (Continuation) this);
        }
    }

    public EnrollmentConfirmPhoneCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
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
    @Override // ru.yoomoney.sdk.auth.phone.confirm.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentConfirmPhoneCommand<ACTION> enrollmentConfirmPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26673a c26673a;
        EnrollmentConfirmPhoneCommandExecutor<ACTION> enrollmentConfirmPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentConfirmPhoneResponse>, ACTION> transform;
        int i4;
        EnrollmentConfirmPhoneCommandExecutor<ACTION> enrollmentConfirmPhoneCommandExecutor2;
        EnrollmentConfirmPhoneCommand<ACTION> enrollmentConfirmPhoneCommand2;
        Object objValue;
        EnrollmentConfirmPhoneErrorResponse enrollmentConfirmPhoneErrorResponse;
        ProcessError error;
        Object objConfirmPhone;
        if (continuation instanceof C26673a) {
            c26673a = (C26673a) continuation;
            int i5 = c26673a.f189336f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26673a.f189336f = i5 - Integer.MIN_VALUE;
            } else {
                c26673a = new C26673a(this, continuation);
            }
        } else {
            c26673a = new C26673a(this, continuation);
        }
        Object obj = c26673a.f189334d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26673a.f189336f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentConfirmPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentConfirmPhoneCommandExecutor.enrollmentRepository;
                String processId = enrollmentConfirmPhoneCommand.getProcessId();
                EnrollmentConfirmPhoneRequest enrollmentConfirmPhoneRequest = new EnrollmentConfirmPhoneRequest(enrollmentConfirmPhoneCommand.getCode());
                c26673a.f189331a = enrollmentConfirmPhoneCommandExecutor;
                c26673a.f189332b = enrollmentConfirmPhoneCommand;
                c26673a.f189333c = i3;
                c26673a.f189336f = 1;
                objConfirmPhone = enrollmentRepository.confirmPhone(processId, enrollmentConfirmPhoneRequest, c26673a);
                if (objConfirmPhone == objF) {
                    return objF;
                }
                EnrollmentConfirmPhoneCommandExecutor<ACTION> enrollmentConfirmPhoneCommandExecutor3 = enrollmentConfirmPhoneCommandExecutor;
                enrollmentConfirmPhoneCommand2 = enrollmentConfirmPhoneCommand;
                i4 = i3;
                obj = objConfirmPhone;
                enrollmentConfirmPhoneCommandExecutor2 = enrollmentConfirmPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentConfirmPhoneErrorResponse) {
                    enrollmentConfirmPhoneErrorResponse = (EnrollmentConfirmPhoneErrorResponse) objValue;
                } else {
                    enrollmentConfirmPhoneErrorResponse = null;
                }
                if (enrollmentConfirmPhoneErrorResponse != null) {
                    error = enrollmentConfirmPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = enrollmentConfirmPhoneCommand2.getTransform();
            } else {
                transform = enrollmentConfirmPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26673a.f189333c;
            enrollmentConfirmPhoneCommand2 = c26673a.f189332b;
            enrollmentConfirmPhoneCommandExecutor2 = c26673a.f189331a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentConfirmPhoneErrorResponse) {
                enrollmentConfirmPhoneErrorResponse = (EnrollmentConfirmPhoneErrorResponse) objValue;
            } else {
                enrollmentConfirmPhoneErrorResponse = null;
            }
            if (enrollmentConfirmPhoneErrorResponse != null) {
                error = enrollmentConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = enrollmentConfirmPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26673a.f189331a = enrollmentConfirmPhoneCommandExecutor2;
                c26673a.f189332b = enrollmentConfirmPhoneCommand2;
                c26673a.f189333c = i4;
                c26673a.f189336f = 2;
                if (DelayKt.m158438b(iIntValue, c26673a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26673a.f189333c;
        enrollmentConfirmPhoneCommand2 = c26673a.f189332b;
        enrollmentConfirmPhoneCommandExecutor2 = c26673a.f189331a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        enrollmentConfirmPhoneCommand = enrollmentConfirmPhoneCommand2;
        enrollmentConfirmPhoneCommandExecutor = enrollmentConfirmPhoneCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentConfirmPhoneCommandExecutor.enrollmentRepository;
            String processId2 = enrollmentConfirmPhoneCommand.getProcessId();
            EnrollmentConfirmPhoneRequest enrollmentConfirmPhoneRequest2 = new EnrollmentConfirmPhoneRequest(enrollmentConfirmPhoneCommand.getCode());
            c26673a.f189331a = enrollmentConfirmPhoneCommandExecutor;
            c26673a.f189332b = enrollmentConfirmPhoneCommand;
            c26673a.f189333c = i3;
            c26673a.f189336f = 1;
            objConfirmPhone = enrollmentRepository2.confirmPhone(processId2, enrollmentConfirmPhoneRequest2, c26673a);
            if (objConfirmPhone == objF) {
                return objF;
            }
            EnrollmentConfirmPhoneCommandExecutor<ACTION> enrollmentConfirmPhoneCommandExecutor4 = enrollmentConfirmPhoneCommandExecutor;
            enrollmentConfirmPhoneCommand2 = enrollmentConfirmPhoneCommand;
            i4 = i3;
            obj = objConfirmPhone;
            enrollmentConfirmPhoneCommandExecutor2 = enrollmentConfirmPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentConfirmPhoneErrorResponse) {
                enrollmentConfirmPhoneErrorResponse = (EnrollmentConfirmPhoneErrorResponse) objValue;
            } else {
                enrollmentConfirmPhoneErrorResponse = null;
            }
            if (enrollmentConfirmPhoneErrorResponse != null) {
                error = enrollmentConfirmPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = enrollmentConfirmPhoneCommand2.getTransform();
        } else {
            transform = enrollmentConfirmPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
