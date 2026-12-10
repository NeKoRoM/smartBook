package com.yandex.mobile.ads.common;

import android.location.Location;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00010J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR%\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010)\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b(\u0010\rR\u0019\u0010/\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdRequest;", "", "o", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/lang/String;", "getAge", "()Ljava/lang/String;", IronSourceSegment.AGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getGender", "gender", "Landroid/location/Location;", "c", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "location", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContextQuery", "contextQuery", "", "e", "Ljava/util/List;", "getContextTags", "()Ljava/util/List;", "contextTags", "", "f", "Ljava/util/Map;", "getParameters", "()Ljava/util/Map;", "parameters", "g", "getBiddingData", "biddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "h", "Lcom/yandex/mobile/ads/common/AdTheme;", "getPreferredTheme", "()Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String age;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String gender;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Location location;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String contextQuery;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final List<String> contextTags;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final Map<String, String> parameters;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final String biddingData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final AdTheme preferredTheme;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\r\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "", "Lcom/yandex/mobile/ads/common/AdRequest;", "build", "()Lcom/yandex/mobile/ads/common/AdRequest;", "", IronSourceSegment.AGE, "setAge", "(Ljava/lang/String;)Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "contextQuery", "setContextQuery", "", "contextTags", "setContextTags", "(Ljava/util/List;)Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "gender", "setGender", "Landroid/location/Location;", "location", "setLocation", "(Landroid/location/Location;)Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "", "parameters", "setParameters", "(Ljava/util/Map;)Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "biddingData", "setBiddingData", "Lcom/yandex/mobile/ads/common/AdTheme;", "preferredTheme", "setPreferredTheme", "(Lcom/yandex/mobile/ads/common/AdTheme;)Lcom/yandex/mobile/ads/common/AdRequest$Builder;", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f149568a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f149569b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private Location f149570c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f149571d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private List<String> f149572e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private Map<String, String> f149573f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private String f149574g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private AdTheme f149575h;

        @NotNull
        public final AdRequest build() {
            return new AdRequest(this.f149568a, this.f149569b, this.f149570c, this.f149571d, this.f149572e, this.f149573f, this.f149574g, this.f149575h, null);
        }

        @NotNull
        public final Builder setAge(@Nullable String age) {
            this.f149568a = age;
            return this;
        }

        @NotNull
        public final Builder setBiddingData(@Nullable String biddingData) {
            this.f149574g = biddingData;
            return this;
        }

        @NotNull
        public final Builder setContextQuery(@Nullable String contextQuery) {
            this.f149571d = contextQuery;
            return this;
        }

        @NotNull
        public final Builder setContextTags(@Nullable List<String> contextTags) {
            this.f149572e = contextTags;
            return this;
        }

        @NotNull
        public final Builder setGender(@Nullable String gender) {
            this.f149569b = gender;
            return this;
        }

        @NotNull
        public final Builder setLocation(@Nullable Location location) {
            this.f149570c = location;
            return this;
        }

        @NotNull
        public final Builder setParameters(@Nullable Map<String, String> parameters) {
            this.f149573f = parameters;
            return this;
        }

        @NotNull
        public final Builder setPreferredTheme(@Nullable AdTheme preferredTheme) {
            this.f149575h = preferredTheme;
            return this;
        }
    }

    private AdRequest(String str, String str2, Location location, String str3, List<String> list, Map<String, String> map, String str4, AdTheme adTheme) {
        this.age = str;
        this.gender = str2;
        this.location = location;
        this.contextQuery = str3;
        this.contextTags = list;
        this.parameters = map;
        this.biddingData = str4;
        this.preferredTheme = adTheme;
    }

    public /* synthetic */ AdRequest(String str, String str2, Location location, String str3, List list, Map map, String str4, AdTheme adTheme, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, location, str3, list, map, str4, adTheme);
    }

    public boolean equals(@Nullable Object o2) {
        if (this == o2) {
            return true;
        }
        if (o2 == null || !Intrinsics.m151739e(AdRequest.class, o2.getClass())) {
            return false;
        }
        AdRequest adRequest = (AdRequest) o2;
        return Intrinsics.m151739e(this.age, adRequest.age) && Intrinsics.m151739e(this.gender, adRequest.gender) && Intrinsics.m151739e(this.contextQuery, adRequest.contextQuery) && Intrinsics.m151739e(this.contextTags, adRequest.contextTags) && Intrinsics.m151739e(this.location, adRequest.location) && Intrinsics.m151739e(this.parameters, adRequest.parameters) && Intrinsics.m151739e(this.biddingData, adRequest.biddingData) && this.preferredTheme == adRequest.preferredTheme;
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
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.gender;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.contextQuery;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list = this.contextTags;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        Location location = this.location;
        int iHashCode5 = (iHashCode4 + (location != null ? location.hashCode() : 0)) * 31;
        Map<String, String> map = this.parameters;
        int iHashCode6 = (iHashCode5 + (map != null ? map.hashCode() : 0)) * 31;
        String str4 = this.biddingData;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        AdTheme adTheme = this.preferredTheme;
        return iHashCode7 + (adTheme != null ? adTheme.hashCode() : 0);
    }
}
