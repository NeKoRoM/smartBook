package ru.sberbank.mobile.clickstream.models.data;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b*\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b.\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b%\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b/\u0010\u0014R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\b+\u00103\u001a\u0004\b0\u00104¨\u00065"}, m150671d2 = {"Lru/sberbank/mobile/clickstream/models/data/AnalyticsData;", "Ljava/io/Serializable;", "", "eventCategory", "eventAction", "eventType", "value", "timeStamp", "geoLatitude", "geoLongitude", "cellularProvider", C14170v8.i.f104239Y, C14170v8.i.f104277t, "internalIP", "", "Lru/sberbank/mobile/clickstream/models/data/AnalyticsProperty;", "properties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "m", "()J", TtmlNode.TAG_P, "(J)V", "syntheticId", "c", "Ljava/lang/String;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "o", "h", C13832nb.f102296q, "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "a", "Ljava/util/List;", "()Ljava/util/List;", "ClickstreamCoreLib_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class AnalyticsData implements Serializable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long syntheticId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String eventCategory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String eventAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String eventType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String value;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String timeStamp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String geoLatitude;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String geoLongitude;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final String cellularProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final String batteryLevel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final String connectionType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final String internalIP;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final List properties;

    public AnalyticsData(String str, String eventAction, String str2, String str3, String timeStamp, String str4, String str5, String str6, String str7, String str8, String str9, List list) {
        Intrinsics.m151744j(eventAction, "eventAction");
        Intrinsics.m151744j(timeStamp, "timeStamp");
        this.eventCategory = str;
        this.eventAction = eventAction;
        this.eventType = str2;
        this.value = str3;
        this.timeStamp = timeStamp;
        this.geoLatitude = str4;
        this.geoLongitude = str5;
        this.cellularProvider = str6;
        this.batteryLevel = str7;
        this.connectionType = str8;
        this.internalIP = str9;
        this.properties = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBatteryLevel() {
        return this.batteryLevel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCellularProvider() {
        return this.cellularProvider;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEventAction() {
        return this.eventAction;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsData)) {
            return false;
        }
        AnalyticsData analyticsData = (AnalyticsData) other;
        return Intrinsics.m151739e(this.eventCategory, analyticsData.eventCategory) && Intrinsics.m151739e(this.eventAction, analyticsData.eventAction) && Intrinsics.m151739e(this.eventType, analyticsData.eventType) && Intrinsics.m151739e(this.value, analyticsData.value) && Intrinsics.m151739e(this.timeStamp, analyticsData.timeStamp) && Intrinsics.m151739e(this.geoLatitude, analyticsData.geoLatitude) && Intrinsics.m151739e(this.geoLongitude, analyticsData.geoLongitude) && Intrinsics.m151739e(this.cellularProvider, analyticsData.cellularProvider) && Intrinsics.m151739e(this.batteryLevel, analyticsData.batteryLevel) && Intrinsics.m151739e(this.connectionType, analyticsData.connectionType) && Intrinsics.m151739e(this.internalIP, analyticsData.internalIP) && Intrinsics.m151739e(this.properties, analyticsData.properties);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGeoLatitude() {
        return this.geoLatitude;
    }

    public int hashCode() {
        String str = this.eventCategory;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.eventAction;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.eventType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.value;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.timeStamp;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.geoLatitude;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.geoLongitude;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.cellularProvider;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.batteryLevel;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.connectionType;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.internalIP;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        List list = this.properties;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getGeoLongitude() {
        return this.geoLongitude;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getInternalIP() {
        return this.internalIP;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final List getProperties() {
        return this.properties;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getSyntheticId() {
        return this.syntheticId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: p */
    public final void m165817p(long j3) {
        this.syntheticId = j3;
    }

    public String toString() {
        return "AnalyticsData(eventCategory=" + this.eventCategory + ", eventAction=" + this.eventAction + ", eventType=" + this.eventType + ", value=" + this.value + ", timeStamp=" + this.timeStamp + ", geoLatitude=" + this.geoLatitude + ", geoLongitude=" + this.geoLongitude + ", cellularProvider=" + this.cellularProvider + ", batteryLevel=" + this.batteryLevel + ", connectionType=" + this.connectionType + ", internalIP=" + this.internalIP + ", properties=" + this.properties + ")";
    }
}
