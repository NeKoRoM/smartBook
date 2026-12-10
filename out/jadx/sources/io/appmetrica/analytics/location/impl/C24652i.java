package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.i */
/* JADX INFO: loaded from: classes13.dex */
public final class C24652i {

    /* JADX INFO: renamed from: a */
    public final LocationFilter f166109a;

    /* JADX INFO: renamed from: b */
    public final CacheArguments f166110b;

    public /* synthetic */ C24652i() {
        this(new LocationFilter(0L, 0.0f, 3, null), new CacheArguments(0L, 0L, 3, null));
    }

    public C24652i(LocationFilter locationFilter, CacheArguments cacheArguments) {
        this.f166109a = locationFilter;
        this.f166110b = cacheArguments;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(C24652i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.location.impl.LocationConfig");
        }
        C24652i c24652i = (C24652i) obj;
        return Intrinsics.m151739e(this.f166109a, c24652i.f166109a) && Intrinsics.m151739e(this.f166110b, c24652i.f166110b);
    }

    public final int hashCode() {
        return this.f166110b.hashCode() + (this.f166109a.hashCode() * 31);
    }

    public final String toString() {
        return "LocationConfig(locationFilter=" + this.f166109a + ", cacheArguments=" + this.f166110b + ')';
    }
}
