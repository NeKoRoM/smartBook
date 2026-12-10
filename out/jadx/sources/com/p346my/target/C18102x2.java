package com.p346my.target;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.p346my.target.instreamads.InstreamAdPlayer;

/* JADX INFO: renamed from: com.my.target.x2 */
/* JADX INFO: loaded from: classes14.dex */
public class C18102x2 extends FrameLayout implements InstreamAdPlayer, InterfaceC18083w.a {

    /* JADX INFO: renamed from: a */
    public final C18099x f129456a;

    /* JADX INFO: renamed from: b */
    public boolean f129457b;

    /* JADX INFO: renamed from: c */
    public InstreamAdPlayer.AdPlayerListener f129458c;

    /* JADX INFO: renamed from: d */
    public int f129459d;

    /* JADX INFO: renamed from: e */
    public int f129460e;

    /* JADX INFO: renamed from: f */
    public boolean f129461f;

    /* JADX INFO: renamed from: g */
    public boolean f129462g;

    /* JADX INFO: renamed from: h */
    public InterfaceC18083w f129463h;

    public C18102x2(Context context) {
        this(context, null);
    }

    public C18102x2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C18102x2(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, new C18099x(context));
    }

    public C18102x2(Context context, AttributeSet attributeSet, int i3, C18099x c18099x) {
        super(context, attributeSet, i3);
        this.f129457b = true;
        this.f129456a = c18099x;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        addView(c18099x, layoutParams);
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117232a(float f3) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
        if (adPlayerListener != null) {
            adPlayerListener.onVolumeChanged(f3);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117233a(float f3, float f4) {
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117234a(String str) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoError(str);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: d */
    public void mo117236d() {
        this.f129462g = true;
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoPaused();
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void destroy() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.destroy();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: e */
    public void mo117237e() {
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: f */
    public void mo117238f() {
        if (this.f129462g) {
            InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
            if (adPlayerListener != null) {
                adPlayerListener.onAdVideoResumed();
            }
            this.f129462g = false;
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    @Nullable
    public InstreamAdPlayer.AdPlayerListener getAdPlayerListener() {
        return this.f129458c;
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public float getAdVideoDuration() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            return interfaceC18083w.getDuration();
        }
        return 0.0f;
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public float getAdVideoPosition() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            return interfaceC18083w.mo116970j() / 1000.0f;
        }
        return 0.0f;
    }

    @VisibleForTesting
    public int getPlaceholderHeight() {
        return this.f129460e;
    }

    @VisibleForTesting
    public int getPlaceholderWidth() {
        return this.f129459d;
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    @NonNull
    public View getView() {
        return this;
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: k */
    public void mo117241k() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoStopped();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: m */
    public void mo117242m() {
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: o */
    public void mo117244o() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener;
        if (this.f129461f || (adPlayerListener = this.f129458c) == null) {
            return;
        }
        adPlayerListener.onAdVideoStarted();
        this.f129461f = true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0049 A[PHI: r9
      0x0049: PHI (r9v13 int) = (r9v9 int), (r9v9 int), (r9v22 int), (r9v22 int) binds: [B:37:0x0063, B:38:0x0065, B:25:0x0044, B:26:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0056 A[PHI: r9
      0x0056: PHI (r9v10 int) = (r9v6 int), (r9v6 int), (r9v19 int), (r9v19 int) binds: [B:43:0x0078, B:44:0x007a, B:30:0x0051, B:31:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode == 0) {
            mode = Integer.MIN_VALUE;
        }
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        int i6 = this.f129460e;
        if (i6 == 0 || (i5 = this.f129459d) == 0) {
            super.onMeasure(i3, i4);
            return;
        }
        float f3 = i5 / i6;
        float f4 = size2 != 0 ? size / size2 : 0.0f;
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                if (f3 < f4) {
                    iRound2 = Math.round(size2 * f3);
                    if (size <= 0 || iRound2 <= size) {
                        size = iRound2;
                    } else {
                        size2 = Math.round(size / f3);
                    }
                } else {
                    iRound = Math.round(size / f3);
                    if (size2 <= 0 || iRound <= size2) {
                        size2 = iRound;
                    } else {
                        size = Math.round(size2 * f3);
                    }
                }
            } else if (mode == Integer.MIN_VALUE && mode2 == 1073741824) {
                iRound2 = Math.round(size2 * f3);
                if (size <= 0 || iRound2 <= size) {
                    size = iRound2;
                } else {
                    size2 = Math.round(size / f3);
                }
            } else if (mode == 1073741824 && mode2 == Integer.MIN_VALUE) {
                iRound = Math.round(size / f3);
                if (size2 <= 0 || iRound <= size2) {
                    size2 = iRound;
                } else {
                    size = Math.round(size2 * f3);
                }
            } else {
                size = 0;
                size2 = 0;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    public void onVideoCompleted() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f129458c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoCompleted();
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void pauseAdVideo() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.pause();
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i3, int i4) {
        this.f129459d = i3;
        this.f129460e = i4;
        this.f129461f = false;
        if (this.f129463h == null) {
            InterfaceC18083w interfaceC18083wM116917a = AbstractC17825h5.m116917a(this.f129457b, getContext());
            this.f129463h = interfaceC18083wM116917a;
            interfaceC18083wM116917a.mo116960a(this);
        }
        this.f129456a.m118190a(i3, i4);
        this.f129463h.mo116958a(uri, this.f129456a);
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i3, int i4, float f3) {
        playAdVideo(uri, i3, i4);
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.seekTo((long) (f3 * 1000.0f));
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void resumeAdVideo() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.mo116956a();
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void setAdPlayerListener(@Nullable InstreamAdPlayer.AdPlayerListener adPlayerListener) {
        this.f129458c = adPlayerListener;
    }

    public void setUseExoPlayer(boolean z2) {
        this.f129457b = z2;
    }

    @VisibleForTesting
    public void setVideoPlayer(@Nullable C17970p1 c17970p1) {
        this.f129463h = c17970p1;
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void setVolume(float f3) {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.setVolume(f3);
        }
    }

    @Override // com.p346my.target.instreamads.InstreamAdPlayer
    public void stopAdVideo() {
        InterfaceC18083w interfaceC18083w = this.f129463h;
        if (interfaceC18083w != null) {
            interfaceC18083w.stop();
        }
    }
}
