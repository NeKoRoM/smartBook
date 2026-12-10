package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class BaseDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final boolean f79962a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f79963b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private int f79964c;

    /* JADX INFO: renamed from: d */
    private DataSpec f79965d;

    protected BaseDataSource(boolean z2) {
        this.f79962a = z2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public final void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        if (this.f79963b.contains(transferListener)) {
            return;
        }
        this.f79963b.add(transferListener);
        this.f79964c++;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public /* synthetic */ Map getResponseHeaders() {
        return AbstractC10205d.m73565a(this);
    }

    /* JADX INFO: renamed from: i */
    protected final void m73213i(int i3) {
        DataSpec dataSpec = (DataSpec) Util.m74036j(this.f79965d);
        for (int i4 = 0; i4 < this.f79964c; i4++) {
            ((TransferListener) this.f79963b.get(i4)).mo73311c(this, dataSpec, this.f79962a, i3);
        }
    }

    /* JADX INFO: renamed from: j */
    protected final void m73214j() {
        DataSpec dataSpec = (DataSpec) Util.m74036j(this.f79965d);
        for (int i3 = 0; i3 < this.f79964c; i3++) {
            ((TransferListener) this.f79963b.get(i3)).mo73310b(this, dataSpec, this.f79962a);
        }
        this.f79965d = null;
    }

    /* JADX INFO: renamed from: k */
    protected final void m73215k(DataSpec dataSpec) {
        for (int i3 = 0; i3 < this.f79964c; i3++) {
            ((TransferListener) this.f79963b.get(i3)).mo73313f(this, dataSpec, this.f79962a);
        }
    }

    /* JADX INFO: renamed from: l */
    protected final void m73216l(DataSpec dataSpec) {
        this.f79965d = dataSpec;
        for (int i3 = 0; i3 < this.f79964c; i3++) {
            ((TransferListener) this.f79963b.get(i3)).mo73312e(this, dataSpec, this.f79962a);
        }
    }
}
