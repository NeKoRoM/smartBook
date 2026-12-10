package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.DrmInitData;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public final class d10 {

    /* JADX INFO: renamed from: a */
    private static final int[] f151259a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    private static final int[] f151260b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    private static final int[] f151261c = {64, InterfaceC13347c3.d.b.f99519j, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, C13781a.f101803n, IronSourceConstants.IS_AD_UNIT_CAPPED, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: a */
    public static k80 m135199a(byte[] bArr, @Nullable String str, @Nullable String str2) {
        ba1 ba1Var;
        if (bArr[0] == 127) {
            ba1Var = new ba1(bArr.length, bArr);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            byte b3 = bArrCopyOf[0];
            if (b3 == -2 || b3 == -1) {
                for (int i3 = 0; i3 < bArrCopyOf.length - 1; i3 += 2) {
                    byte b4 = bArrCopyOf[i3];
                    int i4 = i3 + 1;
                    bArrCopyOf[i3] = bArrCopyOf[i4];
                    bArrCopyOf[i4] = b4;
                }
            }
            ba1Var = new ba1(bArrCopyOf.length, bArrCopyOf);
            if (bArrCopyOf[0] == 31) {
                ba1 ba1Var2 = new ba1(bArrCopyOf.length, bArrCopyOf);
                while (ba1Var2.m134268b() >= 16) {
                    ba1Var2.m134274d(2);
                    ba1Var.m134265a(ba1Var2.m134269b(14));
                }
            }
            ba1Var.m134266a(bArrCopyOf.length, bArrCopyOf);
        }
        ba1Var.m134274d(60);
        int i5 = f151259a[ba1Var.m134269b(6)];
        int i6 = f151260b[ba1Var.m134269b(4)];
        int iM134269b = ba1Var.m134269b(5);
        int i7 = iM134269b < 29 ? (f151261c[iM134269b] * 1000) / 2 : -1;
        ba1Var.m134274d(10);
        return new k80.C21912a().m138031b(str).m138037e(MimeTypes.AUDIO_DTS).m138030b(i7).m138032c(i5 + (ba1Var.m134269b(2) > 0 ? 1 : 0)).m138044l(i6).m138020a((DrmInitData) null).m138035d(str2).m138026a();
    }
}
