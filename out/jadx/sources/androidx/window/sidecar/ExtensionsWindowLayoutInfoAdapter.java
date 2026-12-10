package androidx.window.sidecar;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.Bounds;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Landroidx/window/layout/ExtensionsWindowLayoutInfoAdapter;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroidx/window/core/Bounds;", "bounds", "", "c", "(Landroid/app/Activity;Landroidx/window/core/Bounds;)Z", "Landroidx/window/extensions/layout/FoldingFeature;", "oemFeature", "Landroidx/window/layout/FoldingFeature;", "a", "(Landroid/app/Activity;Landroidx/window/extensions/layout/FoldingFeature;)Landroidx/window/layout/FoldingFeature;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "info", "Landroidx/window/layout/WindowLayoutInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/WindowLayoutInfo;", "window_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class ExtensionsWindowLayoutInfoAdapter {

    /* JADX INFO: renamed from: a */
    public static final ExtensionsWindowLayoutInfoAdapter f48545a = new ExtensionsWindowLayoutInfoAdapter();

    private ExtensionsWindowLayoutInfoAdapter() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m41704c(Activity activity, Bounds bounds) {
        Rect rectM41787a = WindowMetricsCalculatorCompat.f48629a.m41794a(activity).m41787a();
        if (bounds.m41653e()) {
            return false;
        }
        if (bounds.m41652d() != rectM41787a.width() && bounds.m41649a() != rectM41787a.height()) {
            return false;
        }
        if (bounds.m41652d() >= rectM41787a.width() || bounds.m41649a() >= rectM41787a.height()) {
            return (bounds.m41652d() == rectM41787a.width() && bounds.m41649a() == rectM41787a.height()) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final FoldingFeature m41705a(Activity activity, FoldingFeature oemFeature) {
        HardwareFoldingFeature.Type typeM41712a;
        FoldingFeature.State state;
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            typeM41712a = HardwareFoldingFeature.Type.INSTANCE.m41712a();
        } else {
            if (type != 2) {
                return null;
            }
            typeM41712a = HardwareFoldingFeature.Type.INSTANCE.m41713b();
        }
        int state2 = oemFeature.getState();
        if (state2 == 1) {
            state = FoldingFeature.State.f48555c;
        } else {
            if (state2 != 2) {
                return null;
            }
            state = FoldingFeature.State.f48556d;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.m151743i(bounds, "oemFeature.bounds");
        if (!m41704c(activity, new Bounds(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.m151743i(bounds2, "oemFeature.bounds");
        return new HardwareFoldingFeature(new Bounds(bounds2), typeM41712a, state);
    }

    /* JADX INFO: renamed from: b */
    public final WindowLayoutInfo m41706b(Activity activity, WindowLayoutInfo info) {
        FoldingFeature foldingFeatureM41705a;
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.m151743i(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                ExtensionsWindowLayoutInfoAdapter extensionsWindowLayoutInfoAdapter = f48545a;
                Intrinsics.m151743i(feature, "feature");
                foldingFeatureM41705a = extensionsWindowLayoutInfoAdapter.m41705a(activity, feature);
            } else {
                foldingFeatureM41705a = null;
            }
            if (foldingFeatureM41705a != null) {
                arrayList.add(foldingFeatureM41705a);
            }
        }
        return new WindowLayoutInfo(arrayList);
    }
}
