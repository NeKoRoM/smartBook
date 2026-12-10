package ru.yoomoney.sdk.gui.widgetV2.shopping.card;

import android.view.View;
import android.widget.FrameLayout;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.BaseCardView;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/shopping/card/ShoppingCardBaseMedium;", "Lru/yoomoney/sdk/gui/widget/BaseCardView;", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/widget/FrameLayout;", "getBookmarkLayout", "()Landroid/widget/FrameLayout;", "bookmarkLayout", "", "value", "isBookmarkVisible", "()Z", "setBookmarkVisible", "(Z)V", C13832nb.f102296q, "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class ShoppingCardBaseMedium extends BaseCardView {
    @NotNull
    protected final FrameLayout getBookmarkLayout() {
        View viewFindViewById = findViewById(R.id.f189903j);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.bookmarkLayout)");
        return (FrameLayout) viewFindViewById;
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((double) View.MeasureSpec.getSize(widthMeasureSpec)) * 1.72d), View.MeasureSpec.getMode(widthMeasureSpec)));
    }

    public final void setBookmarkVisible(boolean z2) {
        ViewExtensions.m166278h(getBookmarkLayout(), z2);
    }
}
