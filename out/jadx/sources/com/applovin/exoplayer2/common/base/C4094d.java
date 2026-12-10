package com.applovin.exoplayer2.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.d */
/* JADX INFO: loaded from: classes8.dex */
final class C4094d extends Optional {

    /* JADX INFO: renamed from: a */
    private final Object f52581a;

    C4094d(Object obj) {
        this.f52581a = obj;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Set asSet() {
        return Collections.singleton(this.f52581a);
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean equals(Object obj) {
        if (obj instanceof C4094d) {
            return this.f52581a.equals(((C4094d) obj).f52581a);
        }
        return false;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object get() {
        return this.f52581a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public int hashCode() {
        return this.f52581a.hashCode() + 1502476572;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* JADX INFO: renamed from: or */
    public Optional mo45492or(Optional optional) {
        Preconditions.checkNotNull(optional);
        return this;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* JADX INFO: renamed from: or */
    public Object mo45493or(Supplier supplier) {
        Preconditions.checkNotNull(supplier);
        return this.f52581a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* JADX INFO: renamed from: or */
    public Object mo45494or(Object obj) {
        Preconditions.checkNotNull(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.f52581a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object orNull() {
        return this.f52581a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public String toString() {
        return "Optional.of(" + this.f52581a + ")";
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Optional transform(Function function) {
        return new C4094d(Preconditions.checkNotNull(function.apply(this.f52581a), "the Function passed to Optional.transform() must not return null."));
    }
}
