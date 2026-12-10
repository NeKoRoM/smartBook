package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.u8 */
/* JADX INFO: loaded from: classes.dex */
public class C18060u8 extends AbstractViewOnClickListenerC18044t8 {

    /* JADX INFO: renamed from: P */
    public final int f129280P;

    public C18060u8(boolean z2, View view, View view2, InterfaceC18027s8.a aVar, View view3, C17778e9 c17778e9, Context context) {
        super(view, view2, aVar, view3, c17778e9, context);
        this.f129280P = z2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m118039a(int i3, int i4) {
        this.f129213q.setVisibility(8);
        this.f129214r.setVisibility(8);
        this.f129210n.setVisibility(8);
        this.f129200d.setVisibility(0);
        this.f129211o.setVisibility(0);
        C17881ka.m117162a(this.f129200d, i3, i4, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129211o, this.f129200d.getMeasuredWidth(), this.f129200d.getMeasuredHeight(), 1073741824);
    }

    /* JADX INFO: renamed from: a */
    public final void m118040a(int i3, int i4, int i5, int i6) {
        View view;
        int i7;
        if (this.f129199c.getVisibility() == 0) {
            view = this.f129199c;
            i7 = this.f129189H - this.f129185D;
        } else {
            view = this.f129216t;
            i7 = this.f129189H;
        }
        C17881ka.m117170b(view, i4 + i7, (i5 - i3) - i7);
        C17881ka.m117181e(this.f129200d, i6, i3);
        C17881ka.m117181e(this.f129192K, this.f129200d.getTop(), 0);
        this.f129210n.layout(0, 0, 0, 0);
        View view2 = this.f129211o;
        View view3 = this.f129192K;
        if (view3 != null) {
            i6 = view3.getBottom();
        }
        C17881ka.m117176c(view2, i6, 0);
        C17881ka.m117178d(this.f129207k, this.f129200d.getTop() - this.f129222z, i5 - this.f129189H);
    }

    /* JADX INFO: renamed from: b */
    public final void m118041b(int i3, int i4) {
        this.f129200d.setVisibility(0);
        this.f129210n.setVisibility(0);
        C17881ka.m117162a(this.f129200d, i3 - this.f129184C, i4, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129210n, i3, this.f129200d.getMeasuredHeight(), 1073741824);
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
        if (this.f129280P != 0) {
            this.f129211o.setVisibility(8);
            return;
        }
        int i5 = this.f129222z;
        int i6 = i5 * 2;
        this.f129212p.measure(View.MeasureSpec.makeMeasureSpec(((i3 - (i5 * 4)) - this.f129207k.getMeasuredWidth()) - this.f129206j.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f129188G, 1073741824));
        int i7 = i3 - i6;
        int i8 = i4 - i6;
        C17881ka.m117162a(this.f129213q, i7, i8, Integer.MIN_VALUE);
        C17881ka.m117162a(this.f129214r, i7, i8, Integer.MIN_VALUE);
        this.f129211o.setVisibility(0);
        C17881ka.m117162a(this.f129211o, i3, i4, 1073741824);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX INFO: renamed from: b */
    public final void m118042b(int i3, int i4, int i5, int i6) {
        View view;
        int i7;
        int bottom;
        if (this.f129199c.getVisibility() == 0) {
            view = this.f129199c;
            i7 = this.f129222z - this.f129185D;
        } else {
            view = this.f129216t;
            i7 = this.f129222z;
        }
        C17881ka.m117170b(view, i4 + i7, (i5 - i3) - i7);
        C17881ka.m117176c(this.f129200d, i4, i3);
        int measuredHeight = (i6 - this.f129206j.getMeasuredHeight()) - this.f129222z;
        Button button = this.f129212p;
        C17881ka.m117163a(button, 0, measuredHeight - button.getMeasuredHeight(), i5, measuredHeight);
        if (this.f129280P == 1) {
            C17881ka.m117163a(this.f129192K, i3, this.f129200d.getBottom(), i5, i6);
        }
        int top = this.f129212p.getTop() - this.f129222z;
        TextView textView = this.f129214r;
        C17881ka.m117163a(textView, 0, top - textView.getMeasuredHeight(), i5, top);
        int top2 = (this.f129214r.getVisibility() == 0 ? this.f129214r.getTop() : top + this.f129214r.getMeasuredHeight()) - this.f129222z;
        TextView textView2 = this.f129213q;
        C17881ka.m117163a(textView2, 0, top2 - textView2.getMeasuredHeight(), i5, top2);
        if (this.f129280P == 0) {
            C17881ka.m117163a(this.f129192K, i3, this.f129200d.getBottom(), i5, this.f129214r.getTop());
            View view2 = this.f129192K;
            if (view2 != null) {
                bottom = view2.getBottom();
            } else {
                bottom = i6;
            }
        } else {
            bottom = i6;
        }
        C17881ka.m117176c(this.f129210n, this.f129200d.getTop(), this.f129200d.getLeft());
        C17881ka.m117176c(this.f129211o, bottom, i3);
        C17836i c17836i = this.f129207k;
        int i8 = this.f129222z;
        C17881ka.m117178d(c17836i, i6 - i8, i5 - i8);
        C17995q9 c17995q9 = this.f129206j;
        int i9 = this.f129189H;
        C17881ka.m117181e(c17995q9, i6 - i9, i9);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (i5 - i3 < i6 - i4) {
            m118042b(i3, i4, i5, i6);
        } else {
            m118040a(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        View view;
        int measuredHeight;
        int i5;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        if (size < size2) {
            m118041b(size, size2);
            int i6 = this.f129280P;
            if (i6 == 1) {
                view = this.f129192K;
                measuredHeight = size2 - this.f129210n.getMeasuredHeight();
                i5 = this.f129222z * 2;
            } else if (i6 == 0) {
                view = this.f129192K;
                measuredHeight = (((size2 - this.f129200d.getMeasuredHeight()) - this.f129213q.getMeasuredHeight()) - this.f129212p.getMeasuredHeight()) - this.f129214r.getMeasuredHeight();
                i5 = this.f129222z * 8;
            }
            C17881ka.m117162a(view, size, measuredHeight - i5, Integer.MIN_VALUE);
        } else {
            m118039a(size, size2);
            C17881ka.m117162a(this.f129192K, size, (size2 - this.f129200d.getMeasuredHeight()) - (this.f129222z * 2), 1073741824);
        }
        C18062ua c18062ua = this.f129216t;
        int i7 = this.f129184C;
        C17881ka.m117162a(c18062ua, i7, i7, 1073741824);
        C17890l2 c17890l2 = this.f129199c;
        int i8 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17890l2, i8, i8, 1073741824);
        C17836i c17836i = this.f129207k;
        int i9 = this.f129184C + (this.f129185D * 2);
        C17881ka.m117162a(c17836i, i9, i9, 1073741824);
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.AbstractViewOnClickListenerC18044t8, com.p346my.target.InterfaceC18027s8
    public void setBanner(@NonNull C17720b4 c17720b4) {
        super.setBanner(c17720b4);
        this.f129202f.mo117925a(true);
        View view = this.f129192K;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
