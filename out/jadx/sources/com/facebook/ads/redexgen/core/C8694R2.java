package com.facebook.ads.redexgen.core;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.R2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8694R2 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C75778T A00;

    public C8694R2(C75778T c75778t) {
        this.A00 = c75778t;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i3) {
        new Handler(Looper.getMainLooper()).post(new C8645QF(this, i3));
    }
}
