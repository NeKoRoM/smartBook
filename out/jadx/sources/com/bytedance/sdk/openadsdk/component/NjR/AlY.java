package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.AlY.C5975Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.C6843tN;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes9.dex */
public class AlY extends AbstractC6474tN {

    /* JADX INFO: renamed from: EH */
    private final com.bytedance.sdk.openadsdk.core.p176wN.qsH f65664EH;

    /* JADX INFO: renamed from: GA */
    private final C6824tN f65665GA;

    /* JADX INFO: renamed from: lG */
    private final C6826wN f65666lG;
    private final rkt pDU;
    private final com.bytedance.sdk.openadsdk.core.p176wN.AlY rkt;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class YFl extends Drawable {
        private final boolean AlY;

        /* JADX INFO: renamed from: wN */
        private static final int f65668wN = Color.parseColor("#b0000000");

        /* JADX INFO: renamed from: vc */
        private static final int f65667vc = Color.parseColor("#40000000");
        private final RectF YFl = new RectF();

        /* JADX INFO: renamed from: Sg */
        private final Paint f65669Sg = new Paint();

        /* JADX INFO: renamed from: tN */
        private final Path f65670tN = new Path();

        public YFl(Context context) {
            this.AlY = C5975Sg.YFl(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.f65670tN, this.f65669Sg);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            super.onBoundsChange(rect);
            this.YFl.set(rect);
            this.f65670tN.reset();
            int iHeight = rect.height() / 2;
            Path path = this.f65670tN;
            RectF rectF = this.YFl;
            if (this.AlY) {
                float f3 = iHeight;
                fArr = new float[]{f3, f3, 0.0f, 0.0f, 0.0f, 0.0f, f3, f3};
            } else {
                float f4 = iHeight;
                fArr = new float[]{0.0f, 0.0f, f4, f4, f4, f4, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f5 = rect.right;
            boolean z2 = this.AlY;
            this.f65669Sg.setShader(new LinearGradient(0.0f, 0.0f, f5, 0.0f, new int[]{z2 ? f65667vc : f65668wN, z2 ? f65668wN : f65667vc}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i3) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public AlY(Context context) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int iM60090tN = C6957GS.m60090tN(context, 8.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 9.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 10.0f);
        int iM60090tN4 = C6957GS.m60090tN(context, 40.0f);
        C6843tN c6843tN = new C6843tN(context);
        this.YoT = c6843tN;
        c6843tN.setPadding(iM60090tN2, 0, iM60090tN2, 0);
        this.YoT.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 32.0f), C6957GS.m60090tN(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, iM60090tN3, iM60090tN3);
        this.YoT.setLayoutParams(layoutParams);
        C6824tN c6824tN = new C6824tN(context);
        this.f65665GA = c6824tN;
        c6824tN.setBackgroundColor(-1);
        c6824tN.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 107.0f));
        layoutParams2.addRule(12);
        c6824tN.setLayoutParams(layoutParams2);
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setOrientation(0);
        c6826wN.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        c6826wN.setLayoutParams(layoutParams3);
        c6824tN.addView(c6826wN);
        C6839lG c6839lG = new C6839lG(context);
        this.f65681vc = c6839lG;
        c6839lG.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iM60090tN4, iM60090tN4);
        layoutParams4.rightMargin = iM60090tN;
        layoutParams4.setMarginEnd(iM60090tN);
        this.f65681vc.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.DSW = qsh;
        qsh.setId(520093761);
        this.DSW.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = this.DSW;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh2.setEllipsize(truncateAt);
        this.DSW.setMaxLines(2);
        this.DSW.setTextColor(Color.parseColor("#161823"));
        this.DSW.setTextSize(30.0f);
        c6826wN.addView(this.f65681vc);
        c6826wN.addView(this.DSW);
        C6824tN c6824tN2 = new C6824tN(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, c6824tN.getId());
        layoutParams5.addRule(10);
        c6824tN2.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        this.YFl = alY;
        alY.setId(520093754);
        this.YFl.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c6824tN2.addView(this.YFl, new FrameLayout.LayoutParams(-1, -1));
        C6824tN c6824tN3 = new C6824tN(context);
        this.f65677Sg = c6824tN3;
        c6824tN3.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        c6824tN2.addView(this.f65677Sg, layoutParams6);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        this.f65680tN = alY2;
        alY2.setId(520093756);
        c6824tN2.addView(this.f65680tN, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65682wN = qsh3;
        qsh3.setId(520093717);
        this.f65682wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, Color.parseColor("#b3000000"), 24));
        this.f65682wN.setEllipsize(truncateAt);
        this.f65682wN.setGravity(17);
        this.f65682wN.setSingleLine(true);
        this.f65682wN.setText(C6133qO.YFl(context, "tt_video_download_apk"));
        this.f65682wN.setTextColor(-1);
        this.f65682wN.setTextSize(1, 16.0f);
        this.f65682wN.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(C6957GS.m60090tN(context, 236.0f), C6957GS.m60090tN(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = C6957GS.m60090tN(context, 32.0f);
        c6824tN2.addView(this.f65682wN, layoutParams7);
        C6826wN c6826wN2 = new C6826wN(context);
        this.f65666lG = c6826wN2;
        c6826wN2.setOrientation(0);
        c6826wN2.setGravity(16);
        c6826wN2.setBackground(new YFl(context));
        c6826wN2.setPadding(C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 8.0f), C6957GS.m60090tN(context, 16.0f), C6957GS.m60090tN(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = C6957GS.m60090tN(context, 90.0f);
        c6826wN2.setLayoutParams(layoutParams8);
        C6839lG c6839lG2 = new C6839lG(context);
        this.rkt = c6839lG2;
        c6826wN2.addView(c6839lG2, new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 36.0f), C6957GS.m60090tN(context, 36.0f)));
        C6826wN c6826wN3 = new C6826wN(context);
        c6826wN3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN2.addView(c6826wN3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65664EH = qsh4;
        qsh4.setTextColor(-1);
        c6826wN3.addView(qsh4, new LinearLayout.LayoutParams(-2, -2));
        rkt rktVar = new rkt(context, true);
        this.pDU = rktVar;
        c6826wN3.addView(rktVar, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.AlY = pAGLogoView;
        pAGLogoView.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams10.gravity = 83;
        c6824tN2.addView(this.AlY, layoutParams10);
        addView(c6824tN2);
        addView(this.YoT);
        addView(c6824tN);
        addView(this.qsH);
        addView(c6826wN2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getAdIconView() {
        return this.rkt;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getAdTitleTextView() {
        return this.f65664EH;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public C6826wN getOverlayLayout() {
        return this.f65666lG;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public rkt getScoreBar() {
        return this.pDU;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public View getUserInfo() {
        return this.f65665GA;
    }
}
