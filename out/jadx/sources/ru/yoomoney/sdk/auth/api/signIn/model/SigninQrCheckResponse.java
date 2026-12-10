package ru.yoomoney.sdk.auth.api.signIn.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/signIn/model/SigninQrCheckResponse;", "", "geolocation", "", "ipAddress", "application", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApplication", "()Ljava/lang/String;", "getGeolocation", "getIpAddress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SigninQrCheckResponse {

    @SerializedName("application")
    @Nullable
    private final String application;

    @SerializedName("geolocation")
    @Nullable
    private final String geolocation;

    @SerializedName("ipAddress")
    @NotNull
    private final String ipAddress;

    public SigninQrCheckResponse(@Nullable String str, @NotNull String ipAddress, @Nullable String str2) {
        Intrinsics.m151744j(ipAddress, "ipAddress");
        this.geolocation = str;
        this.ipAddress = ipAddress;
        this.application = str2;
    }

    public /* synthetic */ SigninQrCheckResponse(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, str2, (i3 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ SigninQrCheckResponse copy$default(SigninQrCheckResponse signinQrCheckResponse, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = signinQrCheckResponse.geolocation;
        }
        if ((i3 & 2) != 0) {
            str2 = signinQrCheckResponse.ipAddress;
        }
        if ((i3 & 4) != 0) {
            str3 = signinQrCheckResponse.application;
        }
        return signinQrCheckResponse.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGeolocation() {
        return this.geolocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApplication() {
        return this.application;
    }

    @NotNull
    public final SigninQrCheckResponse copy(@Nullable String geolocation, @NotNull String ipAddress, @Nullable String application) {
        Intrinsics.m151744j(ipAddress, "ipAddress");
        return new SigninQrCheckResponse(geolocation, ipAddress, application);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SigninQrCheckResponse)) {
            return false;
        }
        SigninQrCheckResponse signinQrCheckResponse = (SigninQrCheckResponse) other;
        return Intrinsics.m151739e(this.geolocation, signinQrCheckResponse.geolocation) && Intrinsics.m151739e(this.ipAddress, signinQrCheckResponse.ipAddress) && Intrinsics.m151739e(this.application, signinQrCheckResponse.application);
    }

    @Nullable
    public final String getApplication() {
        return this.application;
    }

    @Nullable
    public final String getGeolocation() {
        return this.geolocation;
    }

    @NotNull
    public final String getIpAddress() {
        return this.ipAddress;
    }

    public int hashCode() {
        String str = this.geolocation;
        int iM166000a = C26109a.m166000a(this.ipAddress, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.application;
        return iM166000a + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SigninQrCheckResponse(geolocation=" + this.geolocation + ", ipAddress=" + this.ipAddress + ", application=" + this.application + ")";
    }
}
