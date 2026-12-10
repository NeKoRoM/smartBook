package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class ed0 extends ex1 {

    /* JADX INFO: renamed from: e */
    final /* synthetic */ dd0 f151906e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ kd0 f151907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed0(String str, dd0 dd0Var, kd0 kd0Var) {
        super(str, true);
        this.f151906e = dd0Var;
        this.f151907f = kd0Var;
    }

    @Override // com.yandex.mobile.ads.impl.ex1
    /* JADX INFO: renamed from: e */
    public final long mo135431e() {
        try {
            this.f151906e.m135400e().mo135421a(this.f151907f);
            return -1L;
        } catch (IOException e3) {
            int i3 = qb1.f157239c;
            qb1 qb1VarM140023a = qb1.C22308a.m140023a();
            String str = "Http2Connection.Listener failure for " + this.f151906e.m135396c();
            qb1VarM140023a.getClass();
            qb1.m140020a(4, str, e3);
            try {
                this.f151907f.m138136a(g20.f152616e, e3);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
