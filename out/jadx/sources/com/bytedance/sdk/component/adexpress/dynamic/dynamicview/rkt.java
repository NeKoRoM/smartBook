package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.C5977tN;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6006Sg;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes11.dex */
public class rkt extends C6043vc implements InterfaceC6006Sg {
    public rkt(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        ImageView imageView = new ImageView(context);
        this.f64346EH = imageView;
        imageView.setTag(5);
        addView(this.f64346EH, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().UZM()) {
            return;
        }
        this.f64346EH.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        super.NjR();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.f64346EH).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.pDU.mIsMute);
        if (!com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            ((ImageView) this.f64346EH).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.AlY.NjR.YFl(0, Integer.valueOf(this.YoT.dXO()), new int[]{this.qsH / 2}, null, null, null));
            return true;
        }
        Drawable drawableYFl = C5977tN.YFl(getContext(), this.YoT);
        if (drawableYFl == null) {
            return true;
        }
        ((ImageView) this.f64346EH).setBackground(drawableYFl);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6006Sg
    public void setSoundMute(boolean z2) {
        int iAlY;
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            iAlY = z2 ? C6133qO.AlY(getContext(), "tt_reward_full_mute") : C6133qO.AlY(getContext(), "tt_reward_full_unmute");
        } else {
            iAlY = z2 ? C6133qO.AlY(getContext(), "tt_mute") : C6133qO.AlY(getContext(), "tt_unmute");
        }
        ((ImageView) this.f64346EH).setImageResource(iAlY);
        if (((ImageView) this.f64346EH).getDrawable() != null) {
            ((ImageView) this.f64346EH).getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: wN */
    public boolean mo57312wN() {
        return true;
    }
}
