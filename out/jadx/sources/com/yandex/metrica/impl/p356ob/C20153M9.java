package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M9 */
/* JADX INFO: loaded from: classes8.dex */
public final class C20153M9 extends AbstractC20128L9<C20593dg> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20402W9
    /* JADX INFO: renamed from: a */
    public Object mo130370a() {
        return new C20593dg();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20402W9
    /* JADX INFO: renamed from: a */
    public Object mo130371a(byte[] bArr) {
        C20593dg c20593dg = (C20593dg) AbstractC20603e.m131989a(new C20593dg(), bArr);
        Intrinsics.m151743i(c20593dg, "ClidsInfoProto.ClidsInfo.parseFrom(data)");
        return c20593dg;
    }
}
