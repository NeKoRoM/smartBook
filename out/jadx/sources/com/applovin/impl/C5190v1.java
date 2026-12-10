package com.applovin.impl;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.applovin.impl.v1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C5190v1 {

    /* JADX INFO: renamed from: a */
    public final int f59785a;

    /* JADX INFO: renamed from: b */
    public final float f59786b;

    public C5190v1(int i3, float f3) {
        this.f59785a = i3;
        this.f59786b = f3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5190v1.class != obj.getClass()) {
            return false;
        }
        C5190v1 c5190v1 = (C5190v1) obj;
        return this.f59785a == c5190v1.f59785a && Float.compare(c5190v1.f59786b, this.f59786b) == 0;
    }

    public int hashCode() {
        return ((this.f59785a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Float.floatToIntBits(this.f59786b);
    }
}
