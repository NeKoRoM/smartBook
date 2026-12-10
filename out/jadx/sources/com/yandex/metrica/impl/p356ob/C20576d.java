package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d */
/* JADX INFO: loaded from: classes3.dex */
public class C20576d extends IOException {
    public C20576d(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: a */
    static C20576d m131900a() {
        return new C20576d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: b */
    static C20576d m131901b() {
        return new C20576d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
