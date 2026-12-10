package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C4 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23384C4 implements ArgumentsMerger {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f163035a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Boolean f163036b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Location f163037c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Boolean f163038d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Integer f163039e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Integer f163040f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final Integer f163041g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final Boolean f163042h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final Boolean f163043i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final Map<String, String> f163044j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public final Integer f163045k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final Boolean f163046l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final Boolean f163047m;

    public C23384C4() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C23384C4(@NonNull CounterConfiguration counterConfiguration, @Nullable Map<String, String> map) {
        this(counterConfiguration.getApiKey(), counterConfiguration.isLocationTrackingEnabled(), counterConfiguration.getManualLocation(), counterConfiguration.isFirstActivationAsUpdate(), counterConfiguration.getSessionTimeout(), counterConfiguration.getMaxReportsCount(), counterConfiguration.getDispatchPeriod(), counterConfiguration.isLogEnabled(), counterConfiguration.getDataSendingEnabled(), map, counterConfiguration.getMaxReportsInDbCount(), counterConfiguration.getReportNativeCrashesEnabled(), counterConfiguration.isRevenueAutoTrackingEnabled());
    }

    public C23384C4(String str, Boolean bool, Location location, Boolean bool2, Integer num, Integer num2, Integer num3, Boolean bool3, Boolean bool4, Map map, Integer num4, Boolean bool5, Boolean bool6) {
        this.f163035a = str;
        this.f163036b = bool;
        this.f163037c = location;
        this.f163038d = bool2;
        this.f163039e = num;
        this.f163040f = num2;
        this.f163041g = num3;
        this.f163042h = bool3;
        this.f163043i = bool4;
        this.f163044j = map;
        this.f163045k = num4;
        this.f163046l = bool5;
        this.f163047m = bool6;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m144012a(@NonNull C23384C4 c23384c4) {
        return equals(c23384c4);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C23384C4 mergeFrom(@NonNull C23384C4 c23384c4) {
        return new C23384C4((String) WrapUtils.getOrDefaultNullable(this.f163035a, c23384c4.f163035a), (Boolean) WrapUtils.getOrDefaultNullable(this.f163036b, c23384c4.f163036b), (Location) WrapUtils.getOrDefaultNullable(this.f163037c, c23384c4.f163037c), (Boolean) WrapUtils.getOrDefaultNullable(this.f163038d, c23384c4.f163038d), (Integer) WrapUtils.getOrDefaultNullable(this.f163039e, c23384c4.f163039e), (Integer) WrapUtils.getOrDefaultNullable(this.f163040f, c23384c4.f163040f), (Integer) WrapUtils.getOrDefaultNullable(this.f163041g, c23384c4.f163041g), (Boolean) WrapUtils.getOrDefaultNullable(this.f163042h, c23384c4.f163042h), (Boolean) WrapUtils.getOrDefaultNullable(this.f163043i, c23384c4.f163043i), (Map) WrapUtils.getOrDefaultNullable(this.f163044j, c23384c4.f163044j), (Integer) WrapUtils.getOrDefaultNullable(this.f163045k, c23384c4.f163045k), (Boolean) WrapUtils.getOrDefaultNullable(this.f163046l, c23384c4.f163046l), (Boolean) WrapUtils.getOrDefaultNullable(this.f163047m, c23384c4.f163047m));
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(@NonNull Object obj) {
        return equals((C23384C4) obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C23384C4.class != obj.getClass()) {
            return false;
        }
        C23384C4 c23384c4 = (C23384C4) obj;
        if (Objects.equals(this.f163035a, c23384c4.f163035a) && Objects.equals(this.f163036b, c23384c4.f163036b) && Objects.equals(this.f163037c, c23384c4.f163037c) && Objects.equals(this.f163038d, c23384c4.f163038d) && Objects.equals(this.f163039e, c23384c4.f163039e) && Objects.equals(this.f163040f, c23384c4.f163040f) && Objects.equals(this.f163041g, c23384c4.f163041g) && Objects.equals(this.f163042h, c23384c4.f163042h) && Objects.equals(this.f163043i, c23384c4.f163043i) && Objects.equals(this.f163044j, c23384c4.f163044j) && Objects.equals(this.f163045k, c23384c4.f163045k) && Objects.equals(this.f163046l, c23384c4.f163046l)) {
            return Objects.equals(this.f163047m, c23384c4.f163047m);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f163035a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.f163036b;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Location location = this.f163037c;
        int iHashCode3 = (iHashCode2 + (location != null ? location.hashCode() : 0)) * 31;
        Boolean bool2 = this.f163038d;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Integer num = this.f163039e;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.f163040f;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.f163041g;
        int iHashCode7 = (iHashCode6 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Boolean bool3 = this.f163042h;
        int iHashCode8 = (iHashCode7 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.f163043i;
        int iHashCode9 = (iHashCode8 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Map<String, String> map = this.f163044j;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Integer num4 = this.f163045k;
        int iHashCode11 = (iHashCode10 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Boolean bool5 = this.f163046l;
        int iHashCode12 = (iHashCode11 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
        Boolean bool6 = this.f163047m;
        return iHashCode12 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final String toString() {
        return "ReporterArguments{apiKey='" + this.f163035a + "', locationTracking=" + this.f163036b + ", manualLocation=" + this.f163037c + ", firstActivationAsUpdate=" + this.f163038d + ", sessionTimeout=" + this.f163039e + ", maxReportsCount=" + this.f163040f + ", dispatchPeriod=" + this.f163041g + ", logEnabled=" + this.f163042h + ", dataSendingEnabled=" + this.f163043i + ", clidsFromClient=" + this.f163044j + ", maxReportsInDbCount=" + this.f163045k + ", nativeCrashesEnabled=" + this.f163046l + ", revenueAutoTrackingEnabled=" + this.f163047m + '}';
    }
}
