package com.facebook.ads.redexgen.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7G */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75087G extends AbstractC8802Sm {
    public final Paint A00;
    public final C9237Zs A01;
    public final C8216JF A02;
    public final AbstractC8799Sj A03;
    public final AbstractC8793Sd A04;
    public final AbstractC8741Rn A05;
    public final C8705RD A06;

    public C75087G(C9237Zs c9237Zs, boolean z2, C8216JF c8216jf) {
        super(c9237Zs);
        this.A04 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.7K
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
                this.A00.A06.setChecked(true);
            }
        };
        this.A05 = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.7I
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                this.A00.A06.setChecked(false);
            }
        };
        this.A03 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.7H
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                this.A00.A06.setChecked(true);
            }
        };
        this.A02 = c8216jf;
        this.A01 = c9237Zs;
        this.A06 = new C8705RD(c9237Zs, z2);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        RelativeLayout.LayoutParams btnLayout = new RelativeLayout.LayoutParams((int) (((double) displayMetrics.density) * 23.76d), (int) (((double) displayMetrics.density) * 23.76d));
        btnLayout.addRule(13);
        this.A06.setLayoutParams(btnLayout);
        this.A06.setChecked(true);
        this.A06.setClickable(false);
        this.A00 = new Paint();
        this.A00.setStyle(Paint.Style.FILL);
        if (z2) {
            this.A00.setColor(-1728053248);
        } else {
            this.A00.setColor(-1);
            this.A00.setAlpha(204);
        }
        AbstractC8385M3.A0M(this, 0);
        addView(this.A06);
        setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) displayMetrics.density) * 72.0d), (int) (((double) displayMetrics.density) * 72.0d));
        layoutParams.addRule(13);
        setLayoutParams(layoutParams);
        AbstractC8385M3.A0G(1004, this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A07() {
        super.A07();
        if (getVideoView() != null) {
            getVideoView().getEventBus().A03(this.A04, this.A05, this.A03);
        }
        View.OnClickListener clickListener = new ViewOnClickListenerC8702RA(this);
        setOnClickListener(clickListener);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A08() {
        setOnClickListener(null);
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A03, this.A05, this.A04);
        }
        super.A08();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = getHeight();
        int width2 = getPaddingTop();
        int i3 = height - width2;
        int width3 = getPaddingBottom();
        int height2 = i3 - width3;
        int width4 = Math.min(width, height2);
        int centerY = width4 / 2;
        int height3 = width4 / 2;
        int width5 = getPaddingLeft();
        float f3 = width5 + centerY;
        int width6 = getPaddingTop();
        canvas.drawCircle(f3, width6 + height3, centerY, this.A00);
        super.onDraw(canvas);
    }
}
