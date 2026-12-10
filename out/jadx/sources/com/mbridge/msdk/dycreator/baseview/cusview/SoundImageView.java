package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.C16526x;

/* JADX INFO: loaded from: classes4.dex */
public class SoundImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private boolean f122398a;

    public SoundImageView(Context context) {
        super(context);
        this.f122398a = true;
    }

    public SoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122398a = true;
    }

    public SoundImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122398a = true;
    }

    public boolean getStatus() {
        return this.f122398a;
    }

    public void setSoundStatus(boolean z2) {
        this.f122398a = z2;
        if (z2) {
            setImageResource(C16526x.m113181a(getContext(), "mbridge_reward_sound_open", "drawable"));
        } else {
            setImageResource(C16526x.m113181a(getContext(), "mbridge_reward_sound_close", "drawable"));
        }
    }
}
