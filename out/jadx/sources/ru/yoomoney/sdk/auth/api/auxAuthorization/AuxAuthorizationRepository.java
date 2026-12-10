package ru.yoomoney.sdk.auth.api.auxAuthorization;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H&J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0006H&¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "", "auxAuthorization", "Lru/yoomoney/sdk/auth/api/Result;", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "auxAuthorizationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface AuxAuthorizationRepository {

    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Result auxAuthorization$default(AuxAuthorizationRepository auxAuthorizationRepository, String str, List list, String str2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: auxAuthorization");
            }
            if ((i3 & 4) != 0) {
                str2 = null;
            }
            return auxAuthorizationRepository.auxAuthorization(str, list, str2);
        }
    }

    @NotNull
    Result<AuxToken> auxAuthorization(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @Nullable String authCenterClientId);

    @NotNull
    Result<ApplicationInfo> auxAuthorizationInfo(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @NotNull String authCenterClientId);
}
