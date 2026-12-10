package ru.yoomoney.sdk.auth.api.crypt.oauth;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.crypt.CryptUtils;
import ru.yoomoney.sdk.auth.api.crypt.oauth.model.VkApplicationType;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0082 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\t\u0010\b\u001a\u00020\u0004H\u0082 J\t\u0010\t\u001a\u00020\u0004H\u0082 J\f\u0010\n\u001a\u00020\u0004*\u00020\u0007H\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/crypt/oauth/OauthKeyProviderImpl;", "Lru/yoomoney/sdk/auth/api/crypt/oauth/OauthKeyProvider;", "()V", "appSecretKey", "", "getVkClientSecretKey", "type", "Lru/yoomoney/sdk/auth/api/crypt/oauth/model/VkApplicationType;", "oauthVkClientSecretIndie", "oauthVkClientSecretWallet", "getRawSecretKey", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OauthKeyProviderImpl implements OauthKeyProvider {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VkApplicationType.values().length];
            iArr[VkApplicationType.WALLET.ordinal()] = 1;
            iArr[VkApplicationType.INDIE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OauthKeyProviderImpl() {
        System.loadLibrary("oauth-keys-container");
    }

    private final native String appSecretKey();

    private final String getRawSecretKey(VkApplicationType vkApplicationType) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[vkApplicationType.ordinal()];
        if (i3 == 1) {
            return oauthVkClientSecretWallet();
        }
        if (i3 == 2) {
            return oauthVkClientSecretIndie();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final native String oauthVkClientSecretIndie();

    private final native String oauthVkClientSecretWallet();

    @Override // ru.yoomoney.sdk.auth.api.crypt.oauth.OauthKeyProvider
    @NotNull
    public String getVkClientSecretKey(@NotNull VkApplicationType type) {
        Intrinsics.m151744j(type, "type");
        CryptUtils cryptUtils = CryptUtils.INSTANCE;
        return cryptUtils.decryptApiSecretKey(cryptUtils.decodeAppSecretKey(appSecretKey()), getRawSecretKey(type));
    }
}
