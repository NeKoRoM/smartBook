package com.bytedance.adsdk.ugeno.NjR.YFl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.AlY;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.NjR.p101vc.C5855Sg;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: loaded from: classes.dex */
public class YFl extends C5855Sg {

    /* JADX INFO: renamed from: Af */
    private boolean f63477Af;
    private String ECi;
    private String Gmi;
    private com.bytedance.adsdk.ugeno.DSW.YFl.C28261YFl IXB;
    private int VJb;

    /* JADX INFO: renamed from: dU */
    private String f63478dU;

    /* JADX INFO: renamed from: ni */
    private String f63479ni;

    /* JADX INFO: renamed from: xg */
    private int f63480xg;

    /* JADX INFO: renamed from: yn */
    private boolean f63481yn;

    public YFl(Context context) {
        super(context);
        this.Gmi = "row";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX INFO: renamed from: Sg */
    public void m56507Sg(Drawable drawable) {
        byte b3;
        if (drawable == null) {
            return;
        }
        switch (this.Gmi) {
            case "column_reverse":
                b3 = 2;
                break;
            case "column":
                b3 = 1;
                break;
            case "row_reverse":
                b3 = 0;
                break;
            case "row":
                b3 = 3;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            ((TextView) this.f63561wN).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b3 == 1) {
            ((TextView) this.f63561wN).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b3 != 2) {
            ((TextView) this.f63561wN).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((TextView) this.f63561wN).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m56508tN() {
        if (TextUtils.isEmpty(this.f63479ni)) {
            return;
        }
        ((TextView) this.f63561wN).setCompoundDrawables(null, null, null, null);
        if (!this.f63479ni.startsWith("local://")) {
            AlY.YFl().m56469Sg().YFl(this.NjR, this.f63479ni, new com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl() { // from class: com.bytedance.adsdk.ugeno.NjR.YFl.YFl.1
                @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC28264YFl
                public void YFl(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    qsH.YFl(new Runnable() { // from class: com.bytedance.adsdk.ugeno.NjR.YFl.YFl.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            YFl.this.m56507Sg(new BitmapDrawable(((AbstractViewOnTouchListenerC5858Sg) YFl.this).f63523Sg.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.f63479ni.replace("local://", "");
            Context context = this.f63523Sg;
            m56507Sg(qsH.YFl(context, com.bytedance.adsdk.ugeno.DSW.AlY.YFl(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: GS */
    protected void mo56509GS() {
        super.mo56509GS();
        if (this.f63481yn) {
            ((TextView) this.f63561wN).setTextColor(this.f63480xg);
        }
        if (this.f63477Af) {
            if (this.qjy) {
                YFl(this.IXB);
            } else {
                AlY(this.VJb);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NjR.p101vc.C5855Sg, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
        m56508tN();
    }

    @Override // com.bytedance.adsdk.ugeno.NjR.p101vc.C5855Sg, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.Gmi = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.f63480xg = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                this.f63481yn = true;
                break;
            case "image":
                this.f63479ni = str2;
                break;
            case "highlightImage":
                this.f63478dU = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.DSW.YFl.m56480tN(str2)) {
                    this.qjy = true;
                    this.IXB = com.bytedance.adsdk.ugeno.DSW.YFl.m56479Sg(str2);
                } else {
                    this.VJb = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
                    this.qjy = false;
                }
                this.f63477Af = true;
                break;
            case "highlightBackgroundImage":
                this.ECi = str2;
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: lu */
    protected void mo56510lu() {
        super.mo56510lu();
        if (this.f63481yn) {
            ((TextView) this.f63561wN).setTextColor(((C5855Sg) this).Gnp);
        }
        if (this.f63477Af) {
            if (this.qjy) {
                YFl(this.f63542jz);
            } else {
                AlY(this.f63565zB);
            }
        }
    }
}
