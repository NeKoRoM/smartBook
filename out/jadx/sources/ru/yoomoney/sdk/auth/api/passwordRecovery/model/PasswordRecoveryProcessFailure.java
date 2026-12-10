package ru.yoomoney.sdk.auth.api.passwordRecovery.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.api.model.ProcessError;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcessFailure;", "Lru/yoomoney/sdk/auth/api/passwordRecovery/model/PasswordRecoveryProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", "error", "Lru/yoomoney/sdk/auth/api/model/ProcessError;", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZLru/yoomoney/sdk/auth/api/model/ProcessError;)V", "getAddToBackStack", "()Z", "getError", "()Lru/yoomoney/sdk/auth/api/model/ProcessError;", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PasswordRecoveryProcessFailure extends PasswordRecoveryProcess {

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("error")
    @NotNull
    private final ProcessError error;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryProcessFailure(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, @NotNull ProcessError error) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(error, "error");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.error = error;
    }

    public static /* synthetic */ PasswordRecoveryProcessFailure copy$default(PasswordRecoveryProcessFailure passwordRecoveryProcessFailure, String str, OffsetDateTime offsetDateTime, boolean z2, ProcessError processError, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = passwordRecoveryProcessFailure.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = passwordRecoveryProcessFailure.getExpireAt();
        }
        if ((i3 & 4) != 0) {
            z2 = passwordRecoveryProcessFailure.getAddToBackStack();
        }
        if ((i3 & 8) != 0) {
            processError = passwordRecoveryProcessFailure.error;
        }
        return passwordRecoveryProcessFailure.copy(str, offsetDateTime, z2, processError);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final OffsetDateTime component2() {
        return getExpireAt();
    }

    public final boolean component3() {
        return getAddToBackStack();
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProcessError getError() {
        return this.error;
    }

    @NotNull
    public final PasswordRecoveryProcessFailure copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, @NotNull ProcessError error) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        Intrinsics.m151744j(error, "error");
        return new PasswordRecoveryProcessFailure(id, expireAt, addToBackStack, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordRecoveryProcessFailure)) {
            return false;
        }
        PasswordRecoveryProcessFailure passwordRecoveryProcessFailure = (PasswordRecoveryProcessFailure) other;
        return Intrinsics.m151739e(getId(), passwordRecoveryProcessFailure.getId()) && Intrinsics.m151739e(getExpireAt(), passwordRecoveryProcessFailure.getExpireAt()) && getAddToBackStack() == passwordRecoveryProcessFailure.getAddToBackStack() && Intrinsics.m151739e(this.error, passwordRecoveryProcessFailure.error);
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
    }

    @NotNull
    public final ProcessError getError() {
        return this.error;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public OffsetDateTime getExpireAt() {
        return this.expireAt;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    @NotNull
    public String getId() {
        return this.id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        return this.error.hashCode() + ((iHashCode + r2) * 31);
    }

    @NotNull
    public String toString() {
        return "PasswordRecoveryProcessFailure(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", error=" + this.error + ")";
    }
}
