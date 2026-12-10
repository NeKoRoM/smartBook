package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
public final class CompoundButtonCompat {

    /* JADX INFO: renamed from: a */
    private static Field f36219a;

    /* JADX INFO: renamed from: b */
    private static boolean f36220b;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ColorStateList m28658a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static PorterDuff.Mode m28659b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m28660c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28661d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Drawable m28662a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Drawable m28653a(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return Api23Impl.m28662a(compoundButton);
        }
        if (!f36220b) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f36219a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e3);
            }
            f36220b = true;
        }
        Field field = f36219a;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e4) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e4);
                f36219a = null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m28654b(CompoundButton compoundButton) {
        return Api21Impl.m28658a(compoundButton);
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m28655c(CompoundButton compoundButton) {
        return Api21Impl.m28659b(compoundButton);
    }

    /* JADX INFO: renamed from: d */
    public static void m28656d(CompoundButton compoundButton, ColorStateList colorStateList) {
        Api21Impl.m28660c(compoundButton, colorStateList);
    }

    /* JADX INFO: renamed from: e */
    public static void m28657e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        Api21Impl.m28661d(compoundButton, mode);
    }
}
