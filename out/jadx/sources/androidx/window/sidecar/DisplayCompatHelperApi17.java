package androidx.window.sidecar;

import android.graphics.Point;
import android.view.Display;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/window/layout/DisplayCompatHelperApi17;", "", "<init>", "()V", "Landroid/view/Display;", C14170v8.h.f104168d, "Landroid/graphics/Point;", "point", "", "a", "(Landroid/view/Display;Landroid/graphics/Point;)V", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class DisplayCompatHelperApi17 {

    /* JADX INFO: renamed from: a */
    public static final DisplayCompatHelperApi17 f48534a = new DisplayCompatHelperApi17();

    private DisplayCompatHelperApi17() {
    }

    /* JADX INFO: renamed from: a */
    public final void m41688a(Display display, Point point) {
        Intrinsics.m151744j(display, "display");
        Intrinsics.m151744j(point, "point");
        display.getRealSize(point);
    }
}
