package ru.yoomoney.sdk.auth.api.sessionTicket;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.api.ApiExtentionsKt;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.model.ErrorResponse;
import ru.yoomoney.sdk.auth.api.model.RequestParametersFailure;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0000\u0010\u0006*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00060\bH\u0000¨\u0006\t"}, m150671d2 = {"parseError", "Lru/yoomoney/sdk/auth/api/Result$Fail;", "json", "", "parseSessionTicketResponse", "Lru/yoomoney/sdk/auth/api/Result;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lretrofit2/Response;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SessionTicketApiExtensionsKt {
    private static final Result.Fail parseError(String str) {
        ErrorResponse errorResponse = (ErrorResponse) ApiClientUtilsKt.getGson().m87082m(str, ErrorResponse.class);
        Intrinsics.m151743i(errorResponse, "errorResponse");
        return new Result.Fail(ApiExtentionsKt.toFailure(errorResponse));
    }

    @NotNull
    public static final <T> Result<T> parseSessionTicketResponse(@NotNull Response<T> response) {
        Result.Fail fail;
        Intrinsics.m151744j(response, "<this>");
        try {
            if (response.m165521e()) {
                Object objM165518a = response.m165518a();
                return objM165518a != null ? new Result.Success(objM165518a) : new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            if (response.m165519b() == 400) {
                ResponseBody responseBodyM165520d = response.m165520d();
                return new Result.Fail(new RequestParametersFailure(responseBodyM165520d != null ? responseBodyM165520d.string() : null));
            }
            ResponseBody responseBodyM165520d2 = response.m165520d();
            if (responseBodyM165520d2 == null || (fail = parseError(responseBodyM165520d2.string())) == null) {
                fail = new Result.Fail(new TechnicalFailure(null, 1, null));
            }
            return fail;
        } catch (Exception e3) {
            return new Result.Fail(ApiExtentionsKt.toFailure(e3));
        }
    }
}
