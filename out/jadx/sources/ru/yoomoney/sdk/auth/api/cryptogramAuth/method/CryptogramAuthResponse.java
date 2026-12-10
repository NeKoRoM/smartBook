package ru.yoomoney.sdk.auth.api.cryptogramAuth.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthResponse;", "", "authCryptogram", "", "(Ljava/lang/String;)V", "getAuthCryptogram", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class CryptogramAuthResponse {

    @SerializedName("authCryptogram")
    @NotNull
    private final String authCryptogram;

    public CryptogramAuthResponse(@NotNull String authCryptogram) {
        Intrinsics.m151744j(authCryptogram, "authCryptogram");
        this.authCryptogram = authCryptogram;
    }

    public static /* synthetic */ CryptogramAuthResponse copy$default(CryptogramAuthResponse cryptogramAuthResponse, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cryptogramAuthResponse.authCryptogram;
        }
        return cryptogramAuthResponse.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthCryptogram() {
        return this.authCryptogram;
    }

    @NotNull
    public final CryptogramAuthResponse copy(@NotNull String authCryptogram) {
        Intrinsics.m151744j(authCryptogram, "authCryptogram");
        return new CryptogramAuthResponse(authCryptogram);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CryptogramAuthResponse) && Intrinsics.m151739e(this.authCryptogram, ((CryptogramAuthResponse) other).authCryptogram);
    }

    @NotNull
    public final String getAuthCryptogram() {
        return this.authCryptogram;
    }

    public int hashCode() {
        return this.authCryptogram.hashCode();
    }

    @NotNull
    public String toString() {
        return "CryptogramAuthResponse(authCryptogram=" + this.authCryptogram + ")";
    }
}
