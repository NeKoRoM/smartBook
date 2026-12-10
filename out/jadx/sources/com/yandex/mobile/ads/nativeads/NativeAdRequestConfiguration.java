package com.yandex.mobile.ads.nativeads;

import android.location.Location;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.mobile.ads.common.AdTheme;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u0019\u0010+\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;", "", "", "a", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "adUnitId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAge", IronSourceSegment.AGE, "c", "getGender", "gender", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContextQuery", "contextQuery", "", "e", "Ljava/util/List;", "getContextTags", "()Ljava/util/List;", "contextTags", "Landroid/location/Location;", "f", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", "", "g", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;", "parameters", "h", "getBiddingData", "biddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "i", "Lcom/yandex/mobile/ads/common/AdTheme;", "getPreferredTheme", "()Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "", "j", "Z", "getShouldLoadImagesAutomatically", "()Z", "shouldLoadImagesAutomatically", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class NativeAdRequestConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String age;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String gender;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String contextQuery;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final List<String> contextTags;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final Location location;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> parameters;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final String biddingData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final AdTheme preferredTheme;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean shouldLoadImagesAutomatically;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b$\u0010%J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\fJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\fJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"¨\u0006&"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;", "build", "()Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;", "", "shouldLoadImagesAutomatically", "setShouldLoadImagesAutomatically", "(Z)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "", IronSourceSegment.AGE, "setAge", "(Ljava/lang/String;)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "contextQuery", "setContextQuery", "", "contextTags", "setContextTags", "(Ljava/util/List;)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "gender", "setGender", "Landroid/location/Location;", "location", "setLocation", "(Landroid/location/Location;)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "", "parameters", "setParameters", "(Ljava/util/Map;)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "biddingData", "setBiddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "setPreferredTheme", "(Lcom/yandex/mobile/ads/common/AdTheme;)Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration$Builder;", "adUnitId", "<init>", "(Ljava/lang/String;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f162134a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f162135b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f162136c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Location f162137d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f162138e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private List<String> f162139f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private Map<String, String> f162140g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f162141h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private AdTheme f162142i;

        /* JADX INFO: renamed from: j */
        private boolean f162143j;

        public Builder(@NotNull String adUnitId) {
            Intrinsics.m151744j(adUnitId, "adUnitId");
            this.f162134a = adUnitId;
            this.f162143j = true;
        }

        @NotNull
        public final NativeAdRequestConfiguration build() {
            return new NativeAdRequestConfiguration(this.f162134a, this.f162135b, this.f162136c, this.f162138e, this.f162139f, this.f162137d, this.f162140g, this.f162141h, this.f162142i, this.f162143j, null);
        }

        @NotNull
        public final Builder setAge(@NotNull String age) {
            Intrinsics.m151744j(age, "age");
            this.f162135b = age;
            return this;
        }

        @NotNull
        public final Builder setBiddingData(@NotNull String biddingData) {
            Intrinsics.m151744j(biddingData, "biddingData");
            this.f162141h = biddingData;
            return this;
        }

        @NotNull
        public final Builder setContextQuery(@NotNull String contextQuery) {
            Intrinsics.m151744j(contextQuery, "contextQuery");
            this.f162138e = contextQuery;
            return this;
        }

        @NotNull
        public final Builder setContextTags(@NotNull List<String> contextTags) {
            Intrinsics.m151744j(contextTags, "contextTags");
            this.f162139f = contextTags;
            return this;
        }

        @NotNull
        public final Builder setGender(@NotNull String gender) {
            Intrinsics.m151744j(gender, "gender");
            this.f162136c = gender;
            return this;
        }

        @NotNull
        public final Builder setLocation(@NotNull Location location) {
            Intrinsics.m151744j(location, "location");
            this.f162137d = location;
            return this;
        }

        @NotNull
        public final Builder setParameters(@NotNull Map<String, String> parameters) {
            Intrinsics.m151744j(parameters, "parameters");
            this.f162140g = parameters;
            return this;
        }

        @NotNull
        public final Builder setPreferredTheme(@NotNull AdTheme preferredTheme) {
            Intrinsics.m151744j(preferredTheme, "preferredTheme");
            this.f162142i = preferredTheme;
            return this;
        }

        @NotNull
        public final Builder setShouldLoadImagesAutomatically(boolean shouldLoadImagesAutomatically) {
            this.f162143j = shouldLoadImagesAutomatically;
            return this;
        }
    }

    private NativeAdRequestConfiguration(String str, String str2, String str3, String str4, List<String> list, Location location, Map<String, String> map, String str5, AdTheme adTheme, boolean z2) {
        this.adUnitId = str;
        this.age = str2;
        this.gender = str3;
        this.contextQuery = str4;
        this.contextTags = list;
        this.location = location;
        this.parameters = map;
        this.biddingData = str5;
        this.preferredTheme = adTheme;
        this.shouldLoadImagesAutomatically = z2;
    }

    public /* synthetic */ NativeAdRequestConfiguration(String str, String str2, String str3, String str4, List list, Location location, Map map, String str5, AdTheme adTheme, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, location, map, str5, adTheme, z2);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @Nullable
    public final String getBiddingData() {
        return this.biddingData;
    }

    @Nullable
    public final String getContextQuery() {
        return this.contextQuery;
    }

    @Nullable
    public final List<String> getContextTags() {
        return this.contextTags;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final Location getLocation() {
        return this.location;
    }

    @Nullable
    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    @Nullable
    public final AdTheme getPreferredTheme() {
        return this.preferredTheme;
    }

    public final boolean getShouldLoadImagesAutomatically() {
        return this.shouldLoadImagesAutomatically;
    }
}
