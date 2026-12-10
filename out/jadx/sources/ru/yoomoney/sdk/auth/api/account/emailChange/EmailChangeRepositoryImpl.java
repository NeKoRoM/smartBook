package ru.yoomoney.sdk.auth.api.account.emailChange;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeEnterPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailRequest;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailSuccessResponse;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J'\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0005H\u0002J'\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeApi;", "token", "", "(Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeApi;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "confirmEmail", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailResponse;", "changeEmailProcessId", "request", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailForgot", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailForgotResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmEmailResendResponse;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneForgot", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmPhoneForgotResponse;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeConfirmPhoneResendResponse;", "email", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailSuccessResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enterPassword", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordResponse;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeEnterPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "setEmail", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeSetEmailResponse;", "Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeSetEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/emailChange/method/EmailChangeSetEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailChangeRepositoryImpl implements EmailChangeRepository {

    @NotNull
    private final EmailChangeApi api;

    @NotNull
    private String token;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmEmail$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {36}, m151443m = "invokeSuspend")
    public static final class C26134a extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188193a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188195c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EmailChangeConfirmEmailRequest f188196d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26134a(String str, EmailChangeConfirmEmailRequest emailChangeConfirmEmailRequest, Continuation<? super C26134a> continuation) {
            super(1, continuation);
            this.f188195c = str;
            this.f188196d = emailChangeConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26134a(this.f188195c, this.f188196d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26134a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188193a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188195c;
                EmailChangeConfirmEmailRequest emailChangeConfirmEmailRequest = this.f188196d;
                this.f188193a = 1;
                obj = emailChangeApi.confirmEmail(strPrepareAuthorizationHeader, str, emailChangeConfirmEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$b */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmEmailForgot$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
    public static final class C26135b extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmEmailForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188197a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188199c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26135b(String str, Continuation<? super C26135b> continuation) {
            super(1, continuation);
            this.f188199c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26135b(this.f188199c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26135b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188197a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188199c;
                this.f188197a = 1;
                obj = emailChangeApi.confirmEmailForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$c */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmEmailResend$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {47}, m151443m = "invokeSuspend")
    public static final class C26136c extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188200a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188202c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26136c(String str, Continuation<? super C26136c> continuation) {
            super(1, continuation);
            this.f188202c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26136c(this.f188202c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26136c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188200a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188202c;
                this.f188200a = 1;
                obj = emailChangeApi.confirmEmailResend(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$d */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmPhone$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {67}, m151443m = "invokeSuspend")
    public static final class C26137d extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188203a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188205c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EmailChangeConfirmPhoneRequest f188206d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26137d(String str, EmailChangeConfirmPhoneRequest emailChangeConfirmPhoneRequest, Continuation<? super C26137d> continuation) {
            super(1, continuation);
            this.f188205c = str;
            this.f188206d = emailChangeConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26137d(this.f188205c, this.f188206d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26137d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188203a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188205c;
                EmailChangeConfirmPhoneRequest emailChangeConfirmPhoneRequest = this.f188206d;
                this.f188203a = 1;
                obj = emailChangeApi.confirmPhone(strPrepareAuthorizationHeader, str, emailChangeConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$e */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmPhoneForgot$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {88}, m151443m = "invokeSuspend")
    public static final class C26138e extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmPhoneForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188207a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188209c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26138e(String str, Continuation<? super C26138e> continuation) {
            super(1, continuation);
            this.f188209c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26138e(this.f188209c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26138e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188207a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188209c;
                this.f188207a = 1;
                obj = emailChangeApi.confirmPhoneForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$f */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$confirmPhoneResend$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {78}, m151443m = "invokeSuspend")
    public static final class C26139f extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188210a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188212c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26139f(String str, Continuation<? super C26139f> continuation) {
            super(1, continuation);
            this.f188212c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26139f(this.f188212c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26139f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188210a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188212c;
                this.f188210a = 1;
                obj = emailChangeApi.confirmPhoneResend(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$g */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$email$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {27}, m151443m = "invokeSuspend")
    public static final class C26140g extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailSuccessResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188213a;

        public C26140g(Continuation<? super C26140g> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26140g(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26140g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188213a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                this.f188213a = 1;
                obj = emailChangeApi.email(strPrepareAuthorizationHeader, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$h */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$enterPassword$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {98}, m151443m = "invokeSuspend")
    public static final class C26141h extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeEnterPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188215a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188217c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EmailChangeEnterPasswordRequest f188218d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26141h(String str, EmailChangeEnterPasswordRequest emailChangeEnterPasswordRequest, Continuation<? super C26141h> continuation) {
            super(1, continuation);
            this.f188217c = str;
            this.f188218d = emailChangeEnterPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26141h(this.f188217c, this.f188218d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26141h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188215a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188217c;
                EmailChangeEnterPasswordRequest emailChangeEnterPasswordRequest = this.f188218d;
                this.f188215a = 1;
                obj = emailChangeApi.enterPassword(strPrepareAuthorizationHeader, str, emailChangeEnterPasswordRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$i */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepositoryImpl$setEmail$2", m151441f = "EmailChangeRepositoryImpl.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "invokeSuspend")
    public static final class C26142i extends SuspendLambda implements Function1<Continuation<? super Result<? extends EmailChangeSetEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188219a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188221c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EmailChangeSetEmailRequest f188222d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26142i(String str, EmailChangeSetEmailRequest emailChangeSetEmailRequest, Continuation<? super C26142i> continuation) {
            super(1, continuation);
            this.f188221c = str;
            this.f188222d = emailChangeSetEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return EmailChangeRepositoryImpl.this.new C26142i(this.f188221c, this.f188222d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26142i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188219a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                EmailChangeApi emailChangeApi = EmailChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = EmailChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188221c;
                EmailChangeSetEmailRequest emailChangeSetEmailRequest = this.f188222d;
                this.f188219a = 1;
                obj = emailChangeApi.setEmail(strPrepareAuthorizationHeader, str, emailChangeSetEmailRequest, this);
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

    public EmailChangeRepositoryImpl(@NotNull EmailChangeApi api, @NotNull String token) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(token, "token");
        this.api = api;
        this.token = token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader() {
        return "Bearer " + getToken();
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull EmailChangeConfirmEmailRequest emailChangeConfirmEmailRequest, @NotNull Continuation<? super Result<? extends EmailChangeConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26134a(str, emailChangeConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmEmailForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends EmailChangeConfirmEmailForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26135b(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends EmailChangeConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26136c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull EmailChangeConfirmPhoneRequest emailChangeConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends EmailChangeConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26137d(str, emailChangeConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmPhoneForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends EmailChangeConfirmPhoneForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26138e(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends EmailChangeConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26139f(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object email(@NotNull Continuation<? super Result<EmailSuccessResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26140g(null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object enterPassword(@NotNull String str, @NotNull EmailChangeEnterPasswordRequest emailChangeEnterPasswordRequest, @NotNull Continuation<? super Result<? extends EmailChangeEnterPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26141h(str, emailChangeEnterPasswordRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @NotNull
    public String getToken() {
        return this.token;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    @Nullable
    public Object setEmail(@NotNull String str, @NotNull EmailChangeSetEmailRequest emailChangeSetEmailRequest, @NotNull Continuation<? super Result<? extends EmailChangeSetEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26142i(str, emailChangeSetEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository
    public void setToken(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.token = str;
    }
}
