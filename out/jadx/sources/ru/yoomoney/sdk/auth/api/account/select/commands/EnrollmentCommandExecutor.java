package ru.yoomoney.sdk.auth.api.account.select.commands;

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
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSuggestAccountContinueErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSuggestAccountContinueResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/api/account/select/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentCommand;", "enrollmentApiRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/api/account/select/commands/EnrollmentCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentCommand<ACTION>> {

    @NotNull
    private final EnrollmentRepository enrollmentApiRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentCommandExecutor$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentCommandExecutor", m151441f = "SelectAccountCommands.kt", m151442l = {66, IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "execute")
    public static final class C26177a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentCommandExecutor f188314a;

        /* JADX INFO: renamed from: b */
        public EnrollmentCommand f188315b;

        /* JADX INFO: renamed from: c */
        public int f188316c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188317d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnrollmentCommandExecutor<ACTION> f188318e;

        /* JADX INFO: renamed from: f */
        public int f188319f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26177a(EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor, Continuation<? super C26177a> continuation) {
            super(continuation);
            this.f188318e = enrollmentCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188317d = obj;
            this.f188319f |= Integer.MIN_VALUE;
            return this.f188318e.execute((EnrollmentCommand) null, (Continuation) this);
        }
    }

    public EnrollmentCommandExecutor(@NotNull EnrollmentRepository enrollmentApiRepository) {
        Intrinsics.m151744j(enrollmentApiRepository, "enrollmentApiRepository");
        this.enrollmentApiRepository = enrollmentApiRepository;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:41:0x00a3). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.api.account.select.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentCommand<ACTION> enrollmentCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26177a c26177a;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentSuggestAccountContinueResponse>, ACTION> transform;
        int i4;
        EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor2;
        EnrollmentCommand<ACTION> enrollmentCommand2;
        Object objValue;
        EnrollmentSuggestAccountContinueErrorResponse enrollmentSuggestAccountContinueErrorResponse;
        ProcessError error;
        Object objSuggestAccount;
        if (continuation instanceof C26177a) {
            c26177a = (C26177a) continuation;
            int i5 = c26177a.f188319f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26177a.f188319f = i5 - Integer.MIN_VALUE;
            } else {
                c26177a = new C26177a(this, continuation);
            }
        } else {
            c26177a = new C26177a(this, continuation);
        }
        Object obj = c26177a.f188317d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26177a.f188319f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentCommandExecutor.enrollmentApiRepository;
                String enrollmentProcessId = enrollmentCommand.getEnrollmentProcessId();
                c26177a.f188314a = enrollmentCommandExecutor;
                c26177a.f188315b = enrollmentCommand;
                c26177a.f188316c = i3;
                c26177a.f188319f = 1;
                objSuggestAccount = enrollmentRepository.suggestAccount(enrollmentProcessId, c26177a);
                if (objSuggestAccount == objF) {
                    return objF;
                }
                EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor3 = enrollmentCommandExecutor;
                enrollmentCommand2 = enrollmentCommand;
                i4 = i3;
                obj = objSuggestAccount;
                enrollmentCommandExecutor2 = enrollmentCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentSuggestAccountContinueErrorResponse) {
                    enrollmentSuggestAccountContinueErrorResponse = (EnrollmentSuggestAccountContinueErrorResponse) objValue;
                } else {
                    enrollmentSuggestAccountContinueErrorResponse = null;
                }
                if (enrollmentSuggestAccountContinueErrorResponse != null) {
                    error = enrollmentSuggestAccountContinueErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                transform = enrollmentCommand2.getTransform();
            } else {
                transform = enrollmentCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26177a.f188316c;
            enrollmentCommand2 = c26177a.f188315b;
            enrollmentCommandExecutor2 = c26177a.f188314a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSuggestAccountContinueErrorResponse) {
                enrollmentSuggestAccountContinueErrorResponse = (EnrollmentSuggestAccountContinueErrorResponse) objValue;
            } else {
                enrollmentSuggestAccountContinueErrorResponse = null;
            }
            if (enrollmentSuggestAccountContinueErrorResponse != null) {
                error = enrollmentSuggestAccountContinueErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                transform = enrollmentCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26177a.f188314a = enrollmentCommandExecutor2;
                c26177a.f188315b = enrollmentCommand2;
                c26177a.f188316c = i4;
                c26177a.f188319f = 2;
                if (DelayKt.m158438b(iIntValue, c26177a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26177a.f188316c;
        enrollmentCommand2 = c26177a.f188315b;
        enrollmentCommandExecutor2 = c26177a.f188314a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        enrollmentCommand = enrollmentCommand2;
        enrollmentCommandExecutor = enrollmentCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentCommandExecutor.enrollmentApiRepository;
            String enrollmentProcessId2 = enrollmentCommand.getEnrollmentProcessId();
            c26177a.f188314a = enrollmentCommandExecutor;
            c26177a.f188315b = enrollmentCommand;
            c26177a.f188316c = i3;
            c26177a.f188319f = 1;
            objSuggestAccount = enrollmentRepository2.suggestAccount(enrollmentProcessId2, c26177a);
            if (objSuggestAccount == objF) {
                return objF;
            }
            EnrollmentCommandExecutor<ACTION> enrollmentCommandExecutor4 = enrollmentCommandExecutor;
            enrollmentCommand2 = enrollmentCommand;
            i4 = i3;
            obj = objSuggestAccount;
            enrollmentCommandExecutor2 = enrollmentCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentSuggestAccountContinueErrorResponse) {
                enrollmentSuggestAccountContinueErrorResponse = (EnrollmentSuggestAccountContinueErrorResponse) objValue;
            } else {
                enrollmentSuggestAccountContinueErrorResponse = null;
            }
            if (enrollmentSuggestAccountContinueErrorResponse != null) {
                error = enrollmentSuggestAccountContinueErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            transform = enrollmentCommand2.getTransform();
        } else {
            transform = enrollmentCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
