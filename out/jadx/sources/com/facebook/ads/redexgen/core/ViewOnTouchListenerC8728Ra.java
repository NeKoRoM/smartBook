package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ra */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8728Ra implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC8353LX A00;

    public ViewOnTouchListenerC8728Ra(TextureViewSurfaceTextureListenerC8353LX textureViewSurfaceTextureListenerC8353LX) {
        this.A00 = textureViewSurfaceTextureListenerC8353LX;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.A00.A09 != null && motionEvent.getAction() == 1) {
            if (this.A00.A09.isShowing()) {
                this.A00.A09.hide();
            } else {
                this.A00.A09.show();
            }
        }
        return true;
    }
}
