package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00008\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0017\u0010\u0005¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/runtime/AbstractApplier;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/Applier;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "h", "i", "()V", "clear", CampaignEx.JSON_KEY_AD_K, "a", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "stack", "<set-?>", "c", "l", "current", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AbstractApplier<T> implements Applier<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object root;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List stack = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object current;

    public AbstractApplier(Object obj) {
        this.root = obj;
        this.current = obj;
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getCurrent() {
        return this.current;
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo14837c() {
        AbstractC1392a.m15883b(this);
    }

    @Override // androidx.compose.runtime.Applier
    public final void clear() {
        this.stack.clear();
        m14843l(this.root);
        mo14842k();
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo14838d() {
        AbstractC1392a.m15882a(this);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: h */
    public void mo14839h(Object node) {
        this.stack.add(getCurrent());
        m14843l(node);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: i */
    public void mo14840i() {
        if (this.stack.isEmpty()) {
            PreconditionsKt.m15369b("empty stack");
        }
        List list = this.stack;
        m14843l(list.remove(list.size() - 1));
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Object getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: k */
    protected abstract void mo14842k();

    /* JADX INFO: renamed from: l */
    protected void m14843l(Object obj) {
        this.current = obj;
    }
}
