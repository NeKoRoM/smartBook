package androidx.compose.foundation.lazy.layout;

import androidx.compose.p005ui.layout.PinnableContainer;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR/\u0010%\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b#\u0010$R/\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\"\u001a\u0004\b!\u0010&\"\u0004\b'\u0010(R(\u0010,\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010&\"\u0004\b+\u0010(¨\u0006-"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem;", "Landroidx/compose/ui/layout/PinnableContainer;", "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList$PinnedItem;", "", C14170v8.h.f104159W, "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "pinnedItemList", "<init>", "(Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;)V", "a", "()Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "", "release", "()V", "f", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "", "<set-?>", "c", "Landroidx/compose/runtime/MutableIntState;", "getIndex", "()I", "g", "(I)V", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", "pinsCount", "e", "Landroidx/compose/runtime/MutableState;", "h", "(Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;)V", "parentHandle", "()Landroidx/compose/ui/layout/PinnableContainer;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/layout/PinnableContainer;)V", "_parentPinnableContainer", "value", "i", "parentPinnableContainer", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class LazyLayoutPinnableItem implements PinnableContainer, PinnableContainer.PinnedHandle, LazyLayoutPinnedItemList.PinnedItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList pinnedItemList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableIntState index = SnapshotIntStateKt.m15798a(-1);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableIntState pinsCount = SnapshotIntStateKt.m15798a(0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState parentHandle = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState _parentPinnableContainer = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    public LazyLayoutPinnableItem(Object obj, LazyLayoutPinnedItemList lazyLayoutPinnedItemList) {
        this.key = obj;
        this.pinnedItemList = lazyLayoutPinnedItemList;
    }

    /* JADX INFO: renamed from: b */
    private final PinnableContainer.PinnedHandle m6284b() {
        return (PinnableContainer.PinnedHandle) this.parentHandle.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final int m6285d() {
        return this.pinsCount.getIntValue();
    }

    /* JADX INFO: renamed from: e */
    private final PinnableContainer m6286e() {
        return (PinnableContainer) this._parentPinnableContainer.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final void m6287h(PinnableContainer.PinnedHandle pinnedHandle) {
        this.parentHandle.setValue(pinnedHandle);
    }

    /* JADX INFO: renamed from: j */
    private final void m6288j(int i3) {
        this.pinsCount.mo15326a(i3);
    }

    /* JADX INFO: renamed from: k */
    private final void m6289k(PinnableContainer pinnableContainer) {
        this._parentPinnableContainer.setValue(pinnableContainer);
    }

    @Override // androidx.compose.p005ui.layout.PinnableContainer
    /* JADX INFO: renamed from: a */
    public PinnableContainer.PinnedHandle mo6290a() {
        if (m6285d() == 0) {
            this.pinnedItemList.m6303h(this);
            PinnableContainer pinnableContainerM6291c = m6291c();
            m6287h(pinnableContainerM6291c != null ? pinnableContainerM6291c.mo6290a() : null);
        }
        m6288j(m6285d() + 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final PinnableContainer m6291c() {
        return m6286e();
    }

    /* JADX INFO: renamed from: f */
    public final void m6292f() {
        int iM6285d = m6285d();
        for (int i3 = 0; i3 < iM6285d; i3++) {
            release();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6293g(int i3) {
        this.index.mo15326a(i3);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    public int getIndex() {
        return this.index.getIntValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList.PinnedItem
    public Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: i */
    public final void m6294i(PinnableContainer pinnableContainer) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            if (pinnableContainer != m6286e()) {
                m6289k(pinnableContainer);
                if (m6285d() > 0) {
                    PinnableContainer.PinnedHandle pinnedHandleM6284b = m6284b();
                    if (pinnedHandleM6284b != null) {
                        pinnedHandleM6284b.release();
                    }
                    m6287h(pinnableContainer != null ? pinnableContainer.mo6290a() : null);
                }
            }
            Unit unit = Unit.f175455a;
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }

    @Override // androidx.compose.ui.layout.PinnableContainer.PinnedHandle
    public void release() {
        if (m6285d() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        m6288j(m6285d() - 1);
        if (m6285d() == 0) {
            this.pinnedItemList.m6304j(this);
            PinnableContainer.PinnedHandle pinnedHandleM6284b = m6284b();
            if (pinnedHandleM6284b != null) {
                pinnedHandleM6284b.release();
            }
            m6287h(null);
        }
    }
}
