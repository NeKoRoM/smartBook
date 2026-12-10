package ru.sberbank.mobile.clickstream.p434db.processor.entities;

import androidx.room.Entity;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Settings;
import okio.Segment;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes5.dex */
@Entity
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0003\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010*R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b4\u0010\u001a\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00105\u001a\u0004\b.\u0010\u001a\"\u0004\b9\u00107R$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b8\u0010\u001a\"\u0004\b;\u00107R$\u0010\r\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00105\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u00107R\"\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u00107R$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u00105\u001a\u0004\b:\u0010\u001a\"\u0004\bB\u00107R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u00105\u001a\u0004\b<\u0010\u001a\"\u0004\bC\u00107R$\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u00105\u001a\u0004\b&\u0010\u001a\"\u0004\bD\u00107R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u00105\u001a\u0004\b \u0010\u001a\"\u0004\bF\u00107R$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00105\u001a\u0004\b+\u0010\u001a\"\u0004\bG\u00107R$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00105\u001a\u0004\b?\u0010\u001a\"\u0004\bH\u00107R0\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010I\u001a\u0004\bE\u0010J\"\u0004\bK\u0010L¨\u0006M"}, m150671d2 = {"Lru/sberbank/mobile/clickstream/db/processor/entities/SberbankAnalyticsDataDBEntity;", "", "", "ownId", "", "metaId", "profileId", "", "isSending", "", "eventCategory", "eventAction", "eventType", "value", "timeStamp", "geoLatitude", "geoLongitude", "cellularProvider", C14170v8.i.f104239Y, C14170v8.i.f104277t, "internalIP", "Ljava/util/SortedMap;", "propertiesMap", "<init>", "(JIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/SortedMap;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", CampaignEx.JSON_KEY_AD_K, "()J", "A", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "j", "z", "(I)V", "c", "l", "B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", TtmlNode.TAG_P, "()Z", "setSending", "(Z)V", "e", "Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "f", "t", "g", "v", "h", "o", "E", "i", C13832nb.f102296q, "D", "w", "x", "r", "m", CampaignEx.JSON_KEY_AD_Q, "s", "y", "Ljava/util/SortedMap;", "()Ljava/util/SortedMap;", "C", "(Ljava/util/SortedMap;)V", "ClickstreamCoreLib_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final /* data */ class SberbankAnalyticsDataDBEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private long ownId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private int metaId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private int profileId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private boolean isSending;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private String eventCategory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private String eventAction;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private String eventType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private String value;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private String timeStamp;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private String geoLatitude;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private String geoLongitude;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private String cellularProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private String batteryLevel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private String connectionType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private String internalIP;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private SortedMap propertiesMap;

    public SberbankAnalyticsDataDBEntity() {
        this(0L, 0, 0, false, null, null, null, null, null, null, null, null, null, null, null, null, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    public SberbankAnalyticsDataDBEntity(long j3, int i3, int i4, boolean z2, String str, String eventAction, String str2, String str3, String timeStamp, String str4, String str5, String str6, String str7, String str8, String str9, SortedMap sortedMap) {
        Intrinsics.m151744j(eventAction, "eventAction");
        Intrinsics.m151744j(timeStamp, "timeStamp");
        this.ownId = j3;
        this.metaId = i3;
        this.profileId = i4;
        this.isSending = z2;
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
        this.propertiesMap = sortedMap;
    }

    public /* synthetic */ SberbankAnalyticsDataDBEntity(long j3, int i3, int i4, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, SortedMap sortedMap, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0L : j3, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) == 0 ? z2 : false, (i5 & 16) != 0 ? null : str, (i5 & 32) != 0 ? "" : str2, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? null : str4, (i5 & 256) == 0 ? str5 : "", (i5 & 512) != 0 ? null : str6, (i5 & 1024) != 0 ? null : str7, (i5 & C13781a.f101803n) != 0 ? null : str8, (i5 & 4096) != 0 ? null : str9, (i5 & Segment.SIZE) != 0 ? null : str10, (i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str11, (i5 & 32768) != 0 ? null : sortedMap);
    }

    /* JADX INFO: renamed from: A */
    public final void m165709A(long j3) {
        this.ownId = j3;
    }

    /* JADX INFO: renamed from: B */
    public final void m165710B(int i3) {
        this.profileId = i3;
    }

    /* JADX INFO: renamed from: C */
    public final void m165711C(SortedMap sortedMap) {
        this.propertiesMap = sortedMap;
    }

    /* JADX INFO: renamed from: D */
    public final void m165712D(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.timeStamp = str;
    }

    /* JADX INFO: renamed from: E */
    public final void m165713E(String str) {
        this.value = str;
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
        if (!(other instanceof SberbankAnalyticsDataDBEntity)) {
            return false;
        }
        SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity = (SberbankAnalyticsDataDBEntity) other;
        return this.ownId == sberbankAnalyticsDataDBEntity.ownId && this.metaId == sberbankAnalyticsDataDBEntity.metaId && this.profileId == sberbankAnalyticsDataDBEntity.profileId && this.isSending == sberbankAnalyticsDataDBEntity.isSending && Intrinsics.m151739e(this.eventCategory, sberbankAnalyticsDataDBEntity.eventCategory) && Intrinsics.m151739e(this.eventAction, sberbankAnalyticsDataDBEntity.eventAction) && Intrinsics.m151739e(this.eventType, sberbankAnalyticsDataDBEntity.eventType) && Intrinsics.m151739e(this.value, sberbankAnalyticsDataDBEntity.value) && Intrinsics.m151739e(this.timeStamp, sberbankAnalyticsDataDBEntity.timeStamp) && Intrinsics.m151739e(this.geoLatitude, sberbankAnalyticsDataDBEntity.geoLatitude) && Intrinsics.m151739e(this.geoLongitude, sberbankAnalyticsDataDBEntity.geoLongitude) && Intrinsics.m151739e(this.cellularProvider, sberbankAnalyticsDataDBEntity.cellularProvider) && Intrinsics.m151739e(this.batteryLevel, sberbankAnalyticsDataDBEntity.batteryLevel) && Intrinsics.m151739e(this.connectionType, sberbankAnalyticsDataDBEntity.connectionType) && Intrinsics.m151739e(this.internalIP, sberbankAnalyticsDataDBEntity.internalIP) && Intrinsics.m151739e(this.propertiesMap, sberbankAnalyticsDataDBEntity.propertiesMap);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGeoLatitude() {
        return this.geoLatitude;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getGeoLongitude() {
        return this.geoLongitude;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    public int hashCode() {
        int iM42684a = ((((AbstractC3742q.m42684a(this.ownId) * 31) + this.metaId) * 31) + this.profileId) * 31;
        boolean z2 = this.isSending;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iM42684a + r2) * 31;
        String str = this.eventCategory;
        int iHashCode = (i3 + (str != null ? str.hashCode() : 0)) * 31;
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
        SortedMap sortedMap = this.propertiesMap;
        return iHashCode11 + (sortedMap != null ? sortedMap.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getInternalIP() {
        return this.internalIP;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMetaId() {
        return this.metaId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getOwnId() {
        return this.ownId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final SortedMap getPropertiesMap() {
        return this.propertiesMap;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsSending() {
        return this.isSending;
    }

    /* JADX INFO: renamed from: q */
    public final void m165730q(String str) {
        this.batteryLevel = str;
    }

    /* JADX INFO: renamed from: r */
    public final void m165731r(String str) {
        this.cellularProvider = str;
    }

    /* JADX INFO: renamed from: s */
    public final void m165732s(String str) {
        this.connectionType = str;
    }

    /* JADX INFO: renamed from: t */
    public final void m165733t(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.eventAction = str;
    }

    public String toString() {
        return "SberbankAnalyticsDataDBEntity(ownId=" + this.ownId + ", metaId=" + this.metaId + ", profileId=" + this.profileId + ", isSending=" + this.isSending + ", eventCategory=" + this.eventCategory + ", eventAction=" + this.eventAction + ", eventType=" + this.eventType + ", value=" + this.value + ", timeStamp=" + this.timeStamp + ", geoLatitude=" + this.geoLatitude + ", geoLongitude=" + this.geoLongitude + ", cellularProvider=" + this.cellularProvider + ", batteryLevel=" + this.batteryLevel + ", connectionType=" + this.connectionType + ", internalIP=" + this.internalIP + ", propertiesMap=" + this.propertiesMap + ")";
    }

    /* JADX INFO: renamed from: u */
    public final void m165734u(String str) {
        this.eventCategory = str;
    }

    /* JADX INFO: renamed from: v */
    public final void m165735v(String str) {
        this.eventType = str;
    }

    /* JADX INFO: renamed from: w */
    public final void m165736w(String str) {
        this.geoLatitude = str;
    }

    /* JADX INFO: renamed from: x */
    public final void m165737x(String str) {
        this.geoLongitude = str;
    }

    /* JADX INFO: renamed from: y */
    public final void m165738y(String str) {
        this.internalIP = str;
    }

    /* JADX INFO: renamed from: z */
    public final void m165739z(int i3) {
        this.metaId = i3;
    }
}
