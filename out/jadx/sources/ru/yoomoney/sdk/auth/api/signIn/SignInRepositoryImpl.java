package ru.yoomoney.sdk.auth.api.signIn;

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
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.signIn.model.SigninQrCheckResponse;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\n\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/signIn/SignInRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/signIn/SignInRepository;", "api", "Lru/yoomoney/sdk/auth/api/signIn/SignInApi;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "(Lru/yoomoney/sdk/auth/api/signIn/SignInApi;Ljava/lang/String;)V", "accept", "Lru/yoomoney/sdk/auth/api/Result;", "", "signinQrProcessId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "Lru/yoomoney/sdk/auth/api/signIn/model/SigninQrCheckResponse;", "decline", "prepareAuthorizationHeader", "token", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SignInRepositoryImpl implements SignInRepository {

    @NotNull
    private final String accessToken;

    @NotNull
    private final SignInApi api;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$accept$2", m151441f = "SignInRepositoryImpl.kt", m151442l = {25}, m151443m = "invokeSuspend")
    public static final class C26298a extends SuspendLambda implements Function1<Continuation<? super Result<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188743a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188745c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26298a(String str, Continuation<? super C26298a> continuation) {
            super(1, continuation);
            this.f188745c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SignInRepositoryImpl.this.new C26298a(this.f188745c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26298a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188743a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SignInApi signInApi = SignInRepositoryImpl.this.api;
                SignInRepositoryImpl signInRepositoryImpl = SignInRepositoryImpl.this;
                String strPrepareAuthorizationHeader = signInRepositoryImpl.prepareAuthorizationHeader(signInRepositoryImpl.accessToken);
                String str = this.f188745c;
                this.f188743a = 1;
                if (signInApi.accept(strPrepareAuthorizationHeader, str, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return new Result.Success(Unit.f175455a);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$b */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$check$2", m151441f = "SignInRepositoryImpl.kt", m151442l = {15}, m151443m = "invokeSuspend")
    public static final class C26299b extends SuspendLambda implements Function1<Continuation<? super Result<? extends SigninQrCheckResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188746a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188748c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26299b(String str, Continuation<? super C26299b> continuation) {
            super(1, continuation);
            this.f188748c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SignInRepositoryImpl.this.new C26299b(this.f188748c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26299b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188746a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SignInApi signInApi = SignInRepositoryImpl.this.api;
                SignInRepositoryImpl signInRepositoryImpl = SignInRepositoryImpl.this;
                String strPrepareAuthorizationHeader = signInRepositoryImpl.prepareAuthorizationHeader(signInRepositoryImpl.accessToken);
                String str = this.f188748c;
                this.f188746a = 1;
                obj = signInApi.check(strPrepareAuthorizationHeader, str, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$c */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl$decline$2", m151441f = "SignInRepositoryImpl.kt", m151442l = {36}, m151443m = "invokeSuspend")
    public static final class C26300c extends SuspendLambda implements Function1<Continuation<? super Result<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188749a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188751c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26300c(String str, Continuation<? super C26300c> continuation) {
            super(1, continuation);
            this.f188751c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SignInRepositoryImpl.this.new C26300c(this.f188751c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26300c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188749a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SignInApi signInApi = SignInRepositoryImpl.this.api;
                SignInRepositoryImpl signInRepositoryImpl = SignInRepositoryImpl.this;
                String strPrepareAuthorizationHeader = signInRepositoryImpl.prepareAuthorizationHeader(signInRepositoryImpl.accessToken);
                String str = this.f188751c;
                this.f188749a = 1;
                if (signInApi.decline(strPrepareAuthorizationHeader, str, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return new Result.Success(Unit.f175455a);
        }
    }

    public SignInRepositoryImpl(@NotNull SignInApi api, @NotNull String accessToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(accessToken, "accessToken");
        this.api = api;
        this.accessToken = accessToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader(String token) {
        return "Bearer " + token;
    }

    @Override // ru.yoomoney.sdk.auth.api.signIn.SignInRepository
    @Nullable
    public Object accept(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return ApiExtentionsKt.execute(new C26298a(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.signIn.SignInRepository
    @Nullable
    public Object check(@NotNull String str, @NotNull Continuation<? super Result<SigninQrCheckResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26299b(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.signIn.SignInRepository
    @Nullable
    public Object decline(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return ApiExtentionsKt.execute(new C26300c(str, null), continuation);
    }
}
