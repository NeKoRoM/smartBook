package ru.yoomoney.sdk.auth.api.migration;

import com.google.protobuf.DescriptorProtos;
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
import ru.yoomoney.sdk.auth.api.migration.method.MigrationAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenRequest;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetYandexTokenResponse;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\u0006\u0010\u000f\u001a\u00020\u001cH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020 H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J'\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010%J'\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020(H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)J'\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020,H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/MigrationRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "api", "Lru/yoomoney/sdk/auth/api/migration/MigrationApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/migration/MigrationApi;Lkotlin/jvm/functions/Function0;)V", "acquireAuthorization", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationAcquireAuthorizationResponse;", "migrationProcessId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmail", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmEmailResponse;", "request", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmEmailResend", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmEmailResendResponse;", "confirmPhone", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmPhoneResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPhoneResend", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationConfirmPhoneResendResponse;", "migration", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationRequest;", "(Lru/yoomoney/sdk/auth/api/migration/method/MigrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setEmail", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetEmailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPassword", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPasswordResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPasswordRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPhone", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPhoneResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPhoneRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetPhoneRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setYandexToken", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetYandexTokenResponse;", "Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetYandexTokenRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/migration/method/MigrationSetYandexTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MigrationRepositoryImpl implements MigrationRepository {

    @NotNull
    private final MigrationApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$acquireAuthorization$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {95}, m151443m = "invokeSuspend")
    public static final class C26253a extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationAcquireAuthorizationResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188618a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188620c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26253a(String str, Continuation<? super C26253a> continuation) {
            super(1, continuation);
            this.f188620c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26253a(this.f188620c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26253a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188618a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188620c;
                this.f188618a = 1;
                obj = migrationApi.acquireAuthorization(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$b */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$confirmEmail$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
    public static final class C26254b extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationConfirmEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188621a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188623c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationConfirmEmailRequest f188624d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26254b(String str, MigrationConfirmEmailRequest migrationConfirmEmailRequest, Continuation<? super C26254b> continuation) {
            super(1, continuation);
            this.f188623c = str;
            this.f188624d = migrationConfirmEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26254b(this.f188623c, this.f188624d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26254b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188621a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188623c;
                MigrationConfirmEmailRequest migrationConfirmEmailRequest = this.f188624d;
                this.f188621a = 1;
                obj = migrationApi.confirmEmail(str, str2, migrationConfirmEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$c */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$confirmEmailResend$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {88}, m151443m = "invokeSuspend")
    public static final class C26255c extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationConfirmEmailResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188625a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188627c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26255c(String str, Continuation<? super C26255c> continuation) {
            super(1, continuation);
            this.f188627c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26255c(this.f188627c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26255c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188625a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188627c;
                this.f188625a = 1;
                obj = migrationApi.confirmEmailResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$d */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$confirmPhone$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
    public static final class C26256d extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationConfirmPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188628a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188630c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationConfirmPhoneRequest f188631d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26256d(String str, MigrationConfirmPhoneRequest migrationConfirmPhoneRequest, Continuation<? super C26256d> continuation) {
            super(1, continuation);
            this.f188630c = str;
            this.f188631d = migrationConfirmPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26256d(this.f188630c, this.f188631d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26256d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188628a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188630c;
                MigrationConfirmPhoneRequest migrationConfirmPhoneRequest = this.f188631d;
                this.f188628a = 1;
                obj = migrationApi.confirmPhone(str, str2, migrationConfirmPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$e */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$confirmPhoneResend$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
    public static final class C26257e extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationConfirmPhoneResendResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188632a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188634c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26257e(String str, Continuation<? super C26257e> continuation) {
            super(1, continuation);
            this.f188634c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26257e(this.f188634c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26257e) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188632a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188634c;
                this.f188632a = 1;
                obj = migrationApi.confirmPhoneResend(str, str2, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$f */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$migration$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {32}, m151443m = "invokeSuspend")
    public static final class C26258f extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188635a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MigrationRequest f188637c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26258f(MigrationRequest migrationRequest, Continuation<? super C26258f> continuation) {
            super(1, continuation);
            this.f188637c = migrationRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26258f(this.f188637c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26258f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188635a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                MigrationRequest migrationRequest = this.f188637c;
                this.f188635a = 1;
                obj = migrationApi.migration(str, migrationRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$g */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$setEmail$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
    public static final class C26259g extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationSetEmailResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188638a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188640c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationSetEmailRequest f188641d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26259g(String str, MigrationSetEmailRequest migrationSetEmailRequest, Continuation<? super C26259g> continuation) {
            super(1, continuation);
            this.f188640c = str;
            this.f188641d = migrationSetEmailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26259g(this.f188640c, this.f188641d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26259g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188638a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188640c;
                MigrationSetEmailRequest migrationSetEmailRequest = this.f188641d;
                this.f188638a = 1;
                obj = migrationApi.setEmail(str, str2, migrationSetEmailRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$h */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$setPassword$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {67}, m151443m = "invokeSuspend")
    public static final class C26260h extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationSetPasswordResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188642a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188644c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationSetPasswordRequest f188645d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26260h(String str, MigrationSetPasswordRequest migrationSetPasswordRequest, Continuation<? super C26260h> continuation) {
            super(1, continuation);
            this.f188644c = str;
            this.f188645d = migrationSetPasswordRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26260h(this.f188644c, this.f188645d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26260h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188642a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188644c;
                MigrationSetPasswordRequest migrationSetPasswordRequest = this.f188645d;
                this.f188642a = 1;
                obj = migrationApi.setPassword(str, str2, migrationSetPasswordRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$i */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$setPhone$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {46}, m151443m = "invokeSuspend")
    public static final class C26261i extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationSetPhoneResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188646a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188648c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationSetPhoneRequest f188649d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26261i(String str, MigrationSetPhoneRequest migrationSetPhoneRequest, Continuation<? super C26261i> continuation) {
            super(1, continuation);
            this.f188648c = str;
            this.f188649d = migrationSetPhoneRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26261i(this.f188648c, this.f188649d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26261i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188646a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188648c;
                MigrationSetPhoneRequest migrationSetPhoneRequest = this.f188649d;
                this.f188646a = 1;
                obj = migrationApi.setPhone(str, str2, migrationSetPhoneRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$j */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.migration.MigrationRepositoryImpl$setYandexToken$2", m151441f = "MigrationRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26262j extends SuspendLambda implements Function1<Continuation<? super Result<? extends MigrationSetYandexTokenResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188650a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188652c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MigrationSetYandexTokenRequest f188653d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26262j(String str, MigrationSetYandexTokenRequest migrationSetYandexTokenRequest, Continuation<? super C26262j> continuation) {
            super(1, continuation);
            this.f188652c = str;
            this.f188653d = migrationSetYandexTokenRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return MigrationRepositoryImpl.this.new C26262j(this.f188652c, this.f188653d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26262j) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188650a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MigrationApi migrationApi = MigrationRepositoryImpl.this.api;
                String str = (String) MigrationRepositoryImpl.this.getToken.invoke();
                String str2 = this.f188652c;
                MigrationSetYandexTokenRequest migrationSetYandexTokenRequest = this.f188653d;
                this.f188650a = 1;
                obj = migrationApi.setYandexToken(str, str2, migrationSetYandexTokenRequest, this);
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

    public MigrationRepositoryImpl(@NotNull MigrationApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object acquireAuthorization(@NotNull String str, @NotNull Continuation<? super Result<? extends MigrationAcquireAuthorizationResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26253a(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object confirmEmail(@NotNull String str, @NotNull MigrationConfirmEmailRequest migrationConfirmEmailRequest, @NotNull Continuation<? super Result<? extends MigrationConfirmEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26254b(str, migrationConfirmEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object confirmEmailResend(@NotNull String str, @NotNull Continuation<? super Result<? extends MigrationConfirmEmailResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26255c(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object confirmPhone(@NotNull String str, @NotNull MigrationConfirmPhoneRequest migrationConfirmPhoneRequest, @NotNull Continuation<? super Result<? extends MigrationConfirmPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26256d(str, migrationConfirmPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object confirmPhoneResend(@NotNull String str, @NotNull Continuation<? super Result<? extends MigrationConfirmPhoneResendResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26257e(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object migration(@NotNull MigrationRequest migrationRequest, @NotNull Continuation<? super Result<? extends MigrationResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26258f(migrationRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object setEmail(@NotNull String str, @NotNull MigrationSetEmailRequest migrationSetEmailRequest, @NotNull Continuation<? super Result<? extends MigrationSetEmailResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26259g(str, migrationSetEmailRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object setPassword(@NotNull String str, @NotNull MigrationSetPasswordRequest migrationSetPasswordRequest, @NotNull Continuation<? super Result<? extends MigrationSetPasswordResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26260h(str, migrationSetPasswordRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object setPhone(@NotNull String str, @NotNull MigrationSetPhoneRequest migrationSetPhoneRequest, @NotNull Continuation<? super Result<? extends MigrationSetPhoneResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26261i(str, migrationSetPhoneRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.migration.MigrationRepository
    @Nullable
    public Object setYandexToken(@NotNull String str, @NotNull MigrationSetYandexTokenRequest migrationSetYandexTokenRequest, @NotNull Continuation<? super Result<? extends MigrationSetYandexTokenResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26262j(str, migrationSetYandexTokenRequest, null), continuation);
    }
}
