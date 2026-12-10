package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mg */
/* JADX INFO: loaded from: classes13.dex */
public final class C22068mg {

    /* JADX INFO: renamed from: a */
    public final int f155513a = 0;

    /* JADX INFO: renamed from: b */
    public final float f155514b = 0.0f;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C22068mg.class != obj.getClass()) {
            return false;
        }
        C22068mg c22068mg = (C22068mg) obj;
        return this.f155513a == c22068mg.f155513a && Float.compare(c22068mg.f155514b, this.f155514b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f155514b) + ((this.f155513a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }
}
