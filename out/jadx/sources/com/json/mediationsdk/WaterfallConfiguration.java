package com.json.mediationsdk;

import com.json.C13582i9;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0011\b\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0004\u001a\u00020\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/mediationsdk/WaterfallConfiguration;", "", "", "toString", "toJsonString", "", "a", "Ljava/lang/Double;", "getFloor", "()Ljava/lang/Double;", "floor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCeiling", "ceiling", "Lcom/ironsource/mediationsdk/WaterfallConfiguration$WaterfallConfigurationBuilder;", "builder", "<init>", "(Lcom/ironsource/mediationsdk/WaterfallConfiguration$WaterfallConfigurationBuilder;)V", "Companion", "WaterfallConfigurationBuilder", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class WaterfallConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final Double floor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Double ceiling;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m150671d2 = {"Lcom/ironsource/mediationsdk/WaterfallConfiguration$Companion;", "", "()V", "builder", "Lcom/ironsource/mediationsdk/WaterfallConfiguration$WaterfallConfigurationBuilder;", "empty", "Lcom/ironsource/mediationsdk/WaterfallConfiguration;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final WaterfallConfigurationBuilder builder() {
            return new WaterfallConfigurationBuilder();
        }

        @JvmStatic
        @NotNull
        public final WaterfallConfiguration empty() {
            return builder().build();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/mediationsdk/WaterfallConfiguration$WaterfallConfigurationBuilder;", "", "", "ceiling", "setCeiling", "floor", "setFloor", "Lcom/ironsource/mediationsdk/WaterfallConfiguration;", "build", "a", "Ljava/lang/Double;", "getFloor$mediationsdk_release", "()Ljava/lang/Double;", "setFloor$mediationsdk_release", "(Ljava/lang/Double;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCeiling$mediationsdk_release", "setCeiling$mediationsdk_release", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class WaterfallConfigurationBuilder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        private Double floor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private Double ceiling;

        @NotNull
        public final WaterfallConfiguration build() {
            return new WaterfallConfiguration(this, null);
        }

        @Nullable
        /* JADX INFO: renamed from: getCeiling$mediationsdk_release, reason: from getter */
        public final Double getCeiling() {
            return this.ceiling;
        }

        @Nullable
        /* JADX INFO: renamed from: getFloor$mediationsdk_release, reason: from getter */
        public final Double getFloor() {
            return this.floor;
        }

        @NotNull
        public final WaterfallConfigurationBuilder setCeiling(double ceiling) {
            this.ceiling = Double.valueOf(ceiling);
            return this;
        }

        public final void setCeiling$mediationsdk_release(@Nullable Double d3) {
            this.ceiling = d3;
        }

        @NotNull
        public final WaterfallConfigurationBuilder setFloor(double floor) {
            this.floor = Double.valueOf(floor);
            return this;
        }

        public final void setFloor$mediationsdk_release(@Nullable Double d3) {
            this.floor = d3;
        }
    }

    private WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder) {
        this.floor = waterfallConfigurationBuilder.getFloor();
        this.ceiling = waterfallConfigurationBuilder.getCeiling();
    }

    public /* synthetic */ WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder, DefaultConstructorMarker defaultConstructorMarker) {
        this(waterfallConfigurationBuilder);
    }

    @JvmStatic
    @NotNull
    public static final WaterfallConfigurationBuilder builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    @NotNull
    public static final WaterfallConfiguration empty() {
        return INSTANCE.empty();
    }

    @Nullable
    public final Double getCeiling() {
        return this.ceiling;
    }

    @Nullable
    public final Double getFloor() {
        return this.floor;
    }

    @NotNull
    public final String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ceiling", this.ceiling);
            jSONObject.put("floor", this.floor);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.getMessage());
        }
        String string = jSONObject.toString();
        Intrinsics.m151743i(string, "json.toString()");
        return string;
    }

    @NotNull
    public String toString() {
        return "WaterfallConfiguration" + toJsonString();
    }
}
