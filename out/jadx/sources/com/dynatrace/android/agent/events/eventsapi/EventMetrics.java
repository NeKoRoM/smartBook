package com.dynatrace.android.agent.events.eventsapi;

/* JADX INFO: loaded from: classes.dex */
public class EventMetrics {

    /* JADX INFO: renamed from: a */
    private final String f68816a;

    /* JADX INFO: renamed from: b */
    private final String f68817b;

    /* JADX INFO: renamed from: c */
    private final String f68818c;

    /* JADX INFO: renamed from: d */
    private final String f68819d;

    /* JADX INFO: renamed from: e */
    private final String f68820e;

    /* JADX INFO: renamed from: f */
    private final String f68821f;

    /* JADX INFO: renamed from: g */
    private final boolean f68822g;

    /* JADX INFO: renamed from: h */
    private final String f68823h;

    /* JADX INFO: renamed from: i */
    private final String f68824i;

    /* JADX INFO: renamed from: j */
    private final String f68825j;

    /* JADX INFO: renamed from: k */
    private final String f68826k;

    /* JADX INFO: renamed from: l */
    private final String f68827l;

    /* JADX INFO: renamed from: m */
    private final String f68828m;

    /* JADX INFO: renamed from: n */
    private final String f68829n;

    /* JADX INFO: renamed from: o */
    private final Integer f68830o;

    /* JADX INFO: renamed from: p */
    private final String f68831p;

    /* JADX INFO: renamed from: q */
    private final String f68832q;

    public static class Builder {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventMetrics eventMetrics = (EventMetrics) obj;
        if (this.f68822g != eventMetrics.f68822g) {
            return false;
        }
        String str = this.f68816a;
        if (str == null ? eventMetrics.f68816a != null : !str.equals(eventMetrics.f68816a)) {
            return false;
        }
        String str2 = this.f68817b;
        if (str2 == null ? eventMetrics.f68817b != null : !str2.equals(eventMetrics.f68817b)) {
            return false;
        }
        String str3 = this.f68818c;
        if (str3 == null ? eventMetrics.f68818c != null : !str3.equals(eventMetrics.f68818c)) {
            return false;
        }
        String str4 = this.f68819d;
        if (str4 == null ? eventMetrics.f68819d != null : !str4.equals(eventMetrics.f68819d)) {
            return false;
        }
        String str5 = this.f68820e;
        if (str5 == null ? eventMetrics.f68820e != null : !str5.equals(eventMetrics.f68820e)) {
            return false;
        }
        String str6 = this.f68821f;
        if (str6 == null ? eventMetrics.f68821f != null : !str6.equals(eventMetrics.f68821f)) {
            return false;
        }
        String str7 = this.f68823h;
        if (str7 == null ? eventMetrics.f68823h != null : !str7.equals(eventMetrics.f68823h)) {
            return false;
        }
        String str8 = this.f68824i;
        if (str8 == null ? eventMetrics.f68824i != null : !str8.equals(eventMetrics.f68824i)) {
            return false;
        }
        String str9 = this.f68825j;
        if (str9 == null ? eventMetrics.f68825j != null : !str9.equals(eventMetrics.f68825j)) {
            return false;
        }
        String str10 = this.f68826k;
        if (str10 == null ? eventMetrics.f68826k != null : !str10.equals(eventMetrics.f68826k)) {
            return false;
        }
        String str11 = this.f68827l;
        if (str11 == null ? eventMetrics.f68827l != null : !str11.equals(eventMetrics.f68827l)) {
            return false;
        }
        String str12 = this.f68828m;
        if (str12 == null ? eventMetrics.f68828m != null : !str12.equals(eventMetrics.f68828m)) {
            return false;
        }
        String str13 = this.f68829n;
        if (str13 == null ? eventMetrics.f68829n != null : !str13.equals(eventMetrics.f68829n)) {
            return false;
        }
        Integer num = this.f68830o;
        if (num == null ? eventMetrics.f68830o != null : !num.equals(eventMetrics.f68830o)) {
            return false;
        }
        String str14 = this.f68832q;
        if (str14 == null ? eventMetrics.f68832q != null : !str14.equals(eventMetrics.f68832q)) {
            return false;
        }
        String str15 = this.f68831p;
        String str16 = eventMetrics.f68831p;
        if (str15 != null) {
            return str15.equals(str16);
        }
        return str16 == null;
    }

    public int hashCode() {
        String str = this.f68816a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f68817b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f68818c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f68819d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f68820e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f68821f;
        int iHashCode6 = (((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.f68822g ? 1 : 0)) * 31;
        String str7 = this.f68823h;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f68824i;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f68825j;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f68826k;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f68827l;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.f68828m;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.f68829n;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        Integer num = this.f68830o;
        int iHashCode14 = (iHashCode13 + (num != null ? num.hashCode() : 0)) * 31;
        String str14 = this.f68831p;
        int iHashCode15 = (iHashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.f68832q;
        return iHashCode15 + (str15 != null ? str15.hashCode() : 0);
    }

    public String toString() {
        return "EventMetrics{applicationId='" + this.f68816a + "', agentVersion='" + this.f68817b + "', agentTechnologyType='" + this.f68818c + "', agentFlavor='" + this.f68819d + "', deviceManufacturer='" + this.f68820e + "', deviceModelIdentifier='" + this.f68821f + "', deviceIsRooted=" + this.f68822g + ", osName='" + this.f68823h + "', osVersion='" + this.f68824i + "', appVersion='" + this.f68825j + "', appShortVersion='" + this.f68826k + "', appBundle='" + this.f68827l + "', instanceId='" + this.f68828m + "', sessionId='" + this.f68829n + "', deviceBatteryLevel=" + this.f68830o + ", windowOrientation='" + this.f68831p + "', schemaVersion='" + this.f68832q + "'}";
    }
}
