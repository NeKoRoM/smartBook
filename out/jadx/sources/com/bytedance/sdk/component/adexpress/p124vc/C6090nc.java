package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.adsdk.p085Sg.AlY;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.C5767vc;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.InterfaceC6199nc;
import com.bytedance.sdk.component.p138wN.qsH;
import com.bytedance.sdk.component.p138wN.rkt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.nc */
/* JADX INFO: loaded from: classes14.dex */
public class C6090nc extends C5767vc {

    /* JADX INFO: renamed from: Sg */
    private String f64514Sg;
    private Map<String, Bitmap> YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.nc$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    private static class YFl implements rkt<Bitmap> {
        private final Map<String, Bitmap> AlY;

        /* JADX INFO: renamed from: Sg */
        private final C5725nc f64517Sg;
        private final WeakReference<C6090nc> YFl;

        /* JADX INFO: renamed from: tN */
        private final String f64518tN;

        public YFl(C6090nc c6090nc, C5725nc c5725nc, String str, Map<String, Bitmap> map) {
            this.YFl = new WeakReference<>(c6090nc);
            this.f64517Sg = c5725nc;
            this.f64518tN = str;
            this.AlY = map;
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(int i3, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.p138wN.rkt
        public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(interfaceC6197eT.mo57732Sg(), this.f64517Sg.YFl(), this.f64517Sg.m56258Sg(), false);
            this.AlY.put(this.f64518tN, bitmapCreateScaledBitmap);
            C6090nc c6090nc = this.YFl.get();
            if (c6090nc != null) {
                c6090nc.YFl(this.f64517Sg.DSW(), bitmapCreateScaledBitmap);
            }
        }
    }

    public C6090nc(Context context) {
        super(context);
        this.YFl = new HashMap();
    }

    public void qsH() {
        if (TextUtils.isEmpty(this.f64514Sg)) {
            return;
        }
        setProgress(0.0f);
        YFl(true);
        setAnimationFromUrl(this.f64514Sg);
        setImageAssetDelegate(new AlY() { // from class: com.bytedance.sdk.component.adexpress.vc.nc.1
            @Override // com.bytedance.adsdk.p085Sg.AlY
            public Bitmap YFl(final C5725nc c5725nc) {
                final String strDSW = c5725nc.DSW();
                String strNjR = c5725nc.NjR();
                String strQsH = c5725nc.qsH();
                if (TextUtils.equals(strDSW, "image_0") && TextUtils.equals(strQsH, "Lark20201123-180048_2.png")) {
                    strQsH = "hand.png";
                }
                Bitmap bitmap = (Bitmap) C6090nc.this.YFl.get(strDSW);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(strNjR) || !TextUtils.isEmpty(strQsH)) {
                    if (!TextUtils.isEmpty(strQsH) && TextUtils.isEmpty(strNjR)) {
                        strNjR = strQsH;
                    } else if (TextUtils.isEmpty(strQsH) || TextUtils.isEmpty(strNjR)) {
                        strNjR = "";
                    } else {
                        strNjR = strNjR + strQsH;
                    }
                }
                if (TextUtils.isEmpty(strNjR)) {
                    return null;
                }
                InterfaceC6199nc interfaceC6199ncYFl = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57050wN().YFl(strNjR).YFl(new qsH() { // from class: com.bytedance.sdk.component.adexpress.vc.nc.1.1
                    @Override // com.bytedance.sdk.component.p138wN.qsH
                    public Bitmap YFl(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, c5725nc.YFl(), c5725nc.m56258Sg(), false);
                        C6090nc.this.YFl.put(strDSW, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                });
                C6090nc c6090nc = C6090nc.this;
                interfaceC6199ncYFl.YFl(new YFl(c6090nc, c5725nc, strDSW, c6090nc.YFl));
                return (Bitmap) C6090nc.this.YFl.get(strDSW);
            }
        });
        YFl();
    }

    public void setAnimationsLoop(boolean z2) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setImageLottieTosPath(String str) {
        this.f64514Sg = str;
    }

    public void setLottieAdDescMaxLength(int i3) {
    }

    public void setLottieAdTitleMaxLength(int i3) {
    }

    public void setLottieAppNameMaxLength(int i3) {
    }
}
