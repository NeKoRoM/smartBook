package androidx.viewpager.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes14.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* JADX INFO: renamed from: A */
    private int f48080A;

    /* JADX INFO: renamed from: B */
    private boolean f48081B;

    /* JADX INFO: renamed from: C */
    private boolean f48082C;

    /* JADX INFO: renamed from: D */
    private int f48083D;

    /* JADX INFO: renamed from: E */
    private boolean f48084E;

    /* JADX INFO: renamed from: F */
    private float f48085F;

    /* JADX INFO: renamed from: G */
    private float f48086G;

    /* JADX INFO: renamed from: H */
    private int f48087H;

    /* JADX INFO: renamed from: s */
    private int f48088s;

    /* JADX INFO: renamed from: t */
    private int f48089t;

    /* JADX INFO: renamed from: u */
    private int f48090u;

    /* JADX INFO: renamed from: v */
    private int f48091v;

    /* JADX INFO: renamed from: w */
    private int f48092w;

    /* JADX INFO: renamed from: x */
    private int f48093x;

    /* JADX INFO: renamed from: y */
    private final Paint f48094y;

    /* JADX INFO: renamed from: z */
    private final Rect f48095z;

    /* JADX INFO: renamed from: androidx.viewpager.widget.PagerTabStrip$1 */
    class ViewOnClickListenerC34771 implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PagerTabStrip f48096b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = this.f48096b.f48100b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.PagerTabStrip$2 */
    /* JADX INFO: loaded from: classes2.dex */
    class ViewOnClickListenerC34782 implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PagerTabStrip f48097b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = this.f48097b.f48100b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* JADX INFO: renamed from: c */
    void mo41260c(int i3, float f3, boolean z2) {
        Rect rect = this.f48095z;
        int height = getHeight();
        int left = this.f48102d.getLeft() - this.f48093x;
        int right = this.f48102d.getRight() + this.f48093x;
        int i4 = height - this.f48089t;
        rect.set(left, i4, right, height);
        super.mo41260c(i3, f3, z2);
        this.f48080A = (int) (Math.abs(f3 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f48102d.getLeft() - this.f48093x, i4, this.f48102d.getRight() + this.f48093x, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f48081B;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f48092w);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f48088s;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f48102d.getLeft() - this.f48093x;
        int right = this.f48102d.getRight() + this.f48093x;
        int i3 = height - this.f48089t;
        this.f48094y.setColor((this.f48080A << 24) | (this.f48088s & 16777215));
        float f3 = height;
        canvas.drawRect(left, i3, right, f3, this.f48094y);
        if (this.f48081B) {
            this.f48094y.setColor((this.f48088s & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f48083D, getWidth() - getPaddingRight(), f3, this.f48094y);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f48084E) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        if (action == 0) {
            this.f48085F = x2;
            this.f48086G = y2;
            this.f48084E = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x2 - this.f48085F) > this.f48087H || Math.abs(y2 - this.f48086G) > this.f48087H)) {
                this.f48084E = true;
            }
        } else if (x2 < this.f48102d.getLeft() - this.f48093x) {
            ViewPager viewPager = this.f48100b;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x2 > this.f48102d.getRight() + this.f48093x) {
            ViewPager viewPager2 = this.f48100b;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i3) {
        super.setBackgroundColor(i3);
        if (this.f48082C) {
            return;
        }
        this.f48081B = (i3 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f48082C) {
            return;
        }
        this.f48081B = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i3) {
        super.setBackgroundResource(i3);
        if (this.f48082C) {
            return;
        }
        this.f48081B = i3 == 0;
    }

    public void setDrawFullUnderline(boolean z2) {
        this.f48081B = z2;
        this.f48082C = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        int i7 = this.f48090u;
        if (i6 < i7) {
            i6 = i7;
        }
        super.setPadding(i3, i4, i5, i6);
    }

    public void setTabIndicatorColor(@ColorInt int i3) {
        this.f48088s = i3;
        this.f48094y.setColor(i3);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i3) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), i3));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i3) {
        int i4 = this.f48091v;
        if (i3 < i4) {
            i3 = i4;
        }
        super.setTextSpacing(i3);
    }
}
