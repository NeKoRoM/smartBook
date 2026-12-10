package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.z3 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0013\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\b\u0010\u0015R\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010#\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b\"\u0010%R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b \u0010%R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b(\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\u001e\u0010%¨\u0006-"}, m150671d2 = {"Lcom/ironsource/z3;", "", "Lorg/json/JSONObject;", "applicationEvents", "", C14170v8.h.f104159W, "", "", "a", "", "Z", CampaignEx.JSON_KEY_AD_K, "()Z", C13312b4.f99337a, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", C13312b4.f99338b, "c", C13312b4.f99339c, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "()I", C13312b4.f99340d, "e", "Ljava/lang/String;", "l", "()Ljava/lang/String;", C13312b4.f99341e, "f", "eventsType", "g", C13312b4.f99343g, "h", C13312b4.f99344h, "i", C13312b4.f99345i, "Ljava/util/List;", "()Ljava/util/List;", "optOutEvents", "optInEvents", "m", C13312b4.f99348l, C13312b4.f99349m, "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14313z3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean sendUltraEvents;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean sendEventsToggle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean eventsCompression;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int eventsCompressionLevel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final String serverEventsURL;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String eventsType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int backupThreshold;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int maxNumberOfEvents;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int maxEventsPerBatch;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final List<Integer> optOutEvents;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final List<Integer> optInEvents;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final List<Integer> triggerEvents;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final List<Integer> nonConnectivityEvents;

    public C14313z3(@NotNull JSONObject applicationEvents) {
        Intrinsics.m151744j(applicationEvents, "applicationEvents");
        this.sendUltraEvents = applicationEvents.optBoolean(C13312b4.f99337a, false);
        this.sendEventsToggle = applicationEvents.optBoolean(C13312b4.f99338b, false);
        this.eventsCompression = applicationEvents.optBoolean(C13312b4.f99339c, false);
        this.eventsCompressionLevel = applicationEvents.optInt(C13312b4.f99340d, -1);
        String strOptString = applicationEvents.optString(C13312b4.f99341e);
        Intrinsics.m151743i(strOptString, "applicationEvents.optStr…(SERVER_EVENTS_URL_FIELD)");
        this.serverEventsURL = strOptString;
        String strOptString2 = applicationEvents.optString(C13312b4.f99342f);
        Intrinsics.m151743i(strOptString2, "applicationEvents.optString(SERVER_EVENTS_TYPE)");
        this.eventsType = strOptString2;
        this.backupThreshold = applicationEvents.optInt(C13312b4.f99343g, -1);
        this.maxNumberOfEvents = applicationEvents.optInt(C13312b4.f99344h, -1);
        this.maxEventsPerBatch = applicationEvents.optInt(C13312b4.f99345i, 5000);
        this.optOutEvents = m99101a(applicationEvents, C13312b4.f99346j);
        this.optInEvents = m99101a(applicationEvents, C13312b4.f99347k);
        this.triggerEvents = m99101a(applicationEvents, C13312b4.f99348l);
        this.nonConnectivityEvents = m99101a(applicationEvents, C13312b4.f99349m);
    }

    /* JADX INFO: renamed from: a */
    private final List<Integer> m99101a(JSONObject applicationEvents, String key) {
        JSONArray jSONArrayOptJSONArray = applicationEvents.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.m151042n();
        }
        IntRange intRangeU = RangesKt.m151920u(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
        Iterator<Integer> it = intRangeU.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(((IntIterator) it).mo2657a())));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBackupThreshold() {
        return this.backupThreshold;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEventsCompression() {
        return this.eventsCompression;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getEventsCompressionLevel() {
        return this.eventsCompressionLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEventsType() {
        return this.eventsType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxEventsPerBatch() {
        return this.maxEventsPerBatch;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMaxNumberOfEvents() {
        return this.maxNumberOfEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<Integer> m99108g() {
        return this.nonConnectivityEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final List<Integer> m99109h() {
        return this.optInEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final List<Integer> m99110i() {
        return this.optOutEvents;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getSendEventsToggle() {
        return this.sendEventsToggle;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getSendUltraEvents() {
        return this.sendUltraEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getServerEventsURL() {
        return this.serverEventsURL;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final List<Integer> m99114m() {
        return this.triggerEvents;
    }
}
