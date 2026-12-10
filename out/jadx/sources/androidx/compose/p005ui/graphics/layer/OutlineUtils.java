package androidx.compose.p005ui.graphics.layer;

import android.os.Build;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/OutlineUtils;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Landroid/view/View;)Z", "Ljava/lang/reflect/Method;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/reflect/Method;", "rebuildOutlineMethod", "c", "Z", "hasRetrievedMethod", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class OutlineUtils {

    /* JADX INFO: renamed from: a */
    public static final OutlineUtils f27046a = new OutlineUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Method rebuildOutlineMethod;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean hasRetrievedMethod;

    private OutlineUtils() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18672a(View view) {
        Method declaredMethod;
        if (Build.VERSION.SDK_INT >= 22) {
            view.invalidateOutline();
            return true;
        }
        try {
            synchronized (this) {
                try {
                    if (hasRetrievedMethod) {
                        declaredMethod = rebuildOutlineMethod;
                        Unit unit = Unit.f175455a;
                    } else {
                        hasRetrievedMethod = true;
                        declaredMethod = View.class.getDeclaredMethod("rebuildOutline", null);
                        if (declaredMethod != null) {
                            declaredMethod.setAccessible(true);
                            rebuildOutlineMethod = declaredMethod;
                            Unit unit2 = Unit.f175455a;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (declaredMethod != null) {
                declaredMethod.invoke(view, null);
            }
            return declaredMethod != null;
        } catch (Throwable unused) {
            return false;
        }
    }
}
