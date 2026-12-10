package com.json;

import com.json.mediationsdk.C13775l;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.m6 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/m6;", "", "Lcom/ironsource/m6$b;", "a", "Lcom/ironsource/m6$b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/ironsource/m6$b;", "features", "", "", "Ljava/util/Map;", "()Ljava/util/Map;", C13971r2.f102796c, "Lorg/json/JSONObject;", "bannerConfigurations", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13733m6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b features;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, b> adUnits;

    /* JADX INFO: renamed from: com.ironsource.m6$a, reason: from Kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lorg/json/JSONObject;", "it", "Lcom/ironsource/m6$b;", "a", "(Lorg/json/JSONObject;)Lcom/ironsource/m6$b;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class JSONObject extends Lambda implements Function1<org.json.JSONObject, b> {

        /* JADX INFO: renamed from: a */
        public static final JSONObject f101245a = new JSONObject();

        JSONObject() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke(@NotNull org.json.JSONObject it) {
            Intrinsics.m151744j(it, "it");
            return new b(it);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m6$b */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0003\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/m6$b;", "", "", "a", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Integer;", C13864o6.f102384a, "", "Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Boolean;", C13864o6.f102385b, "c", "e", "isLoadWhileShow", "", "F", "()F", C13864o6.f102387d, "", "", "Ljava/util/List;", "()Ljava/util/List;", "bannerAdSizeFallbackList", "Lorg/json/JSONObject;", "features", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private final Integer bannerInterval;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final Boolean isAutoRefresh;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final Boolean isLoadWhileShow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float maxScreenHeightPercentage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final List<String> bannerAdSizeFallbackList;

        public b(@NotNull org.json.JSONObject features) {
            Intrinsics.m151744j(features, "features");
            this.bannerInterval = features.has(C13864o6.f102384a) ? Integer.valueOf(features.optInt(C13864o6.f102384a)) : null;
            this.isAutoRefresh = features.has(C13864o6.f102385b) ? Boolean.valueOf(features.optBoolean(C13864o6.f102385b)) : null;
            this.isLoadWhileShow = features.has("isLoadWhileShow") ? Boolean.valueOf(features.optBoolean("isLoadWhileShow")) : null;
            this.maxScreenHeightPercentage = features.has(C13864o6.f102387d) ? features.optInt(C13864o6.f102387d) / 100.0f : 0.15f;
            List<String> listM95202b = features.has(C13864o6.f102388e) ? C13555hj.m95202b(features.getJSONArray(C13864o6.f102388e)) : CollectionsKt.m151045q(C13775l.f101742a, C13775l.f101745d);
            Intrinsics.m151743i(listM95202b, "BANNER_CONFIGURATIONS_AD…ZE_LEADERBOARD)\n        }");
            this.bannerAdSizeFallbackList = listM95202b;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<String> m96041a() {
            return this.bannerAdSizeFallbackList;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getBannerInterval() {
            return this.bannerInterval;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getMaxScreenHeightPercentage() {
            return this.maxScreenHeightPercentage;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getIsAutoRefresh() {
            return this.isAutoRefresh;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Boolean getIsLoadWhileShow() {
            return this.isLoadWhileShow;
        }
    }

    public C13733m6(@NotNull org.json.JSONObject bannerConfigurations) {
        Intrinsics.m151744j(bannerConfigurations, "bannerConfigurations");
        this.features = new b(bannerConfigurations);
        this.adUnits = new C13971r2(bannerConfigurations).m97669a(JSONObject.f101245a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, b> m96038a() {
        return this.adUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getFeatures() {
        return this.features;
    }
}
