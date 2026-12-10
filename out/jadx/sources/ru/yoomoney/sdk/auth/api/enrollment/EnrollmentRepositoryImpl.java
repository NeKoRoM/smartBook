package ru.yoomoney.sdk.auth.api.enrollment;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneRequest;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSuggestAccountContinueResponse;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u000f\u001a\u00020\u001cH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J'\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J'\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020(H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)J\u001f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "api", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentApi;Lkotlin/jvm/functions/Function0;)V", "acquireAuthorization", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentAcquireAuthorizationResponse;", "enrollmentProcessId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmail", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmEmailResponse;", "request", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmEmailResendResponse;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentConfirmPhoneResendResponse;", "enrollment", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentResponse;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentRequest;", "(Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setEmail", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetEmailResponse;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPassword", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPasswordResponse;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPhone", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPhoneResponse;", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSetPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestAccount", "Lru/yoomoney/sdk/auth/api/enrollment/method/EnrollmentSuggestAccountContinueResponse;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EnrollmentRepositoryImpl implements EnrollmentRepository {

    @NotNull
    private final EnrollmentApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$acquireAuthorization$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {94}, m151443m = "invokeSuspend")
    public static final class C26212a extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentAcquireAuthorizationResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188505a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188507c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26212a(String str, Continuation<? super C26212a> continuation) {
            super(1, continuation);
            this.f188507c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26212a(this.f188507c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26212a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188505a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188507c;
                this.f188505a = 1;
                obj = enrollmentApi.acquireAuthorization(str, str2, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$b */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$confirmEmail$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {80}, m151443m = "invokeSuspend")
    public static final class C26213b extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188508a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188510c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentConfirmEmailRequest f188511d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26213b(String str, EnrollmentConfirmEmailRequest enrollmentConfirmEmailRequest, Continuation<? super C26213b> continuation) {
            super(1, continuation);
            this.f188510c = str;
            this.f188511d = enrollmentConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26213b(this.f188510c, this.f188511d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26213b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188508a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188510c;
                EnrollmentConfirmEmailRequest enrollmentConfirmEmailRequest = this.f188511d;
                this.f188508a = 1;
                obj = enrollmentApi.confirmEmail(str, str2, enrollmentConfirmEmailRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$c */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$confirmEmailResend$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {87}, m151443m = "invokeSuspend")
    public static final class C26214c extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188512a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188514c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26214c(String str, Continuation<? super C26214c> continuation) {
            super(1, continuation);
            this.f188514c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26214c(this.f188514c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26214c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188512a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188514c;
                this.f188512a = 1;
                obj = enrollmentApi.confirmEmailResend(str, str2, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$d */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$confirmPhone$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {45}, m151443m = "invokeSuspend")
    public static final class C26215d extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188515a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188517c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentConfirmPhoneRequest f188518d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26215d(String str, EnrollmentConfirmPhoneRequest enrollmentConfirmPhoneRequest, Continuation<? super C26215d> continuation) {
            super(1, continuation);
            this.f188517c = str;
            this.f188518d = enrollmentConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26215d(this.f188517c, this.f188518d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26215d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188515a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188517c;
                EnrollmentConfirmPhoneRequest enrollmentConfirmPhoneRequest = this.f188518d;
                this.f188515a = 1;
                obj = enrollmentApi.confirmPhone(str, str2, enrollmentConfirmPhoneRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$e */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$confirmPhoneResend$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    public static final class C26216e extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188519a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188521c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26216e(String str, Continuation<? super C26216e> continuation) {
            super(1, continuation);
            this.f188521c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26216e(this.f188521c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26216e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188519a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188521c;
                this.f188519a = 1;
                obj = enrollmentApi.confirmPhoneResend(str, str2, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$f */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$enrollment$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26217f extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188522a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnrollmentRequest f188524c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26217f(EnrollmentRequest enrollmentRequest, Continuation<? super C26217f> continuation) {
            super(1, continuation);
            this.f188524c = enrollmentRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26217f(this.f188524c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26217f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188522a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                EnrollmentRequest enrollmentRequest = this.f188524c;
                this.f188522a = 1;
                obj = enrollmentApi.enrollment(str, enrollmentRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$g */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$setEmail$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "invokeSuspend")
    public static final class C26218g extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentSetEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188525a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188527c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentSetEmailRequest f188528d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26218g(String str, EnrollmentSetEmailRequest enrollmentSetEmailRequest, Continuation<? super C26218g> continuation) {
            super(1, continuation);
            this.f188527c = str;
            this.f188528d = enrollmentSetEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26218g(this.f188527c, this.f188528d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26218g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188525a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188527c;
                EnrollmentSetEmailRequest enrollmentSetEmailRequest = this.f188528d;
                this.f188525a = 1;
                obj = enrollmentApi.setEmail(str, str2, enrollmentSetEmailRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$h */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$setPassword$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {59}, m151443m = "invokeSuspend")
    public static final class C26219h extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentSetPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188529a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188531c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentSetPasswordRequest f188532d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26219h(String str, EnrollmentSetPasswordRequest enrollmentSetPasswordRequest, Continuation<? super C26219h> continuation) {
            super(1, continuation);
            this.f188531c = str;
            this.f188532d = enrollmentSetPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26219h(this.f188531c, this.f188532d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26219h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188529a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188531c;
                EnrollmentSetPasswordRequest enrollmentSetPasswordRequest = this.f188532d;
                this.f188529a = 1;
                obj = enrollmentApi.setPassword(str, str2, enrollmentSetPasswordRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$i */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$setPhone$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
    public static final class C26220i extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentSetPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188533a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188535c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnrollmentSetPhoneRequest f188536d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26220i(String str, EnrollmentSetPhoneRequest enrollmentSetPhoneRequest, Continuation<? super C26220i> continuation) {
            super(1, continuation);
            this.f188535c = str;
            this.f188536d = enrollmentSetPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26220i(this.f188535c, this.f188536d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26220i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188533a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188535c;
                EnrollmentSetPhoneRequest enrollmentSetPhoneRequest = this.f188536d;
                this.f188533a = 1;
                obj = enrollmentApi.setPhone(str, str2, enrollmentSetPhoneRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$j */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepositoryImpl$suggestAccount$2", m151441f = "EnrollmentRepositoryImpl.kt", m151442l = {66}, m151443m = "invokeSuspend")
    public static final class C26221j extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnrollmentSuggestAccountContinueResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188537a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188539c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26221j(String str, Continuation<? super C26221j> continuation) {
            super(1, continuation);
            this.f188539c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EnrollmentRepositoryImpl.this.new C26221j(this.f188539c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26221j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188537a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EnrollmentApi enrollmentApi = EnrollmentRepositoryImpl.this.api;
                String str = (String) EnrollmentRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188539c;
                this.f188537a = 1;
                obj = enrollmentApi.suggestAccountContinue(str, str2, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return ApiExtentionsKt.parseResponse((Response) obj);
        }
    }

    public EnrollmentRepositoryImpl(@NotNull EnrollmentApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object acquireAuthorization(@NotNull String str, @NotNull Continuation<? super Result<? extends EnrollmentAcquireAuthorizationResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26212a(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull EnrollmentConfirmEmailRequest enrollmentConfirmEmailRequest, @NotNull Continuation<? super Result<? extends EnrollmentConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26213b(str, enrollmentConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends EnrollmentConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26214c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull EnrollmentConfirmPhoneRequest enrollmentConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends EnrollmentConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26215d(str, enrollmentConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends EnrollmentConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26216e(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object enrollment(@NotNull EnrollmentRequest enrollmentRequest, @NotNull Continuation<? super Result<EnrollmentResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26217f(enrollmentRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object setEmail(@NotNull String str, @NotNull EnrollmentSetEmailRequest enrollmentSetEmailRequest, @NotNull Continuation<? super Result<? extends EnrollmentSetEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26218g(str, enrollmentSetEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object setPassword(@NotNull String str, @NotNull EnrollmentSetPasswordRequest enrollmentSetPasswordRequest, @NotNull Continuation<? super Result<? extends EnrollmentSetPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26219h(str, enrollmentSetPasswordRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object setPhone(@NotNull String str, @NotNull EnrollmentSetPhoneRequest enrollmentSetPhoneRequest, @NotNull Continuation<? super Result<? extends EnrollmentSetPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26220i(str, enrollmentSetPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository
    @Nullable
    public Object suggestAccount(@NotNull String str, @NotNull Continuation<? super Result<? extends EnrollmentSuggestAccountContinueResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26221j(str, null), continuation);
    }
}
