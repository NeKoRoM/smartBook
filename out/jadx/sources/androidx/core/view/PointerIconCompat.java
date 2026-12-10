package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes10.dex */
public final class PointerIconCompat {

    /* JADX INFO: renamed from: a */
    private final PointerIcon f35963a;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static PointerIcon m27834a(Bitmap bitmap, float f3, float f4) {
            return PointerIcon.create(bitmap, f3, f4);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static PointerIcon m27835b(Context context, int i3) {
            return PointerIcon.getSystemIcon(context, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static PointerIcon m27836c(Resources resources, int i3) {
            return PointerIcon.load(resources, i3);
        }
    }

    private PointerIconCompat(PointerIcon pointerIcon) {
        this.f35963a = pointerIcon;
    }

    /* JADX INFO: renamed from: b */
    public static PointerIconCompat m27832b(Context context, int i3) {
        return Build.VERSION.SDK_INT >= 24 ? new PointerIconCompat(Api24Impl.m27835b(context, i3)) : new PointerIconCompat(null);
    }

    /* JADX INFO: renamed from: a */
    public Object m27833a() {
        return this.f35963a;
    }
}
