package ru.yoomoney.sdk.auth.api.login.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/method/LoginEnrollmentRequest;", "Lru/yoomoney/sdk/auth/api/login/method/LoginRequest;", "enrollmentId", "", "uid", "(Ljava/lang/String;Ljava/lang/String;)V", "getEnrollmentId", "()Ljava/lang/String;", "getUid", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class LoginEnrollmentRequest extends LoginRequest {

    @SerializedName("enrollmentId")
    @NotNull
    private final String enrollmentId;

    @SerializedName("uid")
    @NotNull
    private final String uid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnrollmentRequest(@NotNull String enrollmentId, @NotNull String uid) {
        super(LoginRequest.Type.ENROLLMENT, null);
        Intrinsics.m151744j(enrollmentId, "enrollmentId");
        Intrinsics.m151744j(uid, "uid");
        this.enrollmentId = enrollmentId;
        this.uid = uid;
    }

    public static /* synthetic */ LoginEnrollmentRequest copy$default(LoginEnrollmentRequest loginEnrollmentRequest, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = loginEnrollmentRequest.enrollmentId;
        }
        if ((i3 & 2) != 0) {
            str2 = loginEnrollmentRequest.uid;
        }
        return loginEnrollmentRequest.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnrollmentId() {
        return this.enrollmentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final LoginEnrollmentRequest copy(@NotNull String enrollmentId, @NotNull String uid) {
        Intrinsics.m151744j(enrollmentId, "enrollmentId");
        Intrinsics.m151744j(uid, "uid");
        return new LoginEnrollmentRequest(enrollmentId, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginEnrollmentRequest)) {
            return false;
        }
        LoginEnrollmentRequest loginEnrollmentRequest = (LoginEnrollmentRequest) other;
        return Intrinsics.m151739e(this.enrollmentId, loginEnrollmentRequest.enrollmentId) && Intrinsics.m151739e(this.uid, loginEnrollmentRequest.uid);
    }

    @NotNull
    public final String getEnrollmentId() {
        return this.enrollmentId;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.uid.hashCode() + (this.enrollmentId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "LoginEnrollmentRequest(enrollmentId=" + this.enrollmentId + ", uid=" + this.uid + ")";
    }
}
