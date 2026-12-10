package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MapMaker {

    /* JADX INFO: renamed from: a */
    boolean f86926a;

    /* JADX INFO: renamed from: b */
    int f86927b = -1;

    /* JADX INFO: renamed from: c */
    int f86928c = -1;

    /* JADX INFO: renamed from: d */
    MapMakerInternalMap.Strength f86929d;

    /* JADX INFO: renamed from: e */
    MapMakerInternalMap.Strength f86930e;

    /* JADX INFO: renamed from: f */
    Equivalence f86931f;

    /* JADX INFO: loaded from: classes12.dex */
    enum Dummy {
        VALUE
    }

    /* JADX INFO: renamed from: a */
    int m80533a() {
        int i3 = this.f86928c;
        if (i3 == -1) {
            return 4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    int m80534b() {
        int i3 = this.f86927b;
        if (i3 == -1) {
            return 16;
        }
        return i3;
    }

    /* JADX INFO: renamed from: c */
    Equivalence m80535c() {
        return (Equivalence) MoreObjects.m79257a(this.f86931f, m80536d().mo80606b());
    }

    /* JADX INFO: renamed from: d */
    MapMakerInternalMap.Strength m80536d() {
        return (MapMakerInternalMap.Strength) MoreObjects.m79257a(this.f86929d, MapMakerInternalMap.Strength.STRONG);
    }

    /* JADX INFO: renamed from: e */
    MapMakerInternalMap.Strength m80537e() {
        return (MapMakerInternalMap.Strength) MoreObjects.m79257a(this.f86930e, MapMakerInternalMap.Strength.STRONG);
    }

    /* JADX INFO: renamed from: f */
    public ConcurrentMap m80538f() {
        return !this.f86926a ? new ConcurrentHashMap(m80534b(), 0.75f, m80533a()) : MapMakerInternalMap.m80543b(this);
    }

    /* JADX INFO: renamed from: g */
    MapMaker m80539g(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f86929d;
        Preconditions.m79312z(strength2 == null, "Key strength was already set to %s", strength2);
        this.f86929d = (MapMakerInternalMap.Strength) Preconditions.m79303q(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f86926a = true;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public MapMaker m80540h() {
        return m80539g(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        MoreObjects.ToStringHelper toStringHelperM79259c = MoreObjects.m79259c(this);
        int i3 = this.f86927b;
        if (i3 != -1) {
            toStringHelperM79259c.m79267b("initialCapacity", i3);
        }
        int i4 = this.f86928c;
        if (i4 != -1) {
            toStringHelperM79259c.m79267b("concurrencyLevel", i4);
        }
        MapMakerInternalMap.Strength strength = this.f86929d;
        if (strength != null) {
            toStringHelperM79259c.m79269d("keyStrength", Ascii.m79169e(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f86930e;
        if (strength2 != null) {
            toStringHelperM79259c.m79269d("valueStrength", Ascii.m79169e(strength2.toString()));
        }
        if (this.f86931f != null) {
            toStringHelperM79259c.m79270j("keyEquivalence");
        }
        return toStringHelperM79259c.toString();
    }
}
