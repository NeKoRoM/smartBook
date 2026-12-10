package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public abstract class BaseDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final boolean f40046a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f40047b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private int f40048c;

    /* JADX INFO: renamed from: d */
    private DataSpec f40049d;

    protected BaseDataSource(boolean z2) {
        this.f40046a = z2;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public final void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        if (this.f40047b.contains(transferListener)) {
            return;
        }
        this.f40047b.add(transferListener);
        this.f40048c++;
    }

    /* JADX INFO: renamed from: d */
    protected final void m33113d(int i3) {
        DataSpec dataSpec = (DataSpec) Util.m32999i(this.f40049d);
        for (int i4 = 0; i4 < this.f40048c; i4++) {
            ((TransferListener) this.f40047b.get(i4)).mo33192f(this, dataSpec, this.f40046a, i3);
        }
    }

    /* JADX INFO: renamed from: e */
    protected final void m33114e() {
        DataSpec dataSpec = (DataSpec) Util.m32999i(this.f40049d);
        for (int i3 = 0; i3 < this.f40048c; i3++) {
            ((TransferListener) this.f40047b.get(i3)).mo33193g(this, dataSpec, this.f40046a);
        }
        this.f40049d = null;
    }

    /* JADX INFO: renamed from: f */
    protected final void m33115f(DataSpec dataSpec) {
        for (int i3 = 0; i3 < this.f40048c; i3++) {
            ((TransferListener) this.f40047b.get(i3)).mo33194h(this, dataSpec, this.f40046a);
        }
    }

    /* JADX INFO: renamed from: g */
    protected final void m33116g(DataSpec dataSpec) {
        this.f40049d = dataSpec;
        for (int i3 = 0; i3 < this.f40048c; i3++) {
            ((TransferListener) this.f40047b.get(i3)).mo33191e(this, dataSpec, this.f40046a);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public /* synthetic */ Map getResponseHeaders() {
        return AbstractC2556a.m33195a(this);
    }
}
