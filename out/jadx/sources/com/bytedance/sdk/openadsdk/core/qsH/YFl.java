package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.UZM;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;

/* JADX INFO: loaded from: classes13.dex */
public abstract class YFl extends C6824tN {
    protected C6947tN AlY;
    protected int DSW;
    protected int NjR;

    /* JADX INFO: renamed from: Sg */
    protected Context f66857Sg;
    private com.bytedance.sdk.openadsdk.AlY.DSW YFl;
    protected String YoT;

    /* JADX INFO: renamed from: eT */
    protected boolean f66858eT;

    /* JADX INFO: renamed from: nc */
    protected boolean f66859nc;
    protected int qsH;

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.sdk.openadsdk.core.model.Wwa f66860tN;

    /* JADX INFO: renamed from: vc */
    protected String f66861vc;

    /* JADX INFO: renamed from: wN */
    protected TTDislikeDialogAbstract f66862wN;

    public YFl(@NonNull Context context) {
        super(context);
        this.f66861vc = "embeded_ad";
        this.f66859nc = true;
        this.f66858eT = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public YFl(@NonNull Context context, String str) {
        super(context);
        this.f66861vc = "embeded_ad";
        this.f66859nc = true;
        this.f66858eT = true;
        this.YoT = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void YFl() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f66862wN;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        C6947tN c6947tN = this.AlY;
        if (c6947tN != null) {
            c6947tN.YFl();
        } else {
            TTDelegateActivity.YFl(this.f66860tN, (String) null);
        }
    }

    protected void YFl(int i3) {
        this.f66858eT = C6707lG.AlY().mo59678tN(String.valueOf(this.NjR));
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(i3);
        if (3 == iMo59637Sg) {
            this.f66859nc = false;
            return;
        }
        int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
        if (1 != iMo59637Sg || !Sco.AlY(iM57470tN)) {
            if (2 == iMo59637Sg) {
                if (Sco.m60134wN(iM57470tN) || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN)) {
                    this.f66859nc = true;
                    return;
                }
                return;
            }
            if (5 != iMo59637Sg) {
                return;
            }
            if (!Sco.AlY(iM57470tN) && !Sco.m60129vc(iM57470tN)) {
                return;
            }
        }
        this.f66859nc = true;
    }

    protected void YFl(View view) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66860tN;
        if (wwa == null || wwa.BPI() == null || view == null) {
            return;
        }
        YFl(view, this.f66860tN.mo59295bZ() == 1 && this.f66859nc);
    }

    protected abstract void YFl(View view, int i3, com.bytedance.sdk.openadsdk.core.model.pDU pdu);

    protected void YFl(View view, boolean z2) {
        C6639Sg c6639Sg;
        if (view == null) {
            return;
        }
        if (z2) {
            Context context = this.f66857Sg;
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66860tN;
            String str = this.f66861vc;
            c6639Sg = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(context, wwa, str, Sco.YFl(str));
        } else {
            Context context2 = this.f66857Sg;
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = this.f66860tN;
            String str2 = this.f66861vc;
            c6639Sg = new C6639Sg(context2, wwa2, str2, Sco.YFl(str2));
        }
        view.setOnTouchListener(c6639Sg);
        view.setOnClickListener(c6639Sg);
        c6639Sg.YFl(new InterfaceC6747Sg() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YFl.1
            @Override // com.bytedance.sdk.openadsdk.core.qsH.InterfaceC6747Sg
            public void YFl(View view2, int i3, com.bytedance.sdk.openadsdk.core.model.pDU pdu) {
                YFl.this.YFl(view2, i3, pdu);
            }
        });
    }

    protected String getDescription() {
        if (TextUtils.isEmpty(this.f66860tN.Hjb())) {
            return !TextUtils.isEmpty(this.f66860tN.mo59302dd()) ? this.f66860tN.mo59302dd() : "";
        }
        return this.f66860tN.Hjb();
    }

    protected String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66860tN;
        if (wwa == null) {
            return "";
        }
        if (wwa.mo59314in() == null || TextUtils.isEmpty(this.f66860tN.mo59314in().m59502Sg())) {
            return !TextUtils.isEmpty(this.f66860tN.mo59371zG()) ? this.f66860tN.mo59371zG() : "";
        }
        return this.f66860tN.mo59314in().m59502Sg();
    }

    public float getRealHeight() {
        return C6957GS.AlY(this.f66857Sg, this.qsH);
    }

    public float getRealWidth() {
        return C6957GS.AlY(this.f66857Sg, this.DSW);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    protected String getTitle() {
        if (this.f66860tN.mo59314in() != null && !TextUtils.isEmpty(this.f66860tN.mo59314in().m59502Sg())) {
            return this.f66860tN.mo59314in().m59502Sg();
        }
        if (TextUtils.isEmpty(this.f66860tN.mo59371zG())) {
            return !TextUtils.isEmpty(this.f66860tN.Hjb()) ? this.f66860tN.Hjb() : "";
        }
        return this.f66860tN.mo59371zG();
    }

    protected C6611vc getVideoView() {
        C6611vc c6611vc;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66860tN;
        if (wwa != null && this.f66857Sg != null) {
            if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(wwa)) {
                try {
                    c6611vc = new C6611vc(this.f66857Sg, this.f66860tN, this.f66861vc, true, false, this.YFl);
                    c6611vc.setVideoCacheUrl(this.YoT);
                    c6611vc.setControllerStatusCallBack(new C6611vc.Sg() { // from class: com.bytedance.sdk.openadsdk.core.qsH.YFl.2
                        @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.Sg
                        public void YFl(boolean z2, long j3, long j4, long j5, boolean z3) {
                        }
                    });
                    c6611vc.setIsAutoPlay(this.f66859nc);
                    c6611vc.setIsQuiet(this.f66858eT);
                } catch (Throwable unused) {
                    c6611vc = null;
                }
            } else {
                c6611vc = null;
            }
            if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.f66860tN) && c6611vc != null && c6611vc.YFl(0L, true, false)) {
                return c6611vc;
            }
        }
        return null;
    }

    public void setDislikeInner(UZM uzm) {
        if (uzm instanceof C6947tN) {
            this.AlY = (C6947tN) uzm;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa;
        if (tTDislikeDialogAbstract != null && (wwa = this.f66860tN) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(wwa.uGS(), this.f66860tN.mo59282UT());
        }
        this.f66862wN = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }
}
