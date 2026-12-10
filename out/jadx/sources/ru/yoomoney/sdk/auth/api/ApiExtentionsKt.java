package ru.yoomoney.sdk.auth.api;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13864o6;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.model.ErrorResponse;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.IllegalParametersErrorResponse;
import ru.yoomoney.sdk.auth.api.model.IllegalParametersFailure;
import ru.yoomoney.sdk.auth.api.model.InvalidTokenErrorResponse;
import ru.yoomoney.sdk.auth.api.model.InvalidTokenFailure;
import ru.yoomoney.sdk.auth.api.model.NetworkConnectionFailure;
import ru.yoomoney.sdk.auth.api.model.RuleViolationType;
import ru.yoomoney.sdk.auth.api.model.RulesViolationErrorResponse;
import ru.yoomoney.sdk.auth.api.model.RulesViolationFailure;
import ru.yoomoney.sdk.auth.api.model.TechnicalErrorResponse;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.api.model.UpdateRequireFailure;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aE\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a*\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n0\t\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a \u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u0012*\u00060\u0013j\u0002`\u0014\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"execute", "Lru/yoomoney/sdk/auth/api/Result;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeCall", "Lkotlin/Function0;", "Lretrofit2/Call;", "parseError", "Lru/yoomoney/sdk/auth/api/Result$Fail;", "json", "", "parseResponse", "Lretrofit2/Response;", "toFailure", "Lru/yoomoney/sdk/auth/api/model/Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lru/yoomoney/sdk/auth/api/model/ErrorResponse;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ApiExtentionsKt {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.ApiExtentionsKt$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.api.ApiExtentionsKt", m151441f = "ApiExtentions.kt", m151442l = {C13864o6.f102389f}, m151443m = "execute")
    public static final class C26126a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f188173a;

        /* JADX INFO: renamed from: b */
        public int f188174b;

        public C26126a(Continuation<? super C26126a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f188173a = obj;
            this.f188174b |= Integer.MIN_VALUE;
            return ApiExtentionsKt.execute(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object execute(@NotNull Function1<? super Continuation<? super Result<? extends T>>, ? extends Object> function1, @NotNull Continuation<? super Result<? extends T>> continuation) {
        C26126a c26126a;
        if (continuation instanceof C26126a) {
            c26126a = (C26126a) continuation;
            int i3 = c26126a.f188174b;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c26126a.f188174b = i3 - Integer.MIN_VALUE;
            } else {
                c26126a = new C26126a(continuation);
            }
        } else {
            c26126a = new C26126a(continuation);
        }
        Object objInvoke = c26126a.f188173a;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c26126a.f188174b;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objInvoke);
                c26126a.f188174b = 1;
                objInvoke = function1.invoke(c26126a);
                if (objInvoke == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            return (Result) objInvoke;
        } catch (Exception e3) {
            return new Result.Fail(toFailure(e3));
        }
    }

    @NotNull
    public static final <T> Result<T> executeCall(@NotNull Function0<? extends Call<T>> block) {
        Intrinsics.m151744j(block, "block");
        try {
            Response responseExecute = ((Call) block.invoke()).execute();
            Intrinsics.m151743i(responseExecute, "block().execute()");
            return parseResponse(responseExecute);
        } catch (Exception e3) {
            return new Result.Fail(toFailure(e3));
        }
    }

    private static final Result.Fail parseError(String str) {
        ErrorResponse errorResponse = (ErrorResponse) ApiClientUtilsKt.getGson().m87082m(str, ErrorResponse.class);
        Intrinsics.m151743i(errorResponse, "errorResponse");
        return new Result.Fail(toFailure(errorResponse));
    }

    @NotNull
    public static final <T> Result<T> parseResponse(@NotNull Response<T> response) {
        Result.Fail fail;
        Intrinsics.m151744j(response, "<this>");
        try {
            if (response.m165521e()) {
                Object objM165518a = response.m165518a();
                return objM165518a != null ? new Result.Success(objM165518a) : new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            ResponseBody responseBodyM165520d = response.m165520d();
            if (responseBodyM165520d == null || (fail = parseError(responseBodyM165520d.string())) == null) {
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return fail;
        } catch (Exception e3) {
            return new Result.Fail(toFailure(e3));
        }
    }

    @NotNull
    public static final Failure toFailure(@NotNull Exception exc) {
        Intrinsics.m151744j(exc, "<this>");
        if (exc instanceof SocketException ? true : exc instanceof SocketTimeoutException ? true : exc instanceof InterruptedIOException ? true : exc instanceof UnknownHostException) {
            return new NetworkConnectionFailure(exc.getMessage());
        }
        return exc instanceof UpdateRequiredException ? UpdateRequireFailure.INSTANCE : new TechnicalFailure(null, 1, null);
    }

    @NotNull
    public static final Failure toFailure(@NotNull ErrorResponse errorResponse) {
        Intrinsics.m151744j(errorResponse, "<this>");
        if (errorResponse instanceof TechnicalErrorResponse) {
            return new TechnicalFailure(((TechnicalErrorResponse) errorResponse).getRetryAfter());
        }
        if (errorResponse instanceof IllegalParametersErrorResponse) {
            return new IllegalParametersFailure(((IllegalParametersErrorResponse) errorResponse).getParameterNames());
        }
        if (errorResponse instanceof InvalidTokenErrorResponse) {
            return InvalidTokenFailure.INSTANCE;
        }
        if (!(errorResponse instanceof RulesViolationErrorResponse)) {
            throw new NoWhenBranchMatchedException();
        }
        RuleViolationType rule = ((RulesViolationErrorResponse) errorResponse).getRule();
        return rule != null ? new RulesViolationFailure(rule) : new TechnicalFailure(null, 1, null);
    }
}
