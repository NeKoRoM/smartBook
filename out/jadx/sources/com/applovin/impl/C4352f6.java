package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.applovin.impl.f6 */
/* JADX INFO: loaded from: classes.dex */
public class C4352f6 implements InterfaceC4579lc {

    /* JADX INFO: renamed from: a */
    private final int f54383a;

    public C4352f6() {
        this(-1);
    }

    public C4352f6(int i3) {
        this.f54383a = i3;
    }

    @Override // com.applovin.impl.InterfaceC4579lc
    /* JADX INFO: renamed from: a */
    public int mo47775a(int i3) {
        int i4 = this.f54383a;
        if (i4 == -1) {
            return i3 == 7 ? 6 : 3;
        }
        return i4;
    }

    @Override // com.applovin.impl.InterfaceC4579lc
    /* JADX INFO: renamed from: a */
    public long mo47776a(InterfaceC4579lc.a aVar) {
        IOException iOException = aVar.f56068c;
        return ((iOException instanceof C4250ch) || (iOException instanceof FileNotFoundException) || (iOException instanceof InterfaceC4826pa.a) || (iOException instanceof C4754nc.h) || C4462i5.m48695a(iOException)) ? C16907C.TIME_UNSET : Math.min((aVar.f56069d - 1) * 1000, 5000);
    }

    @Override // com.applovin.impl.InterfaceC4579lc
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo47777a(long j3) {
        AbstractC4602lz.m49618a(this, j3);
    }
}
