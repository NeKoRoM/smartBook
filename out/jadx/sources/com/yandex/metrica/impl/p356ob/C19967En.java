package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.En */
/* JADX INFO: loaded from: classes7.dex */
public class C19967En implements InterfaceC19992Fn {

    /* JADX INFO: renamed from: a */
    public final int f145116a;

    public C19967En(int i3) {
        this.f145116a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC19992Fn m130225a(InterfaceC19992Fn... interfaceC19992FnArr) {
        int iMo130226a = 0;
        for (InterfaceC19992Fn interfaceC19992Fn : interfaceC19992FnArr) {
            if (interfaceC19992Fn != null) {
                iMo130226a += interfaceC19992Fn.mo130226a();
            }
        }
        return new C19967En(iMo130226a);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19992Fn
    /* JADX INFO: renamed from: a */
    public int mo130226a() {
        return this.f145116a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.f145116a + '}';
    }
}
