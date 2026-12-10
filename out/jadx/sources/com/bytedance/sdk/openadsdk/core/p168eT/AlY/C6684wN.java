package com.bytedance.sdk.openadsdk.core.p168eT.AlY;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.core.InterfaceC5871GA;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.core.qsH;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.openadsdk.core.model.UZM;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.AlY.wN */
/* JADX INFO: loaded from: classes7.dex */
public class C6684wN extends C6683tN {
    public C6684wN(Context context, Wwa wwa, boolean z2, YFl yFl, ViewGroup viewGroup) {
        super(context, wwa, z2, yFl, viewGroup);
    }

    /* JADX INFO: renamed from: vc */
    private void m59112vc() {
        qsH qsh = new qsH();
        HashMap map = new HashMap();
        map.put("image_info", this.f66502vc.m56946eT());
        map.put("cache_dir", this.f66502vc.pDU());
        qsh.YFl(map);
        qsh.YFl(this.f66492Sg);
        qsh.YFl(this.AlY);
        qsh.m56600Sg(this.f66491Ne);
        this.YFl.YFl("ad", qsh);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN
    protected int AlY() {
        m59112vc();
        this.YFl.YFl((YoT) this);
        this.YFl.YFl((InterfaceC5871GA) this);
        UZM uzmMo59280UI = this.f66503wN.mo59280UI();
        try {
            if (uzmMo59280UI != null) {
                this.f66501tN = this.YFl.YFl(this.AlY, this.f66491Ne, uzmMo59280UI.m59231wN());
            } else {
                this.f66501tN = this.YFl.YFl(this.AlY, this.f66491Ne, null);
            }
            this.f66502vc.Cfr().mo56570Sg();
            this.f66502vc.Cfr().mo56571tN();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return IronSourceConstants.USING_CACHE_FOR_INIT_EVENT;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN
    /* JADX INFO: renamed from: Sg */
    protected JSONObject mo59111Sg() {
        return this.f66502vc.m56950tN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN
    protected JSONObject YFl() {
        JSONObject jSONObjectM56950tN = this.f66502vc.m56950tN();
        if (jSONObjectM56950tN != null) {
            return jSONObjectM56950tN.optJSONObject("xTemplate");
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN, com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
        int i3 = 6;
        boolean z2 = true;
        if (this.qsH == null || yFl == null) {
            return;
        }
        String strM56472Sg = yFl.m56472Sg();
        strM56472Sg.hashCode();
        switch (strM56472Sg) {
            case "openPrivacy":
                i3 = 7;
                break;
            case "pauseVideo":
            case "videoControl":
                i3 = 4;
                break;
            case "skip":
                break;
            case "convert":
                i3 = 2;
                break;
            case "muteVideo":
                i3 = 5;
                break;
            case "dislike":
                i3 = 3;
                break;
            default:
                i3 = 0;
                break;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.aIu;
        if (weakReference != null) {
            int[] iArrYFl = C6957GS.YFl(weakReference.get());
            if (iArrYFl != null) {
                iArr = iArrYFl;
            }
            int[] iArrM60093tN = C6957GS.m60093tN(this.aIu.get());
            if (iArrM60093tN != null) {
                iArr2 = iArrM60093tN;
            }
        }
        pDU.YFl YFl = new pDU.YFl().AlY(this.YoT).m59464tN(this.f66489GA).m59459Sg(this.pDU).YFl(this.f66488EH).m59461Sg(this.rkt).YFl(this.f66496lG).m59465tN(iArr[0]).AlY(iArr[1]).m59467wN(iArr2[0]).m59466vc(iArr2[1]).YFl(this.wXo);
        if (str.equals("tap") && !this.Wwa) {
            z2 = false;
        }
        this.qsH.YFl(abstractViewOnTouchListenerC5858Sg.NjR(), i3, YFl.YFl(z2).YFl(abstractViewOnTouchListenerC5858Sg.m56535hQ()).m59463Sg(false).YFl());
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN, com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setSoundMute(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN, com.bytedance.sdk.component.adexpress.dynamic.AlY
    public void setTime(CharSequence charSequence, int i3, int i4, boolean z2) {
    }
}
