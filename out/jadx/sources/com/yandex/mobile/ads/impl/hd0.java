package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class hd0 extends ex1 {

    /* JADX INFO: renamed from: e */
    final /* synthetic */ dd0 f153160e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ int f153161f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Buffer f153162g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f153163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(String str, dd0 dd0Var, int i3, Buffer buffer, int i4, boolean z2) {
        super(str, true);
        this.f153160e = dd0Var;
        this.f153161f = i3;
        this.f153162g = buffer;
        this.f153163h = i4;
    }

    @Override // com.yandex.mobile.ads.impl.ex1
    /* JADX INFO: renamed from: e */
    public final long mo135431e() {
        try {
            vg1 vg1Var = this.f153160e.f151437m;
            Buffer source = this.f153162g;
            int i3 = this.f153163h;
            ((ug1) vg1Var).getClass();
            Intrinsics.m151744j(source, "source");
            source.skip(i3);
            this.f153160e.m135406k().m138519a(this.f153161f, g20.f152620i);
            synchronized (this.f153160e) {
                this.f153160e.f151425C.remove(Integer.valueOf(this.f153161f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
