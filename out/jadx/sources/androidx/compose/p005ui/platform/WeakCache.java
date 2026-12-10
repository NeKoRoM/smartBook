package androidx.compose.p005ui.platform;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/ui/platform/WeakCache;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "", "a", "element", "c", "(Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "Landroidx/compose/runtime/collection/MutableVector;", "Ljava/lang/ref/Reference;", "Landroidx/compose/runtime/collection/MutableVector;", "values", "Ljava/lang/ref/ReferenceQueue;", "Ljava/lang/ref/ReferenceQueue;", "referenceQueue", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WeakCache<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector values = new MutableVector(new Reference[16], 0);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReferenceQueue referenceQueue = new ReferenceQueue();

    /* JADX INFO: renamed from: a */
    private final void m21442a() {
        Reference<? extends T> referencePoll;
        do {
            referencePoll = this.referenceQueue.poll();
            if (referencePoll != null) {
                this.values.m16077t(referencePoll);
            }
        } while (referencePoll != null);
    }

    /* JADX INFO: renamed from: b */
    public final Object m21443b() {
        m21442a();
        while (this.values.m16074q()) {
            MutableVector mutableVector = this.values;
            Object obj = ((Reference) mutableVector.m16079v(mutableVector.getSize() - 1)).get();
            if (obj != null) {
                return obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m21444c(Object element) {
        m21442a();
        this.values.m16059b(new WeakReference(element, this.referenceQueue));
    }
}
