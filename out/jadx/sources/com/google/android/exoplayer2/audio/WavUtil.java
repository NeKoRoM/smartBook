package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class WavUtil {
    /* JADX INFO: renamed from: a */
    public static int m69010a(int i3, int i4) {
        if (i3 != 1) {
            if (i3 == 3) {
                return i4 == 32 ? 4 : 0;
            }
            if (i3 != 65534) {
                return 0;
            }
        }
        return Util.m74005Y(i4);
    }

    /* JADX INFO: renamed from: b */
    public static int m69011b(int i3) {
        if (i3 == 2 || i3 == 3) {
            return 1;
        }
        if (i3 == 4) {
            return 3;
        }
        if (i3 == 536870912 || i3 == 805306368) {
            return 1;
        }
        throw new IllegalArgumentException();
    }
}
