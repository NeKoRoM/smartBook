package ru.yoomoney.sdk.auth.phone.enter.commands;

import com.json.mediationsdk.utils.IronSourceConstants;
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
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/commands/EnrollmentSetPhoneCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/phone/enter/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/phone/enter/commands/EnrollmentSetPhoneCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/phone/enter/commands/EnrollmentSetPhoneCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentSetPhoneCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentSetPhoneCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.commands.EnrollmentSetPhoneCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.phone.enter.commands.EnrollmentSetPhoneCommandExecutor", m151441f = "PhoneEnterCommands.kt", m151442l = {45, IronSourceConstants.SET_USER_ID}, m151443m = "execute")
    public static final class C26724a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentSetPhoneCommandExecutor f189407a;

        /* JADX INFO: renamed from: b */
        public EnrollmentSetPhoneCommand f189408b;

        /* JADX INFO: renamed from: c */
        public EnrollmentSetPhoneRequest f189409c;

        /* JADX INFO: renamed from: d */
        public int f189410d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f189411e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ EnrollmentSetPhoneCommandExecutor<ACTION> f189412f;

        /* JADX INFO: renamed from: g */
        public int f189413g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26724a(EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor, Continuation<? super C26724a> continuation) {
            super(continuation);
            this.f189412f = enrollmentSetPhoneCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189411e = obj;
            this.f189413g |= Integer.MIN_VALUE;
            return this.f189412f.execute((EnrollmentSetPhoneCommand) null, (Continuation) this);
        }
    }

    public EnrollmentSetPhoneCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        this.enrollmentRepository = enrollmentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:13:0x0034). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.phone.enter.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentSetPhoneCommand<ACTION> enrollmentSetPhoneCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26724a c26724a;
        EnrollmentSetPhoneRequest enrollmentSetPhoneRequest;
        EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentSetPhoneResponse>, ACTION> transform;
        int i4;
        EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor2;
        EnrollmentSetPhoneCommand<ACTION> enrollmentSetPhoneCommand2;
        EnrollmentSetPhoneRequest enrollmentSetPhoneRequest2;
        Object objValue;
        EnrollmentSetPhoneErrorResponse enrollmentSetPhoneErrorResponse;
        ProcessError error;
        Object phone;
        if (continuation instanceof C26724a) {
            c26724a = (C26724a) continuation;
            int i5 = c26724a.f189413g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26724a.f189413g = i5 - Integer.MIN_VALUE;
            } else {
                c26724a = new C26724a(this, continuation);
            }
        } else {
            c26724a = new C26724a(this, continuation);
        }
        Object obj = c26724a.f189411e;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26724a.f189413g;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentSetPhoneRequest = new EnrollmentSetPhoneRequest(enrollmentSetPhoneCommand.getPhone(), enrollmentSetPhoneCommand.getSelectedCountry().getCountryCode());
            enrollmentSetPhoneCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentSetPhoneCommandExecutor.enrollmentRepository;
                String processId = enrollmentSetPhoneCommand.getProcessId();
                c26724a.f189407a = enrollmentSetPhoneCommandExecutor;
                c26724a.f189408b = enrollmentSetPhoneCommand;
                c26724a.f189409c = enrollmentSetPhoneRequest;
                c26724a.f189410d = i3;
                c26724a.f189413g = 1;
                phone = enrollmentRepository.setPhone(processId, enrollmentSetPhoneRequest, c26724a);
                if (phone == objF) {
                    return objF;
                }
                EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor3 = enrollmentSetPhoneCommandExecutor;
                enrollmentSetPhoneCommand2 = enrollmentSetPhoneCommand;
                i4 = i3;
                enrollmentSetPhoneRequest2 = enrollmentSetPhoneRequest;
                obj = phone;
                enrollmentSetPhoneCommandExecutor2 = enrollmentSetPhoneCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentSetPhoneErrorResponse) {
                    enrollmentSetPhoneErrorResponse = (EnrollmentSetPhoneErrorResponse) objValue;
                } else {
                    enrollmentSetPhoneErrorResponse = null;
                }
                if (enrollmentSetPhoneErrorResponse != null) {
                    error = enrollmentSetPhoneErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = enrollmentSetPhoneCommand2.getTransform();
            } else {
                transform = enrollmentSetPhoneCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26724a.f189410d;
            enrollmentSetPhoneRequest2 = c26724a.f189409c;
            enrollmentSetPhoneCommand2 = c26724a.f189408b;
            enrollmentSetPhoneCommandExecutor2 = c26724a.f189407a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSetPhoneErrorResponse) {
                enrollmentSetPhoneErrorResponse = (EnrollmentSetPhoneErrorResponse) objValue;
            } else {
                enrollmentSetPhoneErrorResponse = null;
            }
            if (enrollmentSetPhoneErrorResponse != null) {
                error = enrollmentSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = enrollmentSetPhoneCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26724a.f189407a = enrollmentSetPhoneCommandExecutor2;
                c26724a.f189408b = enrollmentSetPhoneCommand2;
                c26724a.f189409c = enrollmentSetPhoneRequest2;
                c26724a.f189410d = i4;
                c26724a.f189413g = 2;
                if (DelayKt.m158438b(iIntValue, c26724a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26724a.f189410d;
        enrollmentSetPhoneRequest2 = c26724a.f189409c;
        enrollmentSetPhoneCommand2 = c26724a.f189408b;
        enrollmentSetPhoneCommandExecutor2 = c26724a.f189407a;
        ResultKt.m150695b(obj);
        enrollmentSetPhoneRequest = enrollmentSetPhoneRequest2;
        i3 = i4 + 1;
        enrollmentSetPhoneCommand = enrollmentSetPhoneCommand2;
        enrollmentSetPhoneCommandExecutor = enrollmentSetPhoneCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentSetPhoneCommandExecutor.enrollmentRepository;
            String processId2 = enrollmentSetPhoneCommand.getProcessId();
            c26724a.f189407a = enrollmentSetPhoneCommandExecutor;
            c26724a.f189408b = enrollmentSetPhoneCommand;
            c26724a.f189409c = enrollmentSetPhoneRequest;
            c26724a.f189410d = i3;
            c26724a.f189413g = 1;
            phone = enrollmentRepository2.setPhone(processId2, enrollmentSetPhoneRequest, c26724a);
            if (phone == objF) {
                return objF;
            }
            EnrollmentSetPhoneCommandExecutor<ACTION> enrollmentSetPhoneCommandExecutor4 = enrollmentSetPhoneCommandExecutor;
            enrollmentSetPhoneCommand2 = enrollmentSetPhoneCommand;
            i4 = i3;
            enrollmentSetPhoneRequest2 = enrollmentSetPhoneRequest;
            obj = phone;
            enrollmentSetPhoneCommandExecutor2 = enrollmentSetPhoneCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSetPhoneErrorResponse) {
                enrollmentSetPhoneErrorResponse = (EnrollmentSetPhoneErrorResponse) objValue;
            } else {
                enrollmentSetPhoneErrorResponse = null;
            }
            if (enrollmentSetPhoneErrorResponse != null) {
                error = enrollmentSetPhoneErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = enrollmentSetPhoneCommand2.getTransform();
        } else {
            transform = enrollmentSetPhoneCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
