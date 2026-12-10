package androidx.customview.poolingcontainer;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003R$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000bj\b\u0012\u0004\u0012\u00020\u0004`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/customview/poolingcontainer/PoolingContainerListenerHolder;", "", "<init>", "()V", "Landroidx/customview/poolingcontainer/PoolingContainerListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "(Landroidx/customview/poolingcontainer/PoolingContainerListener;)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "listeners", "customview-poolingcontainer_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
final class PoolingContainerListenerHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList listeners = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m28824a(PoolingContainerListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listeners.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public final void m28825b() {
        for (int iP = CollectionsKt.m151044p(this.listeners); -1 < iP; iP--) {
            ((PoolingContainerListener) this.listeners.get(iP)).mo21569b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m28826c(PoolingContainerListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listeners.remove(listener);
    }
}
