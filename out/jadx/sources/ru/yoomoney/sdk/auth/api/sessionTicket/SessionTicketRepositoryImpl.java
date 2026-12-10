package ru.yoomoney.sdk.auth.api.sessionTicket;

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
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketResponse;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyRequest;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyResponse;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketRepositoryImpl;", "Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketRepository;", "api", "Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketApi;", "getToken", "Lkotlin/Function0;", "", "(Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketApi;Lkotlin/jvm/functions/Function0;)V", "sessionTicket", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/sessionTicket/method/SessionTicketResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verify", "Lru/yoomoney/sdk/auth/api/sessionTicket/method/SessionTicketVerifyResponse;", "request", "Lru/yoomoney/sdk/auth/api/sessionTicket/method/SessionTicketVerifyRequest;", "(Lru/yoomoney/sdk/auth/api/sessionTicket/method/SessionTicketVerifyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SessionTicketRepositoryImpl implements SessionTicketRepository {

    @NotNull
    private final SessionTicketApi api;

    @NotNull
    private final Function0<String> getToken;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepositoryImpl$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepositoryImpl$sessionTicket$2", m151441f = "SessionTicketRepositoryImpl.kt", m151442l = {16}, m151443m = "invokeSuspend")
    public static final class C26295a extends SuspendLambda implements Function1<Continuation<? super Result<? extends SessionTicketResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188735a;

        public C26295a(Continuation<? super C26295a> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SessionTicketRepositoryImpl.this.new C26295a(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26295a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188735a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SessionTicketApi sessionTicketApi = SessionTicketRepositoryImpl.this.api;
                String str = (String) SessionTicketRepositoryImpl.this.getToken.invoke();
                this.f188735a = 1;
                obj = sessionTicketApi.sessionTicket(str, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return SessionTicketApiExtensionsKt.parseSessionTicketResponse((Response) obj);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepositoryImpl$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepositoryImpl$verify$2", m151441f = "SessionTicketRepositoryImpl.kt", m151442l = {22}, m151443m = "invokeSuspend")
    public static final class C26296b extends SuspendLambda implements Function1<Continuation<? super Result<? extends SessionTicketVerifyResponse>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f188737a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SessionTicketVerifyRequest f188739c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26296b(SessionTicketVerifyRequest sessionTicketVerifyRequest, Continuation<? super C26296b> continuation) {
            super(1, continuation);
            this.f188739c = sessionTicketVerifyRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return SessionTicketRepositoryImpl.this.new C26296b(this.f188739c, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26296b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f188737a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SessionTicketApi sessionTicketApi = SessionTicketRepositoryImpl.this.api;
                String str = (String) SessionTicketRepositoryImpl.this.getToken.invoke();
                SessionTicketVerifyRequest sessionTicketVerifyRequest = this.f188739c;
                this.f188737a = 1;
                obj = sessionTicketApi.verify(str, sessionTicketVerifyRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return SessionTicketApiExtensionsKt.parseSessionTicketResponse((Response) obj);
        }
    }

    public SessionTicketRepositoryImpl(@NotNull SessionTicketApi api, @NotNull Function0<String> getToken) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(getToken, "getToken");
        this.api = api;
        this.getToken = getToken;
    }

    @Override // ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepository
    @Nullable
    public Object sessionTicket(@NotNull Continuation<? super Result<SessionTicketResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26295a(null), continuation);
    }

    @Override // ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepository
    @Nullable
    public Object verify(@NotNull SessionTicketVerifyRequest sessionTicketVerifyRequest, @NotNull Continuation<? super Result<SessionTicketVerifyResponse>> continuation) {
        return ApiExtentionsKt.execute(new C26296b(sessionTicketVerifyRequest, null), continuation);
    }
}
