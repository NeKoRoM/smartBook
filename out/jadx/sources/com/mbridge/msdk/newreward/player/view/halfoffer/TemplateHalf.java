package com.mbridge.msdk.newreward.player.view.halfoffer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.player.iview.ICusTemplateView;
import com.mbridge.msdk.newreward.player.presenter.PlayPresenterHalf;
import com.mbridge.msdk.newreward.player.view.BaseTemplate;

/* JADX INFO: loaded from: classes10.dex */
public class TemplateHalf extends BaseTemplate implements ICusTemplateView {
    public TemplateHalf(@NonNull Context context) {
        super(context);
        PlayPresenterHalf playPresenterHalf = new PlayPresenterHalf(this);
        this.presenter = playPresenterHalf;
        playPresenterHalf.getView();
    }

    public TemplateHalf(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.mbridge.msdk.newreward.player.iview.ICusTemplateView
    public void addCTAViewToLayout(View view, int i3) {
        try {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mSoundImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.setMargins(0, 0, 0, C16494ak.m113019a(getContext(), 60.0f));
            }
            this.mSoundImageView.setLayoutParams(layoutParams);
            addView(view);
            ((RelativeLayout.LayoutParams) view.getLayoutParams()).addRule(12, -1);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.iview.ICusTemplateView
    public int getCTAViewState() {
        return -1;
    }

    @Override // com.mbridge.msdk.newreward.player.view.BaseTemplate, com.mbridge.msdk.newreward.player.iview.IBaseView
    public void show(ViewGroup viewGroup) {
        super.show(viewGroup);
        ((PlayPresenterHalf) this.presenter).setHalfWH();
    }
}
