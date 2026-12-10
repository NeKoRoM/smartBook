package ru.yoomoney.sdk.gui.widget;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/WrapTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class WrapTextView extends AppCompatTextView {
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int lineCount;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 || (lineCount = getLayout().getLineCount()) <= 1) {
            return;
        }
        float fC = 0.0f;
        for (int i3 = 0; i3 < lineCount; i3++) {
            fC = RangesKt.m151902c(fC, getLayout().getLineWidth(i3));
        }
        int iD = MathKt.m151831d(fC) + getCompoundPaddingStart() + getCompoundPaddingEnd();
        if (iD < getMeasuredWidth()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iD, Integer.MIN_VALUE), heightMeasureSpec);
        }
    }
}
