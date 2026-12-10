package ru.yoomoney.sdk.auth.logout;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.protobuf.DescriptorProtos;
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
import ru.yoomoney.sdk.auth.api.account.AccountRepositoryImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/logout/LogoutWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LogoutWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.logout.LogoutWorker$a */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.logout.LogoutWorker", m151441f = "LogoutWorker.kt", m151442l = {21}, m151443m = "doWork")
    public static final class C26501a extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f189060a;

        /* JADX INFO: renamed from: c */
        public int f189062c;

        public C26501a(Continuation<? super C26501a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f189060a = obj;
            this.f189062c |= Integer.MIN_VALUE;
            return LogoutWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.logout.LogoutWorker$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.logout.LogoutWorker$doWork$2", m151441f = "LogoutWorker.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class C26502b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f189063a;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.logout.LogoutWorker$b$a */
        /* JADX INFO: loaded from: classes4.dex */
        @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.logout.LogoutWorker$doWork$2$1", m151441f = "LogoutWorker.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f189065a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AccountRepositoryImpl f189066b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f189067c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AccountRepositoryImpl accountRepositoryImpl, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f189066b = accountRepositoryImpl;
                this.f189067c = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f189066b, this.f189067c, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f189065a;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AccountRepositoryImpl accountRepositoryImpl = this.f189066b;
                    String str = this.f189067c;
                    this.f189065a = 1;
                    if (accountRepositoryImpl.revoke(str, this) == objF) {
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

        public C26502b(Continuation<? super C26502b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C26502b c26502b = LogoutWorker.this.new C26502b(continuation);
            c26502b.f189063a = obj;
            return c26502b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26502b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f189063a;
            String strM41878k = LogoutWorker.this.getInputData().m41878k("logoutBaseURL");
            boolean zM41875h = LogoutWorker.this.getInputData().m41875h("isDebugMode", false);
            Context applicationContext = LogoutWorker.this.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "applicationContext");
            AccountRepositoryImpl accountRepositoryImpl = new AccountRepositoryImpl(ApiClientUtilsKt.createApiClient$default(applicationContext, strM41878k, zM41875h, null, 8, null).getAccountApi());
            String strM41878k2 = LogoutWorker.this.getInputData().m41878k("logoutToken");
            if (strM41878k2 == null) {
                strM41878k2 = "";
            }
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new a(accountRepositoryImpl, strM41878k2, null), 3, null);
            return ListenableWorker.Result.m41900d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull Continuation<? super ListenableWorker.Result> continuation) {
        C26501a c26501a;
        if (continuation instanceof C26501a) {
            c26501a = (C26501a) continuation;
            int i3 = c26501a.f189062c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26501a.f189062c = i3 - Integer.MIN_VALUE;
            } else {
                c26501a = new C26501a(continuation);
            }
        } else {
            c26501a = new C26501a(continuation);
        }
        Object objM158413g = c26501a.f189060a;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26501a.f189062c;
        if (i4 == 0) {
            ResultKt.m150695b(objM158413g);
            C26502b c26502b = new C26502b(null);
            c26501a.f189062c = 1;
            objM158413g = CoroutineScopeKt.m158413g(c26502b, c26501a);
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
}
