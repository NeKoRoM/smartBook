package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.demandOnly.InterfaceC13750a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.b5 */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0002\u0007\fBI\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010&\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b'\u0010(J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0004R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0019\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0012\u0010 R\u0019\u0010&\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006)"}, m150671d2 = {"Lcom/ironsource/b5;", "", "Lcom/ironsource/mediationsdk/demandOnly/a;", C13748d.f101434g, "", "instanceId", "Lcom/ironsource/f5;", "a", "", "i", "providerName", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "auctionId", "Lcom/ironsource/mediationsdk/demandOnly/a;", "h", "()Lcom/ironsource/mediationsdk/demandOnly/a;", "c", "Lcom/ironsource/f5;", "e", "()Lcom/ironsource/f5;", "genericNotifications", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lorg/json/JSONObject;", "f", "()Lorg/json/JSONObject;", "genericParams", "configurations", "Lcom/ironsource/v4;", "Lcom/ironsource/v4;", "()Lcom/ironsource/v4;", "auctionReportUrls", "Lcom/ironsource/g5;", "g", "Lcom/ironsource/g5;", "()Lcom/ironsource/g5;", C13467f5.f100131r, "<init>", "(Ljava/lang/String;Lcom/ironsource/mediationsdk/demandOnly/a;Lcom/ironsource/f5;Lorg/json/JSONObject;Lorg/json/JSONObject;Lcom/ironsource/v4;Lcom/ironsource/g5;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13313b5 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String auctionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13750a waterfall;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13467f5 genericNotifications;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final JSONObject genericParams;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final JSONObject configurations;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final C14166v4 auctionReportUrls;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final AuctionServerData serverData;

    /* JADX INFO: renamed from: com.ironsource.b5$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0006\u0010\u0004\u001a\u00020\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\n\u0010\u0012R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\b\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0016\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, m150671d2 = {"Lcom/ironsource/b5$a;", "", "Lorg/json/JSONObject;", "auctionResponse", "a", "settingsJsonObject", "Lcom/ironsource/mediationsdk/demandOnly/a;", "Lcom/ironsource/f5;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13748d.f101434g, "", "instanceId", "Lcom/ironsource/v4;", "Lcom/ironsource/g5;", "Lcom/ironsource/b5;", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "auctionData", "Ljava/lang/String;", "()Ljava/lang/String;", "auctionId", "Lcom/ironsource/mediationsdk/demandOnly/a;", "e", "Lcom/ironsource/f5;", "genericNotifications", "f", "genericParams", "g", "configurations", "h", "Lcom/ironsource/v4;", "auctionReportUrls", "i", "Lcom/ironsource/g5;", C13467f5.f100131r, "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final JSONObject auctionData;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final String instanceId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final String auctionId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private final InterfaceC13750a waterfall;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final C13467f5 genericNotifications;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private final JSONObject genericParams;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private final JSONObject configurations;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private final C14166v4 auctionReportUrls;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private final AuctionServerData serverData;

        public a(@NotNull JSONObject auctionData, @NotNull String instanceId) {
            Intrinsics.m151744j(auctionData, "auctionData");
            Intrinsics.m151744j(instanceId, "instanceId");
            this.auctionData = auctionData;
            this.instanceId = instanceId;
            JSONObject jSONObjectM93640a = m93640a(auctionData);
            this.auctionId = auctionData.optString("auctionId");
            InterfaceC13750a interfaceC13750aM93638a = m93638a(auctionData, jSONObjectM93640a);
            this.waterfall = interfaceC13750aM93638a;
            this.genericNotifications = m93643c(jSONObjectM93640a);
            this.genericParams = m93644d(jSONObjectM93640a);
            this.configurations = m93642b(jSONObjectM93640a);
            this.auctionReportUrls = m93639a(interfaceC13750aM93638a, instanceId);
            this.serverData = m93641b(interfaceC13750aM93638a, instanceId);
        }

        /* JADX INFO: renamed from: a */
        private final InterfaceC13750a m93638a(JSONObject auctionResponse, JSONObject settingsJsonObject) {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = settingsJsonObject.optJSONObject(C13748d.f101431d);
            JSONArray jSONArrayOptJSONArray = auctionResponse.optJSONArray(C13748d.f101434g);
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeU = RangesKt.m151920u(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator<Integer> it = intRangeU.iterator();
                while (it.hasNext()) {
                    int iMo2657a = ((IntIterator) it).mo2657a();
                    C13467f5 c13467f5 = new C13467f5(jSONArrayOptJSONArray.getJSONObject(iMo2657a), iMo2657a, jSONObjectOptJSONObject);
                    if (!c13467f5.m94614l()) {
                        c13467f5 = null;
                    }
                    if (c13467f5 != null) {
                        arrayList2.add(c13467f5);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new InterfaceC13750a.a(arrayList);
        }

        /* JADX INFO: renamed from: a */
        private final C14166v4 m93639a(InterfaceC13750a waterfall, String instanceId) {
            C13467f5 c13467f5Mo96276a = waterfall.mo96276a(instanceId);
            if (c13467f5Mo96276a == null) {
                return null;
            }
            C14166v4 c14166v4 = new C14166v4();
            c14166v4.m98628a(c13467f5Mo96276a.m94604b());
            c14166v4.m98632c(c13467f5Mo96276a.m94609g());
            c14166v4.m98630b(c13467f5Mo96276a.m94608f());
            return c14166v4;
        }

        /* JADX INFO: renamed from: a */
        private final JSONObject m93640a(JSONObject auctionResponse) {
            JSONObject jSONObjectOptJSONObject = auctionResponse.optJSONObject("settings");
            return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        }

        /* JADX INFO: renamed from: b */
        private final AuctionServerData m93641b(InterfaceC13750a waterfall, String instanceId) {
            C13467f5 c13467f5Mo96276a = waterfall.mo96276a(instanceId);
            if (c13467f5Mo96276a == null) {
                return null;
            }
            String strM94612j = c13467f5Mo96276a.m94612j();
            Intrinsics.m151743i(strM94612j, "it.serverData");
            return new AuctionServerData(strM94612j);
        }

        /* JADX INFO: renamed from: b */
        private final JSONObject m93642b(JSONObject settingsJsonObject) {
            return settingsJsonObject.optJSONObject("configurations");
        }

        /* JADX INFO: renamed from: c */
        private final C13467f5 m93643c(JSONObject settingsJsonObject) {
            return new C13467f5(settingsJsonObject);
        }

        /* JADX INFO: renamed from: d */
        private final JSONObject m93644d(JSONObject settingsJsonObject) {
            return settingsJsonObject.optJSONObject("genericParams");
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13313b5 m93645a() {
            return new C13313b5(this.auctionId, this.waterfall, this.genericNotifications, this.genericParams, this.configurations, this.auctionReportUrls, this.serverData);
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final JSONObject getAuctionData() {
            return this.auctionData;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.b5$b, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\u000b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/b5$b;", "", "Lcom/ironsource/b5;", "auctionResponse", "", "instanceId", "Lkotlin/Result;", "a", "(Lcom/ironsource/b5;Ljava/lang/String;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "auctionData", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Object;", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final Object m93648a(C13313b5 auctionResponse, String instanceId) {
            C13433ef c13433ef;
            String auctionId = auctionResponse.getAuctionId();
            if (auctionId == null || auctionId.length() == 0) {
                Result.Companion companion = Result.INSTANCE;
                c13433ef = new C13433ef(C13547hb.f100549a.m95132i());
            } else if (auctionResponse.m93637i()) {
                Result.Companion companion2 = Result.INSTANCE;
                c13433ef = new C13433ef(C13547hb.f100549a.m95129f());
            } else {
                C13467f5 c13467f5M93628a = auctionResponse.m93628a(instanceId);
                if (c13467f5M93628a == null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    c13433ef = new C13433ef(C13547hb.f100549a.m95133j());
                } else {
                    String strM94612j = c13467f5M93628a.m94612j();
                    if (strM94612j != null && strM94612j.length() != 0) {
                        return Result.m150685b(auctionResponse);
                    }
                    Result.Companion companion4 = Result.INSTANCE;
                    c13433ef = new C13433ef(C13547hb.f100549a.m95128e());
                }
            }
            return Result.m150685b(ResultKt.m150694a(c13433ef));
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Object m93649a(@NotNull JSONObject auctionData, @NotNull String instanceId) {
            Intrinsics.m151744j(auctionData, "auctionData");
            Intrinsics.m151744j(instanceId, "instanceId");
            return m93648a(new a(auctionData, instanceId).m93645a(), instanceId);
        }
    }

    public C13313b5(@Nullable String str, @NotNull InterfaceC13750a waterfall, @NotNull C13467f5 genericNotifications, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable C14166v4 c14166v4, @Nullable AuctionServerData c13504g5) {
        Intrinsics.m151744j(waterfall, "waterfall");
        Intrinsics.m151744j(genericNotifications, "genericNotifications");
        this.auctionId = str;
        this.waterfall = waterfall;
        this.genericNotifications = genericNotifications;
        this.genericParams = jSONObject;
        this.configurations = jSONObject2;
        this.auctionReportUrls = c14166v4;
        this.serverData = c13504g5;
    }

    /* JADX INFO: renamed from: a */
    private final C13467f5 m93627a(InterfaceC13750a waterfall, String instanceId) {
        return waterfall.mo96276a(instanceId);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C13467f5 m93628a(@NotNull String providerName) {
        Intrinsics.m151744j(providerName, "providerName");
        return m93627a(this.waterfall, providerName);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m93629a() {
        AuctionServerData c13504g5 = this.serverData;
        if (c13504g5 != null) {
            return c13504g5.m94781d();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final C14166v4 getAuctionReportUrls() {
        return this.auctionReportUrls;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final JSONObject getConfigurations() {
        return this.configurations;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13467f5 getGenericNotifications() {
        return this.genericNotifications;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final JSONObject getGenericParams() {
        return this.genericParams;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final AuctionServerData getServerData() {
        return this.serverData;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final InterfaceC13750a getWaterfall() {
        return this.waterfall;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m93637i() {
        return this.waterfall.isEmpty();
    }
}
