package ru.yoomoney.sdk.auth.api.passwordRecovery.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Origin;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryIdentifierRequest;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/method/PasswordRecoveryRequest;", "origin", "Lru/yoomoney/sdk/auth/api/Origin;", "(Lru/yoomoney/sdk/auth/api/Origin;)V", "getOrigin", "()Lru/yoomoney/sdk/auth/api/Origin;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordRecoveryIdentifierRequest extends PasswordRecoveryRequest {

    @SerializedName("origin")
    @NotNull
    private final Origin origin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryIdentifierRequest(@NotNull Origin origin) {
        super(PasswordRecoveryRequest.Type.IDENTIFIER, null);
        Intrinsics.m151744j(origin, "origin");
        this.origin = origin;
    }

    public static /* synthetic */ PasswordRecoveryIdentifierRequest copy$default(PasswordRecoveryIdentifierRequest passwordRecoveryIdentifierRequest, Origin origin, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            origin = passwordRecoveryIdentifierRequest.origin;
        }
        return passwordRecoveryIdentifierRequest.copy(origin);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    @NotNull
    public final PasswordRecoveryIdentifierRequest copy(@NotNull Origin origin) {
        Intrinsics.m151744j(origin, "origin");
        return new PasswordRecoveryIdentifierRequest(origin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PasswordRecoveryIdentifierRequest) && this.origin == ((PasswordRecoveryIdentifierRequest) other).origin;
    }

    @NotNull
    public final Origin getOrigin() {
        return this.origin;
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "PasswordRecoveryIdentifierRequest(origin=" + this.origin + ")";
    }
}
