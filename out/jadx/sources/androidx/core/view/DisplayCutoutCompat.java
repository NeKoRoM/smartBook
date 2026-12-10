package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class DisplayCutoutCompat {

    /* JADX INFO: renamed from: a */
    private final DisplayCutout f35936a;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static DisplayCutout m27738a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static List<Rect> m27739b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m27740c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static int m27741d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static int m27742e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static int m27743f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static DisplayCutout m27744a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static DisplayCutout m27745a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Insets m27746b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    private DisplayCutoutCompat(DisplayCutout displayCutout) {
        this.f35936a = displayCutout;
    }

    /* JADX INFO: renamed from: f */
    static DisplayCutoutCompat m27732f(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new DisplayCutoutCompat(displayCutout);
    }

    /* JADX INFO: renamed from: a */
    public int m27733a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27740c(this.f35936a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m27734b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27741d(this.f35936a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m27735c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27742e(this.f35936a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m27736d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m27743f(this.f35936a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public androidx.core.graphics.Insets m27737e() {
        return Build.VERSION.SDK_INT >= 30 ? androidx.core.graphics.Insets.m27093d(Api30Impl.m27746b(this.f35936a)) : androidx.core.graphics.Insets.f35483e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DisplayCutoutCompat.class != obj.getClass()) {
            return false;
        }
        return ObjectsCompat.m27654a(this.f35936a, ((DisplayCutoutCompat) obj).f35936a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f35936a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f35936a + "}";
    }
}
