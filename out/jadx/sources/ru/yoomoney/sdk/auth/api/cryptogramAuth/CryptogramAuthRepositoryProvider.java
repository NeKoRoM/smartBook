package ru.yoomoney.sdk.auth.api.cryptogramAuth;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ApiClient;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.TokenUtils;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl;
import ru.yoomoney.sdk.auth.api.crypt.ApiKeyProviderImpl;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepositoryImpl;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthRepositoryProvider;", "", "()V", "create", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthRepository;", "context", "Landroid/content/Context;", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "baseUrl", "", "isDebugMode", "", QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CryptogramAuthRepositoryProvider {

    @NotNull
    public static final CryptogramAuthRepositoryProvider INSTANCE = new CryptogramAuthRepositoryProvider();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryProvider$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C26200a extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f188377a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ClientAppParams f188378b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ServerTimeRepositoryImpl f188379c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26200a(boolean z2, ClientAppParams clientAppParams, ServerTimeRepositoryImpl serverTimeRepositoryImpl) {
            super(0);
            this.f188377a = z2;
            this.f188378b = clientAppParams;
            this.f188379c = serverTimeRepositoryImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenUtils.INSTANCE.generateTokenHeader(new ApiKeyProviderImpl(this.f188377a), this.f188378b, this.f188379c);
        }
    }

    private CryptogramAuthRepositoryProvider() {
    }

    @NotNull
    public final CryptogramAuthRepository create(@NotNull Context context, @NotNull ClientAppParams clientAppParams, @Nullable String baseUrl, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        ApiClient apiClientCreateApiClient = ApiClientUtilsKt.createApiClient(context, baseUrl, isDebugMode, applicationUserAgent);
        return new CryptogramAuthRepositoryImpl(apiClientCreateApiClient.getCryptogramAuthApi(), new C26200a(isDebugMode, clientAppParams, new ServerTimeRepositoryImpl(new CoreApiRepositoryImpl(apiClientCreateApiClient.getCoreApi()))));
    }
}
