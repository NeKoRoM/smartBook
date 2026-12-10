package com.bytedance.sdk.openadsdk.p178lG.YFl;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.qsH;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.openadsdk.NjR.AlY;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class YFl {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.lG.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC28312YFl {
        void YFl(int i3, String str, Throwable th);

        void YFl(String str, C6855Sg c6855Sg);
    }

    private int YFl(InterfaceC6197eT interfaceC6197eT) {
        Object obj;
        Map<String, String> mapAlY = interfaceC6197eT.AlY();
        if (mapAlY == null || (obj = mapAlY.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    protected void YFl(int i3, String str, Throwable th, InterfaceC28312YFl interfaceC28312YFl) {
        if (interfaceC28312YFl != null) {
            interfaceC28312YFl.YFl(i3, str, th);
        }
    }

    protected void YFl(InterfaceC6197eT interfaceC6197eT, InterfaceC28312YFl interfaceC28312YFl) {
        if (interfaceC28312YFl != null) {
            Object objMo57732Sg = interfaceC6197eT.mo57732Sg();
            int iYFl = YFl(interfaceC6197eT);
            if (objMo57732Sg instanceof byte[]) {
                interfaceC28312YFl.YFl(interfaceC6197eT.YFl(), new C6855Sg((byte[]) objMo57732Sg, iYFl));
                return;
            }
            if (objMo57732Sg instanceof Bitmap) {
                interfaceC28312YFl.YFl(interfaceC6197eT.YFl(), new C6855Sg((Bitmap) objMo57732Sg, interfaceC6197eT.mo57733tN() instanceof Bitmap ? (Bitmap) interfaceC6197eT.mo57733tN() : null, iYFl));
            } else {
                interfaceC28312YFl.YFl(0, "not bitmap or gif result!", null);
            }
        }
    }

    public void YFl(com.bytedance.sdk.openadsdk.p178lG.YFl yFl, final InterfaceC28312YFl interfaceC28312YFl, int i3, int i4, ImageView.ScaleType scaleType, String str, final int i5, Wwa wwa) {
        AlY.YFl(yFl.YFl).YFl(yFl.f67160Sg).YFl(i3).mo57736Sg(i4).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57737Sg(str).YFl(Bitmap.Config.RGB_565).YFl(scaleType).YFl(!TextUtils.isEmpty(str)).YFl(new qsH() { // from class: com.bytedance.sdk.openadsdk.lG.YFl.YFl.2
            @Override // com.bytedance.sdk.component.p138wN.qsH
            public Bitmap YFl(Bitmap bitmap) {
                return i5 <= 0 ? bitmap : com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(C6707lG.YFl(), bitmap, i5);
            }
        }).YFl(new C6277Sg(wwa, yFl.YFl, new rkt() { // from class: com.bytedance.sdk.openadsdk.lG.YFl.YFl.1
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i6, String str2, Throwable th) {
                YFl.this.YFl(i6, str2, th, interfaceC28312YFl);
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT interfaceC6197eT) {
                YFl.this.YFl(interfaceC6197eT, interfaceC28312YFl);
            }
        }));
    }
}
