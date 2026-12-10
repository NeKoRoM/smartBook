package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public final class CheckedTextViewCompat {

    @RequiresApi
    private static class Api21Impl {
        /* JADX INFO: renamed from: a */
        static void m28651a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* JADX INFO: renamed from: b */
        static void m28652b(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m28648a(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    /* JADX INFO: renamed from: b */
    public static void m28649b(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        Api21Impl.m28651a(checkedTextView, colorStateList);
    }

    /* JADX INFO: renamed from: c */
    public static void m28650c(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        Api21Impl.m28652b(checkedTextView, mode);
    }
}
