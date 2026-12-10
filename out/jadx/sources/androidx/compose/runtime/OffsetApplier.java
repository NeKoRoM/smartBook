package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\rR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010!\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/compose/runtime/OffsetApplier;", "N", "Landroidx/compose/runtime/Applier;", "applier", "", "offset", "<init>", "(Landroidx/compose/runtime/Applier;I)V", "node", "", "h", "(Ljava/lang/Object;)V", "i", "()V", "index", C13467f5.f100128o, "f", "(ILjava/lang/Object;)V", "g", "count", "a", "(II)V", "from", "to", "e", "(III)V", "clear", "Landroidx/compose/runtime/Applier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "nesting", "()Ljava/lang/Object;", "current", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OffsetApplier<N> implements Applier<N> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Applier applier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int offset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int nesting;

    public OffsetApplier(Applier applier, int i3) {
        this.applier = applier;
        this.offset = i3;
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: a */
    public void mo14860a(int index, int count) {
        this.applier.mo14860a(index + (this.nesting == 0 ? this.offset : 0), count);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: b */
    public Object getCurrent() {
        return this.applier.getCurrent();
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo14837c() {
        AbstractC1392a.m15883b(this);
    }

    @Override // androidx.compose.runtime.Applier
    public void clear() {
        ComposerKt.m15097s("Clear is not valid on OffsetApplier");
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo14838d() {
        AbstractC1392a.m15882a(this);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: e */
    public void mo14861e(int from, int to, int count) {
        int i3 = this.nesting == 0 ? this.offset : 0;
        this.applier.mo14861e(from + i3, to + i3, count);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: f */
    public void mo14862f(int index, Object instance) {
        this.applier.mo14862f(index + (this.nesting == 0 ? this.offset : 0), instance);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: g */
    public void mo14863g(int index, Object instance) {
        this.applier.mo14863g(index + (this.nesting == 0 ? this.offset : 0), instance);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: h */
    public void mo14839h(Object node) {
        this.nesting++;
        this.applier.mo14839h(node);
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: i */
    public void mo14840i() {
        if (!(this.nesting > 0)) {
            ComposerKt.m15097s("OffsetApplier up called with no corresponding down");
        }
        this.nesting--;
        this.applier.mo14840i();
    }
}
