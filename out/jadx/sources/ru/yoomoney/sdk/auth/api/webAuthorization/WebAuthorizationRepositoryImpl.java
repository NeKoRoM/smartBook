package ru.yoomoney.sdk.auth.api.webAuthorization;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import ru.yoomoney.sdk.auth.api.webAuthorization.method.WebAuthorizationRequest;
import ru.yoomoney.sdk.auth.api.webAuthorization.method.WebAuthorizationResponse;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationRepository;", "api", "Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationApi;", "(Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationApi;)V", "getLandingUrl", "Lru/yoomoney/sdk/auth/api/Result;", "", "token", "targetUrl", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareAuthorizationHeader", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebAuthorizationRepositoryImpl implements WebAuthorizationRepository {

    @NotNull
    private final WebAuthorizationApi api;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationRepositoryImpl$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationRepositoryImpl$getLandingUrl$2", m151441f = "WebAuthorizationRepositoryImpl.kt", m151442l = {14}, m151443m = "invokeSuspend")
    public static final class C26301a extends SuspendLambda implements Function1<Continuation<? super Result<? extends String>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188752a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188754c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f188755d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26301a(String str, String str2, Continuation<? super C26301a> continuation) {
            super(1, continuation);
            this.f188754c = str;
            this.f188755d = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return WebAuthorizationRepositoryImpl.this.new C26301a(this.f188754c, this.f188755d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26301a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188752a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                WebAuthorizationApi webAuthorizationApi = WebAuthorizationRepositoryImpl.this.api;
                String strPrepareAuthorizationHeader = WebAuthorizationRepositoryImpl.this.prepareAuthorizationHeader(this.f188754c);
                WebAuthorizationRequest webAuthorizationRequest = new WebAuthorizationRequest(this.f188755d);
                this.f188752a = 1;
                obj = webAuthorizationApi.webAuthorization(strPrepareAuthorizationHeader, webAuthorizationRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            Result response = ApiExtentionsKt.parseResponse((Response) obj);
            if (response instanceof Result.Success) {
                return new Result.Success(((WebAuthorizationResponse) ((Result.Success) response).getValue()).getLandingUrl());
            }
            if (response instanceof Result.Fail) {
                return new Result.Fail(((Result.Fail) response).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public WebAuthorizationRepositoryImpl(@NotNull WebAuthorizationApi api) {
        Intrinsics.m151744j(api, "api");
        this.api = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader(String token) {
        return "Bearer " + token;
    }

    @Override // ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationRepository
    @Nullable
    public Object getLandingUrl(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<String>> continuation) {
        return ApiExtentionsKt.execute(new C26301a(str, str2, null), continuation);
    }
}
