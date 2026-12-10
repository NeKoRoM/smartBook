package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.ia */
/* JADX INFO: loaded from: classes13.dex */
public class C17847ia extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final TextView f128283a;

    /* JADX INFO: renamed from: b */
    public final C17888l0 f128284b;

    /* JADX INFO: renamed from: c */
    public final int f128285c;

    /* JADX INFO: renamed from: d */
    public final int f128286d;

    public C17847ia(Context context) {
        super(context);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        TextView textView = new TextView(context);
        this.f128283a = textView;
        C17888l0 c17888l0 = new C17888l0(context);
        this.f128284b = c17888l0;
        c17888l0.setLines(1);
        textView.setTextSize(2, 18.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setTextColor(-1);
        this.f128285c = c17881kaM117180e.m117183b(4);
        this.f128286d = c17881kaM117180e.m117183b(2);
        C17881ka.m117172b(textView, "title_text");
        C17881ka.m117172b(c17888l0, "age_bordering");
        addView(textView);
        addView(c17888l0);
    }

    @NonNull
    public TextView getLeftText() {
        return this.f128283a;
    }

    @NonNull
    public C17888l0 getRightBorderedView() {
        return this.f128284b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredWidth = this.f128283a.getMeasuredWidth();
        int measuredHeight = this.f128283a.getMeasuredHeight();
        int measuredWidth2 = this.f128284b.getMeasuredWidth();
        int measuredHeight2 = this.f128284b.getMeasuredHeight();
        int measuredHeight3 = getMeasuredHeight();
        int i7 = (measuredHeight3 - measuredHeight) / 2;
        int i8 = (measuredHeight3 - measuredHeight2) / 2;
        int i9 = this.f128285c + measuredWidth;
        this.f128283a.layout(0, i7, measuredWidth, measuredHeight + i7);
        this.f128284b.layout(i9, i8, measuredWidth2 + i9, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        this.f128284b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.f128286d * 2), Integer.MIN_VALUE));
        int i5 = size / 2;
        if (this.f128284b.getMeasuredWidth() > i5) {
            this.f128284b.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.f128286d * 2), Integer.MIN_VALUE));
        }
        this.f128283a.measure(View.MeasureSpec.makeMeasureSpec((size - this.f128284b.getMeasuredWidth()) - this.f128285c, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.f128286d * 2), Integer.MIN_VALUE));
        setMeasuredDimension(this.f128283a.getMeasuredWidth() + this.f128284b.getMeasuredWidth() + this.f128285c, Math.max(this.f128283a.getMeasuredHeight(), this.f128284b.getMeasuredHeight()));
    }
}
