package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.ripple.RippleUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
class IconHelper {
    /* JADX INFO: renamed from: a */
    static void m78327a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.m27199r(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                DrawableCompat.m27196o(drawable, colorStateList);
            } else {
                DrawableCompat.m27196o(drawable, ColorStateList.valueOf(colorStateList.getColorForState(m78329c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                DrawableCompat.m27197p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: b */
    static ImageView.ScaleType m78328b(int i3) {
        if (i3 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i3 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i3 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i3 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i3 != 5) {
            return i3 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    /* JADX INFO: renamed from: c */
    private static int[] m78329c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    static void m78330d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m78329c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = DrawableCompat.m27199r(drawable).mutate();
        DrawableCompat.m27196o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: e */
    static void m78331e(CheckableImageButton checkableImageButton) {
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(RippleUtils.m77374b(checkableImageButton.getContext(), (int) ViewUtils.m77042g(checkableImageButton.getContext(), 4)));
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m78332f(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM27900U = ViewCompat.m27900U(checkableImageButton);
        boolean z2 = onLongClickListener != null;
        boolean z3 = zM27900U || z2;
        checkableImageButton.setFocusable(z3);
        checkableImageButton.setClickable(zM27900U);
        checkableImageButton.setPressable(zM27900U);
        checkableImageButton.setLongClickable(z2);
        ViewCompat.m27873G0(checkableImageButton, z3 ? 1 : 2);
    }

    /* JADX INFO: renamed from: g */
    static void m78333g(CheckableImageButton checkableImageButton, int i3) {
        checkableImageButton.setMinimumWidth(i3);
        checkableImageButton.setMinimumHeight(i3);
    }

    /* JADX INFO: renamed from: h */
    static void m78334h(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m78332f(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: i */
    static void m78335i(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m78332f(checkableImageButton, onLongClickListener);
    }

    /* JADX INFO: renamed from: j */
    static void m78336j(CheckableImageButton checkableImageButton, ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }
}
