package sberid.sdk.auth.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006%"}, m150671d2 = {"Lsberid/sdk/auth/model/response/ConfigModel;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "blackList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "sberIDOidcWebUrl", "", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "oidcUrlMap", "Lsberid/sdk/auth/model/response/Toggles;", "Lsberid/sdk/auth/model/response/Toggles;", "e", "()Lsberid/sdk/auth/model/response/Toggles;", "toggles", "Lsberid/sdk/auth/model/response/VersionSdkData;", "Lsberid/sdk/auth/model/response/VersionSdkData;", "f", "()Lsberid/sdk/auth/model/response/VersionSdkData;", "versionData", "hostWhiteList", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class ConfigModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Set blackList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String sberIDOidcWebUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Map oidcUrlMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Toggles toggles;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final VersionSdkData versionData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Set hostWhiteList;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Set getBlackList() {
        return this.blackList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Set getHostWhiteList() {
        return this.hostWhiteList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getOidcUrlMap() {
        return this.oidcUrlMap;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSberIDOidcWebUrl() {
        return this.sberIDOidcWebUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Toggles getToggles() {
        return this.toggles;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigModel)) {
            return false;
        }
        ConfigModel configModel = (ConfigModel) other;
        return Intrinsics.m151739e(this.blackList, configModel.blackList) && Intrinsics.m151739e(this.sberIDOidcWebUrl, configModel.sberIDOidcWebUrl) && Intrinsics.m151739e(this.oidcUrlMap, configModel.oidcUrlMap) && Intrinsics.m151739e(this.toggles, configModel.toggles) && Intrinsics.m151739e(this.versionData, configModel.versionData) && Intrinsics.m151739e(this.hostWhiteList, configModel.hostWhiteList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final VersionSdkData getVersionData() {
        return this.versionData;
    }

    public int hashCode() {
        Set set = this.blackList;
        int iHashCode = (set != null ? set.hashCode() : 0) * 31;
        String str = this.sberIDOidcWebUrl;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Map map = this.oidcUrlMap;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        Toggles toggles = this.toggles;
        int iHashCode4 = (iHashCode3 + (toggles != null ? toggles.hashCode() : 0)) * 31;
        VersionSdkData versionSdkData = this.versionData;
        int iHashCode5 = (iHashCode4 + (versionSdkData != null ? versionSdkData.hashCode() : 0)) * 31;
        Set set2 = this.hostWhiteList;
        return iHashCode5 + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        return "ConfigModel(blackList=" + this.blackList + ", sberIDOidcWebUrl=" + this.sberIDOidcWebUrl + ", oidcUrlMap=" + this.oidcUrlMap + ", toggles=" + this.toggles + ", versionData=" + this.versionData + ", hostWhiteList=" + this.hostWhiteList + ")";
    }
}
