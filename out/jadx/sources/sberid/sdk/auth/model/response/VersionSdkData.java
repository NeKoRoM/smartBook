package sberid.sdk.auth.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lsberid/sdk/auth/model/response/VersionSdkData;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsberid/sdk/auth/model/response/AndroidVersionSdkData;", "a", "Lsberid/sdk/auth/model/response/AndroidVersionSdkData;", "()Lsberid/sdk/auth/model/response/AndroidVersionSdkData;", "androidCheck", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class VersionSdkData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AndroidVersionSdkData androidCheck;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AndroidVersionSdkData getAndroidCheck() {
        return this.androidCheck;
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof VersionSdkData) && Intrinsics.m151739e(this.androidCheck, ((VersionSdkData) other).androidCheck);
        }
        return true;
    }

    public int hashCode() {
        AndroidVersionSdkData androidVersionSdkData = this.androidCheck;
        if (androidVersionSdkData != null) {
            return androidVersionSdkData.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "VersionSdkData(androidCheck=" + this.androidCheck + ")";
    }
}
