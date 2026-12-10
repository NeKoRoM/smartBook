package ru.yoomoney.sdk.auth.transferData;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepository;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketResponse;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyRequest;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyResponse;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;
import ru.yoomoney.sdk.auth.utils.DecodedCryptogram;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JD\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\b\b\u0000\u0010\u0007*\u00020\b2\"\u0010\t\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b0\nH\u0002ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/transferData/TransferDataRepositoryImpl;", "Lru/yoomoney/sdk/auth/transferData/TransferDataRepository;", "sessionTicketRepository", "Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketRepository;", "(Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketRepository;)V", "executeBlocking", "Lru/yoomoney/sdk/auth/api/Result;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "function", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;)Lru/yoomoney/sdk/auth/api/Result;", "getData", "", YooMoneyAuth.KEY_CRYPTOGRAM, "prepareData", "json", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TransferDataRepositoryImpl implements TransferDataRepository {

    @NotNull
    private final SessionTicketRepository sessionTicketRepository;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$executeBlocking$1", m151441f = "TransferDataRepositoryImpl.kt", m151442l = {49}, m151443m = "invokeSuspend")
    public static final class C26850a<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f189552a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1<Continuation<? super Result<? extends T>>, Object> f189553b;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$a$a */
        /* JADX INFO: loaded from: classes.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$executeBlocking$1$1", m151441f = "TransferDataRepositoryImpl.kt", m151442l = {49}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Result<? extends T>>, Object> {

            /* JADX INFO: renamed from: a */
            public int f189554a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Function1<Continuation<? super Result<? extends T>>, Object> f189555b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> function1, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f189555b = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.f189555b, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f189554a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function1<Continuation<? super Result<? extends T>>, Object> function1 = this.f189555b;
                    this.f189554a = 1;
                    obj = function1.invoke(this);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C26850a(Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> function1, Continuation<? super C26850a> continuation) {
            super(2, continuation);
            this.f189553b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C26850a(this.f189553b, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26850a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f189552a;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                a aVar = new a(this.f189553b, null);
                this.f189552a = 1;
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$getData$1", m151441f = "TransferDataRepositoryImpl.kt", m151442l = {42}, m151443m = "invokeSuspend")
    public static final class C26851b extends SuspendLambda implements Function1<Continuation<? super Result<? extends String>>, Object> {

        /* JADX INFO: renamed from: a */
        public DecodedCryptogram f189556a;

        /* JADX INFO: renamed from: b */
        public int f189557b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f189558c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ TransferDataRepositoryImpl f189559d;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$b$a */
        /* JADX INFO: loaded from: classes13.dex */
        public static final class a extends Lambda implements Function1<SessionTicketVerifyResponse, Result<? extends String>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DecodedCryptogram f189560a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DecodedCryptogram decodedCryptogram) {
                super(1);
                this.f189560a = decodedCryptogram;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SessionTicketVerifyResponse it = (SessionTicketVerifyResponse) obj;
                Intrinsics.m151744j(it, "it");
                return new Result.Success(CipherChaCha20Poly1305Kt.decryptCryptogram(this.f189560a, it.getSecret()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26851b(String str, Continuation continuation, TransferDataRepositoryImpl transferDataRepositoryImpl) {
            super(1, continuation);
            this.f189558c = str;
            this.f189559d = transferDataRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C26851b(this.f189558c, continuation, this.f189559d);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26851b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DecodedCryptogram decodedCryptogram;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f189557b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                DecodedCryptogram decodedCryptogramDecodeCryptogram = CipherChaCha20Poly1305Kt.decodeCryptogram(this.f189558c);
                SessionTicketRepository sessionTicketRepository = this.f189559d.sessionTicketRepository;
                SessionTicketVerifyRequest sessionTicketVerifyRequest = new SessionTicketVerifyRequest(decodedCryptogramDecodeCryptogram.getSessionTicket());
                this.f189556a = decodedCryptogramDecodeCryptogram;
                this.f189557b = 1;
                Object objVerify = sessionTicketRepository.verify(sessionTicketVerifyRequest, this);
                if (objVerify == objF) {
                    return objF;
                }
                decodedCryptogram = decodedCryptogramDecodeCryptogram;
                obj = objVerify;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                decodedCryptogram = this.f189556a;
                ResultKt.m150695b(obj);
            }
            return ((Result) obj).ifSuccessful(new a(decodedCryptogram));
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$c */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$prepareData$1", m151441f = "TransferDataRepositoryImpl.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class C26852c extends SuspendLambda implements Function1<Continuation<? super Result<? extends String>>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TransferDataRepositoryImpl f189561a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f189562b;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super Result<? extends SessionTicketResponse>>, Object>, SuspendFunction {
            public a(SessionTicketRepository sessionTicketRepository) {
                super(1, sessionTicketRepository, SessionTicketRepository.class, "sessionTicket", "sessionTicket(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((SessionTicketRepository) this.receiver).sessionTicket((Continuation) obj);
            }
        }

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$c$b */
        /* JADX INFO: loaded from: classes4.dex */
        public static final class b extends Lambda implements Function1<SessionTicketResponse, Result<? extends String>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ TransferDataRepositoryImpl f189563a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f189564b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TransferDataRepositoryImpl transferDataRepositoryImpl, String str) {
                super(1);
                this.f189563a = transferDataRepositoryImpl;
                this.f189564b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SessionTicketResponse sessionTicketResponse = (SessionTicketResponse) obj;
                Intrinsics.m151744j(sessionTicketResponse, "sessionTicketResponse");
                String sessionTicket = sessionTicketResponse.getSessionTicket();
                TransferDataRepositoryImpl transferDataRepositoryImpl = this.f189563a;
                return transferDataRepositoryImpl.executeBlocking(new C26853a(sessionTicket, null, transferDataRepositoryImpl)).ifSuccessful(new C26854b(this.f189564b, sessionTicket));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26852c(String str, Continuation continuation, TransferDataRepositoryImpl transferDataRepositoryImpl) {
            super(1, continuation);
            this.f189561a = transferDataRepositoryImpl;
            this.f189562b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C26852c(this.f189562b, continuation, this.f189561a);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C26852c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            return this.f189561a.executeBlocking(new a(this.f189561a.sessionTicketRepository)).ifSuccessful(new b(this.f189561a, this.f189562b));
        }
    }

    public TransferDataRepositoryImpl(@NotNull SessionTicketRepository sessionTicketRepository) {
        Intrinsics.m151744j(sessionTicketRepository, "sessionTicketRepository");
        this.sessionTicketRepository = sessionTicketRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Result<T> executeBlocking(Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> function) {
        return (Result) BuildersKt__BuildersKt.m158290b(null, new C26850a(function, null), 1, null);
    }

    @Override // ru.yoomoney.sdk.auth.transferData.TransferDataRepository
    @NotNull
    public Result<String> getData(@NotNull String cryptogram) {
        Intrinsics.m151744j(cryptogram, "cryptogram");
        return executeBlocking(new C26851b(cryptogram, null, this));
    }

    @Override // ru.yoomoney.sdk.auth.transferData.TransferDataRepository
    @NotNull
    public Result<String> prepareData(@NotNull String json) {
        Intrinsics.m151744j(json, "json");
        return executeBlocking(new C26852c(json, null, this));
    }
}
