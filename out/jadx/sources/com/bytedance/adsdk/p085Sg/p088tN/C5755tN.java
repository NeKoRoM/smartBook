package com.bytedance.adsdk.p085Sg.p088tN;

import android.graphics.Typeface;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN */
/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class C5755tN {
    private final float AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f63264Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final String f63265tN;

    /* JADX INFO: renamed from: wN */
    private Typeface f63266wN;

    public C5755tN(String str, String str2, String str3, float f3) {
        this.YFl = str;
        this.f63264Sg = str2;
        this.f63265tN = str3;
        this.AlY = f3;
    }

    public Typeface AlY() {
        return this.f63266wN;
    }

    /* JADX INFO: renamed from: Sg */
    public String m56342Sg() {
        return this.f63264Sg;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(Typeface typeface) {
        this.f63266wN = typeface;
    }

    /* JADX INFO: renamed from: tN */
    public String m56343tN() {
        return this.f63265tN;
    }
}
