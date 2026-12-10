package ru.yoomoney.sdk.auth.qrAuth;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.api.signIn.SignInRepositoryImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/QrAuthDeclineWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "getContext", "()Landroid/content/Context;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthDeclineWorker extends CoroutineWorker {

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker", m151441f = "QrAuthDeclineWorker.kt", m151442l = {22}, m151443m = "doWork")
    public static final class C26751a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f189454a;

        /* JADX INFO: renamed from: c */
        public int f189456c;

        public C26751a(Continuation<? super C26751a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189454a = obj;
            this.f189456c |= Integer.MIN_VALUE;
            return QrAuthDeclineWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker$doWork$2", m151441f = "QrAuthDeclineWorker.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class C26752b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f189457a;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker$b$a */
        /* JADX INFO: loaded from: classes9.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorker$doWork$2$1", m151441f = "QrAuthDeclineWorker.kt", m151442l = {37}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f189459a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SignInRepositoryImpl f189460b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f189461c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SignInRepositoryImpl signInRepositoryImpl, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f189460b = signInRepositoryImpl;
                this.f189461c = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f189460b, this.f189461c, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f189459a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    SignInRepositoryImpl signInRepositoryImpl = this.f189460b;
                    String str = this.f189461c;
                    this.f189459a = 1;
                    if (signInRepositoryImpl.decline(str, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        public C26752b(Continuation<? super C26752b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C26752b c26752b = QrAuthDeclineWorker.this.new C26752b(continuation);
            c26752b.f189457a = obj;
            return c26752b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26752b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f189457a;
            String strM41878k = QrAuthDeclineWorker.this.getInputData().m41878k(QrAuthDeclineWorkerKt.KEY_PROCESS_ID);
            if (strM41878k == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(strM41878k, "requireNotNull(inputData…etString(KEY_PROCESS_ID))");
            String strM41878k2 = QrAuthDeclineWorker.this.getInputData().m41878k("logoutBaseURL");
            if (strM41878k2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(strM41878k2, "requireNotNull(inputData…ing(KEY_LOGOUT_BASE_URL))");
            boolean zM41875h = QrAuthDeclineWorker.this.getInputData().m41875h("isDebugMode", false);
            String strM41878k3 = QrAuthDeclineWorker.this.getInputData().m41878k("logoutToken");
            if (strM41878k3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.m151743i(strM41878k3, "requireNotNull(inputData…String(KEY_LOGOUT_TOKEN))");
            String strM41878k4 = QrAuthDeclineWorker.this.getInputData().m41878k(QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT);
            Context applicationContext = QrAuthDeclineWorker.this.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "applicationContext");
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new a(new SignInRepositoryImpl(ApiClientUtilsKt.createApiClient(applicationContext, strM41878k2, zM41875h, strM41878k4).getSignInApi(), strM41878k3), strM41878k, null), 3, null);
            return ListenableWorker.Result.m41900d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrAuthDeclineWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(params, "params");
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull Continuation<? super ListenableWorker.Result> continuation) {
        C26751a c26751a;
        if (continuation instanceof C26751a) {
            c26751a = (C26751a) continuation;
            int i3 = c26751a.f189456c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26751a.f189456c = i3 - Integer.MIN_VALUE;
            } else {
                c26751a = new C26751a(continuation);
            }
        } else {
            c26751a = new C26751a(continuation);
        }
        Object objM158413g = c26751a.f189454a;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26751a.f189456c;
        if (i4 == 0) {
            ResultKt.m150695b(objM158413g);
            C26752b c26752b = new C26752b(null);
            c26751a.f189456c = 1;
            objM158413g = CoroutineScopeKt.m158413g(c26752b, c26751a);
            if (objM158413g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158413g);
        }
        Intrinsics.m151743i(objM158413g, "override suspend fun doW…   Result.success()\n    }");
        return objM158413g;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }
}
