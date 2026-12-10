package ru.yoomoney.sdk.auth.api.core;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.core.method.InstallationIdentifierResponse;
import ru.yoomoney.sdk.auth.api.core.model.UnixTime;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/core/CoreApiRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/core/CoreApiRepository;", "api", "Lru/yoomoney/sdk/auth/api/core/CoreApi;", "(Lru/yoomoney/sdk/auth/api/core/CoreApi;)V", "getInstallationIdentifier", "Lru/yoomoney/sdk/auth/api/Result;", "", "getUnixTime", "Lru/yoomoney/sdk/auth/api/core/model/UnixTime;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CoreApiRepositoryImpl implements CoreApiRepository {

    @NotNull
    private final CoreApi api;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$getInstallationIdentifier$response$1", m151441f = "CoreApiRepositoryImpl.kt", m151442l = {20}, m151443m = "invokeSuspend")
    public static final class C26195a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends InstallationIdentifierResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188364a;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$a$a */
        /* JADX INFO: loaded from: classes8.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$getInstallationIdentifier$response$1$1", m151441f = "CoreApiRepositoryImpl.kt", m151442l = {21}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Result<? extends InstallationIdentifierResponse>>, Object> {

            /* JADX INFO: renamed from: a */
            public int f188366a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CoreApiRepositoryImpl f188367b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CoreApiRepositoryImpl coreApiRepositoryImpl, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f188367b = coreApiRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.f188367b, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f188366a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    CoreApi coreApi = this.f188367b.api;
                    this.f188366a = 1;
                    obj = coreApi.installationIdentifier(this);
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

        public C26195a(Continuation<? super C26195a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoreApiRepositoryImpl.this.new C26195a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26195a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188364a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                a aVar = new a(CoreApiRepositoryImpl.this, null);
                this.f188364a = 1;
                obj = ApiExtentionsKt.execute(aVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$b */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl$getUnixTime$2", m151441f = "CoreApiRepositoryImpl.kt", m151442l = {15}, m151443m = "invokeSuspend")
    public static final class C26196b extends SuspendLambda implements Function1<Continuation<? super Result<? extends UnixTime>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188368a;

        public C26196b(Continuation<? super C26196b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return CoreApiRepositoryImpl.this.new C26196b(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26196b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188368a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoreApi coreApi = CoreApiRepositoryImpl.this.api;
                this.f188368a = 1;
                obj = coreApi.unixTime(this);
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

    public CoreApiRepositoryImpl(@NotNull CoreApi api) {
        Intrinsics.m151744j(api, "api");
        this.api = api;
    }

    @Override // ru.yoomoney.sdk.auth.api.core.CoreApiRepository
    @NotNull
    public Result<String> getInstallationIdentifier() {
        Result result = (Result) BuildersKt__BuildersKt.m158290b(null, new C26195a(null), 1, null);
        if (result instanceof Result.Success) {
            return new Result.Success(((InstallationIdentifierResponse) ((Result.Success) result).getValue()).getValue());
        }
        if (result instanceof Result.Fail) {
            return new Result.Fail(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ru.yoomoney.sdk.auth.api.core.CoreApiRepository
    @Nullable
    public Object getUnixTime(@NotNull Continuation<? super Result<UnixTime>> continuation) {
        return ApiExtentionsKt.execute(new C26196b(null), continuation);
    }
}
