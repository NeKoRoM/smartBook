package ru.yoomoney.sdk.auth.api.login;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.protobuf.DescriptorProtos;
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
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterOauthCodeRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterPasswordRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginRequest;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020!H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"J'\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020%H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&J'\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u0010\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "api", "Lru/yoomoney/sdk/auth/api/login/LoginApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/login/LoginApi;Lkotlin/jvm/functions/Function0;)V", "acquireAuthorization", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/login/method/LoginAcquireAuthorizationResponse;", "loginProcessId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chooseAccount", "Lru/yoomoney/sdk/auth/api/login/method/LoginChooseAccountResponse;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "request", "Lru/yoomoney/sdk/auth/api/login/method/LoginChooseAccountRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginChooseAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmail", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmEmailResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmEmailResendResponse;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/login/method/LoginConfirmPhoneResendResponse;", "enterIdentifier", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterIdentifierResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterIdentifierRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginEnterIdentifierRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enterOauthCode", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginEnterOauthCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enterPassword", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterPasswordResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginEnterPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/login/method/LoginEnterPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppLovinEventTypes.USER_LOGGED_IN, "Lru/yoomoney/sdk/auth/api/login/method/LoginResponse;", "Lru/yoomoney/sdk/auth/api/login/method/LoginRequest;", "(Lru/yoomoney/sdk/auth/api/login/method/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginRepositoryImpl implements LoginRepository {

    @NotNull
    private final LoginApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$acquireAuthorization$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {92}, m151443m = "invokeSuspend")
    public static final class C26235a extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginAcquireAuthorizationResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188562a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188564c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26235a(String str, Continuation<? super C26235a> continuation) {
            super(1, continuation);
            this.f188564c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26235a(this.f188564c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26235a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188562a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188564c;
                this.f188562a = 1;
                obj = loginApi.acquireAuthorization(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$b */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$chooseAccount$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {79}, m151443m = "invokeSuspend")
    public static final class C26236b extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginChooseAccountResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188565a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188567c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginChooseAccountRequest f188568d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26236b(String str, LoginChooseAccountRequest loginChooseAccountRequest, Continuation<? super C26236b> continuation) {
            super(1, continuation);
            this.f188567c = str;
            this.f188568d = loginChooseAccountRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26236b(this.f188567c, this.f188568d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26236b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188565a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188567c;
                LoginChooseAccountRequest loginChooseAccountRequest = this.f188568d;
                this.f188565a = 1;
                obj = loginApi.chooseAccount(str, str2, loginChooseAccountRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$c */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$confirmEmail$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {66}, m151443m = "invokeSuspend")
    public static final class C26237c extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188569a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188571c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginConfirmEmailRequest f188572d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26237c(String str, LoginConfirmEmailRequest loginConfirmEmailRequest, Continuation<? super C26237c> continuation) {
            super(1, continuation);
            this.f188571c = str;
            this.f188572d = loginConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26237c(this.f188571c, this.f188572d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26237c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188569a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188571c;
                LoginConfirmEmailRequest loginConfirmEmailRequest = this.f188572d;
                this.f188569a = 1;
                obj = loginApi.confirmEmail(str, str2, loginConfirmEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$d */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$confirmEmailResend$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
    public static final class C26238d extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188573a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188575c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26238d(String str, Continuation<? super C26238d> continuation) {
            super(1, continuation);
            this.f188575c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26238d(this.f188575c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26238d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188573a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188575c;
                this.f188573a = 1;
                obj = loginApi.confirmEmailResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$e */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$confirmPhone$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
    public static final class C26239e extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188576a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188578c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginConfirmPhoneRequest f188579d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26239e(String str, LoginConfirmPhoneRequest loginConfirmPhoneRequest, Continuation<? super C26239e> continuation) {
            super(1, continuation);
            this.f188578c = str;
            this.f188579d = loginConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26239e(this.f188578c, this.f188579d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26239e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188576a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188578c;
                LoginConfirmPhoneRequest loginConfirmPhoneRequest = this.f188579d;
                this.f188576a = 1;
                obj = loginApi.confirmPhone(str, str2, loginConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$f */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$confirmPhoneResend$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {59}, m151443m = "invokeSuspend")
    public static final class C26240f extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188580a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188582c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26240f(String str, Continuation<? super C26240f> continuation) {
            super(1, continuation);
            this.f188582c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26240f(this.f188582c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26240f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188580a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188582c;
                this.f188580a = 1;
                obj = loginApi.confirmPhoneResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$g */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$enterIdentifier$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {46}, m151443m = "invokeSuspend")
    public static final class C26241g extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginEnterIdentifierResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188583a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188585c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginEnterIdentifierRequest f188586d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26241g(String str, LoginEnterIdentifierRequest loginEnterIdentifierRequest, Continuation<? super C26241g> continuation) {
            super(1, continuation);
            this.f188585c = str;
            this.f188586d = loginEnterIdentifierRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26241g(this.f188585c, this.f188586d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26241g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188583a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188585c;
                LoginEnterIdentifierRequest loginEnterIdentifierRequest = this.f188586d;
                this.f188583a = 1;
                obj = loginApi.enterIdentifier(str, str2, loginEnterIdentifierRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$h */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$enterOauthCode$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26242h extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginEnterOauthCodeResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188587a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188589c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginEnterOauthCodeRequest f188590d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26242h(String str, LoginEnterOauthCodeRequest loginEnterOauthCodeRequest, Continuation<? super C26242h> continuation) {
            super(1, continuation);
            this.f188589c = str;
            this.f188590d = loginEnterOauthCodeRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26242h(this.f188589c, this.f188590d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26242h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188587a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188589c;
                LoginEnterOauthCodeRequest loginEnterOauthCodeRequest = this.f188590d;
                this.f188587a = 1;
                obj = loginApi.enterOauthCode(str, str2, loginEnterOauthCodeRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$i */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$enterPassword$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {86}, m151443m = "invokeSuspend")
    public static final class C26243i extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginEnterPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188591a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188593c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LoginEnterPasswordRequest f188594d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26243i(String str, LoginEnterPasswordRequest loginEnterPasswordRequest, Continuation<? super C26243i> continuation) {
            super(1, continuation);
            this.f188593c = str;
            this.f188594d = loginEnterPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26243i(this.f188593c, this.f188594d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26243i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188591a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188593c;
                LoginEnterPasswordRequest loginEnterPasswordRequest = this.f188594d;
                this.f188591a = 1;
                obj = loginApi.enterPassword(str, str2, loginEnterPasswordRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$j */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.login.LoginRepositoryImpl$login$2", m151441f = "LoginRepositoryImpl.kt", m151442l = {32}, m151443m = "invokeSuspend")
    public static final class C26244j extends SuspendLambda implements Function1<Continuation<? super Result<? extends LoginResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188595a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LoginRequest f188597c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26244j(LoginRequest loginRequest, Continuation<? super C26244j> continuation) {
            super(1, continuation);
            this.f188597c = loginRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return LoginRepositoryImpl.this.new C26244j(this.f188597c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26244j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188595a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                LoginApi loginApi = LoginRepositoryImpl.this.api;
                String str = (String) LoginRepositoryImpl.this.getToken.invoke();
                LoginRequest loginRequest = this.f188597c;
                this.f188595a = 1;
                obj = loginApi.login(str, loginRequest, this);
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

    public LoginRepositoryImpl(@NotNull LoginApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object acquireAuthorization(@NotNull String str, @NotNull Continuation<? super Result<? extends LoginAcquireAuthorizationResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26235a(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object chooseAccount(@NotNull String str, @NotNull LoginChooseAccountRequest loginChooseAccountRequest, @NotNull Continuation<? super Result<? extends LoginChooseAccountResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26236b(str, loginChooseAccountRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull LoginConfirmEmailRequest loginConfirmEmailRequest, @NotNull Continuation<? super Result<? extends LoginConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26237c(str, loginConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends LoginConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26238d(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull LoginConfirmPhoneRequest loginConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends LoginConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26239e(str, loginConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends LoginConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26240f(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object enterIdentifier(@NotNull String str, @NotNull LoginEnterIdentifierRequest loginEnterIdentifierRequest, @NotNull Continuation<? super Result<? extends LoginEnterIdentifierResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26241g(str, loginEnterIdentifierRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object enterOauthCode(@NotNull String str, @NotNull LoginEnterOauthCodeRequest loginEnterOauthCodeRequest, @NotNull Continuation<? super Result<? extends LoginEnterOauthCodeResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26242h(str, loginEnterOauthCodeRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object enterPassword(@NotNull String str, @NotNull LoginEnterPasswordRequest loginEnterPasswordRequest, @NotNull Continuation<? super Result<? extends LoginEnterPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26243i(str, loginEnterPasswordRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginRepository
    @Nullable
    public Object login(@NotNull LoginRequest loginRequest, @NotNull Continuation<? super Result<? extends LoginResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26244j(loginRequest, null), continuation);
    }
}
