package ru.yoomoney.sdk.auth.api.enrollment.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000b¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcessSetPassword;", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "id", "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "addToBackStack", "", "isEmailSet", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;ZZ)V", "getAddToBackStack", "()Z", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class EnrollmentProcessSetPassword extends EnrollmentProcess {

    @SerializedName("addToBackStack")
    private final boolean addToBackStack;

    @SerializedName("expireAt")
    @NotNull
    private final OffsetDateTime expireAt;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("isEmailSet")
    private final boolean isEmailSet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnrollmentProcessSetPassword(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean z2, boolean z3) {
        super(null);
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        this.id = id;
        this.expireAt = expireAt;
        this.addToBackStack = z2;
        this.isEmailSet = z3;
    }

    public static /* synthetic */ EnrollmentProcessSetPassword copy$default(EnrollmentProcessSetPassword enrollmentProcessSetPassword, String str, OffsetDateTime offsetDateTime, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = enrollmentProcessSetPassword.getId();
        }
        if ((i3 & 2) != 0) {
            offsetDateTime = enrollmentProcessSetPassword.getExpireAt();
        }
        if ((i3 & 4) != 0) {
            z2 = enrollmentProcessSetPassword.getAddToBackStack();
        }
        if ((i3 & 8) != 0) {
            z3 = enrollmentProcessSetPassword.isEmailSet;
        }
        return enrollmentProcessSetPassword.copy(str, offsetDateTime, z2, z3);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEmailSet() {
        return this.isEmailSet;
    }

    @NotNull
    public final EnrollmentProcessSetPassword copy(@NotNull String id, @NotNull OffsetDateTime expireAt, boolean addToBackStack, boolean isEmailSet) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(expireAt, "expireAt");
        return new EnrollmentProcessSetPassword(id, expireAt, addToBackStack, isEmailSet);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrollmentProcessSetPassword)) {
            return false;
        }
        EnrollmentProcessSetPassword enrollmentProcessSetPassword = (EnrollmentProcessSetPassword) other;
        return Intrinsics.m151739e(getId(), enrollmentProcessSetPassword.getId()) && Intrinsics.m151739e(getExpireAt(), enrollmentProcessSetPassword.getExpireAt()) && getAddToBackStack() == enrollmentProcessSetPassword.getAddToBackStack() && this.isEmailSet == enrollmentProcessSetPassword.isEmailSet;
    }

    @Override // ru.yoomoney.sdk.auth.api.Process
    public boolean getAddToBackStack() {
        return this.addToBackStack;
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
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = (getExpireAt().hashCode() + (getId().hashCode() * 31)) * 31;
        boolean addToBackStack = getAddToBackStack();
        ?? r2 = addToBackStack;
        if (addToBackStack) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        boolean z2 = this.isEmailSet;
        return i3 + (z2 ? 1 : z2);
    }

    public final boolean isEmailSet() {
        return this.isEmailSet;
    }

    @NotNull
    public String toString() {
        return "EnrollmentProcessSetPassword(id=" + getId() + ", expireAt=" + getExpireAt() + ", addToBackStack=" + getAddToBackStack() + ", isEmailSet=" + this.isEmailSet + ")";
    }
}
