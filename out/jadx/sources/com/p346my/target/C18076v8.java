package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.v8 */
/* JADX INFO: loaded from: classes.dex */
public class C18076v8 extends AbstractViewOnClickListenerC18044t8 {
    public C18076v8(View view, View view2, InterfaceC18027s8.a aVar, View view3, C17778e9 c17778e9, Context context) {
        super(view, view2, aVar, view3, c17778e9, context);
    }

    /* JADX INFO: renamed from: a */
    private void m118080a(int i3, int i4) {
        this.f129213q.setVisibility(8);
        this.f129214r.setVisibility(8);
        this.f129210n.setVisibility(8);
        this.f129200d.setVisibility(0);
        if (m117971a(i3)) {
            this.f129215s.setVisibility(0);
            C17881ka.m117162a(this.f129215s, i3, i4, Integer.MIN_VALUE);
            this.f129211o.setVisibility(8);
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
    private void m118081a(int i3, int i4, int i5, int i6) {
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
            this.f129202f.mo117925a(true);
            C17881ka.m117178d(this.f129207k, this.f129200d.getTop() - this.f129222z, i5 - this.f129189H);
            return;
        }
        C17995q9 c17995q10 = this.f129205i;
        C17881ka.m117163a(c17995q10, i3, i4, c17995q10.getMeasuredWidth() + i3, i6);
        C17881ka.m117160a(this.f129189H, this.f129205i.getRight() + this.f129189H, C17881ka.m117158a(this.f129206j.getMeasuredHeight(), this.f129215s.getMeasuredHeight()) + this.f129185D, this.f129185D, this.f129206j, this.f129215s);
        View view2 = this.f129192K;
        C17881ka.m117163a(view2, i3, i4, (view2 != null ? view2.getMeasuredWidth() : 0) + i3, i6);
        this.f129200d.layout(this.f129205i.getRight(), i4, i5, i6);
        this.f129210n.layout(0, 0, 0, 0);
        this.f129202f.mo117925a(false);
        if (this.f129199c.getVisibility() == 0) {
            left = (this.f129199c.getLeft() - this.f129222z) + this.f129185D;
        } else {
            left = this.f129216t.getVisibility() == 0 ? this.f129216t.getLeft() - this.f129222z : i5 - this.f129189H;
        }
        C17881ka.m117170b(this.f129207k, this.f129189H, left);
        C17881ka.m117170b(this.f129207k, this.f129189H, left);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX INFO: renamed from: b */
    private void m118082b(int i3, int i4) {
        this.f129200d.setVisibility(0);
        this.f129210n.setVisibility(0);
        this.f129211o.setVisibility(0);
        this.f129215s.setVisibility(8);
        C17881ka.m117162a(this.f129200d, i3 - this.f129184C, i4, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129210n, i3, this.f129200d.getMeasuredHeight(), 1073741824);
        if (((double) this.f129205i.getMeasuredHeight()) * 1.6d > i4) {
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
        C18062ua c18062ua = this.f129216t;
        int i9 = this.f129184C;
        C17881ka.m117162a(c18062ua, i9, i9, 1073741824);
    }

    /* JADX INFO: renamed from: b */
    private void m118083b(int i3, int i4, int i5, int i6) {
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
        C17881ka.m117163a(this.f129205i, i3, i4, i5, i6);
        int measuredHeight = this.f129214r.getMeasuredHeight() + (this.f129222z / 2);
        if (this.f129213q.getVisibility() == 0) {
            measuredHeight += this.f129222z + this.f129213q.getMeasuredHeight();
        }
        int i8 = this.f129222z;
        int i9 = i5 - i3;
        int measuredWidth = i8 + (((i9 - (i8 * 2)) - this.f129213q.getMeasuredWidth()) / 2);
        int i10 = this.f129222z;
        int measuredWidth2 = i10 + (((i9 - (i10 * 2)) - this.f129214r.getMeasuredWidth()) / 2);
        int bottom = this.f129205i.getBottom();
        if (measuredHeight < this.f129212p.getTop() - bottom) {
            int top = bottom + (((this.f129212p.getTop() - bottom) - measuredHeight) / 2);
            C17881ka.m117176c(this.f129213q, top, measuredWidth);
            C17881ka.m117176c(this.f129214r, C17881ka.m117158a(top, this.f129213q.getBottom() + this.f129190I), measuredWidth2);
        } else {
            C17881ka.m117181e(this.f129214r, this.f129212p.getTop() - this.f129222z, measuredWidth2);
            this.f129213q.layout(0, 0, 0, 0);
        }
        if (this.f129213q.getTop() > 0) {
            view2 = this.f129213q;
        } else {
            view2 = this.f129214r.getTop() > 0 ? this.f129214r : this.f129212p;
        }
        int top2 = view2.getTop() - this.f129222z;
        C17881ka.m117176c(this.f129210n, this.f129200d.getTop(), this.f129200d.getLeft());
        C17881ka.m117176c(this.f129211o, top2, i3);
        this.f129202f.mo117925a(((double) (this.f129205i.getBottom() - this.f129211o.getTop())) > ((double) this.f129205i.getMeasuredHeight()) * 0.1d);
        C17836i c17836i = this.f129207k;
        int i11 = this.f129222z;
        C17881ka.m117178d(c17836i, i6 - i11, i5 - i11);
        C17995q9 c17995q9 = this.f129206j;
        int i12 = this.f129222z;
        C17881ka.m117181e(c17995q9, i6 - i12, i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (i5 - i3 < i6 - i4) {
            m118083b(i3, i4, i5, i6);
        } else {
            m118081a(i3, i4, i5, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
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
            C17881ka.m117162a(this.f129205i, i5, i6, Integer.MIN_VALUE);
            C17995q9 c17995q9 = this.f129206j;
            int i9 = this.f129187F;
            C17881ka.m117162a(c17995q9, i9, i9, Integer.MIN_VALUE);
            C17890l2 c17890l2 = this.f129199c;
            int i10 = this.f129184C + (this.f129185D * 2);
            C17881ka.m117162a(c17890l2, i10, i10, 1073741824);
            C18062ua c18062ua = this.f129216t;
            int i11 = this.f129184C;
            C17881ka.m117162a(c18062ua, i11, i11, 1073741824);
            C17836i c17836i = this.f129207k;
            int i12 = this.f129184C + (this.f129185D * 2);
            C17881ka.m117162a(c17836i, i12, i12, 1073741824);
            if (size < size2) {
                m118082b(size, size2);
            } else {
                m118080a(size, size2);
            }
            setMeasuredDimension(size, size2);
        }
        i5 = size;
        i6 = size2;
        C17881ka.m117162a(this.f129205i, i5, i6, Integer.MIN_VALUE);
        C17995q9 c17995q10 = this.f129206j;
        int i13 = this.f129187F;
        C17881ka.m117162a(c17995q10, i13, i13, Integer.MIN_VALUE);
        C17890l2 c17890l3 = this.f129199c;
        int i14 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17890l3, i14, i14, 1073741824);
        C18062ua c18062ua2 = this.f129216t;
        int i15 = this.f129184C;
        C17881ka.m117162a(c18062ua2, i15, i15, 1073741824);
        C17836i c17836i2 = this.f129207k;
        int i16 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17836i2, i16, i16, 1073741824);
        if (size < size2) {
            m118082b(size, size2);
        } else {
            m118080a(size, size2);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.AbstractViewOnClickListenerC18044t8, com.p346my.target.InterfaceC18027s8
    public void setBanner(@NonNull C17720b4 c17720b4) {
        super.setBanner(c17720b4);
        View view = this.f129192K;
        if (view != null) {
            view.setVisibility(8);
        }
        this.f129209m.setVisibility(8);
    }
}
