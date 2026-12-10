package ru.yoomoney.sdk.auth.api.account;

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
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.method.DisplayNameRequest;
import ru.yoomoney.sdk.auth.api.account.method.LanguageRequest;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/AccountRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "api", "Lru/yoomoney/sdk/auth/api/account/AccountApi;", "(Lru/yoomoney/sdk/auth/api/account/AccountApi;)V", "account", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayName", "request", "Lru/yoomoney/sdk/auth/api/account/method/DisplayNameRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/method/DisplayNameRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "language", "Lru/yoomoney/sdk/auth/api/account/method/LanguageRequest;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/method/LanguageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "revoke", "", "revokeAll", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountRepositoryImpl implements AccountRepository {

    @NotNull
    private final AccountApi api;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$account$2", m151441f = "AccountRepositoryImpl.kt", m151442l = {17}, m151443m = "invokeSuspend")
    public static final class C26129a extends SuspendLambda implements Function1<Continuation<? super Result<? extends UserAccount>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188177a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188179c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26129a(String str, Continuation<? super C26129a> continuation) {
            super(1, continuation);
            this.f188179c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return AccountRepositoryImpl.this.new C26129a(this.f188179c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26129a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188177a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AccountApi accountApi = AccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = AccountRepositoryImpl.this.prepareAuthorizationHeader(this.f188179c);
                this.f188177a = 1;
                obj = accountApi.account(strPrepareAuthorizationHeader, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$b */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$displayName$2", m151441f = "AccountRepositoryImpl.kt", m151442l = {26}, m151443m = "invokeSuspend")
    public static final class C26130b extends SuspendLambda implements Function1<Continuation<? super Result<? extends UserAccount>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188180a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188182c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ DisplayNameRequest f188183d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26130b(String str, DisplayNameRequest displayNameRequest, Continuation<? super C26130b> continuation) {
            super(1, continuation);
            this.f188182c = str;
            this.f188183d = displayNameRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return AccountRepositoryImpl.this.new C26130b(this.f188182c, this.f188183d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26130b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188180a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AccountApi accountApi = AccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = AccountRepositoryImpl.this.prepareAuthorizationHeader(this.f188182c);
                DisplayNameRequest displayNameRequest = this.f188183d;
                this.f188180a = 1;
                obj = accountApi.displayName(strPrepareAuthorizationHeader, displayNameRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$c */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$language$2", m151441f = "AccountRepositoryImpl.kt", m151442l = {36}, m151443m = "invokeSuspend")
    public static final class C26131c extends SuspendLambda implements Function1<Continuation<? super Result<? extends UserAccount>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188184a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188186c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LanguageRequest f188187d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26131c(String str, LanguageRequest languageRequest, Continuation<? super C26131c> continuation) {
            super(1, continuation);
            this.f188186c = str;
            this.f188187d = languageRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return AccountRepositoryImpl.this.new C26131c(this.f188186c, this.f188187d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26131c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188184a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AccountApi accountApi = AccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = AccountRepositoryImpl.this.prepareAuthorizationHeader(this.f188186c);
                LanguageRequest languageRequest = this.f188187d;
                this.f188184a = 1;
                obj = accountApi.language(strPrepareAuthorizationHeader, languageRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$d */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$revoke$2", m151441f = "AccountRepositoryImpl.kt", m151442l = {45}, m151443m = "invokeSuspend")
    public static final class C26132d extends SuspendLambda implements Function1<Continuation<? super Result<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188188a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188190c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26132d(String str, Continuation<? super C26132d> continuation) {
            super(1, continuation);
            this.f188190c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return AccountRepositoryImpl.this.new C26132d(this.f188190c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26132d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188188a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AccountApi accountApi = AccountRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = AccountRepositoryImpl.this.prepareAuthorizationHeader(this.f188190c);
                this.f188188a = 1;
                obj = accountApi.revoke(strPrepareAuthorizationHeader, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl$e */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C26133e extends Lambda implements Function0<Call<Unit>> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f188192b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26133e(String str) {
            super(0);
            this.f188192b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccountRepositoryImpl.this.api.revokeAll(AccountRepositoryImpl.this.prepareAuthorizationHeader(this.f188192b));
        }
    }

    public AccountRepositoryImpl(@NotNull AccountApi api) {
        Intrinsics.m151744j(api, "api");
        this.api = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader(String token) {
        return "Bearer " + token;
    }

    @Override // ru.yoomoney.sdk.auth.api.account.AccountRepository
    @Nullable
    public Object account(@NotNull String str, @NotNull Continuation<? super Result<UserAccount>> continuation) {
        return ApiExtentionsKt.execute(new C26129a(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.AccountRepository
    @Nullable
    public Object displayName(@NotNull String str, @NotNull DisplayNameRequest displayNameRequest, @NotNull Continuation<? super Result<UserAccount>> continuation) {
        return ApiExtentionsKt.execute(new C26130b(str, displayNameRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.AccountRepository
    @Nullable
    public Object language(@NotNull String str, @NotNull LanguageRequest languageRequest, @NotNull Continuation<? super Result<UserAccount>> continuation) {
        return ApiExtentionsKt.execute(new C26131c(str, languageRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.AccountRepository
    @Nullable
    public Object revoke(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return ApiExtentionsKt.execute(new C26132d(str, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.AccountRepository
    @NotNull
    public Result<Unit> revokeAll(@NotNull String token) {
        Intrinsics.m151744j(token, "token");
        return ApiExtentionsKt.executeCall(new C26133e(token));
    }
}
