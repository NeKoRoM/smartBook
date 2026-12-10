package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.os.Build;
import android.view.Surface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/SurfaceUtils;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/reflect/Method;", "Landroid/view/Surface;", "surface", "Landroid/graphics/Canvas;", "c", "(Landroid/view/Surface;)Landroid/graphics/Canvas;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "()Z", "Ljava/lang/reflect/Method;", "lockHardwareCanvasMethod", "Z", "hasRetrievedMethod", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SurfaceUtils {

    /* JADX INFO: renamed from: a */
    public static final SurfaceUtils f27054a = new SurfaceUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Method lockHardwareCanvasMethod;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean hasRetrievedMethod;

    private SurfaceUtils() {
    }

    /* JADX INFO: renamed from: c */
    private final Canvas m18681c(Surface surface) throws IllegalAccessException, InvocationTargetException {
        Method methodM18682d = m18682d();
        if (methodM18682d == null) {
            return surface.lockCanvas(null);
        }
        Object objInvoke = methodM18682d.invoke(surface, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type android.graphics.Canvas");
        return (Canvas) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    private final Method m18682d() {
        Method method;
        synchronized (this) {
            method = null;
            try {
                Method method2 = lockHardwareCanvasMethod;
                if (hasRetrievedMethod) {
                    method = method2;
                } else {
                    hasRetrievedMethod = true;
                    Method declaredMethod = Surface.class.getDeclaredMethod("lockHardwareCanvas", null);
                    declaredMethod.setAccessible(true);
                    lockHardwareCanvasMethod = declaredMethod;
                    method = declaredMethod;
                }
            } catch (Throwable unused) {
                lockHardwareCanvasMethod = null;
            }
        }
        return method;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18683a() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            return true;
        }
        return i3 == 22 && m18682d() != null;
    }

    /* JADX INFO: renamed from: b */
    public final Canvas m18684b(Surface surface) {
        return Build.VERSION.SDK_INT >= 23 ? SurfaceVerificationHelper.f27057a.m18685a(surface) : m18681c(surface);
    }
}
