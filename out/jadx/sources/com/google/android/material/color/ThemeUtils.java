package com.google.android.material.color;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class ThemeUtils {
    /* JADX INFO: renamed from: a */
    public static void m75916a(Context context, int i3) {
        Resources.Theme themeM75917b;
        context.getTheme().applyStyle(i3, true);
        if (!(context instanceof Activity) || (themeM75917b = m75917b((Activity) context)) == null) {
            return;
        }
        themeM75917b.applyStyle(i3, true);
    }

    /* JADX INFO: renamed from: b */
    private static Resources.Theme m75917b(Activity activity) {
        View viewPeekDecorView;
        Context context;
        Window window = activity.getWindow();
        if (window == null || (viewPeekDecorView = window.peekDecorView()) == null || (context = viewPeekDecorView.getContext()) == null) {
            return null;
        }
        return context.getTheme();
    }
}
