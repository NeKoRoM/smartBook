package ru.yoomoney.sdk.auth.api.cryptogramAuth.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/cryptogramAuth/method/CryptogramAuthValidateRequest;", "", "hash", "", "salt", "authCryptogram", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthCryptogram", "()Ljava/lang/String;", "getHash", "getSalt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class CryptogramAuthValidateRequest {

    @SerializedName("authCryptogram")
    @NotNull
    private final String authCryptogram;

    @SerializedName("hash")
    @NotNull
    private final String hash;

    @SerializedName("salt")
    @NotNull
    private final String salt;

    public CryptogramAuthValidateRequest(@NotNull String hash, @NotNull String salt, @NotNull String authCryptogram) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(salt, "salt");
        Intrinsics.m151744j(authCryptogram, "authCryptogram");
        this.hash = hash;
        this.salt = salt;
        this.authCryptogram = authCryptogram;
    }

    public static /* synthetic */ CryptogramAuthValidateRequest copy$default(CryptogramAuthValidateRequest cryptogramAuthValidateRequest, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cryptogramAuthValidateRequest.hash;
        }
        if ((i3 & 2) != 0) {
            str2 = cryptogramAuthValidateRequest.salt;
        }
        if ((i3 & 4) != 0) {
            str3 = cryptogramAuthValidateRequest.authCryptogram;
        }
        return cryptogramAuthValidateRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSalt() {
        return this.salt;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthCryptogram() {
        return this.authCryptogram;
    }

    @NotNull
    public final CryptogramAuthValidateRequest copy(@NotNull String hash, @NotNull String salt, @NotNull String authCryptogram) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(salt, "salt");
        Intrinsics.m151744j(authCryptogram, "authCryptogram");
        return new CryptogramAuthValidateRequest(hash, salt, authCryptogram);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CryptogramAuthValidateRequest)) {
            return false;
        }
        CryptogramAuthValidateRequest cryptogramAuthValidateRequest = (CryptogramAuthValidateRequest) other;
        return Intrinsics.m151739e(this.hash, cryptogramAuthValidateRequest.hash) && Intrinsics.m151739e(this.salt, cryptogramAuthValidateRequest.salt) && Intrinsics.m151739e(this.authCryptogram, cryptogramAuthValidateRequest.authCryptogram);
    }

    @NotNull
    public final String getAuthCryptogram() {
        return this.authCryptogram;
    }

    @NotNull
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    public final String getSalt() {
        return this.salt;
    }

    public int hashCode() {
        return this.authCryptogram.hashCode() + C26109a.m166000a(this.salt, this.hash.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "CryptogramAuthValidateRequest(hash=" + this.hash + ", salt=" + this.salt + ", authCryptogram=" + this.authCryptogram + ")";
    }
}
