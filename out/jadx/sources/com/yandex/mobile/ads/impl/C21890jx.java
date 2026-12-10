package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileNotFoundException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jx */
/* JADX INFO: loaded from: classes5.dex */
public final class C21890jx implements nn0 {
    public C21890jx() {
        this(0);
    }

    public C21890jx(int i3) {
    }

    @Override // com.yandex.mobile.ads.impl.nn0
    /* JADX INFO: renamed from: a */
    public final int mo137869a(int i3) {
        return i3 == 7 ? 6 : 3;
    }

    @Override // com.yandex.mobile.ads.impl.nn0
    /* JADX INFO: renamed from: a */
    public final long mo137870a(nn0.C22138a c22138a) {
        Throwable cause = c22138a.f155962a;
        if (!(cause instanceof ga1) && !(cause instanceof FileNotFoundException) && !(cause instanceof md0) && !(cause instanceof rn0.C22389g)) {
            int i3 = C21626ft.f152533c;
            while (cause != null) {
                if (!(cause instanceof C21626ft) || ((C21626ft) cause).f152534b != 2008) {
                    cause = cause.getCause();
                }
            }
            return Math.min((c22138a.f155963b - 1) * 1000, 5000);
        }
        return C16907C.TIME_UNSET;
    }
}
