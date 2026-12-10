package com.yandex.metrica.impl.p356ob;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U7 */
/* JADX INFO: loaded from: classes5.dex */
class C20350U7 implements FilenameFilter {
    C20350U7(C20375V7 c20375v7) {
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.endsWith(".dmp");
    }
}
