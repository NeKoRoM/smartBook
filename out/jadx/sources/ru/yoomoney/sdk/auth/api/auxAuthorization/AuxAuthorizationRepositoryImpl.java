package ru.yoomoney.sdk.auth.api.auxAuthorization;

import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import ru.yoomoney.sdk.auth.api.auxAuthorization.method.AuxAuthorizationInfoRequest;
import ru.yoomoney.sdk.auth.api.auxAuthorization.method.AuxAuthorizationRequest;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016J,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "api", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationApi;", "(Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationApi;)V", "auxAuthorization", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "auxAuthorizationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "prepareAuthorizationHeader", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxAuthorizationRepositoryImpl implements AuxAuthorizationRepository {

    @NotNull
    private final AuxAuthorizationApi api;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$auxAuthorization$response$1", m151441f = "AuxAuthorizationRepositoryImpl.kt", m151442l = {19}, m151443m = "invokeSuspend")
    public static final class C26193a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AuxToken>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188344a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188346c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f188347d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AuxTokenScope> f188348e;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$a$a */
        /* JADX INFO: loaded from: classes7.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$auxAuthorization$response$1$1", m151441f = "AuxAuthorizationRepositoryImpl.kt", m151442l = {20}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Result<? extends AuxToken>>, Object> {

            /* JADX INFO: renamed from: a */
            public int f188349a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AuxAuthorizationRepositoryImpl f188350b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f188351c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String f188352d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AuxTokenScope> f188353e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(AuxAuthorizationRepositoryImpl auxAuthorizationRepositoryImpl, String str, String str2, List<? extends AuxTokenScope> list, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f188350b = auxAuthorizationRepositoryImpl;
                this.f188351c = str;
                this.f188352d = str2;
                this.f188353e = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.f188350b, this.f188351c, this.f188352d, this.f188353e, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f188349a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AuxAuthorizationApi auxAuthorizationApi = this.f188350b.api;
                    String strPrepareAuthorizationHeader = this.f188350b.prepareAuthorizationHeader(this.f188351c);
                    String str = this.f188352d;
                    List<AuxTokenScope> list = this.f188353e;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AuxTokenScope) it.next()).toString());
                    }
                    AuxAuthorizationRequest auxAuthorizationRequest = new AuxAuthorizationRequest(str, arrayList);
                    this.f188349a = 1;
                    obj = auxAuthorizationApi.auxAuthorization(strPrepareAuthorizationHeader, auxAuthorizationRequest, this);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C26193a(String str, String str2, List<? extends AuxTokenScope> list, Continuation<? super C26193a> continuation) {
            super(2, continuation);
            this.f188346c = str;
            this.f188347d = str2;
            this.f188348e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AuxAuthorizationRepositoryImpl.this.new C26193a(this.f188346c, this.f188347d, this.f188348e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26193a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188344a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                a aVar = new a(AuxAuthorizationRepositoryImpl.this, this.f188346c, this.f188347d, this.f188348e, null);
                this.f188344a = 1;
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$b */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$auxAuthorizationInfo$response$1", m151441f = "AuxAuthorizationRepositoryImpl.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
    public static final class C26194b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends ApplicationInfo>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188354a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f188356c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f188357d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AuxTokenScope> f188358e;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryImpl$auxAuthorizationInfo$response$1$1", m151441f = "AuxAuthorizationRepositoryImpl.kt", m151442l = {40}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Result<? extends ApplicationInfo>>, Object> {

            /* JADX INFO: renamed from: a */
            public int f188359a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AuxAuthorizationRepositoryImpl f188360b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f188361c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String f188362d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AuxTokenScope> f188363e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(AuxAuthorizationRepositoryImpl auxAuthorizationRepositoryImpl, String str, String str2, List<? extends AuxTokenScope> list, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f188360b = auxAuthorizationRepositoryImpl;
                this.f188361c = str;
                this.f188362d = str2;
                this.f188363e = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.f188360b, this.f188361c, this.f188362d, this.f188363e, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f188359a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AuxAuthorizationApi auxAuthorizationApi = this.f188360b.api;
                    String strPrepareAuthorizationHeader = this.f188360b.prepareAuthorizationHeader(this.f188361c);
                    String str = this.f188362d;
                    List<AuxTokenScope> list = this.f188363e;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AuxTokenScope) it.next()).toString());
                    }
                    AuxAuthorizationInfoRequest auxAuthorizationInfoRequest = new AuxAuthorizationInfoRequest(str, arrayList);
                    this.f188359a = 1;
                    obj = auxAuthorizationApi.auxAuthorizationInfo(strPrepareAuthorizationHeader, auxAuthorizationInfoRequest, this);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C26194b(String str, String str2, List<? extends AuxTokenScope> list, Continuation<? super C26194b> continuation) {
            super(2, continuation);
            this.f188356c = str;
            this.f188357d = str2;
            this.f188358e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AuxAuthorizationRepositoryImpl.this.new C26194b(this.f188356c, this.f188357d, this.f188358e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26194b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188354a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                a aVar = new a(AuxAuthorizationRepositoryImpl.this, this.f188356c, this.f188357d, this.f188358e, null);
                this.f188354a = 1;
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

    public AuxAuthorizationRepositoryImpl(@NotNull AuxAuthorizationApi api) {
        Intrinsics.m151744j(api, "api");
        this.api = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String prepareAuthorizationHeader(String token) {
        return "Bearer " + token;
    }

    @Override // ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository
    @NotNull
    public Result<AuxToken> auxAuthorization(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @Nullable String authCenterClientId) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(scopes, "scopes");
        Result result = (Result) BuildersKt__BuildersKt.m158290b(null, new C26193a(token, authCenterClientId, scopes, null), 1, null);
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            return new Result.Success(new AuxToken(((AuxToken) success.getValue()).getAccessToken(), ((AuxToken) success.getValue()).getExpireAt()));
        }
        if (result instanceof Result.Fail) {
            return new Result.Fail(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository
    @NotNull
    public Result<ApplicationInfo> auxAuthorizationInfo(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @NotNull String authCenterClientId) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(scopes, "scopes");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        Result result = (Result) BuildersKt__BuildersKt.m158290b(null, new C26194b(token, authCenterClientId, scopes, null), 1, null);
        if (result instanceof Result.Success) {
            return new Result.Success(((Result.Success) result).getValue());
        }
        if (result instanceof Result.Fail) {
            return new Result.Fail(((Result.Fail) result).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }
}
