package ru.yoomoney.sdk.gui.widget;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\bH\u0014R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\r\u0010\u000eR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/TopBarDefault;", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$AttachedBehavior;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "isElevated", "setElevated", "(Z)V", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "toolbar", "Lru/yoomoney/sdk/gui/widget/ToolbarWithTint;", "getToolbar", "()Lru/yoomoney/sdk/gui/widget/ToolbarWithTint;", "getBehavior", "Lru/yoomoney/sdk/gui/widget/TopBarBehavior;", "onCreateDrawableState", "", "extraSpace", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class TopBarDefault extends AppBarLayout implements CoordinatorLayout.AttachedBehavior {
    private boolean isElevated;

    @NotNull
    private final ToolbarWithTint toolbar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopBarDefault(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TopBarDefault(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190031N1, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…_AppBar, defStyleAttr, 0)");
        TypedValue typedValue = new TypedValue();
        AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, (context.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : 0) + (getFitsSystemWindows() ? GuiContextExtensions.m166264d(context) : 0));
        layoutParams.m74830g(16);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.f190041P1, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f190046Q1);
        ToolbarWithTint toolbarWithTint = new ToolbarWithTint(context, null, 2, 0 == true ? 1 : 0);
        toolbarWithTint.setId(R.id.f189908l0);
        toolbarWithTint.setTintColor(color);
        toolbarWithTint.setBackground(drawable);
        toolbarWithTint.setNavigationContentDescription(context.getString(R.string.f189956f));
        this.toolbar = toolbarWithTint;
        if (new ContextThemeWrapper(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f190036O1, 0)).getTheme().resolveAttribute(R.attr.f189783a, typedValue, true)) {
            toolbarWithTint.m1882N(context, typedValue.data);
        }
        addView(toolbarWithTint, layoutParams);
        setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f190051R1, 0)));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ TopBarDefault(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189789g : i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setElevated(boolean z2) {
        this.isElevated = z2;
        refreshDrawableState();
    }

    @Override // com.google.android.material.appbar.AppBarLayout, androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NotNull
    public TopBarBehavior getBehavior() {
        return new TopBarBehavior(new Function1<Boolean, Unit>() { // from class: ru.yoomoney.sdk.gui.widget.TopBarDefault.getBehavior.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m166376b(boolean z2) {
                TopBarDefault.this.setElevated(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m166376b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        });
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.toolbar.getTitle();
    }

    @NotNull
    public final ToolbarWithTint getToolbar() {
        return this.toolbar;
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.ViewGroup, android.view.View
    @NotNull
    protected int[] onCreateDrawableState(int extraSpace) {
        int[] iArrMergeDrawableStates = View.mergeDrawableStates(super.onCreateDrawableState(extraSpace + 1), new int[]{this.isElevated ? R.attr.f189775G : -R.attr.f189775G});
        Intrinsics.m151743i(iArrMergeDrawableStates, "mergeDrawableStates(supe…aState.size), extraState)");
        return iArrMergeDrawableStates;
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.toolbar.setTitle(charSequence);
    }
}
