package ru.yoomoney.sdk.auth.api.account.socialAccount;

import com.google.protobuf.DescriptorProtos;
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
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.ConnectSocialAccountResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.EnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.SocialAccountEnterOauthCodeRequest;
import ru.yoomoney.sdk.auth.api.account.socialAccount.method.SocialAccountRequest;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\u0012\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountApi;", "token", "", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountApi;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "deleteSocialAccount", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "oauthService", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/model/OauthServiceProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enterOAuthCode", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/EnterOauthCodeResponse;", "connectSocialAccountProcessId", "request", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountEnterOauthCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "socialAccount", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/ConnectSocialAccountResponse;", "Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountRequest;", "(Lru/yoomoney/sdk/auth/api/account/socialAccount/method/SocialAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SocialAccountRepositoryImpl implements SocialAccountRepository {

    @NotNull
    private final SocialAccountApi api;

    @NotNull
    private final String token;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$deleteSocialAccount$2", m151441f = "SocialAccountRepositoryImpl.kt", m151442l = {20}, m151443m = "invokeSuspend")
    public static final class C26190a extends SuspendLambda implements Function1<Continuation<? super Result<? extends UserAccount>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188333a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ OauthServiceProvider f188335c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26190a(OauthServiceProvider oauthServiceProvider, Continuation<? super C26190a> continuation) {
            super(1, continuation);
            this.f188335c = oauthServiceProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SocialAccountRepositoryImpl.this.new C26190a(this.f188335c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26190a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188333a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SocialAccountApi socialAccountApi = SocialAccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = SocialAccountRepositoryImpl.this.prepareAuthorizationHeader();
                OauthServiceProvider oauthServiceProvider = this.f188335c;
                this.f188333a = 1;
                obj = socialAccountApi.deleteSocialAccount(strPrepareAuthorizationHeader, oauthServiceProvider, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$b */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$enterOAuthCode$2", m151441f = "SocialAccountRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26191b extends SuspendLambda implements Function1<Continuation<? super Result<? extends EnterOauthCodeResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188336a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188338c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialAccountEnterOauthCodeRequest f188339d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26191b(String str, SocialAccountEnterOauthCodeRequest socialAccountEnterOauthCodeRequest, Continuation<? super C26191b> continuation) {
            super(1, continuation);
            this.f188338c = str;
            this.f188339d = socialAccountEnterOauthCodeRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SocialAccountRepositoryImpl.this.new C26191b(this.f188338c, this.f188339d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26191b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188336a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SocialAccountApi socialAccountApi = SocialAccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = SocialAccountRepositoryImpl.this.prepareAuthorizationHeader();
                String str = this.f188338c;
                SocialAccountEnterOauthCodeRequest socialAccountEnterOauthCodeRequest = this.f188339d;
                this.f188336a = 1;
                obj = socialAccountApi.enterOAuthCode(strPrepareAuthorizationHeader, str, socialAccountEnterOauthCodeRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$c */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepositoryImpl$socialAccount$2", m151441f = "SocialAccountRepositoryImpl.kt", m151442l = {29}, m151443m = "invokeSuspend")
    public static final class C26192c extends SuspendLambda implements Function1<Continuation<? super Result<? extends ConnectSocialAccountResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188340a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SocialAccountRequest f188342c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26192c(SocialAccountRequest socialAccountRequest, Continuation<? super C26192c> continuation) {
            super(1, continuation);
            this.f188342c = socialAccountRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SocialAccountRepositoryImpl.this.new C26192c(this.f188342c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26192c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188340a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SocialAccountApi socialAccountApi = SocialAccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = SocialAccountRepositoryImpl.this.prepareAuthorizationHeader();
                SocialAccountRequest socialAccountRequest = this.f188342c;
                this.f188340a = 1;
                obj = socialAccountApi.socialAccount(strPrepareAuthorizationHeader, socialAccountRequest, this);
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

    public SocialAccountRepositoryImpl(@NotNull SocialAccountApi api, @NotNull String token) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(token, "token");
        this.api = api;
        this.token = token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader() {
        return "Bearer " + getToken();
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository
    @Nullable
    public Object deleteSocialAccount(@NotNull OauthServiceProvider oauthServiceProvider, @NotNull Continuation<? super Result<UserAccount>> continuation) {
        return ApiExtentionsKt.execute(new C26190a(oauthServiceProvider, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository
    @Nullable
    public Object enterOAuthCode(@NotNull String str, @NotNull SocialAccountEnterOauthCodeRequest socialAccountEnterOauthCodeRequest, @NotNull Continuation<? super Result<? extends EnterOauthCodeResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26191b(str, socialAccountEnterOauthCodeRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository
    @NotNull
    public String getToken() {
        return this.token;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository
    @Nullable
    public Object socialAccount(@NotNull SocialAccountRequest socialAccountRequest, @NotNull Continuation<? super Result<? extends ConnectSocialAccountResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26192c(socialAccountRequest, null), continuation);
    }
}
