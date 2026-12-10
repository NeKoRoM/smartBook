package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class CacheBuilder<K, V> {

    /* JADX INFO: renamed from: q */
    static final Supplier f86145q = Suppliers.m79370b(new AbstractCache.StatsCounter() { // from class: com.google.common.cache.CacheBuilder.1
        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: a */
        public void mo79395a(int i3) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: b */
        public void mo79396b() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: c */
        public void mo79397c(long j3) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: d */
        public void mo79398d(int i3) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* JADX INFO: renamed from: e */
        public void mo79399e(long j3) {
        }
    });

    /* JADX INFO: renamed from: r */
    static final CacheStats f86146r = new CacheStats(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: s */
    static final Supplier f86147s = new Supplier<AbstractCache.StatsCounter>() { // from class: com.google.common.cache.CacheBuilder.2
        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractCache.StatsCounter get() {
            return new AbstractCache.SimpleStatsCounter();
        }
    };

    /* JADX INFO: renamed from: t */
    static final Ticker f86148t = new Ticker() { // from class: com.google.common.cache.CacheBuilder.3
        @Override // com.google.common.base.Ticker
        /* JADX INFO: renamed from: a */
        public long mo79390a() {
            return 0L;
        }
    };

    /* JADX INFO: renamed from: u */
    private static final Logger f86149u = Logger.getLogger(CacheBuilder.class.getName());

    /* JADX INFO: renamed from: f */
    Weigher f86155f;

    /* JADX INFO: renamed from: g */
    LocalCache.Strength f86156g;

    /* JADX INFO: renamed from: h */
    LocalCache.Strength f86157h;

    /* JADX INFO: renamed from: l */
    Equivalence f86161l;

    /* JADX INFO: renamed from: m */
    Equivalence f86162m;

    /* JADX INFO: renamed from: n */
    RemovalListener f86163n;

    /* JADX INFO: renamed from: o */
    Ticker f86164o;

    /* JADX INFO: renamed from: a */
    boolean f86150a = true;

    /* JADX INFO: renamed from: b */
    int f86151b = -1;

    /* JADX INFO: renamed from: c */
    int f86152c = -1;

    /* JADX INFO: renamed from: d */
    long f86153d = -1;

    /* JADX INFO: renamed from: e */
    long f86154e = -1;

    /* JADX INFO: renamed from: i */
    long f86158i = -1;

    /* JADX INFO: renamed from: j */
    long f86159j = -1;

    /* JADX INFO: renamed from: k */
    long f86160k = -1;

    /* JADX INFO: renamed from: p */
    Supplier f86165p = f86145q;

    /* JADX INFO: loaded from: classes3.dex */
    enum NullListener implements RemovalListener<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.RemovalListener
        /* JADX INFO: renamed from: a */
        public void mo79422a(RemovalNotification removalNotification) {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    enum OneWeigher implements Weigher<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.Weigher
        /* JADX INFO: renamed from: a */
        public int mo79424a(Object obj, Object obj2) {
            return 1;
        }
    }

    private CacheBuilder() {
    }

    /* JADX INFO: renamed from: b */
    private void m79401b() {
        if (this.f86155f == null) {
            Preconditions.m79310x(this.f86154e == -1, "maximumWeight requires weigher");
        } else if (this.f86150a) {
            Preconditions.m79310x(this.f86154e != -1, "weigher requires maximumWeight");
        } else if (this.f86154e == -1) {
            f86149u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    /* JADX INFO: renamed from: q */
    public static CacheBuilder m79402q() {
        return new CacheBuilder();
    }

    /* JADX INFO: renamed from: a */
    public LoadingCache m79403a(CacheLoader cacheLoader) {
        m79401b();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    /* JADX INFO: renamed from: c */
    int m79404c() {
        int i3 = this.f86152c;
        if (i3 == -1) {
            return 4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: d */
    long m79405d() {
        long j3 = this.f86159j;
        if (j3 == -1) {
            return 0L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: e */
    long m79406e() {
        long j3 = this.f86158i;
        if (j3 == -1) {
            return 0L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: f */
    int m79407f() {
        int i3 = this.f86151b;
        if (i3 == -1) {
            return 16;
        }
        return i3;
    }

    /* JADX INFO: renamed from: g */
    Equivalence m79408g() {
        return (Equivalence) MoreObjects.m79257a(this.f86161l, m79409h().mo79570b());
    }

    /* JADX INFO: renamed from: h */
    LocalCache.Strength m79409h() {
        return (LocalCache.Strength) MoreObjects.m79257a(this.f86156g, LocalCache.Strength.STRONG);
    }

    /* JADX INFO: renamed from: i */
    long m79410i() {
        if (this.f86158i == 0 || this.f86159j == 0) {
            return 0L;
        }
        return this.f86155f == null ? this.f86153d : this.f86154e;
    }

    /* JADX INFO: renamed from: j */
    long m79411j() {
        long j3 = this.f86160k;
        if (j3 == -1) {
            return 0L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: k */
    RemovalListener m79412k() {
        return (RemovalListener) MoreObjects.m79257a(this.f86163n, NullListener.INSTANCE);
    }

    /* JADX INFO: renamed from: l */
    Supplier m79413l() {
        return this.f86165p;
    }

    /* JADX INFO: renamed from: m */
    Ticker m79414m(boolean z2) {
        Ticker ticker = this.f86164o;
        if (ticker != null) {
            return ticker;
        }
        return z2 ? Ticker.m79389b() : f86148t;
    }

    /* JADX INFO: renamed from: n */
    Equivalence m79415n() {
        return (Equivalence) MoreObjects.m79257a(this.f86162m, m79416o().mo79570b());
    }

    /* JADX INFO: renamed from: o */
    LocalCache.Strength m79416o() {
        return (LocalCache.Strength) MoreObjects.m79257a(this.f86157h, LocalCache.Strength.STRONG);
    }

    /* JADX INFO: renamed from: p */
    Weigher m79417p() {
        return (Weigher) MoreObjects.m79257a(this.f86155f, OneWeigher.INSTANCE);
    }

    /* JADX INFO: renamed from: r */
    CacheBuilder m79418r(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.f86156g;
        Preconditions.m79312z(strength2 == null, "Key strength was already set to %s", strength2);
        this.f86156g = (LocalCache.Strength) Preconditions.m79303q(strength);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public CacheBuilder m79419s() {
        return m79418r(LocalCache.Strength.WEAK);
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperM79259c = MoreObjects.m79259c(this);
        int i3 = this.f86151b;
        if (i3 != -1) {
            toStringHelperM79259c.m79267b("initialCapacity", i3);
        }
        int i4 = this.f86152c;
        if (i4 != -1) {
            toStringHelperM79259c.m79267b("concurrencyLevel", i4);
        }
        long j3 = this.f86153d;
        if (j3 != -1) {
            toStringHelperM79259c.m79268c("maximumSize", j3);
        }
        long j4 = this.f86154e;
        if (j4 != -1) {
            toStringHelperM79259c.m79268c("maximumWeight", j4);
        }
        long j5 = this.f86158i;
        if (j5 != -1) {
            StringBuilder sb = new StringBuilder(22);
            sb.append(j5);
            sb.append("ns");
            toStringHelperM79259c.m79269d("expireAfterWrite", sb.toString());
        }
        long j6 = this.f86159j;
        if (j6 != -1) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append(j6);
            sb2.append("ns");
            toStringHelperM79259c.m79269d("expireAfterAccess", sb2.toString());
        }
        LocalCache.Strength strength = this.f86156g;
        if (strength != null) {
            toStringHelperM79259c.m79269d("keyStrength", Ascii.m79169e(strength.toString()));
        }
        LocalCache.Strength strength2 = this.f86157h;
        if (strength2 != null) {
            toStringHelperM79259c.m79269d("valueStrength", Ascii.m79169e(strength2.toString()));
        }
        if (this.f86161l != null) {
            toStringHelperM79259c.m79270j("keyEquivalence");
        }
        if (this.f86162m != null) {
            toStringHelperM79259c.m79270j("valueEquivalence");
        }
        if (this.f86163n != null) {
            toStringHelperM79259c.m79270j("removalListener");
        }
        return toStringHelperM79259c.toString();
    }
}
