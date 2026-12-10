package ru.yoomoney.sdk.auth.api.cryptogramAuth;

import com.google.protobuf.DescriptorProtos;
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
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthRequest;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthResponse;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthValidateRequest;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.method.CryptogramAuthValidateResponse;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u000b\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthRepository;", "api", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthApi;Lkotlin/jvm/functions/Function0;)V", "getAuthCryptogram", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthResponse;", "request", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthRequest;", "(Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateAuthCryptogram", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateResponse;", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateRequest;", "(Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CryptogramAuthRepositoryImpl implements CryptogramAuthRepository {

    @NotNull
    private final CryptogramAuthApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryImpl$a */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryImpl$getAuthCryptogram$2", m151441f = "CryptogramAuthRepositoryImpl.kt", m151442l = {20}, m151443m = "invokeSuspend")
    public static final class C26198a extends SuspendLambda implements Function1<Continuation<? super Result<? extends CryptogramAuthResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188371a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CryptogramAuthRequest f188373c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26198a(CryptogramAuthRequest cryptogramAuthRequest, Continuation<? super C26198a> continuation) {
            super(1, continuation);
            this.f188373c = cryptogramAuthRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return CryptogramAuthRepositoryImpl.this.new C26198a(this.f188373c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26198a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188371a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CryptogramAuthApi cryptogramAuthApi = CryptogramAuthRepositoryImpl.this.api;
                String str = (String) CryptogramAuthRepositoryImpl.this.getToken.invoke();
                CryptogramAuthRequest cryptogramAuthRequest = this.f188373c;
                this.f188371a = 1;
                obj = cryptogramAuthApi.cryptogramAuth(str, cryptogramAuthRequest, this);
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryImpl$b */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryImpl$validateAuthCryptogram$2", m151441f = "CryptogramAuthRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26199b extends SuspendLambda implements Function1<Continuation<? super Result<? extends CryptogramAuthValidateResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188374a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CryptogramAuthValidateRequest f188376c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26199b(CryptogramAuthValidateRequest cryptogramAuthValidateRequest, Continuation<? super C26199b> continuation) {
            super(1, continuation);
            this.f188376c = cryptogramAuthValidateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return CryptogramAuthRepositoryImpl.this.new C26199b(this.f188376c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26199b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188374a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CryptogramAuthApi cryptogramAuthApi = CryptogramAuthRepositoryImpl.this.api;
                String str = (String) CryptogramAuthRepositoryImpl.this.getToken.invoke();
                CryptogramAuthValidateRequest cryptogramAuthValidateRequest = this.f188376c;
                this.f188374a = 1;
                obj = cryptogramAuthApi.cryptogramAuthValidate(str, cryptogramAuthValidateRequest, this);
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

    public CryptogramAuthRepositoryImpl(@NotNull CryptogramAuthApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepository
    @Nullable
    public Object getAuthCryptogram(@NotNull CryptogramAuthRequest cryptogramAuthRequest, @NotNull Continuation<? super Result<CryptogramAuthResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26198a(cryptogramAuthRequest, null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepository
    @Nullable
    public Object validateAuthCryptogram(@NotNull CryptogramAuthValidateRequest cryptogramAuthValidateRequest, @NotNull Continuation<? super Result<CryptogramAuthValidateResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26199b(cryptogramAuthValidateRequest, null), continuation);
    }
}
