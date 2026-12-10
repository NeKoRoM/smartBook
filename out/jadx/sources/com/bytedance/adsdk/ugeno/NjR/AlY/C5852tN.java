package com.bytedance.adsdk.ugeno.NjR.AlY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.AlY;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.AlY.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C5852tN extends AbstractViewOnTouchListenerC5858Sg<YFl> {
    private float ECi;
    private int Gmi;
    protected ImageView.ScaleType Gnp;
    protected String YFl;

    /* JADX INFO: renamed from: dU */
    private float f63470dU;

    /* JADX INFO: renamed from: ni */
    protected boolean f63471ni;

    public C5852tN(Context context) {
        super(context);
        this.Gnp = ImageView.ScaleType.FIT_XY;
        this.Gmi = -1;
        this.f63470dU = -1.0f;
        this.ECi = -1.0f;
    }

    /* JADX INFO: renamed from: ZU */
    private void m56494ZU() {
        if (this.f63470dU > 0.0f) {
            AlY.YFl().m56469Sg().YFl(this.NjR, this.YFl, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.1
                @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
                public void YFl(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapYFl = qsH.YFl(((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63523Sg, bitmap, (int) C5852tN.this.f63470dU);
                    if (bitmapYFl != null) {
                        qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((YFl) ((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63561wN).setImageBitmap(bitmapYFl);
                            }
                        });
                    }
                    C5852tN c5852tN = C5852tN.this;
                    if (c5852tN.f63471ni || c5852tN.ECi > 0.0f) {
                        Bitmap bitmapYFl2 = qsH.YFl(((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63523Sg, bitmap, C5852tN.this.ECi > 0.0f ? (int) C5852tN.this.ECi : 10);
                        if (bitmapYFl2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63523Sg.getResources(), bitmapYFl2);
                            qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((YFl) ((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63561wN).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.YFl yFlM56469Sg = AlY.YFl().m56469Sg();
        com.bytedance.adsdk.ugeno.core.qsH qsh = this.NjR;
        String str = this.YFl;
        T t2 = this.f63561wN;
        yFlM56469Sg.YFl(qsh, str, (ImageView) t2, ((YFl) t2).getWidth(), ((YFl) this.f63561wN).getHeight());
        if (this.f63471ni || this.ECi > 0.0f) {
            AlY.YFl().m56469Sg().YFl(this.NjR, this.YFl, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.2
                @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
                public void YFl(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapYFl = qsH.YFl(((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63523Sg, bitmap, C5852tN.this.ECi > 0.0f ? (int) C5852tN.this.ECi : 10);
                    qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapYFl != null) {
                                ((YFl) ((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63561wN).setBackground(new BitmapDrawable(((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63523Sg.getResources(), bitmapYFl));
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m56498tN() {
        if (TextUtils.isEmpty(this.YFl)) {
            return;
        }
        ((YFl) this.f63561wN).setImageDrawable(null);
        if (this.YFl.startsWith("local://")) {
            try {
                ((YFl) this.f63561wN).setImageResource(com.bytedance.adsdk.ugeno.DSW.AlY.YFl(this.f63523Sg, this.YFl.replace("local://", "")));
            } catch (Throwable unused) {
            }
        } else {
            if (!this.YFl.startsWith("@")) {
                m56494ZU();
                return;
            }
            try {
                ((YFl) this.f63561wN).setImageResource(Integer.parseInt(this.YFl.substring(1)));
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    private ImageView.ScaleType m56500vc(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg, com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public void DSW() {
        super.DSW();
        ((YFl) this.f63561wN).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NjR.AlY.tN.3
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((YFl) ((AbstractViewOnTouchListenerC5858Sg) C5852tN.this).f63561wN).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !AbstractC5848a.m56489a(drawable)) {
                    return;
                }
                AbstractC5849b.m56490a(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        m56498tN();
        ((YFl) this.f63561wN).setScaleType(this.Gnp);
        ((YFl) this.f63561wN).setBorderColor(this.f63527VB);
        ((YFl) this.f63561wN).setCornerRadius(this.f63531ZU);
        ((YFl) this.f63561wN).setBorderWidth(this.Cqy);
        int i3 = this.Gmi;
        if (i3 != -1) {
            ((YFl) this.f63561wN).setColorFilter(i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public YFl AlY() {
        YFl yFl = new YFl(this.f63523Sg);
        yFl.YFl(this);
        return yFl;
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.Gnp = m56500vc(str2);
                break;
            case "imageBlur":
                this.f63470dU = C5843tN.YFl(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.f63471ni = C5843tN.YFl(str2, false);
                break;
            case "src":
                this.YFl = str2;
                break;
            case "tintColor":
                this.Gmi = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                break;
            case "imageBgBlur":
                this.ECi = C5843tN.YFl(str2, -1.0f);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg, com.bytedance.adsdk.ugeno.InterfaceC5887tN
    public void qsH() {
        super.qsH();
        Drawable drawable = ((YFl) this.f63561wN).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !AbstractC5848a.m56489a(drawable)) {
            return;
        }
        AbstractC5849b.m56490a(drawable).stop();
    }

    /* JADX INFO: renamed from: wN */
    public void m56502wN(String str) {
        this.YFl = str;
    }
}
