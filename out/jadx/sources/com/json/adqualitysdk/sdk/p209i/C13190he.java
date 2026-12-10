package com.json.adqualitysdk.sdk.p209i;

import android.graphics.ImageFormat;
import android.media.MediaPlayer;
import android.text.AndroidCharacter;
import android.view.KeyEvent;
import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.he */
/* JADX INFO: loaded from: classes2.dex */
public final class C13190he extends C13187hb<MediaPlayer.OnInfoListener> implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98374 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98375 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private a f98377;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98373 = {'O', 52571, 39459, 26609, 13490, 614, 53106, 39962, 27099, 13993, 1143, 53545, 40473, 27587, 14498, 1662, 54067, 41194, 28104, 14990, 2128, 54582, 41724, 'E', 52551, 39448, 26608, 13478, 553, 53079, 39965, 27016, 14000, 1094, 53541, 40496, 27608, 14485, 1647, 54069, 41195, 28127, 15005, 2052, 54582, 41696, 28554, 15510, 2635, 55053};

    /* JADX INFO: renamed from: ﾇ */
    private static long f98376 = 7412682427719994677L;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.he$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        /* JADX INFO: renamed from: ﾇ */
        boolean mo92243(C13190he c13190he, MediaPlayer mediaPlayer, int i3, int i4);
    }

    public C13190he(MediaPlayer.OnInfoListener onInfoListener, a aVar) {
        super(onInfoListener);
        this.f98377 = aVar;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92654(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98373[i4 + i5]) ^ (((long) i5) * f98376)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i3, int i4) {
        try {
            this.f98377.mo92243(this, mediaPlayer, i3, i4);
        } catch (Throwable th) {
            C13262jw.m93190(m92654((char) KeyEvent.keyCodeFromString(""), (KeyEvent.getMaxKeyCode() >> 16) + 23, AndroidCharacter.getMirror('0') - '0').intern(), m92654((char) ((-1) - ImageFormat.getBitsPerPixel(0)), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52483FS, View.combineMeasuredStates(0, 0) + 23).intern(), th, false);
        }
        if (mo91281() != null) {
            f98375 = (f98374 + 121) % 128;
            return mo91281().onInfo(mediaPlayer, i3, i4);
        }
        f98374 = (f98375 + 119) % 128;
        return false;
    }
}
