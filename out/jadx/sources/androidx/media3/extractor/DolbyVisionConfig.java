package androidx.media3.extractor;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class DolbyVisionConfig {

    /* JADX INFO: renamed from: a */
    public final int f44022a;

    /* JADX INFO: renamed from: b */
    public final int f44023b;

    /* JADX INFO: renamed from: c */
    public final String f44024c;

    private DolbyVisionConfig(int i3, int i4, String str) {
        this.f44022a = i3;
        this.f44023b = i4;
        this.f44024c = str;
    }

    /* JADX INFO: renamed from: a */
    public static DolbyVisionConfig m37247a(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.m32853V(2);
        int iM32839H = parsableByteArray.m32839H();
        int i3 = iM32839H >> 1;
        int iM32839H2 = ((parsableByteArray.m32839H() >> 3) & 31) | ((iM32839H & 1) << 5);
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
        sb.append(iM32839H2 >= 10 ? "." : ".0");
        sb.append(iM32839H2);
        return new DolbyVisionConfig(i3, iM32839H2, sb.toString());
    }
}
