package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AuxEffectInfo {

    /* JADX INFO: renamed from: a */
    public final int f38832a;

    /* JADX INFO: renamed from: b */
    public final float f38833b;

    public AuxEffectInfo(int i3, float f3) {
        this.f38832a = i3;
        this.f38833b = f3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuxEffectInfo.class != obj.getClass()) {
            return false;
        }
        AuxEffectInfo auxEffectInfo = (AuxEffectInfo) obj;
        return this.f38832a == auxEffectInfo.f38832a && Float.compare(auxEffectInfo.f38833b, this.f38833b) == 0;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f38832a) * 31) + Float.floatToIntBits(this.f38833b);
    }
}
