package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.O5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8511O5 extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public C8511O5(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A03 = new ImageView(c9237Zs);
        this.A02 = new ImageView(c9237Zs);
        A00();
    }

    public C8511O5(C9237Zs c9237Zs, AttributeSet attributeSet) {
        super(c9237Zs, attributeSet);
        this.A03 = new ImageView(c9237Zs, attributeSet);
        this.A02 = new ImageView(c9237Zs, attributeSet);
        A00();
    }

    public C8511O5(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        this.A03 = new ImageView(c9237Zs, attributeSet, i3);
        this.A02 = new ImageView(c9237Zs, attributeSet, i3);
        A00();
    }

    public C8511O5(C9237Zs c9237Zs, AttributeSet attributeSet, int i3, int i4) {
        super(c9237Zs, attributeSet, i3, i4);
        this.A03 = new ImageView(c9237Zs, attributeSet, i3, i4);
        this.A02 = new ImageView(c9237Zs, attributeSet, i3, i4);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC8350LU.A04(this.A03, EnumC8350LU.A0B);
        setId(AbstractC8385M3.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (this.A01 <= 0 || this.A00 <= 0) {
            super.onLayout(z2, i3, i4, i5, i6);
            return;
        }
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        float fMin = Math.min(i7 / this.A01, i8 / this.A00);
        int i9 = (int) (this.A01 * fMin);
        int i10 = (int) (this.A00 * fMin);
        this.A02.layout(i3, i4, i5, i6);
        int blurBorderViewHeight = (i7 / 2) + i3;
        int blurBorderViewWidth = (i8 / 2) + i4;
        this.A03.layout(blurBorderViewHeight - (i9 / 2), blurBorderViewWidth - (i10 / 2), (i9 / 2) + blurBorderViewHeight, blurBorderViewWidth + (i10 / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap2 != null) {
            AbstractC8385M3.A0S(this.A02, new BitmapDrawable(getContext().getResources(), bitmap2));
        } else {
            AbstractC8385M3.A0M(this.A02, 0);
        }
        if (bitmap != null) {
            this.A01 = bitmap.getWidth();
            this.A00 = bitmap.getHeight();
            this.A03.setImageBitmap(Bitmap.createBitmap(bitmap));
            return;
        }
        this.A03.setImageDrawable(null);
    }
}
