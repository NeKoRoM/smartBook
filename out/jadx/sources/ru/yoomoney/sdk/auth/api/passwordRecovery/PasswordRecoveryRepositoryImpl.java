package ru.yoomoney.sdk.auth.api.passwordRecovery;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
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
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryChooseAccountRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryChooseAccountResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryEnterPhoneRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryEnterPhoneResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordRequest;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordResponse;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J'\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\t2\u0006\u0010\f\u001a\u00020\"H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J'\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "api", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryApi;Lkotlin/jvm/functions/Function0;)V", "chooseAccount", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryChooseAccountResponse;", "passwordRecoveryProcessId", "request", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryChooseAccountRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryChooseAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmail", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmEmailResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmEmailResendResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryConfirmPhoneResendResponse;", "enterPhone", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryEnterPhoneResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryEnterPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryEnterPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "passwordRecovery", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryRequest;", "(Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPassword", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoverySetPasswordResponse;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoverySetPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoverySetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordRecoveryRepositoryImpl implements PasswordRecoveryRepository {

    @NotNull
    private final PasswordRecoveryApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$chooseAccount$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
    public static final class C26286a extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryChooseAccountResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188695a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188697c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoveryChooseAccountRequest f188698d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26286a(String str, PasswordRecoveryChooseAccountRequest passwordRecoveryChooseAccountRequest, Continuation<? super C26286a> continuation) {
            super(1, continuation);
            this.f188697c = str;
            this.f188698d = passwordRecoveryChooseAccountRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26286a(this.f188697c, this.f188698d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26286a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188695a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188697c;
                PasswordRecoveryChooseAccountRequest passwordRecoveryChooseAccountRequest = this.f188698d;
                this.f188695a = 1;
                obj = passwordRecoveryApi.chooseAccount(str, str2, passwordRecoveryChooseAccountRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$confirmEmail$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {68}, m151443m = "invokeSuspend")
    public static final class C26287b extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188699a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188701c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoveryConfirmEmailRequest f188702d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26287b(String str, PasswordRecoveryConfirmEmailRequest passwordRecoveryConfirmEmailRequest, Continuation<? super C26287b> continuation) {
            super(1, continuation);
            this.f188701c = str;
            this.f188702d = passwordRecoveryConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26287b(this.f188701c, this.f188702d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26287b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188699a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188701c;
                PasswordRecoveryConfirmEmailRequest passwordRecoveryConfirmEmailRequest = this.f188702d;
                this.f188699a = 1;
                obj = passwordRecoveryApi.confirmEmail(str, str2, passwordRecoveryConfirmEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$c */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$confirmEmailResend$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {75}, m151443m = "invokeSuspend")
    public static final class C26288c extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188703a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188705c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26288c(String str, Continuation<? super C26288c> continuation) {
            super(1, continuation);
            this.f188705c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26288c(this.f188705c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26288c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188703a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188705c;
                this.f188703a = 1;
                obj = passwordRecoveryApi.confirmEmailResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$d */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$confirmPhone$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {45}, m151443m = "invokeSuspend")
    public static final class C26289d extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188706a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188708c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoveryConfirmPhoneRequest f188709d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26289d(String str, PasswordRecoveryConfirmPhoneRequest passwordRecoveryConfirmPhoneRequest, Continuation<? super C26289d> continuation) {
            super(1, continuation);
            this.f188708c = str;
            this.f188709d = passwordRecoveryConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26289d(this.f188708c, this.f188709d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26289d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188706a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188708c;
                PasswordRecoveryConfirmPhoneRequest passwordRecoveryConfirmPhoneRequest = this.f188709d;
                this.f188706a = 1;
                obj = passwordRecoveryApi.confirmPhone(str, str2, passwordRecoveryConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$e */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$confirmPhoneResend$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    public static final class C26290e extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188710a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188712c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26290e(String str, Continuation<? super C26290e> continuation) {
            super(1, continuation);
            this.f188712c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26290e(this.f188712c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26290e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188710a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188712c;
                this.f188710a = 1;
                obj = passwordRecoveryApi.confirmPhoneResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$f */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$enterPhone$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {37}, m151443m = "invokeSuspend")
    public static final class C26291f extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryEnterPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188713a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188715c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoveryEnterPhoneRequest f188716d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26291f(String str, PasswordRecoveryEnterPhoneRequest passwordRecoveryEnterPhoneRequest, Continuation<? super C26291f> continuation) {
            super(1, continuation);
            this.f188715c = str;
            this.f188716d = passwordRecoveryEnterPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26291f(this.f188715c, this.f188716d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26291f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188713a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188715c;
                PasswordRecoveryEnterPhoneRequest passwordRecoveryEnterPhoneRequest = this.f188716d;
                this.f188713a = 1;
                obj = passwordRecoveryApi.enterPhone(str, str2, passwordRecoveryEnterPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$g */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$passwordRecovery$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {29}, m151443m = "invokeSuspend")
    public static final class C26292g extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoveryResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188717a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PasswordRecoveryRequest f188719c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26292g(PasswordRecoveryRequest passwordRecoveryRequest, Continuation<? super C26292g> continuation) {
            super(1, continuation);
            this.f188719c = passwordRecoveryRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26292g(this.f188719c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26292g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188717a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                PasswordRecoveryRequest passwordRecoveryRequest = this.f188719c;
                this.f188717a = 1;
                obj = passwordRecoveryApi.passwordRecovery(str, passwordRecoveryRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$h */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepositoryImpl$setPassword$2", m151441f = "PasswordRecoveryRepositoryImpl.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
    public static final class C26293h extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordRecoverySetPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188720a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188722c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordRecoverySetPasswordRequest f188723d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26293h(String str, PasswordRecoverySetPasswordRequest passwordRecoverySetPasswordRequest, Continuation<? super C26293h> continuation) {
            super(1, continuation);
            this.f188722c = str;
            this.f188723d = passwordRecoverySetPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordRecoveryRepositoryImpl.this.new C26293h(this.f188722c, this.f188723d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26293h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188720a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordRecoveryApi passwordRecoveryApi = PasswordRecoveryRepositoryImpl.this.api;
                String str = (String) PasswordRecoveryRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188722c;
                PasswordRecoverySetPasswordRequest passwordRecoverySetPasswordRequest = this.f188723d;
                this.f188720a = 1;
                obj = passwordRecoveryApi.setPassword(str, str2, passwordRecoverySetPasswordRequest, this);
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

    public PasswordRecoveryRepositoryImpl(@NotNull PasswordRecoveryApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object chooseAccount(@NotNull String str, @NotNull PasswordRecoveryChooseAccountRequest passwordRecoveryChooseAccountRequest, @NotNull Continuation<? super Result<PasswordRecoveryChooseAccountResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26286a(str, passwordRecoveryChooseAccountRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull PasswordRecoveryConfirmEmailRequest passwordRecoveryConfirmEmailRequest, @NotNull Continuation<? super Result<? extends PasswordRecoveryConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26287b(str, passwordRecoveryConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordRecoveryConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26288c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull PasswordRecoveryConfirmPhoneRequest passwordRecoveryConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends PasswordRecoveryConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26289d(str, passwordRecoveryConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordRecoveryConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26290e(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object enterPhone(@NotNull String str, @NotNull PasswordRecoveryEnterPhoneRequest passwordRecoveryEnterPhoneRequest, @NotNull Continuation<? super Result<? extends PasswordRecoveryEnterPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26291f(str, passwordRecoveryEnterPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object passwordRecovery(@NotNull PasswordRecoveryRequest passwordRecoveryRequest, @NotNull Continuation<? super Result<? extends PasswordRecoveryResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26292g(passwordRecoveryRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository
    @Nullable
    public Object setPassword(@NotNull String str, @NotNull PasswordRecoverySetPasswordRequest passwordRecoverySetPasswordRequest, @NotNull Continuation<? super Result<? extends PasswordRecoverySetPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26293h(str, passwordRecoverySetPasswordRequest, null), continuation);
    }
}
