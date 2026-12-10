package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.C6843tN;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.NjR.tN */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC6474tN extends com.bytedance.sdk.openadsdk.core.p176wN.DSW {
    PAGLogoView AlY;
    com.bytedance.sdk.openadsdk.core.p176wN.qsH DSW;
    C6839lG NjR;

    /* JADX INFO: renamed from: Sg */
    C6824tN f65677Sg;
    com.bytedance.sdk.openadsdk.core.p176wN.AlY YFl;
    C6843tN YoT;

    /* JADX INFO: renamed from: eT */
    com.bytedance.sdk.openadsdk.core.p176wN.qsH f65678eT;

    /* JADX INFO: renamed from: nc */
    com.bytedance.sdk.openadsdk.core.p176wN.qsH f65679nc;
    final DSW qsH;

    /* JADX INFO: renamed from: tN */
    com.bytedance.sdk.openadsdk.core.p176wN.AlY f65680tN;

    /* JADX INFO: renamed from: vc */
    C6839lG f65681vc;

    /* JADX INFO: renamed from: wN */
    com.bytedance.sdk.openadsdk.core.p176wN.qsH f65682wN;

    public AbstractC6474tN(Context context) {
        super(context);
        this.qsH = new DSW(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.p176wN.AlY getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.AlY;
    }

    public abstract com.bytedance.sdk.openadsdk.core.p176wN.qsH getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getBackImage() {
        return this.YFl;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getClickButton() {
        return this.f65682wN;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getContent() {
        return this.f65678eT;
    }

    public C6843tN getDspAdChoice() {
        return this.YoT;
    }

    public C6839lG getHostAppIcon() {
        return this.f65681vc;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getHostAppName() {
        return this.DSW;
    }

    public C6839lG getIconOnlyView() {
        return this.NjR;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getImageView() {
        return this.f65680tN;
    }

    public C6826wN getOverlayLayout() {
        return null;
    }

    public abstract rkt getScoreBar();

    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getTitle() {
        return this.f65679nc;
    }

    public View getTopDisLike() {
        DSW dsw = this.qsH;
        if (dsw != null) {
            return dsw.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getTopSkip() {
        DSW dsw = this.qsH;
        if (dsw != null) {
            return dsw.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public C6824tN getVideoContainer() {
        return this.f65677Sg;
    }
}
