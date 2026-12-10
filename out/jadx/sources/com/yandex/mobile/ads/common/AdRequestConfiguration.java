package com.yandex.mobile.ads.common;

import android.location.Location;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.mobile.ads.impl.C22159o3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00013J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R%\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010,\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR\u0019\u00102\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00064"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdRequestConfiguration;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "adUnitId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAge", IronSourceSegment.AGE, "c", "getGender", "gender", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContextQuery", "contextQuery", "", "e", "Ljava/util/List;", "getContextTags", "()Ljava/util/List;", "contextTags", "Landroid/location/Location;", "f", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", "", "g", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;", "parameters", "h", "getBiddingData", "biddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "i", "Lcom/yandex/mobile/ads/common/AdTheme;", "getPreferredTheme", "()Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdRequestConfiguration {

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

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\r\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\""}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "", "Lcom/yandex/mobile/ads/common/AdRequestConfiguration;", "build", "()Lcom/yandex/mobile/ads/common/AdRequestConfiguration;", "", IronSourceSegment.AGE, "setAge", "(Ljava/lang/String;)Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "contextQuery", "setContextQuery", "", "contextTags", "setContextTags", "(Ljava/util/List;)Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "gender", "setGender", "Landroid/location/Location;", "location", "setLocation", "(Landroid/location/Location;)Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "", "parameters", "setParameters", "(Ljava/util/Map;)Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "biddingData", "setBiddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "setPreferredTheme", "(Lcom/yandex/mobile/ads/common/AdTheme;)Lcom/yandex/mobile/ads/common/AdRequestConfiguration$Builder;", "adUnitId", "<init>", "(Ljava/lang/String;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f149585a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f149586b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f149587c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private Location f149588d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private String f149589e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private List<String> f149590f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private Map<String, String> f149591g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private String f149592h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private AdTheme f149593i;

        public Builder(@NotNull String adUnitId) {
            Intrinsics.m151744j(adUnitId, "adUnitId");
            this.f149585a = adUnitId;
        }

        @NotNull
        public final AdRequestConfiguration build() {
            return new AdRequestConfiguration(this.f149585a, this.f149586b, this.f149587c, this.f149589e, this.f149590f, this.f149588d, this.f149591g, this.f149592h, this.f149593i, null);
        }

        @NotNull
        public final Builder setAge(@Nullable String age) {
            this.f149586b = age;
            return this;
        }

        @NotNull
        public final Builder setBiddingData(@Nullable String biddingData) {
            this.f149592h = biddingData;
            return this;
        }

        @NotNull
        public final Builder setContextQuery(@Nullable String contextQuery) {
            this.f149589e = contextQuery;
            return this;
        }

        @NotNull
        public final Builder setContextTags(@Nullable List<String> contextTags) {
            this.f149590f = contextTags;
            return this;
        }

        @NotNull
        public final Builder setGender(@Nullable String gender) {
            this.f149587c = gender;
            return this;
        }

        @NotNull
        public final Builder setLocation(@Nullable Location location) {
            this.f149588d = location;
            return this;
        }

        @NotNull
        public final Builder setParameters(@Nullable Map<String, String> parameters) {
            this.f149591g = parameters;
            return this;
        }

        @NotNull
        public final Builder setPreferredTheme(@Nullable AdTheme preferredTheme) {
            this.f149593i = preferredTheme;
            return this;
        }
    }

    private AdRequestConfiguration(String str, String str2, String str3, String str4, List<String> list, Location location, Map<String, String> map, String str5, AdTheme adTheme) {
        this.adUnitId = str;
        this.age = str2;
        this.gender = str3;
        this.contextQuery = str4;
        this.contextTags = list;
        this.location = location;
        this.parameters = map;
        this.biddingData = str5;
        this.preferredTheme = adTheme;
    }

    public /* synthetic */ AdRequestConfiguration(String str, String str2, String str3, String str4, List list, Location location, Map map, String str5, AdTheme adTheme, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, location, map, str5, adTheme);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.m151739e(AdRequestConfiguration.class, other.getClass())) {
            return false;
        }
        AdRequestConfiguration adRequestConfiguration = (AdRequestConfiguration) other;
        return Intrinsics.m151739e(this.adUnitId, adRequestConfiguration.adUnitId) && Intrinsics.m151739e(this.age, adRequestConfiguration.age) && Intrinsics.m151739e(this.gender, adRequestConfiguration.gender) && Intrinsics.m151739e(this.contextQuery, adRequestConfiguration.contextQuery) && Intrinsics.m151739e(this.contextTags, adRequestConfiguration.contextTags) && Intrinsics.m151739e(this.location, adRequestConfiguration.location) && Intrinsics.m151739e(this.parameters, adRequestConfiguration.parameters) && Intrinsics.m151739e(this.biddingData, adRequestConfiguration.biddingData) && this.preferredTheme == adRequestConfiguration.preferredTheme;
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

    public int hashCode() {
        String str = this.age;
        int iM139341a = C22159o3.m139341a(this.adUnitId, (str != null ? str.hashCode() : 0) * 31, 31);
        String str2 = this.gender;
        int iHashCode = (iM139341a + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.contextQuery;
        int iHashCode2 = (iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list = this.contextTags;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        Location location = this.location;
        int iHashCode4 = (iHashCode3 + (location != null ? location.hashCode() : 0)) * 31;
        Map<String, String> map = this.parameters;
        int iHashCode5 = (iHashCode4 + (map != null ? map.hashCode() : 0)) * 31;
        String str4 = this.biddingData;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        AdTheme adTheme = this.preferredTheme;
        return iHashCode6 + (adTheme != null ? adTheme.hashCode() : 0);
    }
}
