package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.Sg.vc */
/* JADX INFO: loaded from: classes3.dex */
final class C5945vc {

    /* JADX INFO: renamed from: Sg */
    static long f63982Sg;
    static C5946wN YFl;

    private C5945vc() {
    }

    static C5946wN YFl() {
        synchronized (C5945vc.class) {
            C5946wN c5946wN = YFl;
            if (c5946wN == null) {
                return new C5946wN();
            }
            YFl = c5946wN.f63985vc;
            c5946wN.f63985vc = null;
            f63982Sg -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return c5946wN;
        }
    }

    static void YFl(C5946wN c5946wN) {
        if (c5946wN.f63985vc != null || c5946wN.DSW != null) {
            throw new IllegalArgumentException();
        }
        if (c5946wN.AlY) {
            return;
        }
        synchronized (C5945vc.class) {
            try {
                long j3 = f63982Sg;
                if (j3 + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    return;
                }
                f63982Sg = j3 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                c5946wN.f63985vc = YFl;
                c5946wN.f63984tN = 0;
                c5946wN.f63983Sg = 0;
                YFl = c5946wN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
