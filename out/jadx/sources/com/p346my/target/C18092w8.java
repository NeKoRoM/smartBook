package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;

/* JADX INFO: renamed from: com.my.target.w8 */
/* JADX INFO: loaded from: classes.dex */
public class C18092w8 extends AbstractViewOnClickListenerC18044t8 {
    public C18092w8(View view, View view2, InterfaceC18027s8.a aVar, View view3, C17778e9 c17778e9, Context context) {
        super(view, view2, aVar, view3, c17778e9, context);
        addView(this.f129197a);
        addView(this.f129203g);
        addView(this.f129204h);
        addView(this.f129208l);
        addView(view2);
    }

    /* JADX INFO: renamed from: a */
    private void m118180a(int i3, int i4) {
        this.f129213q.setVisibility(8);
        this.f129214r.setVisibility(8);
        this.f129210n.setVisibility(8);
        this.f129200d.setVisibility(0);
        if (m117971a(i3)) {
            this.f129215s.setVisibility(0);
            this.f129211o.setVisibility(8);
            C17881ka.m117162a(this.f129215s, i3, i4, Integer.MIN_VALUE);
            View view = this.f129192K;
            int iM117158a = i3 - C17881ka.m117158a(view != null ? view.getMeasuredWidth() : 0, this.f129205i.getMeasuredWidth());
            C17881ka.m117162a(this.f129200d, iM117158a, iM117158a, Integer.MIN_VALUE);
        } else {
            this.f129215s.setVisibility(8);
            this.f129211o.setVisibility(0);
            C17881ka.m117162a(this.f129200d, i3, i4, Integer.MIN_VALUE);
        }
        C17881ka.m117162a(this.f129211o, this.f129200d.getMeasuredWidth(), this.f129200d.getMeasuredHeight(), 1073741824);
    }

    /* JADX INFO: renamed from: a */
    private void m118181a(int i3, int i4, int i5, int i6) {
        View view;
        int i7;
        int left;
        if (this.f129199c.getVisibility() == 0) {
            view = this.f129199c;
            i7 = this.f129189H - this.f129185D;
        } else {
            view = this.f129216t;
            i7 = this.f129189H;
        }
        C17881ka.m117170b(view, i4 + i7, (i5 - i3) - i7);
        if (!m117971a(i5 - i3)) {
            C17995q9 c17995q9 = this.f129206j;
            int i8 = this.f129189H;
            C17881ka.m117176c(c17995q9, i8, i8);
            C17881ka.m117181e(this.f129200d, i6 - i4, i3);
            C17881ka.m117163a(this.f129205i, i3, i4, i5, i6);
            C17881ka.m117163a(this.f129192K, i3, i4, i5, i6);
            this.f129209m.layout(this.f129205i.getLeft(), this.f129205i.getTop(), this.f129205i.getRight(), this.f129205i.getBottom());
            this.f129210n.layout(0, 0, 0, 0);
            C17881ka.m117176c(this.f129211o, this.f129200d.getTop(), this.f129200d.getLeft());
            int top = this.f129200d.getTop();
            int i9 = this.f129222z;
            int i10 = this.f129185D;
            C17881ka.m117178d(this.f129197a, top - (i9 - i10), i5 - (this.f129189H - i10));
            C17881ka.m117178d(this.f129207k, this.f129197a.getTop() - (this.f129222z - this.f129185D), i5 - this.f129189H);
            this.f129202f.mo117925a(true);
            return;
        }
        C17995q9 c17995q10 = this.f129205i;
        C17881ka.m117163a(c17995q10, i3, i4, c17995q10.getMeasuredWidth() + i3, i6);
        View view2 = this.f129192K;
        C17881ka.m117163a(view2, i3, i4, (view2 != null ? view2.getMeasuredWidth() : 0) + i3, i6);
        View view3 = this.f129192K;
        if (view3 == null) {
            view3 = this.f129205i;
        }
        int left2 = view3.getLeft();
        View view4 = this.f129192K;
        if (view4 == null) {
            view4 = this.f129205i;
        }
        int right = view4.getRight();
        View view5 = this.f129192K;
        if (view5 == null) {
            view5 = this.f129205i;
        }
        int bottom = view5.getBottom();
        View view6 = this.f129192K;
        if (view6 == null) {
            view6 = this.f129205i;
        }
        int top2 = view6.getTop();
        int i11 = this.f129189H;
        int iM117158a = C17881ka.m117158a(right, this.f129205i.getRight()) + this.f129189H;
        int iM117158a2 = C17881ka.m117158a(this.f129206j.getMeasuredHeight(), this.f129215s.getMeasuredHeight());
        int i12 = this.f129185D;
        C17881ka.m117160a(i11, iM117158a, iM117158a2 + i12, i12, this.f129206j, this.f129215s);
        this.f129209m.layout(left2, top2, right, bottom);
        this.f129200d.layout(C17881ka.m117158a(right, this.f129205i.getRight()), i4, i5, i6);
        this.f129210n.layout(0, 0, 0, 0);
        int iMax = Math.max(this.f129205i.getRight(), right);
        int i13 = this.f129189H - this.f129185D;
        C17881ka.m117178d(this.f129197a, i6 - i13, iMax - i13);
        this.f129202f.mo117925a(false);
        C17881ka.m117176c(this.f129211o, i6, this.f129200d.getLeft());
        if (this.f129199c.getVisibility() == 0) {
            left = (this.f129199c.getLeft() - this.f129222z) + this.f129185D;
        } else {
            left = this.f129216t.getVisibility() == 0 ? this.f129216t.getLeft() - this.f129222z : i5 - this.f129189H;
        }
        C17881ka.m117170b(this.f129207k, this.f129189H, left);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0089  */
    /* JADX INFO: renamed from: b */
    private void m118182b(int i3, int i4) {
        this.f129200d.setVisibility(0);
        this.f129210n.setVisibility(0);
        this.f129211o.setVisibility(0);
        this.f129215s.setVisibility(8);
        C17881ka.m117162a(this.f129200d, i3 - this.f129184C, i4, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129210n, i3, this.f129200d.getMeasuredHeight(), 1073741824);
        View view = this.f129192K;
        if (((double) C17881ka.m117158a(view != null ? view.getMeasuredHeight() : 0, this.f129205i.getMeasuredHeight())) * 1.6d > i4) {
            this.f129213q.setVisibility(8);
            if (!TextUtils.isEmpty(this.f129214r.getText())) {
                this.f129214r.setVisibility(0);
            }
        } else {
            if (TextUtils.isEmpty(this.f129213q.getText())) {
                this.f129213q.setVisibility(8);
            } else {
                this.f129213q.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.f129214r.getText())) {
                this.f129214r.setVisibility(8);
            } else {
                this.f129214r.setVisibility(0);
            }
        }
        int i5 = this.f129222z;
        int i6 = i5 * 2;
        this.f129212p.measure(View.MeasureSpec.makeMeasureSpec(((i3 - (i5 * 4)) - this.f129207k.getMeasuredWidth()) - this.f129206j.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f129188G, 1073741824));
        int i7 = i3 - i6;
        int i8 = i4 - i6;
        C17881ka.m117162a(this.f129213q, i7, i8, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129214r, i7, i8, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129211o, i3, i4, 1073741824);
    }

    /* JADX INFO: renamed from: b */
    private void m118183b(int i3, int i4, int i5, int i6) {
        View view;
        int i7;
        View view2;
        if (this.f129199c.getVisibility() == 0) {
            view = this.f129199c;
            i7 = this.f129222z - this.f129185D;
        } else {
            view = this.f129216t;
            i7 = this.f129222z;
        }
        C17881ka.m117170b(view, i4 + i7, (i5 - i3) - i7);
        C17881ka.m117176c(this.f129200d, i4, i3);
        Button button = this.f129212p;
        C17881ka.m117163a(button, 0, (i6 - this.f129186E) - button.getMeasuredHeight(), i5, i6 - this.f129186E);
        C17881ka.m117163a(this.f129192K, i3, i4, i5, i6);
        if (this.f129205i.getMeasuredWidth() > 0 && this.f129205i.getMeasuredHeight() > 0) {
            C17881ka.m117163a(this.f129205i, i3, i4, i5, i6);
        }
        View view3 = this.f129192K;
        int left = view3 != null ? view3.getLeft() : 0;
        View view4 = this.f129192K;
        int top = view4 != null ? view4.getTop() : 0;
        View view5 = this.f129192K;
        int iM117158a = C17881ka.m117158a(view5 != null ? view5.getRight() : 0, this.f129205i.getRight());
        View view6 = this.f129192K;
        int iM117158a2 = C17881ka.m117158a(view6 != null ? view6.getBottom() : 0, this.f129205i.getBottom());
        this.f129209m.layout(left, top, iM117158a, iM117158a2);
        int measuredHeight = this.f129214r.getMeasuredHeight() + (this.f129222z / 2);
        if (this.f129213q.getVisibility() == 0) {
            measuredHeight += this.f129222z + this.f129213q.getMeasuredHeight();
        }
        int i8 = this.f129222z;
        int i9 = i5 - i3;
        int measuredWidth = i8 + (((i9 - (i8 * 2)) - this.f129213q.getMeasuredWidth()) / 2);
        int i10 = this.f129222z;
        int measuredWidth2 = i10 + (((i9 - (i10 * 2)) - this.f129214r.getMeasuredWidth()) / 2);
        int iM117158a3 = C17881ka.m117158a(this.f129205i.getBottom(), iM117158a2);
        if (measuredHeight < this.f129212p.getTop() - iM117158a3) {
            int top2 = iM117158a3 + (((this.f129212p.getTop() - iM117158a3) - measuredHeight) / 2);
            C17881ka.m117176c(this.f129213q, top2, measuredWidth);
            C17881ka.m117176c(this.f129214r, C17881ka.m117158a(top2, this.f129213q.getBottom() + this.f129190I), measuredWidth2);
        } else {
            C17881ka.m117181e(this.f129214r, this.f129212p.getTop() - this.f129222z, measuredWidth2);
            this.f129213q.layout(0, 0, 0, 0);
        }
        if (this.f129213q.getTop() > 0) {
            view2 = this.f129213q;
        } else {
            view2 = this.f129214r.getTop() > 0 ? this.f129214r : this.f129212p;
        }
        int top3 = view2.getTop() - this.f129222z;
        C17881ka.m117176c(this.f129210n, this.f129200d.getTop(), this.f129200d.getLeft());
        C17881ka.m117176c(this.f129211o, top3, i3);
        int iMin = Math.min(this.f129211o.getTop(), Math.max(iM117158a2, this.f129205i.getBottom()));
        int i11 = this.f129222z - this.f129185D;
        C17881ka.m117178d(this.f129197a, iMin - i11, i5 - i11);
        this.f129202f.mo117925a(((double) (this.f129205i.getBottom() - this.f129211o.getTop())) > ((double) this.f129205i.getMeasuredHeight()) * 0.1d);
        if (this.f129201e.getVisibility() == 0) {
            i6 = this.f129201e.getTop();
        }
        C17836i c17836i = this.f129207k;
        int i12 = this.f129222z;
        C17881ka.m117178d(c17836i, i6 - i12, i5 - i12);
        C17995q9 c17995q9 = this.f129206j;
        int i13 = this.f129222z;
        C17881ka.m117181e(c17995q9, i6 - i13, i13);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (this.f129201e.getVisibility() == 0) {
            C17881ka.m117181e(this.f129201e, i6 - i4, i3);
        }
        if (i5 - i3 < i6 - i4) {
            m118183b(i3, i4, i5, i6);
        } else {
            m118181a(i3, i4, i5, i6);
        }
        View view = this.f129192K;
        if (view == null) {
            view = this.f129205i;
        }
        int left = view.getLeft();
        View view2 = this.f129192K;
        if (view2 == null) {
            view2 = this.f129205i;
        }
        int top = view2.getTop();
        View view3 = this.f129192K;
        int iM117158a = C17881ka.m117158a(view3 != null ? view3.getRight() : 0, this.f129205i.getRight());
        View view4 = this.f129192K;
        int iM117158a2 = C17881ka.m117158a(view4 != null ? view4.getBottom() : 0, this.f129205i.getBottom());
        if (this.f129208l.getVisibility() == 0) {
            C17881ka.m117163a(this.f129208l, left, top, iM117158a, iM117158a2);
        }
        if (this.f129203g.getVisibility() != 0) {
            return;
        }
        if (this.f129204h.getVisibility() != 0) {
            C17881ka.m117163a(this.f129203g, left, top, iM117158a, iM117158a2);
            return;
        }
        int measuredWidth = left + (((iM117158a - left) - ((this.f129203g.getMeasuredWidth() + this.f129222z) + this.f129204h.getMeasuredWidth())) / 2);
        int measuredHeight = top + (((iM117158a2 - top) - this.f129203g.getMeasuredHeight()) / 2);
        C17881ka.m117176c(this.f129203g, measuredHeight, measuredWidth);
        C17881ka.m117176c(this.f129204h, measuredHeight, this.f129203g.getRight() + this.f129222z);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007a  */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int i8 = this.f129193L;
        if (i8 > 0 && (i7 = this.f129194M) > 0) {
            float f3 = i8;
            float f4 = i7;
            float f5 = f3 / f4;
            float f6 = size;
            float f7 = f6 / f3;
            float f8 = size2;
            if (Math.min(f7, f8 / f4) != f7 || f5 <= 0.0f) {
                i5 = (int) (f8 * f5);
            } else {
                i6 = (int) (f6 / f5);
                i5 = size;
            }
            C17881ka.m117162a(this.f129192K, i5, i6, Integer.MIN_VALUE);
            C17881ka.m117162a(this.f129205i, i5, i6, Integer.MIN_VALUE);
            C17881ka.m117162a(this.f129209m, i5, i6, 1073741824);
            C17995q9 c17995q9 = this.f129206j;
            int i9 = this.f129187F;
            C17881ka.m117162a(c17995q9, i9, i9, Integer.MIN_VALUE);
            C17890l2 c17890l2 = this.f129197a;
            int i10 = this.f129184C + (this.f129185D * 2);
            C17881ka.m117162a(c17890l2, i10, i10, 1073741824);
            C17890l2 c17890l3 = this.f129199c;
            int i11 = this.f129184C + (this.f129185D * 2);
            C17881ka.m117162a(c17890l3, i11, i11, 1073741824);
            C18062ua c18062ua = this.f129216t;
            int i12 = this.f129184C;
            C17881ka.m117162a(c18062ua, i12, i12, 1073741824);
            C17836i c17836i = this.f129207k;
            int i13 = this.f129184C + (this.f129185D * 2);
            C17881ka.m117162a(c17836i, i13, i13, 1073741824);
            if (size < size2) {
                m118182b(size, size2);
            } else {
                m118180a(size, size2);
            }
            if (this.f129203g.getVisibility() == 0) {
                C18053u1 c18053u1 = this.f129203g;
                int i14 = this.f129182A;
                C17881ka.m117162a(c18053u1, i14, i14, 1073741824);
                if (this.f129204h.getVisibility() == 0) {
                    this.f129204h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f129203g.getMeasuredHeight(), 1073741824));
                }
            }
            ProgressBar progressBar = this.f129208l;
            int i15 = this.f129182A;
            C17881ka.m117162a(progressBar, i15, i15, 1073741824);
            C17881ka.m117162a(this.f129201e, size, this.f129183B, 1073741824);
            setMeasuredDimension(size, size2);
        }
        i5 = size;
        i6 = size2;
        C17881ka.m117162a(this.f129192K, i5, i6, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129205i, i5, i6, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129209m, i5, i6, 1073741824);
        C17995q9 c17995q10 = this.f129206j;
        int i16 = this.f129187F;
        C17881ka.m117162a(c17995q10, i16, i16, Integer.MIN_VALUE);
        C17890l2 c17890l4 = this.f129197a;
        int i17 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17890l4, i17, i17, 1073741824);
        C17890l2 c17890l5 = this.f129199c;
        int i18 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17890l5, i18, i18, 1073741824);
        C18062ua c18062ua2 = this.f129216t;
        int i19 = this.f129184C;
        C17881ka.m117162a(c18062ua2, i19, i19, 1073741824);
        C17836i c17836i2 = this.f129207k;
        int i110 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17836i2, i110, i110, 1073741824);
        if (size < size2) {
            m118182b(size, size2);
        } else {
            m118180a(size, size2);
        }
        if (this.f129203g.getVisibility() == 0) {
            C18053u1 c18053u2 = this.f129203g;
            int i111 = this.f129182A;
            C17881ka.m117162a(c18053u2, i111, i111, 1073741824);
            if (this.f129204h.getVisibility() == 0) {
                this.f129204h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f129203g.getMeasuredHeight(), 1073741824));
            }
        }
        ProgressBar progressBar2 = this.f129208l;
        int i112 = this.f129182A;
        C17881ka.m117162a(progressBar2, i112, i112, 1073741824);
        C17881ka.m117162a(this.f129201e, size, this.f129183B, 1073741824);
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.AbstractViewOnClickListenerC18044t8, com.p346my.target.InterfaceC18027s8
    public void setBanner(@NonNull C17720b4 c17720b4) {
        C17890l2 c17890l2;
        String str;
        ImageData image;
        Bitmap bitmap;
        super.setBanner(c17720b4);
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f129201e.setVisibility(0);
        this.f129197a.setVisibility(0);
        this.f129197a.setOnClickListener(this);
        if (videoBanner.isAutoMute()) {
            this.f129197a.m117207a(this.f129218v, false);
            c17890l2 = this.f129197a;
            str = "sound_off";
        } else {
            this.f129197a.m117207a(this.f129217u, false);
            c17890l2 = this.f129197a;
            str = "sound_on";
        }
        c17890l2.setContentDescription(str);
        this.f129203g.setImageBitmap(this.f129219w);
        this.f129196O = 0;
        View view = this.f129192K;
        if (view != null) {
            view.setOnClickListener(this);
        }
        this.f129209m.setOnClickListener(this);
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        ImageData preview = videoBanner.getPreview();
        if (videoData != null) {
            this.f129193L = videoData.getWidth();
            this.f129194M = videoData.getHeight();
        }
        if ((this.f129193L <= 0 || this.f129194M <= 0) && preview != null) {
            this.f129193L = preview.getWidth();
            this.f129194M = preview.getHeight();
        }
        if ((this.f129193L <= 0 || this.f129194M <= 0) && (image = c17720b4.getImage()) != null) {
            this.f129193L = image.getWidth();
            int height = image.getHeight();
            this.f129194M = height;
            if ((this.f129193L <= 0 || height <= 0) && (bitmap = image.getBitmap()) != null) {
                this.f129193L = bitmap.getWidth();
                this.f129194M = bitmap.getHeight();
            }
        }
    }
}
