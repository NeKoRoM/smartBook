package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7O */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC75147O extends AbstractC8802Sm implements View.OnClickListener {
    public final AbstractC8799Sj A00;
    public final AbstractC8793Sd A01;
    public final AbstractC8741Rn A02;
    public final AbstractC8701R9 A03;
    public final C8705RD A04;

    public ViewOnClickListenerC75147O(C9237Zs c9237Zs) {
        this(c9237Zs, null);
    }

    public ViewOnClickListenerC75147O(C9237Zs c9237Zs, AttributeSet attributeSet) {
        this(c9237Zs, attributeSet, 0);
    }

    public ViewOnClickListenerC75147O(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A03 = new AbstractC8701R9() { // from class: com.facebook.ads.redexgen.X.7U
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8734Rg c8734Rg) {
                this.A00.setVisibility(0);
            }
        };
        this.A01 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.7S
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
                this.A00.A04.setChecked(true);
            }
        };
        this.A02 = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.7R
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                this.A00.A04.setChecked(false);
            }
        };
        this.A00 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.7P
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                this.A00.A04.setChecked(true);
            }
        };
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.A04 = new C8705RD(c9237Zs);
        this.A04.setChecked(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 25.0f), (int) (displayMetrics.density * 25.0f));
        setVisibility(8);
        addView(this.A04, layoutParams);
        setClickable(true);
        setFocusable(true);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A07() {
        super.A07();
        setOnClickListener(this);
        this.A04.setOnClickListener(this);
        if (getVideoView() != null) {
            getVideoView().getEventBus().A03(this.A03, this.A00, this.A01, this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8802Sm
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A02, this.A01, this.A00, this.A03);
        }
        setOnClickListener(null);
        this.A04.setOnClickListener(null);
        super.A08();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            C8822T7 videoView = getVideoView();
            if (videoView == null) {
                return;
            }
            if (videoView.getState() == EnumC8735Rh.A07 || videoView.getState() == EnumC8735Rh.A05 || videoView.getState() == EnumC8735Rh.A06) {
                videoView.A0b(EnumC8684Qs.A04, 11);
            } else if (videoView.getState() == EnumC8735Rh.A0A) {
                videoView.A0e(true, 7);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    public void setPauseAccessibilityLabel(String str) {
        this.A04.setPauseAccessibilityLabel(str);
    }

    public void setPlayAccessibilityLabel(String str) {
        this.A04.setPlayAccessibilityLabel(str);
    }
}
