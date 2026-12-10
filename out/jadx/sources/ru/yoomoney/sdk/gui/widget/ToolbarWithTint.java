package ru.yoomoney.sdk.gui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.TextViewCompat;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.TextViewExtensions;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0014R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/ToolbarWithTint;", "Landroidx/appcompat/widget/Toolbar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "color", "", "S", "(Landroid/view/View;I)V", "Landroid/graphics/drawable/Drawable;", "icon", "setNavigationIcon", "(Landroid/graphics/drawable/Drawable;)V", "setActionsColor", "(I)V", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "W", "I", "getTintColor", "()I", "setTintColor", "tintColor", "Lkotlin/Function0;", "a0", "Lkotlin/jvm/functions/Function0;", "getOnIconsColorsRefreshed", "()Lkotlin/jvm/functions/Function0;", "setOnIconsColorsRefreshed", "(Lkotlin/jvm/functions/Function0;)V", "onIconsColorsRefreshed", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ToolbarWithTint extends Toolbar {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private int tintColor;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private Function0 onIconsColorsRefreshed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarWithTint(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        this.tintColor = -1;
        setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: ru.yoomoney.sdk.gui.widget.ToolbarWithTint.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View parent, View child) {
                ActionMenuView actionMenuView = child instanceof ActionMenuView ? (ActionMenuView) child : null;
                if (actionMenuView != null) {
                    actionMenuView.setOnHierarchyChangeListener(this);
                }
                ToolbarWithTint toolbarWithTint = ToolbarWithTint.this;
                toolbarWithTint.setActionsColor(toolbarWithTint.getTintColor());
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View parent, View child) {
            }
        });
    }

    public /* synthetic */ ToolbarWithTint(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: renamed from: S */
    private final void m166373S(View view, int color) {
        if (view instanceof ActionMenuView) {
            ActionMenuView actionMenuView = (ActionMenuView) view;
            int childCount = actionMenuView.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = actionMenuView.getChildAt(i3);
                Intrinsics.m151743i(childAt, "view.getChildAt(j)");
                m166373S(childAt, color);
            }
            return;
        }
        if (view instanceof ActionMenuItemView) {
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
            TextViewCompat.m28767o(actionMenuItemView, R.style.f189962f);
            actionMenuItemView.setTextColor(color);
            TextViewExtensions.m166269b(actionMenuItemView, color);
            return;
        }
        if (view instanceof ImageButton) {
            ImageButton imageButton = (ImageButton) view;
            Drawable drawable = imageButton.getDrawable();
            imageButton.setImageDrawable(drawable != null ? DrawableExtensions.m166259a(drawable, color) : null);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        Intrinsics.m151744j(child, "child");
        m166373S(child, this.tintColor);
        super.addView(child, index, params);
    }

    @Nullable
    public final Function0<Unit> getOnIconsColorsRefreshed() {
        return this.onIconsColorsRefreshed;
    }

    public final int getTintColor() {
        return this.tintColor;
    }

    public final void setActionsColor(int color) {
        this.tintColor = color;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Intrinsics.m151743i(childAt, "getChildAt(i)");
            m166373S(childAt, color);
        }
        Drawable overflowIcon = getOverflowIcon();
        setOverflowIcon(overflowIcon != null ? DrawableExtensions.m166259a(overflowIcon, color) : null);
        Function0 function0 = this.onIconsColorsRefreshed;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable icon) {
        super.setNavigationIcon(icon != null ? DrawableExtensions.m166259a(icon, this.tintColor) : null);
    }

    public final void setOnIconsColorsRefreshed(@Nullable Function0<Unit> function0) {
        this.onIconsColorsRefreshed = function0;
    }

    public final void setTintColor(int i3) {
        this.tintColor = i3;
    }
}
