package com.mbridge.msdk.video.dynview.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.dynview.moffer.InterfaceC17287b;
import com.mbridge.msdk.video.dynview.moffer.InterfaceC17289d;

/* JADX INFO: loaded from: classes11.dex */
public class MBridgeRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC17289d f126286a;

    /* JADX INFO: renamed from: b */
    private boolean f126287b;

    /* JADX INFO: renamed from: c */
    private AnimatorSet f126288c;

    /* JADX INFO: renamed from: d */
    private boolean f126289d;

    /* JADX INFO: renamed from: e */
    private InterfaceC17287b f126290e;

    public MBridgeRelativeLayout(Context context) {
        super(context);
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSet animatorSet = this.f126288c;
        if (animatorSet != null) {
            try {
                animatorSet.start();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        InterfaceC17289d interfaceC17289d;
        super.onDetachedFromWindow();
        if (!this.f126287b && (interfaceC17289d = this.f126286a) != null) {
            this.f126287b = true;
            interfaceC17289d.mo115279a();
        }
        AnimatorSet animatorSet = this.f126288c;
        if (animatorSet != null) {
            try {
                animatorSet.cancel();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i3) {
        InterfaceC17287b interfaceC17287b;
        super.onVisibilityChanged(view, i3);
        if (!(view instanceof MBridgeRelativeLayout) || i3 != 0 || (interfaceC17287b = this.f126290e) == null || this.f126289d) {
            return;
        }
        this.f126289d = true;
        interfaceC17287b.mo115278a();
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.f126288c = animatorSet;
    }

    public void setMoreOfferCacheReportCallBack(InterfaceC17287b interfaceC17287b) {
        this.f126290e = interfaceC17287b;
    }

    public void setMoreOfferShowFailedCallBack(InterfaceC17289d interfaceC17289d) {
        this.f126286a = interfaceC17289d;
    }
}
