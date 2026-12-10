package ru.yoomoney.sdk.auth.api.account.phoneChange;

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
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneSuccessResponse;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0005H\u0002J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeApi;", "token", "", "(Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeApi;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeConfirmPhoneResponse;", "changePhoneProcessId", "request", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneForgot", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeConfirmPhoneForgotResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeConfirmPhoneResendResponse;", "phone", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneSuccessResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "setPhone", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeSetPhoneResponse;", "Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeSetPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneChangeSetPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneChangeRepositoryImpl implements PhoneChangeRepository {

    @NotNull
    private final PhoneChangeApi api;

    @NotNull
    private final String token;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$confirmPhone$2", m151441f = "PhoneChangeRepositoryImpl.kt", m151442l = {30}, m151443m = "invokeSuspend")
    public static final class C26156a extends SuspendLambda implements Function1<Continuation<? super Result<? extends PhoneChangeConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188277a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188279c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PhoneChangeConfirmPhoneRequest f188280d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26156a(String str, PhoneChangeConfirmPhoneRequest phoneChangeConfirmPhoneRequest, Continuation<? super C26156a> continuation) {
            super(1, continuation);
            this.f188279c = str;
            this.f188280d = phoneChangeConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PhoneChangeRepositoryImpl.this.new C26156a(this.f188279c, this.f188280d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26156a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188277a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PhoneChangeApi phoneChangeApi = PhoneChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PhoneChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188279c;
                PhoneChangeConfirmPhoneRequest phoneChangeConfirmPhoneRequest = this.f188280d;
                this.f188277a = 1;
                obj = phoneChangeApi.confirmPhone(strPrepareAuthorizationHeader, str, phoneChangeConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$confirmPhoneForgot$2", m151441f = "PhoneChangeRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
    public static final class C26157b extends SuspendLambda implements Function1<Continuation<? super Result<? extends PhoneChangeConfirmPhoneForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188281a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188283c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26157b(String str, Continuation<? super C26157b> continuation) {
            super(1, continuation);
            this.f188283c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PhoneChangeRepositoryImpl.this.new C26157b(this.f188283c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26157b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188281a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PhoneChangeApi phoneChangeApi = PhoneChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PhoneChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188283c;
                this.f188281a = 1;
                obj = phoneChangeApi.confirmPhoneForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$c */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$confirmPhoneResend$2", m151441f = "PhoneChangeRepositoryImpl.kt", m151442l = {41}, m151443m = "invokeSuspend")
    public static final class C26158c extends SuspendLambda implements Function1<Continuation<? super Result<? extends PhoneChangeConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188284a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188286c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26158c(String str, Continuation<? super C26158c> continuation) {
            super(1, continuation);
            this.f188286c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PhoneChangeRepositoryImpl.this.new C26158c(this.f188286c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26158c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188284a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PhoneChangeApi phoneChangeApi = PhoneChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PhoneChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188286c;
                this.f188284a = 1;
                obj = phoneChangeApi.confirmPhoneResend(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$d */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$phone$2", m151441f = "PhoneChangeRepositoryImpl.kt", m151442l = {21}, m151443m = "invokeSuspend")
    public static final class C26159d extends SuspendLambda implements Function1<Continuation<? super Result<? extends PhoneSuccessResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188287a;

        public C26159d(Continuation<? super C26159d> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PhoneChangeRepositoryImpl.this.new C26159d(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26159d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188287a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PhoneChangeApi phoneChangeApi = PhoneChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PhoneChangeRepositoryImpl.this.prepareAuthorizationHeader();
                this.f188287a = 1;
                obj = phoneChangeApi.phone(strPrepareAuthorizationHeader, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$e */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepositoryImpl$setPhone$2", m151441f = "PhoneChangeRepositoryImpl.kt", m151442l = {61}, m151443m = "invokeSuspend")
    public static final class C26160e extends SuspendLambda implements Function1<Continuation<? super Result<? extends PhoneChangeSetPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188289a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188291c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PhoneChangeSetPhoneRequest f188292d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26160e(String str, PhoneChangeSetPhoneRequest phoneChangeSetPhoneRequest, Continuation<? super C26160e> continuation) {
            super(1, continuation);
            this.f188291c = str;
            this.f188292d = phoneChangeSetPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PhoneChangeRepositoryImpl.this.new C26160e(this.f188291c, this.f188292d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26160e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188289a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PhoneChangeApi phoneChangeApi = PhoneChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PhoneChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188291c;
                PhoneChangeSetPhoneRequest phoneChangeSetPhoneRequest = this.f188292d;
                this.f188289a = 1;
                obj = phoneChangeApi.setPhone(strPrepareAuthorizationHeader, str, phoneChangeSetPhoneRequest, this);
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

    public PhoneChangeRepositoryImpl(@NotNull PhoneChangeApi api, @NotNull String token) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(token, "token");
        this.api = api;
        this.token = token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader() {
        return "Bearer " + getToken();
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull PhoneChangeConfirmPhoneRequest phoneChangeConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends PhoneChangeConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26156a(str, phoneChangeConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @Nullable
    public Object confirmPhoneForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends PhoneChangeConfirmPhoneForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26157b(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends PhoneChangeConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26158c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @NotNull
    public String getToken() {
        return this.token;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @Nullable
    public Object phone(@NotNull Continuation<? super Result<PhoneSuccessResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26159d(null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository
    @Nullable
    public Object setPhone(@NotNull String str, @NotNull PhoneChangeSetPhoneRequest phoneChangeSetPhoneRequest, @NotNull Continuation<? super Result<? extends PhoneChangeSetPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26160e(str, phoneChangeSetPhoneRequest, null), continuation);
    }
}
