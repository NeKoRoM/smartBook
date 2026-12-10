package ru.yoomoney.sdk.auth.api.auxAuthorization;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepositoryProvider;", "", "()V", "create", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "context", "Landroid/content/Context;", "apiHost", "", "isDebugMode", "", QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxAuthorizationRepositoryProvider {

    @NotNull
    public static final AuxAuthorizationRepositoryProvider INSTANCE = new AuxAuthorizationRepositoryProvider();

    private AuxAuthorizationRepositoryProvider() {
    }

    public static /* synthetic */ AuxAuthorizationRepository create$default(AuxAuthorizationRepositoryProvider auxAuthorizationRepositoryProvider, Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return auxAuthorizationRepositoryProvider.create(context, str, z2, str2);
    }

    @NotNull
    public final AuxAuthorizationRepository create(@NotNull Context context, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        return new AuxAuthorizationRepositoryImpl(ApiClientUtilsKt.createApiClient(context, apiHost, isDebugMode, applicationUserAgent).getAuxAuthorizationApi());
    }
}
