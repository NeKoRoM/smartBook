package ru.yoomoney.sdk.auth.api.account.passwordChange;

import com.google.android.gms.drive.MetadataChangeSet;
import com.google.api.Service;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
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
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeEnterPasswordResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordRequest;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordSuccessResponse;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J'\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\n2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0005H\u0002J'\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeApi;", "token", "", "(Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeApi;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "confirmEmail", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailResponse;", "changePasswordProcessId", "request", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailForgot", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailForgotResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmEmailResendResponse;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneForgot", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmPhoneForgotResponse;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeConfirmPhoneResendResponse;", "enterPassword", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordResponse;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enterPasswordForgot", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeEnterPasswordForgotResponse;", "password", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordSuccessResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "setPassword", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeSetPasswordResponse;", "Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeSetPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/passwordChange/method/PasswordChangeSetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordChangeRepositoryImpl implements PasswordChangeRepository {

    @NotNull
    private final PasswordChangeApi api;

    @NotNull
    private final String token;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmEmail$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
    public static final class C26146a extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188244a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188246c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordChangeConfirmEmailRequest f188247d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26146a(String str, PasswordChangeConfirmEmailRequest passwordChangeConfirmEmailRequest, Continuation<? super C26146a> continuation) {
            super(1, continuation);
            this.f188246c = str;
            this.f188247d = passwordChangeConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26146a(this.f188246c, this.f188247d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26146a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188244a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188246c;
                PasswordChangeConfirmEmailRequest passwordChangeConfirmEmailRequest = this.f188247d;
                this.f188244a = 1;
                obj = passwordChangeApi.confirmEmail(strPrepareAuthorizationHeader, str, passwordChangeConfirmEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmEmailForgot$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {49}, m151443m = "invokeSuspend")
    public static final class C26147b extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmEmailForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188248a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188250c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26147b(String str, Continuation<? super C26147b> continuation) {
            super(1, continuation);
            this.f188250c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26147b(this.f188250c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26147b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188248a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188250c;
                this.f188248a = 1;
                obj = passwordChangeApi.confirmEmailForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$c */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmEmailResend$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {59}, m151443m = "invokeSuspend")
    public static final class C26148c extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188251a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188253c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26148c(String str, Continuation<? super C26148c> continuation) {
            super(1, continuation);
            this.f188253c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26148c(this.f188253c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26148c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188251a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188253c;
                this.f188251a = 1;
                obj = passwordChangeApi.confirmEmailResend(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$d */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmPhone$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
    public static final class C26149d extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188254a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188256c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordChangeConfirmPhoneRequest f188257d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26149d(String str, PasswordChangeConfirmPhoneRequest passwordChangeConfirmPhoneRequest, Continuation<? super C26149d> continuation) {
            super(1, continuation);
            this.f188256c = str;
            this.f188257d = passwordChangeConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26149d(this.f188256c, this.f188257d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26149d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188254a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188256c;
                PasswordChangeConfirmPhoneRequest passwordChangeConfirmPhoneRequest = this.f188257d;
                this.f188254a = 1;
                obj = passwordChangeApi.confirmPhone(strPrepareAuthorizationHeader, str, passwordChangeConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$e */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmPhoneForgot$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
    public static final class C26150e extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmPhoneForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188258a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188260c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26150e(String str, Continuation<? super C26150e> continuation) {
            super(1, continuation);
            this.f188260c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26150e(this.f188260c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26150e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188258a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188260c;
                this.f188258a = 1;
                obj = passwordChangeApi.confirmPhoneForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$f */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$confirmPhoneResend$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {91}, m151443m = "invokeSuspend")
    public static final class C26151f extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188261a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188263c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26151f(String str, Continuation<? super C26151f> continuation) {
            super(1, continuation);
            this.f188263c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26151f(this.f188263c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26151f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188261a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188263c;
                this.f188261a = 1;
                obj = passwordChangeApi.confirmPhoneResend(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$g */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$enterPassword$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {113}, m151443m = "invokeSuspend")
    public static final class C26152g extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeEnterPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188264a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188266c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordChangeEnterPasswordRequest f188267d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26152g(String str, PasswordChangeEnterPasswordRequest passwordChangeEnterPasswordRequest, Continuation<? super C26152g> continuation) {
            super(1, continuation);
            this.f188266c = str;
            this.f188267d = passwordChangeEnterPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26152g(this.f188266c, this.f188267d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26152g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188264a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188266c;
                PasswordChangeEnterPasswordRequest passwordChangeEnterPasswordRequest = this.f188267d;
                this.f188264a = 1;
                obj = passwordChangeApi.enterPassword(strPrepareAuthorizationHeader, str, passwordChangeEnterPasswordRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$h */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$enterPasswordForgot$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "invokeSuspend")
    public static final class C26153h extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeEnterPasswordForgotResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188268a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188270c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26153h(String str, Continuation<? super C26153h> continuation) {
            super(1, continuation);
            this.f188270c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26153h(this.f188270c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26153h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188268a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188270c;
                this.f188268a = 1;
                obj = passwordChangeApi.enterPasswordForgot(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$i */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$password$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26154i extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordSuccessResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188271a;

        public C26154i(Continuation<? super C26154i> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26154i(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26154i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188271a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                this.f188271a = 1;
                obj = passwordChangeApi.password(strPrepareAuthorizationHeader, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$j */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepositoryImpl$setPassword$2", m151441f = "PasswordChangeRepositoryImpl.kt", m151442l = {101}, m151443m = "invokeSuspend")
    public static final class C26155j extends SuspendLambda implements Function1<Continuation<? super Result<? extends PasswordChangeSetPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188273a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188275c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PasswordChangeSetPasswordRequest f188276d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26155j(String str, PasswordChangeSetPasswordRequest passwordChangeSetPasswordRequest, Continuation<? super C26155j> continuation) {
            super(1, continuation);
            this.f188275c = str;
            this.f188276d = passwordChangeSetPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return PasswordChangeRepositoryImpl.this.new C26155j(this.f188275c, this.f188276d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26155j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188273a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PasswordChangeApi passwordChangeApi = PasswordChangeRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = PasswordChangeRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188275c;
                PasswordChangeSetPasswordRequest passwordChangeSetPasswordRequest = this.f188276d;
                this.f188273a = 1;
                obj = passwordChangeApi.setPassword(strPrepareAuthorizationHeader, str, passwordChangeSetPasswordRequest, this);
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

    public PasswordChangeRepositoryImpl(@NotNull PasswordChangeApi api, @NotNull String token) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(token, "token");
        this.api = api;
        this.token = token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader() {
        return "Bearer " + getToken();
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull PasswordChangeConfirmEmailRequest passwordChangeConfirmEmailRequest, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26146a(str, passwordChangeConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmEmailForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmEmailForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26147b(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26148c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull PasswordChangeConfirmPhoneRequest passwordChangeConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26149d(str, passwordChangeConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmPhoneForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmPhoneForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26150e(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordChangeConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26151f(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object enterPassword(@NotNull String str, @NotNull PasswordChangeEnterPasswordRequest passwordChangeEnterPasswordRequest, @NotNull Continuation<? super Result<? extends PasswordChangeEnterPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26152g(str, passwordChangeEnterPasswordRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object enterPasswordForgot(@NotNull String str, @NotNull Continuation<? super Result<? extends PasswordChangeEnterPasswordForgotResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26153h(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @NotNull
    public String getToken() {
        return this.token;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object password(@NotNull Continuation<? super Result<PasswordSuccessResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26154i(null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository
    @Nullable
    public Object setPassword(@NotNull String str, @NotNull PasswordChangeSetPasswordRequest passwordChangeSetPasswordRequest, @NotNull Continuation<? super Result<? extends PasswordChangeSetPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26155j(str, passwordChangeSetPasswordRequest, null), continuation);
    }
}
