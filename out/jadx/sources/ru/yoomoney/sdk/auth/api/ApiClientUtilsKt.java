package ru.yoomoney.sdk.auth.api;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.deserializer.ErrorResponseDeserializer;
import ru.yoomoney.sdk.auth.api.deserializer.OffsetDateTimeDeserializer;
import ru.yoomoney.sdk.auth.api.deserializer.ProcessErrorDeserializer;
import ru.yoomoney.sdk.auth.api.model.ErrorResponse;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.net.utils.HttpClientUtilsKt;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a.\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH\u0000\"\u0019\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000e"}, m150671d2 = {"gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "createApiClient", "Lru/yoomoney/sdk/auth/api/ApiClient;", "context", "Landroid/content/Context;", "baseUrl", "", "isDebugMode", "", QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ApiClientUtilsKt {
    private static final Gson gson = new GsonBuilder().m87113d(OffsetDateTime.class, new OffsetDateTimeDeserializer()).m87113d(ProcessError.class, new ProcessErrorDeserializer()).m87113d(ErrorResponse.class, new ErrorResponseDeserializer()).m87112b();

    @NotNull
    public static final ApiClient createApiClient(@NotNull Context context, @Nullable String str, boolean z2, @Nullable String str2) {
        Intrinsics.m151744j(context, "context");
        OkHttpClient okHttpClientCreateHttpClient = HttpClientUtilsKt.createHttpClient(context, str2, z2);
        Gson gson2 = gson;
        Intrinsics.m151743i(gson2, "gson");
        return new ApiClient(okHttpClientCreateHttpClient, str, gson2);
    }

    public static /* synthetic */ ApiClient createApiClient$default(Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return createApiClient(context, str, z2, str2);
    }

    public static final Gson getGson() {
        return gson;
    }
}
