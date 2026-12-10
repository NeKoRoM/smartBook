package com.google.android.exoplayer2.audio;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class AuxEffectInfo {

    /* JADX INFO: renamed from: a */
    public final int f74706a;

    /* JADX INFO: renamed from: b */
    public final float f74707b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuxEffectInfo.class != obj.getClass()) {
            return false;
        }
        AuxEffectInfo auxEffectInfo = (AuxEffectInfo) obj;
        return this.f74706a == auxEffectInfo.f74706a && Float.compare(auxEffectInfo.f74707b, this.f74707b) == 0;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f74706a) * 31) + Float.floatToIntBits(this.f74707b);
    }
}
