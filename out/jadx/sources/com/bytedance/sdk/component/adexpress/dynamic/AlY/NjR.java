package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class NjR {

    /* JADX INFO: renamed from: Sg */
    public float f64177Sg;
    public float YFl;

    public NjR(float f3, float f4) {
        this.YFl = f3;
        this.f64177Sg = f4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NjR njR = (NjR) obj;
            if (Float.compare(njR.YFl, this.YFl) == 0 && Float.compare(njR.f64177Sg, this.f64177Sg) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.YFl), Float.valueOf(this.f64177Sg)});
    }
}
