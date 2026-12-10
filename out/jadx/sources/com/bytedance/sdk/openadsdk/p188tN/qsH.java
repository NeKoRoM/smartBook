package com.bytedance.sdk.openadsdk.p188tN;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class qsH extends ViewGroup implements C6945nc.tN {
    private final C6945nc YFl;

    public qsH(Context context, C6945nc c6945nc) {
        super(context);
        this.YFl = c6945nc;
        c6945nc.YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    private Drawable m60036Sg() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fM60090tN = C6957GS.m60090tN(getContext(), 5.0f);
        gradientDrawable.setCornerRadius(fM60090tN);
        gradientDrawable.setColor(Color.parseColor("#0D000000"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(C6957GS.m60090tN(getContext(), 1.0f), Color.parseColor("#FE2C55"));
        gradientDrawable2.setCornerRadius(fM60090tN);
        gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: Sg */
    private View m60037Sg(FilterWord filterWord) {
        TextView textView = new TextView(getContext());
        textView.setTag(filterWord);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int iM60090tN = C6957GS.m60090tN(getContext(), 8.0f);
        marginLayoutParams.leftMargin = iM60090tN;
        marginLayoutParams.bottomMargin = iM60090tN;
        textView.setTextColor(YFl());
        textView.setText(filterWord.getName());
        textView.setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN);
        textView.setBackground(m60036Sg());
        textView.setSelected(false);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.qsH.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (qsH.this.YFl != null) {
                    if (view.isSelected()) {
                        qsH.this.YFl.YFl(C6945nc.YFl);
                        return;
                    }
                    Object tag = view.getTag();
                    if (tag instanceof FilterWord) {
                        qsH.this.YFl.YFl((FilterWord) tag);
                    }
                }
            }
        });
        textView.setSelected(false);
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    private ColorStateList YFl() {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{Color.rgb(255, 44, 85), -16777216});
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.tN
    public void YFl(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null) {
                if (C6945nc.YFl.equals(filterWord)) {
                    childAt.setSelected(false);
                } else {
                    childAt.setSelected(filterWord.equals(childAt.getTag()));
                }
            }
        }
    }

    public void YFl(List<FilterWord> list) {
        if (list == null) {
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            FilterWord filterWord = list.get(i3);
            if (filterWord != null) {
                addView(m60037Sg(filterWord));
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7;
        int childCount = getChildCount();
        int i8 = i5 - i3;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < childCount) {
            View childAt = getChildAt(i9);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i12 = i9 != 0 ? marginLayoutParams.leftMargin : 0;
            if (measuredWidth + i12 + i10 < i8) {
                i7 = i10 + i12;
            } else {
                i11 += marginLayoutParams.bottomMargin + measuredHeight;
                i7 = 0;
            }
            childAt.layout(i7, marginLayoutParams.topMargin + i11, i7 + measuredWidth, measuredHeight + i11);
            i10 = i7 + measuredWidth + marginLayoutParams.rightMargin;
            i9++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        View.MeasureSpec.getMode(i3);
        View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        View.MeasureSpec.getSize(i4);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < getChildCount()) {
            View childAt = getChildAt(i5);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            measureChild(childAt, i3, i4);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i8 = i5 != 0 ? marginLayoutParams.leftMargin : 0;
            int i9 = (measuredWidth + i8) + i7 < size ? i7 + i8 : 0;
            if (i9 == 0) {
                i6 += measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            i7 = i9 + measuredWidth + marginLayoutParams.rightMargin;
            i5++;
        }
        setMeasuredDimension(size, i6);
    }
}
