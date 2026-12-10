package androidx.appcompat.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"RestrictedAPI"})
public final class AppCompatResources {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m874a(Context context, int i3) {
        return ContextCompat.getColorStateList(context, i3);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m875b(Context context, int i3) {
        return ResourceManagerInternal.m1682h().m1691j(context, i3);
    }
}
