package androidx.p507navigation;

import android.app.Activity;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, m150671d2 = {"Landroidx/navigation/Navigation;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "Landroidx/navigation/NavController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;I)Landroidx/navigation/NavController;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "c", "(Landroid/view/View;)Landroidx/navigation/NavController;", "controller", "", "f", "(Landroid/view/View;Landroidx/navigation/NavController;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Navigation {

    /* JADX INFO: renamed from: a */
    public static final Navigation f45938a = new Navigation();

    private Navigation() {
    }

    /* JADX INFO: renamed from: b */
    public static final NavController m38971b(Activity activity, int viewId) {
        Intrinsics.m151744j(activity, "activity");
        View viewM26348h = ActivityCompat.m26348h(activity, viewId);
        Intrinsics.m151743i(viewM26348h, "requireViewById<View>(activity, viewId)");
        NavController navControllerM38973d = f45938a.m38973d(viewM26348h);
        if (navControllerM38973d != null) {
            return navControllerM38973d;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    /* JADX INFO: renamed from: c */
    public static final NavController m38972c(View view) {
        Intrinsics.m151744j(view, "view");
        NavController navControllerM38973d = f45938a.m38973d(view);
        if (navControllerM38973d != null) {
            return navControllerM38973d;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    /* JADX INFO: renamed from: d */
    private final NavController m38973d(View view) {
        return (NavController) SequencesKt.m157819v(SequencesKt.m157798F(SequencesKt.m157785i(view, new Function1<View, View>() { // from class: androidx.navigation.Navigation$findViewNavController$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final android.view.View invoke(android.view.View it) {
                Intrinsics.m151744j(it, "it");
                Object parent = it.getParent();
                if (parent instanceof android.view.View) {
                    return (android.view.View) parent;
                }
                return null;
            }
        }), new Function1<View, NavController>() { // from class: androidx.navigation.Navigation$findViewNavController$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NavController invoke(View it) {
                Intrinsics.m151744j(it, "it");
                return Navigation.f45938a.m38974e(it);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final NavController m38974e(View view) {
        Object tag = view.getTag(R.id.f45958a);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m38975f(View view, NavController controller) {
        Intrinsics.m151744j(view, "view");
        view.setTag(R.id.f45958a, controller);
    }
}
