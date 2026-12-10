package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class WindowCompat {

    /* JADX INFO: loaded from: classes8.dex */
    static class Api16Impl {
        /* JADX INFO: renamed from: a */
        static void m28144a(Window window, boolean z2) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T m28145a(Window window, int i3) {
            return (T) window.requireViewById(i3);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28146a(@NonNull Window window, boolean z2) {
            window.setDecorFitsSystemWindows(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static WindowInsetsControllerCompat m28142a(Window window, View view) {
        return new WindowInsetsControllerCompat(window, view);
    }

    /* JADX INFO: renamed from: b */
    public static void m28143b(Window window, boolean z2) {
        if (Build.VERSION.SDK_INT >= 30) {
            Api30Impl.m28146a(window, z2);
        } else {
            Api16Impl.m28144a(window, z2);
        }
    }
}
