package com.p346my.target;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;

/* JADX INFO: renamed from: com.my.target.p8 */
/* JADX INFO: loaded from: classes9.dex */
public class C17977p8 extends ProgressBar implements InterfaceC17960o8 {
    public C17977p8(Context context) {
        super(context, null, R.attr.progressBarStyleHorizontal);
    }

    @Override // com.p346my.target.InterfaceC17960o8
    /* JADX INFO: renamed from: a */
    public View mo117556a() {
        return this;
    }

    @Override // com.p346my.target.InterfaceC17960o8
    public void setColor(int i3) {
        ClipDrawable clipDrawable = new ClipDrawable(new ColorDrawable(i3), 8388611, 1);
        ColorDrawable colorDrawable = new ColorDrawable(0);
        LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
        layerDrawable.setDrawableByLayerId(R.id.background, colorDrawable);
        layerDrawable.setDrawableByLayerId(R.id.progress, clipDrawable);
        setProgressDrawable(layerDrawable);
    }

    @Override // com.p346my.target.InterfaceC17960o8
    public void setMaxTime(float f3) {
        setMax((int) (f3 * 1000.0f));
    }

    @Override // com.p346my.target.InterfaceC17960o8
    public void setTimeChanged(float f3) {
        if (Build.VERSION.SDK_INT >= 26) {
            setProgress((int) (f3 * 1000.0f), true);
            return;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, NotificationCompat.CATEGORY_PROGRESS, getProgress(), (int) (f3 * 1000.0f));
        objectAnimatorOfInt.setDuration(200L);
        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfInt.start();
    }

    @Override // com.p346my.target.InterfaceC17960o8
    public void setVisible(boolean z2) {
        setVisibility(z2 ? 0 : 8);
    }
}
