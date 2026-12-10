package ru.yoomoney.sdk.auth.finishing.success.commands;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.OauthResult;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationErrorResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.model.ErrorProcessingRequest;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/commands/EnrollmentAcquireAuthorizationCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/finishing/success/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/finishing/success/commands/EnrollmentAcquireAuthorizationCommand;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "config", "Lru/yoomoney/sdk/auth/Config;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;Lru/yoomoney/sdk/auth/Config;Lru/yoomoney/sdk/auth/ResultData;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/finishing/success/commands/EnrollmentAcquireAuthorizationCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentAcquireAuthorizationCommandExecutor<ACTION> implements CommandExecutor<ACTION, EnrollmentAcquireAuthorizationCommand<ACTION>> {

    @NotNull
    private final Config config;

    @NotNull
    private final EnrollmentRepository enrollmentRepository;

    @NotNull
    private final ResultData resultData;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.commands.EnrollmentAcquireAuthorizationCommandExecutor$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.finishing.success.commands.EnrollmentAcquireAuthorizationCommandExecutor", m151441f = "AuthFinishingSuccessCommands.kt", m151442l = {88, 92}, m151443m = "execute")
    public static final class C26460a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public EnrollmentAcquireAuthorizationCommandExecutor f188968a;

        /* JADX INFO: renamed from: b */
        public EnrollmentAcquireAuthorizationCommand f188969b;

        /* JADX INFO: renamed from: c */
        public int f188970c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f188971d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnrollmentAcquireAuthorizationCommandExecutor<ACTION> f188972e;

        /* JADX INFO: renamed from: f */
        public int f188973f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26460a(EnrollmentAcquireAuthorizationCommandExecutor<ACTION> enrollmentAcquireAuthorizationCommandExecutor, Continuation<? super C26460a> continuation) {
            super(continuation);
            this.f188972e = enrollmentAcquireAuthorizationCommandExecutor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188971d = obj;
            this.f188973f |= Integer.MIN_VALUE;
            return this.f188972e.execute((EnrollmentAcquireAuthorizationCommand) null, (Continuation) this);
        }
    }

    public EnrollmentAcquireAuthorizationCommandExecutor(@NotNull EnrollmentRepository enrollmentRepository, @NotNull Config config, @NotNull ResultData resultData) {
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(resultData, "resultData");
        this.enrollmentRepository = enrollmentRepository;
        this.config = config;
        this.resultData = resultData;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009f -> B:40:0x00a2). Please report as a decompilation issue!!! */
    @Override // ru.yoomoney.sdk.auth.finishing.success.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull EnrollmentAcquireAuthorizationCommand<ACTION> enrollmentAcquireAuthorizationCommand, @NotNull Continuation<? super ACTION> continuation) {
        C26460a c26460a;
        EnrollmentAcquireAuthorizationCommandExecutor<ACTION> enrollmentAcquireAuthorizationCommandExecutor;
        int i3;
        Result fail;
        Function1<Result<? extends EnrollmentAcquireAuthorizationResponse>, ACTION> transform;
        int i4;
        EnrollmentAcquireAuthorizationCommandExecutor<ACTION> enrollmentAcquireAuthorizationCommandExecutor2;
        EnrollmentAcquireAuthorizationCommand<ACTION> enrollmentAcquireAuthorizationCommand2;
        Object objValue;
        EnrollmentAcquireAuthorizationErrorResponse enrollmentAcquireAuthorizationErrorResponse;
        ProcessError error;
        Object objAcquireAuthorization;
        if (continuation instanceof C26460a) {
            c26460a = (C26460a) continuation;
            int i5 = c26460a.f188973f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c26460a.f188973f = i5 - Integer.MIN_VALUE;
            } else {
                c26460a = new C26460a(this, continuation);
            }
        } else {
            c26460a = new C26460a(this, continuation);
        }
        Object obj = c26460a.f188971d;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = c26460a.f188973f;
        if (i6 == 0) {
            ResultKt.m150695b(obj);
            enrollmentAcquireAuthorizationCommandExecutor = this;
            i3 = 1;
            if (i3 < 6) {
                EnrollmentRepository enrollmentRepository = enrollmentAcquireAuthorizationCommandExecutor.enrollmentRepository;
                String processId = enrollmentAcquireAuthorizationCommand.getProcessId();
                c26460a.f188968a = enrollmentAcquireAuthorizationCommandExecutor;
                c26460a.f188969b = enrollmentAcquireAuthorizationCommand;
                c26460a.f188970c = i3;
                c26460a.f188973f = 1;
                objAcquireAuthorization = enrollmentRepository.acquireAuthorization(processId, c26460a);
                if (objAcquireAuthorization == objF) {
                    return objF;
                }
                EnrollmentAcquireAuthorizationCommandExecutor<ACTION> enrollmentAcquireAuthorizationCommandExecutor3 = enrollmentAcquireAuthorizationCommandExecutor;
                enrollmentAcquireAuthorizationCommand2 = enrollmentAcquireAuthorizationCommand;
                i4 = i3;
                obj = objAcquireAuthorization;
                enrollmentAcquireAuthorizationCommandExecutor2 = enrollmentAcquireAuthorizationCommandExecutor3;
                fail = (Result) obj;
                objValue = fail.value();
                if (objValue instanceof EnrollmentAcquireAuthorizationErrorResponse) {
                    enrollmentAcquireAuthorizationErrorResponse = (EnrollmentAcquireAuthorizationErrorResponse) objValue;
                } else {
                    enrollmentAcquireAuthorizationErrorResponse = null;
                }
                if (enrollmentAcquireAuthorizationErrorResponse != null) {
                    error = enrollmentAcquireAuthorizationErrorResponse.getError();
                } else {
                    error = null;
                }
                if (error instanceof ErrorProcessingRequest) {
                }
                enrollmentAcquireAuthorizationCommandExecutor2.resultData.setIdentificationAccessible(Boxing.m151433a(!enrollmentAcquireAuthorizationCommandExecutor2.config.getIdentificationAccessible() && enrollmentAcquireAuthorizationCommandExecutor2.config.getProcessType() == Config.ProcessType.LOGIN_SBER && enrollmentAcquireAuthorizationCommandExecutor2.resultData.getOauthLinkStatus() == OauthResult.OauthLinkStatus.ACCOUNT_CREATED));
                transform = enrollmentAcquireAuthorizationCommand2.getTransform();
            } else {
                transform = enrollmentAcquireAuthorizationCommand.getTransform();
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return transform.invoke(fail);
        }
        if (i6 == 1) {
            i4 = c26460a.f188970c;
            enrollmentAcquireAuthorizationCommand2 = c26460a.f188969b;
            enrollmentAcquireAuthorizationCommandExecutor2 = c26460a.f188968a;
            ResultKt.m150695b(obj);
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentAcquireAuthorizationErrorResponse) {
                enrollmentAcquireAuthorizationErrorResponse = (EnrollmentAcquireAuthorizationErrorResponse) objValue;
            } else {
                enrollmentAcquireAuthorizationErrorResponse = null;
            }
            if (enrollmentAcquireAuthorizationErrorResponse != null) {
                error = enrollmentAcquireAuthorizationErrorResponse.getError();
            } else {
                error = null;
            }
            if ((error instanceof ErrorProcessingRequest) || i4 >= 5) {
                enrollmentAcquireAuthorizationCommandExecutor2.resultData.setIdentificationAccessible(Boxing.m151433a(!enrollmentAcquireAuthorizationCommandExecutor2.config.getIdentificationAccessible() && enrollmentAcquireAuthorizationCommandExecutor2.config.getProcessType() == Config.ProcessType.LOGIN_SBER && enrollmentAcquireAuthorizationCommandExecutor2.resultData.getOauthLinkStatus() == OauthResult.OauthLinkStatus.ACCOUNT_CREATED));
                transform = enrollmentAcquireAuthorizationCommand2.getTransform();
            } else {
                Integer retryAfter = ((ErrorProcessingRequest) error).getRetryAfter();
                int iIntValue = retryAfter != null ? retryAfter.intValue() : 0;
                c26460a.f188968a = enrollmentAcquireAuthorizationCommandExecutor2;
                c26460a.f188969b = enrollmentAcquireAuthorizationCommand2;
                c26460a.f188970c = i4;
                c26460a.f188973f = 2;
                if (DelayKt.m158438b(iIntValue, c26460a) == objF) {
                    return objF;
                }
            }
            return transform.invoke(fail);
        }
        if (i6 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = c26460a.f188970c;
        enrollmentAcquireAuthorizationCommand2 = c26460a.f188969b;
        enrollmentAcquireAuthorizationCommandExecutor2 = c26460a.f188968a;
        ResultKt.m150695b(obj);
        i3 = i4 + 1;
        enrollmentAcquireAuthorizationCommand = enrollmentAcquireAuthorizationCommand2;
        enrollmentAcquireAuthorizationCommandExecutor = enrollmentAcquireAuthorizationCommandExecutor2;
        if (i3 < 6) {
            EnrollmentRepository enrollmentRepository2 = enrollmentAcquireAuthorizationCommandExecutor.enrollmentRepository;
            String processId2 = enrollmentAcquireAuthorizationCommand.getProcessId();
            c26460a.f188968a = enrollmentAcquireAuthorizationCommandExecutor;
            c26460a.f188969b = enrollmentAcquireAuthorizationCommand;
            c26460a.f188970c = i3;
            c26460a.f188973f = 1;
            objAcquireAuthorization = enrollmentRepository2.acquireAuthorization(processId2, c26460a);
            if (objAcquireAuthorization == objF) {
                return objF;
            }
            EnrollmentAcquireAuthorizationCommandExecutor<ACTION> enrollmentAcquireAuthorizationCommandExecutor4 = enrollmentAcquireAuthorizationCommandExecutor;
            enrollmentAcquireAuthorizationCommand2 = enrollmentAcquireAuthorizationCommand;
            i4 = i3;
            obj = objAcquireAuthorization;
            enrollmentAcquireAuthorizationCommandExecutor2 = enrollmentAcquireAuthorizationCommandExecutor4;
            fail = (Result) obj;
            objValue = fail.value();
            if (objValue instanceof EnrollmentAcquireAuthorizationErrorResponse) {
                enrollmentAcquireAuthorizationErrorResponse = (EnrollmentAcquireAuthorizationErrorResponse) objValue;
            } else {
                enrollmentAcquireAuthorizationErrorResponse = null;
            }
            if (enrollmentAcquireAuthorizationErrorResponse != null) {
                error = enrollmentAcquireAuthorizationErrorResponse.getError();
            } else {
                error = null;
            }
            if (error instanceof ErrorProcessingRequest) {
            }
            enrollmentAcquireAuthorizationCommandExecutor2.resultData.setIdentificationAccessible(Boxing.m151433a(!enrollmentAcquireAuthorizationCommandExecutor2.config.getIdentificationAccessible() && enrollmentAcquireAuthorizationCommandExecutor2.config.getProcessType() == Config.ProcessType.LOGIN_SBER && enrollmentAcquireAuthorizationCommandExecutor2.resultData.getOauthLinkStatus() == OauthResult.OauthLinkStatus.ACCOUNT_CREATED));
            transform = enrollmentAcquireAuthorizationCommand2.getTransform();
        } else {
            transform = enrollmentAcquireAuthorizationCommand.getTransform();
            fail = new Result.Fail(new TechnicalFailure(null, 1, null));
        }
        return transform.invoke(fail);
    }
}
