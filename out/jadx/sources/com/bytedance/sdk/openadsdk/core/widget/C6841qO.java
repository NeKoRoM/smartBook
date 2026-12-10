package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.p149GA.C6267EH;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.qO */
/* JADX INFO: loaded from: classes6.dex */
public class C6841qO {
    private com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl AlY;
    private C5500Sg DSW;

    /* JADX INFO: renamed from: Sg */
    private TextView f67134Sg;
    private View YFl;
    private ViewGroup qsH;

    /* JADX INFO: renamed from: tN */
    private Context f67135tN;

    /* JADX INFO: renamed from: vc */
    private boolean f67136vc = false;

    /* JADX INFO: renamed from: wN */
    private Sg f67137wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.qO$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    public interface Sg {
        /* JADX INFO: renamed from: eT */
        void mo58756eT();

        /* JADX INFO: renamed from: nc */
        boolean mo58757nc();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.qO$YFl */
    /* JADX INFO: loaded from: classes9.dex */
    public enum YFl {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    private void AlY() {
        View view = this.YFl;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m59784Sg() {
        this.DSW = null;
    }

    private ViewGroup.LayoutParams YFl(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    private void YFl(Context context, View view, boolean z2) {
        ViewGroup.LayoutParams layoutParamsYFl;
        if (context == null || view == null || this.YFl != null || (layoutParamsYFl = YFl(this.qsH)) == null) {
            return;
        }
        C6267EH c6267eh = new C6267EH(context);
        this.YFl = c6267eh;
        c6267eh.setLayoutParams(layoutParamsYFl);
        this.qsH.addView(this.YFl);
        this.f67134Sg = (TextView) this.YFl.findViewById(C6956GA.f67478hf);
        View viewFindViewById = this.YFl.findViewById(C6956GA.Xrd);
        if (z2) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.qO.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C6841qO.this.m59785tN();
                    if (C6841qO.this.AlY != null) {
                        C6841qO.this.AlY.YFl(YFl.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    private void YFl(C5500Sg c5500Sg, boolean z2) {
        View view;
        String str;
        View view2;
        if (c5500Sg == null || (view = this.YFl) == null || this.f67135tN == null || view.getVisibility() == 0) {
            return;
        }
        Sg sg = this.f67137wN;
        if (sg != null) {
            sg.mo58756eT();
        }
        double dCeil = Math.ceil((c5500Sg.m55716K() * 1.0d) / 1048576.0d);
        if (z2) {
            str = String.format(C6133qO.YFl(this.f67135tN, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(dCeil).floatValue()));
        } else {
            str = C6133qO.YFl(this.f67135tN, "tt_video_without_wifi_tips") + C6133qO.YFl(this.f67135tN, "tt_video_bytesize");
        }
        C6957GS.YFl(this.YFl, 0);
        C6957GS.YFl(this.f67134Sg, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!C6957GS.AlY(this.YFl) || (view2 = this.YFl) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }

    private boolean YFl(int i3) {
        Sg sg;
        if (YFl() || this.f67136vc) {
            return true;
        }
        if (this.AlY != null && (sg = this.f67137wN) != null) {
            if (sg.mo58757nc()) {
                this.AlY.mo55658wN(null, null);
            }
            this.AlY.YFl(YFl.PAUSE_VIDEO, (String) null);
        }
        YFl(this.DSW, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m59785tN() {
        if (this.f67135tN == null) {
            return;
        }
        AlY();
    }

    public void YFl(Context context, ViewGroup viewGroup) {
        if (context == null || !(viewGroup instanceof ViewGroup)) {
            return;
        }
        this.qsH = viewGroup;
        this.f67135tN = C6707lG.YFl().getApplicationContext();
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl yFl, Sg sg) {
        this.f67137wN = sg;
        this.AlY = yFl;
    }

    public void YFl(boolean z2) {
        if (z2) {
            m59784Sg();
        }
        AlY();
    }

    public boolean YFl() {
        View view = this.YFl;
        return view != null && view.getVisibility() == 0;
    }

    public boolean YFl(int i3, C5500Sg c5500Sg, boolean z2) {
        Context context = this.f67135tN;
        if (context == null || c5500Sg == null) {
            return true;
        }
        YFl(context, this.qsH, z2);
        this.DSW = c5500Sg;
        if (i3 == 1 || i3 == 2) {
            return YFl(i3);
        }
        return true;
    }
}
