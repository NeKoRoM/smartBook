package androidx.customview.poolingcontainer;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.ViewKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\u0003*\u00020\t¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r\"(\u0010\u0016\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0010*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Landroid/view/View;", "Landroidx/customview/poolingcontainer/PoolingContainerListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "(Landroid/view/View;Landroidx/customview/poolingcontainer/PoolingContainerListener;)V", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "c", "(Landroid/view/ViewGroup;)V", "", "I", "PoolingContainerListenerHolderTag", "IsPoolingContainerTag", "", "value", "e", "(Landroid/view/View;)Z", "h", "(Landroid/view/View;Z)V", "isPoolingContainer", "f", "isWithinPoolingContainer", "Landroidx/customview/poolingcontainer/PoolingContainerListenerHolder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)Landroidx/customview/poolingcontainer/PoolingContainerListenerHolder;", "poolingContainerListenerHolder", "customview-poolingcontainer_release"}, m150672k = 2, m150673mv = {1, 6, 0}, m150675xi = 48)
@JvmName
public final class PoolingContainer {

    /* JADX INFO: renamed from: a */
    private static final int f36306a = R.id.f36310b;

    /* JADX INFO: renamed from: b */
    private static final int f36307b = R.id.f36309a;

    /* JADX INFO: renamed from: a */
    public static final void m28816a(View view, PoolingContainerListener listener) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(listener, "listener");
        m28819d(view).m28824a(listener);
    }

    /* JADX INFO: renamed from: b */
    public static final void m28817b(View view) {
        Intrinsics.m151744j(view, "<this>");
        Iterator f182958a = ViewKt.m28104a(view).getF180295a();
        while (f182958a.hasNext()) {
            m28819d((View) f182958a.next()).m28825b();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m28818c(ViewGroup viewGroup) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Iterator f182958a = ViewGroupKt.m28099b(viewGroup).getF180295a();
        while (f182958a.hasNext()) {
            m28819d((View) f182958a.next()).m28825b();
        }
    }

    /* JADX INFO: renamed from: d */
    private static final PoolingContainerListenerHolder m28819d(View view) {
        int i3 = f36306a;
        PoolingContainerListenerHolder poolingContainerListenerHolder = (PoolingContainerListenerHolder) view.getTag(i3);
        if (poolingContainerListenerHolder != null) {
            return poolingContainerListenerHolder;
        }
        PoolingContainerListenerHolder poolingContainerListenerHolder2 = new PoolingContainerListenerHolder();
        view.setTag(i3, poolingContainerListenerHolder2);
        return poolingContainerListenerHolder2;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m28820e(View view) {
        Intrinsics.m151744j(view, "<this>");
        Object tag = view.getTag(f36307b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m28821f(View view) {
        Intrinsics.m151744j(view, "<this>");
        for (Object obj : ViewKt.m28105b(view)) {
            if ((obj instanceof View) && m28820e((View) obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final void m28822g(View view, PoolingContainerListener listener) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(listener, "listener");
        m28819d(view).m28826c(listener);
    }

    /* JADX INFO: renamed from: h */
    public static final void m28823h(View view, boolean z2) {
        Intrinsics.m151744j(view, "<this>");
        view.setTag(f36307b, Boolean.valueOf(z2));
    }
}
