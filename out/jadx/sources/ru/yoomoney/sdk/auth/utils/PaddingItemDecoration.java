package ru.yoomoney.sdk.auth.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Px;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.C26106R;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "startPadding", "", "endPadding", "(Landroid/content/Context;II)V", "drawable", "Landroid/graphics/drawable/Drawable;", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "onDraw", "c", "Landroid/graphics/Canvas;", "Separated", "ValueSeparated", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PaddingItemDecoration extends RecyclerView.ItemDecoration {

    @NotNull
    private final Drawable drawable;
    private final int endPadding;
    private final int startPadding;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface Separated {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$ValueSeparated;", "Lru/yoomoney/sdk/auth/utils/PaddingItemDecoration$Separated;", "startPaddingDivider", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface ValueSeparated extends Separated {
        @Px
        int startPaddingDivider();
    }

    public PaddingItemDecoration(@NotNull Context context, int i3, int i4) {
        Intrinsics.m151744j(context, "context");
        this.startPadding = i3;
        this.endPadding = i4;
        Drawable drawableM875b = AppCompatResources.m875b(context, C26106R.drawable.line_divider);
        if (drawableM875b == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.m151743i(drawableM875b, "requireNotNull(AppCompat…R.drawable.line_divider))");
        this.drawable = drawableM875b;
    }

    public /* synthetic */ PaddingItemDecoration(Context context, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.m151744j(outRect, "outRect");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(state, "state");
        outRect.set(0, 0, 0, this.drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NotNull Canvas c3, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(state, "state");
        super.onDraw(c3, parent, state);
        int childCount = parent.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = parent.getChildAt(i3);
            if (childAt != null) {
                RecyclerView.ViewHolder childViewHolder = parent.getChildViewHolder(childAt);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if ((childViewHolder instanceof Separated) && adapter != null && childViewHolder.getAdapterPosition() < adapter.getItemCount() - 1) {
                    ValueSeparated valueSeparated = childViewHolder instanceof ValueSeparated ? (ValueSeparated) childViewHolder : null;
                    int translationY = (int) (childAt.getTranslationY() + 0.5f);
                    this.drawable.setBounds(childAt.getLeft() + (valueSeparated != null ? valueSeparated.startPaddingDivider() : this.startPadding), childAt.getBottom() + translationY, childAt.getRight() - this.endPadding, this.drawable.getIntrinsicHeight() + childAt.getBottom() + translationY);
                    this.drawable.draw(c3);
                }
            }
        }
    }
}
