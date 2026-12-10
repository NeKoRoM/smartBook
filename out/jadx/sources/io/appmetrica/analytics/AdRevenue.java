package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.AbstractC24168hn;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AdRevenue {

    @Nullable
    public final String adNetwork;

    @Nullable
    public final String adPlacementId;

    @Nullable
    public final String adPlacementName;

    @NonNull
    public final BigDecimal adRevenue;

    @Nullable
    public final AdType adType;

    @Nullable
    public final String adUnitId;

    @Nullable
    public final String adUnitName;

    @NonNull
    public final Currency currency;

    @Nullable
    public final Map<String, String> payload;

    @Nullable
    public final String precision;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final BigDecimal f162551a;

        /* JADX INFO: renamed from: b */
        private final Currency f162552b;

        /* JADX INFO: renamed from: c */
        private AdType f162553c;

        /* JADX INFO: renamed from: d */
        private String f162554d;

        /* JADX INFO: renamed from: e */
        private String f162555e;

        /* JADX INFO: renamed from: f */
        private String f162556f;

        /* JADX INFO: renamed from: g */
        private String f162557g;

        /* JADX INFO: renamed from: h */
        private String f162558h;

        /* JADX INFO: renamed from: i */
        private String f162559i;

        /* JADX INFO: renamed from: j */
        private Map f162560j;

        private Builder(BigDecimal bigDecimal, Currency currency) {
            this.f162551a = bigDecimal;
            this.f162552b = currency;
        }

        /* synthetic */ Builder(BigDecimal bigDecimal, Currency currency, int i3) {
            this(bigDecimal, currency);
        }

        public AdRevenue build() {
            return new AdRevenue(this.f162551a, this.f162552b, this.f162553c, this.f162554d, this.f162555e, this.f162556f, this.f162557g, this.f162558h, this.f162559i, this.f162560j, 0);
        }

        public Builder withAdNetwork(@Nullable String str) {
            this.f162554d = str;
            return this;
        }

        public Builder withAdPlacementId(@Nullable String str) {
            this.f162557g = str;
            return this;
        }

        public Builder withAdPlacementName(@Nullable String str) {
            this.f162558h = str;
            return this;
        }

        public Builder withAdType(@Nullable AdType adType) {
            this.f162553c = adType;
            return this;
        }

        public Builder withAdUnitId(@Nullable String str) {
            this.f162555e = str;
            return this;
        }

        public Builder withAdUnitName(@Nullable String str) {
            this.f162556f = str;
            return this;
        }

        public Builder withPayload(@Nullable Map<String, String> map) {
            this.f162560j = map == null ? null : CollectionUtils.copyOf(map);
            return this;
        }

        public Builder withPrecision(@Nullable String str) {
            this.f162559i = str;
            return this;
        }
    }

    private AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.adRevenue = bigDecimal;
        this.currency = currency;
        this.adType = adType;
        this.adNetwork = str;
        this.adUnitId = str2;
        this.adUnitName = str3;
        this.adPlacementId = str4;
        this.adPlacementName = str5;
        this.precision = str6;
        this.payload = map == null ? null : CollectionUtils.unmodifiableMapCopy(map);
    }

    /* synthetic */ AdRevenue(BigDecimal bigDecimal, Currency currency, AdType adType, String str, String str2, String str3, String str4, String str5, String str6, Map map, int i3) {
        this(bigDecimal, currency, adType, str, str2, str3, str4, str5, str6, map);
    }

    public static Builder newBuilder(double d3, @NonNull Currency currency) {
        return new Builder(new BigDecimal(AbstractC24168hn.m145260a(d3)), currency, 0);
    }

    public static Builder newBuilder(long j3, @NonNull Currency currency) {
        return new Builder(AbstractC24168hn.m145261a(j3), currency, 0);
    }

    public static Builder newBuilder(@NonNull BigDecimal bigDecimal, @NonNull Currency currency) {
        return new Builder(bigDecimal, currency, 0);
    }
}
