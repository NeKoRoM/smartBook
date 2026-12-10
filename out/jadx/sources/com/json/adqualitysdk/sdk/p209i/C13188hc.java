package com.json.adqualitysdk.sdk.p209i;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hc */
/* JADX INFO: loaded from: classes5.dex */
public final class C13188hc extends C13187hb<MediaPlayer.OnPreparedListener> implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98365 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static long f98366 = 323003608089019283L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98367 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private a f98368;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hc$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: ﾒ */
        void mo92246(C13188hc c13188hc, MediaPlayer mediaPlayer);
    }

    public C13188hc(MediaPlayer.OnPreparedListener onPreparedListener, a aVar) {
        super(onPreparedListener);
        this.f98368 = aVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92652(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98366);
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

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        int i3 = f98365 + 71;
        f98367 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                this.f98368.mo92246(this, mediaPlayer);
                throw null;
            }
            this.f98368.mo92246(this, mediaPlayer);
            if (mo91281() != null) {
                f98365 = (f98367 + 69) % 128;
                mo91281().onPrepared(mediaPlayer);
            }
            f98367 = (f98365 + 71) % 128;
        } catch (Throwable th) {
            C13262jw.m93190(m92652("쏜졊풭\ue0c4\ued2a殺薸釠鹎ꪘ뛹䌧佴宬柴汄碆ӆᄉᵣ⦼㗿쉛캃\udacf\ue723\uf377", (ViewConfiguration.getWindowTouchSlop() >> 8) + 2999).intern(), m92652("쏖䚪쥷䰝훍姄\udc38曰\ue9eb汝\uf729秈ﱛܵ觺ಂ靆ᨆ鲰❰ꩯⳛ랏㩾볩장䩽촛埕\uda89崽", 34122 - TextUtils.indexOf((CharSequence) "", '0')).intern(), th, false);
        }
    }
}
