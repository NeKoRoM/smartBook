package ru.yoomoney.sdk.auth.api;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jose4j.base64url.Base64Url;
import org.jose4j.jws.JsonWebSignature;
import org.jose4j.lang.JoseException;
import ru.yoomoney.sdk.auth.api.crypt.ApiKeyProvider;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\u00020\u0004*\u00020\fH\u0002¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/TokenUtils;", "", "()V", "generateTokenHeader", "", "apiKeyProvider", "Lru/yoomoney/sdk/auth/api/crypt/ApiKeyProvider;", "clientAppParams", "Lru/yoomoney/sdk/auth/api/ClientAppParams;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "toHexString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TokenUtils {

    @NotNull
    public static final TokenUtils INSTANCE = new TokenUtils();

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.TokenUtils$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26127a extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: a */
        public static final C26127a f188175a = new C26127a();

        public C26127a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            Intrinsics.m151743i(str, "format(this, *args)");
            return str;
        }
    }

    private TokenUtils() {
    }

    private final String toHexString(byte[] bArr) {
        return ArraysKt.m150944L0(bArr, "", null, null, 0, null, C26127a.f188175a, 30, null);
    }

    @NotNull
    public final String generateTokenHeader(@NotNull ApiKeyProvider apiKeyProvider, @NotNull ClientAppParams clientAppParams, @NotNull ServerTimeRepository serverTimeRepository) throws JoseException {
        Intrinsics.m151744j(apiKeyProvider, "apiKeyProvider");
        Intrinsics.m151744j(clientAppParams, "clientAppParams");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        long currentTimeMillis = serverTimeRepository.getCurrentTimeMillis() / ((long) 1000);
        int i3 = clientAppParams.getClientSecret() != null ? 2 : 1;
        JsonWebSignature jsonWebSignature = new JsonWebSignature();
        jsonWebSignature.m164032p("HS256");
        jsonWebSignature.m164037v(clientAppParams.getClientSecret() != null ? apiKeyProvider.getApiSecretKeyV2(clientAppParams.getClientSecret()) : apiKeyProvider.getApiSecretKeyV1());
        jsonWebSignature.m163994I("{\"iat\": " + currentTimeMillis + ", \"sub\": \"" + clientAppParams.getClientId() + "\"}");
        jsonWebSignature.m164035t("alg", "HS256");
        jsonWebSignature.m164035t("kid", String.valueOf(i3));
        jsonWebSignature.m164035t(ClientData.KEY_TYPE, "JWT");
        String it = jsonWebSignature.m164001z();
        if (i3 != 2) {
            TokenUtils tokenUtils = INSTANCE;
            Intrinsics.m151743i(it, "it");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = it.getBytes(charset);
            Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = tokenUtils.toHexString(bytes).getBytes(charset);
            Intrinsics.m151743i(bytes2, "this as java.lang.String).getBytes(charset)");
            it = Base64Url.m163812h(bytes2);
        }
        return "Client " + it;
    }
}
