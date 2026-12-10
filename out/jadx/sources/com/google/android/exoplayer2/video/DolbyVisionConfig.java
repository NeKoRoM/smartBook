package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class DolbyVisionConfig {

    /* JADX INFO: renamed from: a */
    public final int f80706a;

    /* JADX INFO: renamed from: b */
    public final int f80707b;

    /* JADX INFO: renamed from: c */
    public final String f80708c;

    private DolbyVisionConfig(int i3, int i4, String str) {
        this.f80706a = i3;
        this.f80707b = i4;
        this.f80708c = str;
    }

    /* JADX INFO: renamed from: a */
    public static DolbyVisionConfig m74145a(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.m73854V(2);
        int iM73840H = parsableByteArray.m73840H();
        int i3 = iM73840H >> 1;
        int iM73840H2 = ((parsableByteArray.m73840H() >> 3) & 31) | ((iM73840H & 1) << 5);
        if (i3 == 4 || i3 == 5 || i3 == 7) {
            str = "dvhe";
        } else if (i3 == 8) {
            str = "hev1";
        } else {
            if (i3 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i3);
        sb.append(iM73840H2 >= 10 ? "." : ".0");
        sb.append(iM73840H2);
        return new DolbyVisionConfig(i3, iM73840H2, sb.toString());
    }
}
