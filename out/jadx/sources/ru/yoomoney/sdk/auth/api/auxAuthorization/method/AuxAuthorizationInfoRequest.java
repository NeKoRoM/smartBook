package ru.yoomoney.sdk.auth.api.auxAuthorization.method;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/auxAuthorization/method/AuxAuthorizationInfoRequest;", "", "clientId", "", "scopes", "", "(Ljava/lang/String;Ljava/util/List;)V", "getClientId", "()Ljava/lang/String;", "getScopes", "()Ljava/util/List;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxAuthorizationInfoRequest {

    @SerializedName("clientId")
    @NotNull
    private final String clientId;

    @SerializedName("scopes")
    @NotNull
    private final List<String> scopes;

    public AuxAuthorizationInfoRequest(@NotNull String clientId, @NotNull List<String> scopes) {
        Intrinsics.m151744j(clientId, "clientId");
        Intrinsics.m151744j(scopes, "scopes");
        this.clientId = clientId;
        this.scopes = scopes;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final List<String> getScopes() {
        return this.scopes;
    }
}
