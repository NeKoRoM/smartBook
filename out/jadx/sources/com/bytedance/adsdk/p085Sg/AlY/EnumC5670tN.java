package com.bytedance.adsdk.p085Sg.AlY;

import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.AlY.tN */
/* JADX INFO: loaded from: classes14.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public enum EnumC5670tN {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: tN */
    public final String f62951tN;

    EnumC5670tN(String str) {
        this.f62951tN = str;
    }

    public String YFl() {
        return ".temp" + this.f62951tN;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f62951tN;
    }
}
