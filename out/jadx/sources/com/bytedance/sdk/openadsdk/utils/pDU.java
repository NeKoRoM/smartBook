package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p178lG.YFl.C6855Sg;

/* JADX INFO: loaded from: classes3.dex */
public class pDU {

    /* JADX INFO: loaded from: classes9.dex */
    public interface YFl {
        void YFl();

        void YFl(C6855Sg c6855Sg);
    }

    public static Drawable YFl(byte[] bArr, int i3) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }

    public static void YFl(com.bytedance.sdk.openadsdk.p178lG.YFl yFl, int i3, int i4, YFl yFl2, String str) {
        YFl(yFl, i3, i4, yFl2, str, 0);
    }

    public static void YFl(com.bytedance.sdk.openadsdk.p178lG.YFl yFl, int i3, int i4, final YFl yFl2, String str, int i5) {
        com.bytedance.sdk.component.utils.YoT.YFl("splashLoadAd", " getImageBytes url ".concat(String.valueOf(yFl)));
        C6859tN.YFl().m59797tN().YFl(yFl, new com.bytedance.sdk.openadsdk.p178lG.YFl.YFl.InterfaceC28312YFl() { // from class: com.bytedance.sdk.openadsdk.utils.pDU.1
            @Override // com.bytedance.sdk.openadsdk.p178lG.YFl.YFl.InterfaceC28312YFl
            public void YFl(int i6, String str2, Throwable th) {
                YFl yFl3 = yFl2;
                if (yFl3 != null) {
                    yFl3.YFl();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p178lG.YFl.YFl.InterfaceC28312YFl
            public void YFl(String str2, C6855Sg c6855Sg) {
                YFl yFl3;
                if (c6855Sg.AlY() && (yFl3 = yFl2) != null) {
                    yFl3.YFl(c6855Sg);
                    return;
                }
                YFl yFl4 = yFl2;
                if (yFl4 != null) {
                    yFl4.YFl();
                }
            }
        }, i3, i4, ImageView.ScaleType.CENTER_INSIDE, str, i5, null);
    }
}
