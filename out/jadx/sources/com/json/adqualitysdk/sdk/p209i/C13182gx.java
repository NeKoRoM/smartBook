package com.json.adqualitysdk.sdk.p209i;

import android.media.MediaPlayer;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gx */
/* JADX INFO: loaded from: classes11.dex */
public final class C13182gx extends C13187hb<MediaPlayer.OnCompletionListener> implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: ﻐ */
    private static long f98340 = 7574792012191626665L;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98341 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98342 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private c f98343;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gx$c */
    public interface c {
        /* JADX INFO: renamed from: ﾇ */
        void mo92247(C13182gx c13182gx, MediaPlayer mediaPlayer);
    }

    public C13182gx(MediaPlayer.OnCompletionListener onCompletionListener, c cVar) {
        super(onCompletionListener);
        this.f98343 = cVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92649(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98340);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        f98342 = (f98341 + 27) % 128;
        try {
            this.f98343.mo92247(this, mediaPlayer);
        } catch (Throwable th) {
            C13262jw.m93190(m92649("\uf5e6㙠犤뼳ﭘ➚怯걝\ue8e5ᔟ兀鷪\ude31᪻䛸茔쾼ௐ㑲炾볡勵▐懇ꉳ\uee87⬫坛鎟", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 50087).intern(), m92649("\uf5ec⟮冱荙봏\uee80\u18fe䪴搡阙쏯ﶌ⾙奱謼꓆횜B㉶水馭쮟\ue549ᜩ䄾狩겻\ude52ࠀ◜埶膭덧", 53814 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), th, false);
        }
        if (mo91281() != null) {
            mo91281().onCompletion(mediaPlayer);
            f98341 = (f98342 + 67) % 128;
        }
        int i3 = f98341 + InterfaceC13347c3.d.b.f99513d;
        f98342 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }
}
