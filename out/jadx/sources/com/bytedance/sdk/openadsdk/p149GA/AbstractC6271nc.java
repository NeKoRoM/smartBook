package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.nc */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6271nc extends C6824tN {
    protected qsH AlY;

    /* JADX INFO: renamed from: Sg */
    protected AlY f65223Sg;
    protected C6824tN YFl;

    /* JADX INFO: renamed from: tN */
    protected C6839lG f65224tN;

    /* JADX INFO: renamed from: vc */
    protected qsH f65225vc;

    /* JADX INFO: renamed from: wN */
    protected qsH f65226wN;

    public AbstractC6271nc(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        YFl(context);
    }

    protected qsH AlY(Context context) {
        qsH qsh = new qsH(context);
        qsh.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_backup_btn_1"));
        qsh.setGravity(17);
        qsh.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        qsh.setTextColor(-1);
        qsh.setTextSize(2, 14.0f);
        return qsh;
    }

    protected C6839lG DSW(Context context) {
        C6839lG c6839lG = new C6839lG(context);
        c6839lG.setScaleType(ImageView.ScaleType.FIT_XY);
        c6839lG.setBackgroundColor(0);
        return c6839lG;
    }

    /* JADX INFO: renamed from: Sg */
    protected qsH mo57976Sg(Context context) {
        qsH qsh = new qsH(context);
        qsh.setEllipsize(TextUtils.TruncateAt.END);
        qsh.setMaxLines(1);
        qsh.setTextColor(Color.parseColor("#FF999999"));
        qsh.setTextSize(2, 16.0f);
        return qsh;
    }

    protected abstract void YFl(Context context);

    public FrameLayout getTtAdContainer() {
        return this.YFl;
    }

    public TextView getTtFullAdAppName() {
        return this.AlY;
    }

    public TextView getTtFullAdDesc() {
        return this.f65226wN;
    }

    public TextView getTtFullAdDownload() {
        return this.f65225vc;
    }

    public C6839lG getTtFullAdIcon() {
        return this.f65224tN;
    }

    public ImageView getTtFullImg() {
        return this.f65223Sg;
    }

    protected PAGLogoView qsH(Context context) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(520093739);
        return pAGLogoView;
    }

    /* JADX INFO: renamed from: tN */
    protected qsH mo57977tN(Context context) {
        qsH qsh = new qsH(context);
        qsh.setEllipsize(TextUtils.TruncateAt.END);
        qsh.setMaxLines(1);
        qsh.setSingleLine();
        qsh.setTextColor(Color.parseColor("#FF999999"));
        qsh.setTextSize(2, 12.0f);
        return qsh;
    }

    /* JADX INFO: renamed from: vc */
    protected AlY m57978vc(Context context) {
        AlY alY = new AlY(context);
        alY.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return alY;
    }

    /* JADX INFO: renamed from: wN */
    protected C6824tN m57979wN(Context context) {
        return new C6824tN(context);
    }
}
