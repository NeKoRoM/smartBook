package com.kursx.smartbook.server.dto;

import com.google.gson.annotations.SerializedName;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b \u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b!\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b#\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b$\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b%\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b'\u0010\u0012¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/server/dto/ReferrerDto;", "", "", "installReferrer", "", "referrerClickTimestampSeconds", "installBeginTimestampSeconds", "installVersion", "fingerprint", "deviceId", "gsfId", "mediaDrmId", "id", C14170v8.h.f104137G, "store", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/lang/Long;", "getReferrerClickTimestampSeconds", "()Ljava/lang/Long;", "getInstallBeginTimestampSeconds", "getInstallVersion", "getFingerprint", "getDeviceId", "getGsfId", "getMediaDrmId", "getId", "getDevice", "getStore", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ReferrerDto {

    @SerializedName(C14170v8.h.f104137G)
    @Nullable
    private final String device;

    @SerializedName("deviceId")
    @Nullable
    private final String deviceId;

    @SerializedName("fingerprint")
    @Nullable
    private final String fingerprint;

    @SerializedName("gsfId")
    @Nullable
    private final String gsfId;

    @SerializedName("id")
    @Nullable
    private final String id;

    @SerializedName("installBeginTimestamp")
    @Nullable
    private final Long installBeginTimestampSeconds;

    @SerializedName("installReferrer")
    @Nullable
    private final String installReferrer;

    @SerializedName("installVersion")
    @Nullable
    private final String installVersion;

    @SerializedName("mediaDrmId")
    @Nullable
    private final String mediaDrmId;

    @SerializedName("referrerClickTimestamp")
    @Nullable
    private final Long referrerClickTimestampSeconds;

    @SerializedName("store")
    @Nullable
    private final String store;

    public ReferrerDto(String str, Long l2, Long l3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.installReferrer = str;
        this.referrerClickTimestampSeconds = l2;
        this.installBeginTimestampSeconds = l3;
        this.installVersion = str2;
        this.fingerprint = str3;
        this.deviceId = str4;
        this.gsfId = str5;
        this.mediaDrmId = str6;
        this.id = str7;
        this.device = str8;
        this.store = str9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getInstallReferrer() {
        return this.installReferrer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferrerDto)) {
            return false;
        }
        ReferrerDto referrerDto = (ReferrerDto) other;
        return Intrinsics.m151739e(this.installReferrer, referrerDto.installReferrer) && Intrinsics.m151739e(this.referrerClickTimestampSeconds, referrerDto.referrerClickTimestampSeconds) && Intrinsics.m151739e(this.installBeginTimestampSeconds, referrerDto.installBeginTimestampSeconds) && Intrinsics.m151739e(this.installVersion, referrerDto.installVersion) && Intrinsics.m151739e(this.fingerprint, referrerDto.fingerprint) && Intrinsics.m151739e(this.deviceId, referrerDto.deviceId) && Intrinsics.m151739e(this.gsfId, referrerDto.gsfId) && Intrinsics.m151739e(this.mediaDrmId, referrerDto.mediaDrmId) && Intrinsics.m151739e(this.id, referrerDto.id) && Intrinsics.m151739e(this.device, referrerDto.device) && Intrinsics.m151739e(this.store, referrerDto.store);
    }

    public int hashCode() {
        String str = this.installReferrer;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.referrerClickTimestampSeconds;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.installBeginTimestampSeconds;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.installVersion;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fingerprint;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gsfId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mediaDrmId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.id;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.device;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.store;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ReferrerDto(installReferrer=" + this.installReferrer + ", referrerClickTimestampSeconds=" + this.referrerClickTimestampSeconds + ", installBeginTimestampSeconds=" + this.installBeginTimestampSeconds + ", installVersion=" + this.installVersion + ", fingerprint=" + this.fingerprint + ", deviceId=" + this.deviceId + ", gsfId=" + this.gsfId + ", mediaDrmId=" + this.mediaDrmId + ", id=" + this.id + ", device=" + this.device + ", store=" + this.store + ")";
    }
}
