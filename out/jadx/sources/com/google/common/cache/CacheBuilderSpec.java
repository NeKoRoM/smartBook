package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableMap;
import com.json.C13832nb;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class CacheBuilderSpec {

    /* JADX INFO: renamed from: o */
    private static final Splitter f86170o = Splitter.m79335f(',').m79343m();

    /* JADX INFO: renamed from: p */
    private static final Splitter f86171p = Splitter.m79335f(C13832nb.f102278T).m79343m();

    /* JADX INFO: renamed from: q */
    private static final ImmutableMap f86172q;

    /* JADX INFO: renamed from: a */
    Integer f86173a;

    /* JADX INFO: renamed from: b */
    Long f86174b;

    /* JADX INFO: renamed from: c */
    Long f86175c;

    /* JADX INFO: renamed from: d */
    Integer f86176d;

    /* JADX INFO: renamed from: e */
    LocalCache.Strength f86177e;

    /* JADX INFO: renamed from: f */
    LocalCache.Strength f86178f;

    /* JADX INFO: renamed from: g */
    Boolean f86179g;

    /* JADX INFO: renamed from: h */
    long f86180h;

    /* JADX INFO: renamed from: i */
    TimeUnit f86181i;

    /* JADX INFO: renamed from: j */
    long f86182j;

    /* JADX INFO: renamed from: k */
    TimeUnit f86183k;

    /* JADX INFO: renamed from: l */
    long f86184l;

    /* JADX INFO: renamed from: m */
    TimeUnit f86185m;

    /* JADX INFO: renamed from: n */
    private final String f86186n;

    /* JADX INFO: renamed from: com.google.common.cache.CacheBuilderSpec$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C110391 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f86187a;

        static {
            int[] iArr = new int[LocalCache.Strength.values().length];
            f86187a = iArr;
            try {
                iArr[LocalCache.Strength.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86187a[LocalCache.Strength.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class AccessDurationParser extends DurationParser {
        AccessDurationParser() {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class ConcurrencyLevelParser extends IntegerParser {
        ConcurrencyLevelParser() {
        }
    }

    static abstract class DurationParser implements ValueParser {
        DurationParser() {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InitialCapacityParser extends IntegerParser {
        InitialCapacityParser() {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static abstract class IntegerParser implements ValueParser {
        IntegerParser() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class KeyStrengthParser implements ValueParser {

        /* JADX INFO: renamed from: a */
        private final LocalCache.Strength f86188a;

        public KeyStrengthParser(LocalCache.Strength strength) {
            this.f86188a = strength;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class LongParser implements ValueParser {
        LongParser() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class MaximumSizeParser extends LongParser {
        MaximumSizeParser() {
        }
    }

    static class MaximumWeightParser extends LongParser {
        MaximumWeightParser() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class RecordStatsParser implements ValueParser {
        RecordStatsParser() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class RefreshDurationParser extends DurationParser {
        RefreshDurationParser() {
        }
    }

    private interface ValueParser {
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class ValueStrengthParser implements ValueParser {

        /* JADX INFO: renamed from: a */
        private final LocalCache.Strength f86189a;

        public ValueStrengthParser(LocalCache.Strength strength) {
            this.f86189a = strength;
        }
    }

    static class WriteDurationParser extends DurationParser {
        WriteDurationParser() {
        }
    }

    static {
        ImmutableMap.Builder builderMo80170g = ImmutableMap.m80231a().mo80170g("initialCapacity", new InitialCapacityParser()).mo80170g("maximumSize", new MaximumSizeParser()).mo80170g("maximumWeight", new MaximumWeightParser()).mo80170g("concurrencyLevel", new ConcurrencyLevelParser());
        LocalCache.Strength strength = LocalCache.Strength.WEAK;
        f86172q = builderMo80170g.mo80170g("weakKeys", new KeyStrengthParser(strength)).mo80170g("softValues", new ValueStrengthParser(LocalCache.Strength.SOFT)).mo80170g("weakValues", new ValueStrengthParser(strength)).mo80170g("recordStats", new RecordStatsParser()).mo80170g("expireAfterAccess", new AccessDurationParser()).mo80170g("expireAfterWrite", new WriteDurationParser()).mo80170g("refreshAfterWrite", new RefreshDurationParser()).mo80170g("refreshInterval", new RefreshDurationParser()).mo80169d();
    }

    /* JADX INFO: renamed from: a */
    private static Long m79425a(long j3, TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        return Long.valueOf(timeUnit.toNanos(j3));
    }

    /* JADX INFO: renamed from: b */
    public String m79426b() {
        return this.f86186n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheBuilderSpec)) {
            return false;
        }
        CacheBuilderSpec cacheBuilderSpec = (CacheBuilderSpec) obj;
        return Objects.m79272a(this.f86173a, cacheBuilderSpec.f86173a) && Objects.m79272a(this.f86174b, cacheBuilderSpec.f86174b) && Objects.m79272a(this.f86175c, cacheBuilderSpec.f86175c) && Objects.m79272a(this.f86176d, cacheBuilderSpec.f86176d) && Objects.m79272a(this.f86177e, cacheBuilderSpec.f86177e) && Objects.m79272a(this.f86178f, cacheBuilderSpec.f86178f) && Objects.m79272a(this.f86179g, cacheBuilderSpec.f86179g) && Objects.m79272a(m79425a(this.f86180h, this.f86181i), m79425a(cacheBuilderSpec.f86180h, cacheBuilderSpec.f86181i)) && Objects.m79272a(m79425a(this.f86182j, this.f86183k), m79425a(cacheBuilderSpec.f86182j, cacheBuilderSpec.f86183k)) && Objects.m79272a(m79425a(this.f86184l, this.f86185m), m79425a(cacheBuilderSpec.f86184l, cacheBuilderSpec.f86185m));
    }

    public int hashCode() {
        return Objects.m79273b(this.f86173a, this.f86174b, this.f86175c, this.f86176d, this.f86177e, this.f86178f, this.f86179g, m79425a(this.f86180h, this.f86181i), m79425a(this.f86182j, this.f86183k), m79425a(this.f86184l, this.f86185m));
    }

    public String toString() {
        return MoreObjects.m79259c(this).m79270j(m79426b()).toString();
    }
}
