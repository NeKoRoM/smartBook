package com.bytedance.adsdk.ugeno.DSW;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.DSW.wN */
/* JADX INFO: loaded from: classes6.dex */
public class C5845wN {

    /* JADX INFO: renamed from: Sg */
    private static boolean f63449Sg;
    private static Field YFl;

    public static Drawable YFl(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return compoundButton.getButtonDrawable();
        }
        if (!f63449Sg) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                YFl = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e3);
            }
            f63449Sg = true;
        }
        Field field = YFl;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e4) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e4);
                YFl = null;
            }
        }
        return null;
    }
}
