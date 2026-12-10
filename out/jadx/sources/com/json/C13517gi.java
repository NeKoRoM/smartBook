package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.gi */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00162\u00020\u0001:\u0002\u000f\fB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0003\u0010\r¨\u0006\u0017"}, m150671d2 = {"Lcom/ironsource/gi;", "", "Lorg/json/JSONObject;", "a", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/json/JSONObject;", "configurations", "", "", "Lcom/ironsource/gi$d;", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Map;", C13633jo.f100854c, "c", "Lcom/ironsource/gi$d;", "()Lcom/ironsource/gi$d;", "features", C13971r2.f102796c, "<init>", "(Lorg/json/JSONObject;)V", "e", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13517gi {

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final String f100373f = "capping";

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final String f100374g = "pacing";

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final String f100375h = "delivery";

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final String f100376i = "expiredDurationInMinutes";

    /* JADX INFO: renamed from: j */
    public static final long f100377j = 60;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final org.json.JSONObject configurations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, d> placements;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d features;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Map<String, d> adUnits;

    /* JADX INFO: renamed from: com.ironsource.gi$a, reason: from Kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lorg/json/JSONObject;", "it", "Lcom/ironsource/gi$d;", "a", "(Lorg/json/JSONObject;)Lcom/ironsource/gi$d;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class JSONObject extends Lambda implements Function1<org.json.JSONObject, d> {

        /* JADX INFO: renamed from: a */
        public static final JSONObject f100382a = new JSONObject();

        JSONObject() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke(@NotNull org.json.JSONObject it) {
            Intrinsics.m151744j(it, "it");
            return new d(it);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gi$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lorg/json/JSONObject;", "it", "Lcom/ironsource/gi$d;", "a", "(Lorg/json/JSONObject;)Lcom/ironsource/gi$d;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class C28434b extends Lambda implements Function1<org.json.JSONObject, d> {

        /* JADX INFO: renamed from: a */
        public static final C28434b f100383a = new C28434b();

        C28434b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke(@NotNull org.json.JSONObject it) {
            Intrinsics.m151744j(it, "it");
            return new d(it);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gi$d */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u001a"}, m150671d2 = {"Lcom/ironsource/gi$d;", "", "Lcom/ironsource/b8;", "a", "Lcom/ironsource/b8;", "()Lcom/ironsource/b8;", C13517gi.f100373f, "Lcom/ironsource/tn;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/tn;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/ironsource/tn;", C13517gi.f100374g, "Lcom/ironsource/aa;", "c", "Lcom/ironsource/aa;", "()Lcom/ironsource/aa;", C13517gi.f100375h, "", "J", "()J", C13517gi.f100376i, "Lorg/json/JSONObject;", "features", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final C13316b8 capping;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final C14111tn pacing;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final C12915aa delivery;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final long expiredDurationInMinutes;

        public d(@NotNull org.json.JSONObject features) throws JSONException {
            C13316b8 c13316b8;
            C14111tn c14111tn;
            Intrinsics.m151744j(features, "features");
            if (features.has(C13517gi.f100373f)) {
                org.json.JSONObject jSONObject = features.getJSONObject(C13517gi.f100373f);
                Intrinsics.m151743i(jSONObject, "features.getJSONObject(key)");
                c13316b8 = new C13316b8(jSONObject);
            } else {
                c13316b8 = null;
            }
            this.capping = c13316b8;
            if (features.has(C13517gi.f100374g)) {
                org.json.JSONObject jSONObject2 = features.getJSONObject(C13517gi.f100374g);
                Intrinsics.m151743i(jSONObject2, "features.getJSONObject(key)");
                c14111tn = new C14111tn(jSONObject2);
            } else {
                c14111tn = null;
            }
            this.pacing = c14111tn;
            this.delivery = features.has(C13517gi.f100375h) ? new C12915aa(features.getBoolean(C13517gi.f100375h)) : null;
            this.expiredDurationInMinutes = features.has(C13517gi.f100376i) ? features.getLong(C13517gi.f100376i) : 60L;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C13316b8 getCapping() {
            return this.capping;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C12915aa getDelivery() {
            return this.delivery;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getExpiredDurationInMinutes() {
            return this.expiredDurationInMinutes;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final C14111tn getPacing() {
            return this.pacing;
        }
    }

    public C13517gi(@NotNull org.json.JSONObject configurations) {
        Intrinsics.m151744j(configurations, "configurations");
        this.configurations = configurations;
        this.placements = new C13633jo(configurations).m95553a(C28434b.f100383a);
        this.features = new d(configurations);
        this.adUnits = new C13971r2(configurations).m97669a(JSONObject.f100382a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, d> m94908a() {
        return this.adUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final org.json.JSONObject getConfigurations() {
        return this.configurations;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final d getFeatures() {
        return this.features;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Map<String, d> m94911d() {
        return this.placements;
    }
}
