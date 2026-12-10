package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ly1 extends CheckBox {

    /* JADX INFO: renamed from: a */
    @Nullable
    private Drawable f155273a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Drawable f155274b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly1(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setButtonDrawable((Drawable) null);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        super.setChecked(z2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, this.f155273a);
        stateListDrawable.addState(new int[0], this.f155274b);
        setBackground(stateListDrawable);
    }

    public final void setCheckedIcon(@NotNull Drawable drawable) {
        Intrinsics.m151744j(drawable, "drawable");
        this.f155273a = drawable;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, this.f155273a);
        stateListDrawable.addState(new int[0], this.f155274b);
        setBackground(stateListDrawable);
    }

    public final void setUncheckedIcon(@NotNull Drawable drawable) {
        Intrinsics.m151744j(drawable, "drawable");
        this.f155274b = drawable;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, this.f155273a);
        stateListDrawable.addState(new int[0], this.f155274b);
        setBackground(stateListDrawable);
    }
}
