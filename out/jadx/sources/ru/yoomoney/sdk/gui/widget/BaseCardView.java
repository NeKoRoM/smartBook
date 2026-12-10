package ru.yoomoney.sdk.gui.widget;

import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/BaseCardView;", "Landroidx/cardview/widget/CardView;", "", "onAttachedToWindow", "()V", "", "l", "I", "horizontalExtraMargin", "m", "verticalExtraMargin", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class BaseCardView extends CardView {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int horizontalExtraMargin;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int verticalExtraMargin;

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.horizontalExtraMargin == 0 && this.verticalExtraMargin == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int i3 = marginLayoutParams.leftMargin;
            int i4 = this.horizontalExtraMargin;
            int i5 = i3 - i4;
            int i6 = marginLayoutParams.rightMargin - i4;
            int i7 = marginLayoutParams.topMargin;
            int i8 = this.verticalExtraMargin;
            marginLayoutParams.setMargins(i5, i7 - i8, i6, marginLayoutParams.bottomMargin - i8);
            this.horizontalExtraMargin = 0;
            this.verticalExtraMargin = 0;
        }
    }
}
