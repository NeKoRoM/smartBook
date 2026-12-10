package ru.yoomoney.sdk.auth.api.crypt;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jose4j.keys.HmacKey;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/crypt/ApiKeyProvider;", "", "getApiSecretKeyV1", "Lorg/jose4j/keys/HmacKey;", "getApiSecretKeyV2", "clientSecret", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface ApiKeyProvider {
    @NotNull
    HmacKey getApiSecretKeyV1();

    @NotNull
    HmacKey getApiSecretKeyV2(@NotNull String clientSecret);
}
