package com.bytedance.adsdk.p097tN;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.p085Sg.AlY;
import com.bytedance.adsdk.p085Sg.C5725nc;
import com.bytedance.adsdk.p085Sg.C5767vc;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class YFl extends AbstractViewOnTouchListenerC5858Sg<C5767vc> {
    private boolean ECi;
    private boolean Gmi;
    private String Gnp;
    private float IXB;
    private float VJb;
    protected ImageView.ScaleType YFl;

    /* JADX INFO: renamed from: dU */
    private boolean f63414dU;

    /* JADX INFO: renamed from: ni */
    private String f63415ni;

    /* JADX INFO: renamed from: xg */
    private HashMap<String, Bitmap> f63416xg;

    /* JADX INFO: renamed from: com.bytedance.adsdk.tN.YFl$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C58301 implements AlY {
        C58301() {
        }

        @Override // com.bytedance.adsdk.p085Sg.AlY
        public Bitmap YFl(final C5725nc c5725nc) {
            final String strYFl;
            if (c5725nc == null) {
                return null;
            }
            String strNjR = c5725nc.NjR();
            String strQsH = c5725nc.qsH();
            if (!TextUtils.isEmpty(strNjR) && TextUtils.isEmpty(strQsH)) {
                strYFl = C5888Sg.YFl(strNjR, ((AbstractViewOnTouchListenerC5858Sg) YFl.this).AlY);
            } else if (!TextUtils.isEmpty(strQsH) && TextUtils.isEmpty(strNjR)) {
                strYFl = C5888Sg.YFl(strQsH, ((AbstractViewOnTouchListenerC5858Sg) YFl.this).AlY);
            } else if (TextUtils.isEmpty(strQsH) || TextUtils.isEmpty(strNjR)) {
                strYFl = null;
            } else {
                strYFl = C5888Sg.YFl(strNjR, ((AbstractViewOnTouchListenerC5858Sg) YFl.this).AlY) + C5888Sg.YFl(strQsH, ((AbstractViewOnTouchListenerC5858Sg) YFl.this).AlY);
            }
            if (TextUtils.isEmpty(strYFl)) {
                return null;
            }
            Bitmap bitmap = (Bitmap) YFl.this.f63416xg.get(strYFl);
            if (bitmap != null) {
                return bitmap;
            }
            com.bytedance.adsdk.ugeno.AlY.YFl().m56469Sg().YFl(((AbstractViewOnTouchListenerC5858Sg) YFl.this).NjR, strYFl, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.tN.YFl.1.1
                @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
                public void YFl(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, c5725nc.YFl(), c5725nc.m56258Sg(), false);
                        YFl.this.f63416xg.put(strYFl, bitmapCreateScaledBitmap);
                        qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.tN.YFl.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((C5767vc) ((AbstractViewOnTouchListenerC5858Sg) YFl.this).f63561wN).YFl(c5725nc.DSW(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return (Bitmap) YFl.this.f63416xg.get(strYFl);
        }
    }

    public YFl(Context context) {
        super(context);
        this.f63415ni = "images";
        this.IXB = 1.0f;
        this.YFl = ImageView.ScaleType.FIT_CENTER;
        this.f63416xg = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: vc */
    private ImageView.ScaleType m56462vc(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    b3 = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b3 = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b3 = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b3 = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b3 = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b3 = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b3 = 6;
                }
                break;
        }
        switch (b3) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    /* JADX INFO: renamed from: wN */
    private String m56464wN(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("local")) {
            return "";
        }
        if (str.contains("shake_phone")) {
            return "lottie_json/shake_phone.json";
        }
        return str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "";
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        ((C5767vc) this.f63561wN).setProgress(this.VJb);
        if (this.IXB <= 0.0f) {
            this.IXB = 1.0f;
        }
        ((C5767vc) this.f63561wN).setSpeed(this.IXB);
        if (this.Gnp.startsWith("local")) {
            ((C5767vc) this.f63561wN).setAnimation(m56464wN(this.Gnp));
            ((C5767vc) this.f63561wN).setImageAssetsFolder(this.f63415ni);
        } else {
            ((C5767vc) this.f63561wN).setAnimationFromUrl(this.Gnp);
        }
        ((C5767vc) this.f63561wN).setImageAssetDelegate(new C58301());
        ((C5767vc) this.f63561wN).setScaleType(this.YFl);
        ((C5767vc) this.f63561wN).YFl(this.f63414dU);
        m56467tN();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public C5767vc AlY() {
        C5767vc c5767vc = new C5767vc(this.f63523Sg);
        c5767vc.YFl(this);
        return c5767vc;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleType":
                this.YFl = m56462vc(str2);
                break;
            case "progress":
                this.VJb = C5843tN.YFl(str2, 0.0f);
                break;
            case "imagePath":
                this.f63415ni = str2;
                break;
            case "autoReverse":
                this.Gmi = C5843tN.YFl(str2, false);
                break;
            case "src":
                this.Gnp = str2;
                break;
            case "loop":
                this.f63414dU = C5843tN.YFl(str2, false);
                break;
            case "speed":
                this.IXB = C5843tN.YFl(str2, 1.0f);
                break;
            case "autoPlay":
                this.ECi = C5843tN.YFl(str2, false);
                break;
        }
    }

    /* JADX INFO: renamed from: tN */
    protected void m56467tN() {
        ((C5767vc) this.f63561wN).YFl();
    }
}
