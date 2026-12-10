package ru.yoomoney.sdk.kassa.payments.utils;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.g */
/* JADX INFO: loaded from: classes10.dex */
public final class C27872g {
    /* JADX INFO: renamed from: a */
    public static final void m167199a(EditText editText, int i3) {
        Intrinsics.m151744j(editText, "<this>");
        Drawable drawable = ContextCompat.getDrawable(editText.getContext(), R.drawable.f191203j);
        if (drawable != null) {
            DrawableCompat.m27195n(DrawableCompat.m27199r(drawable), i3);
        } else {
            drawable = null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            editText.setTextCursorDrawable(drawable);
            return;
        }
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i4 = declaredField.getInt(declaredField);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            Intrinsics.m151743i(declaredField2, "TextView::class.java\n   …tDeclaredField(\"mEditor\")");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(declaredField);
            Intrinsics.m151743i(obj, "editorField.get(this)");
            Drawable drawable2 = ContextCompat.getDrawable(editText.getContext(), i4);
            if (drawable2 != null) {
                drawable2.setColorFilter(i3, PorterDuff.Mode.SRC_IN);
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawable2, drawable2});
        } catch (Exception unused) {
            Log.d("EditText", "Failed to change cursor color");
        }
    }
}
