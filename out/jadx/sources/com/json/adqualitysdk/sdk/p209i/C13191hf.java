package com.json.adqualitysdk.sdk.p209i;

import android.media.MediaPlayer;
import android.util.TypedValue;
import android.view.KeyEvent;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hf */
/* JADX INFO: loaded from: classes12.dex */
public final class C13191hf extends C13187hb<MediaPlayer.OnSeekCompleteListener> implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98378 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f98379 = {1030956535, 1666496282, 2128690276, -405451013, 1074943888, 1099844657, -1437926797, -1520439403, -1954859032, -1401957897, 1230532783, 589453134, -1050423129, 1843779930, -1769207966, -637466754, -943983867, 153627563};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98380 = 1;

    /* JADX INFO: renamed from: ｋ */
    private b f98381;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hf$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: ﻐ */
        void mo92242(C13191hf c13191hf, MediaPlayer mediaPlayer);
    }

    public C13191hf(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener, b bVar) {
        super(onSeekCompleteListener);
        this.f98381 = bVar;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92655(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98379.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        try {
            this.f98381.mo92242(this, mediaPlayer);
            f98380 = (f98378 + 81) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92655(new int[]{-1111541047, 213696558, 43825985, 997807637, -422022149, 487229962, 441469726, 2086204502, -1589125964, -536696990, -558408421, -214923803, -1839152673, -1498151567, 749923320, 449351269}, 31 - KeyEvent.getDeadChar(0, 0)).intern(), m92655(new int[]{-238009499, 245170270, 817007538, 1619396643, 341668590, 39753645, 1407413215, -1417903131, 595968101, 1687425513, 2135327616, -2037222090, 732573366, 155238372, -1051760066, 1900586941, -288102361, -680157096}, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35).intern(), th, false);
        }
        if (mo91281() != null) {
            f98378 = (f98380 + 97) % 128;
            mo91281().onSeekComplete(mediaPlayer);
        }
        f98378 = (f98380 + 63) % 128;
    }
}
