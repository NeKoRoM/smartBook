package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.U6 */
/* JADX INFO: loaded from: classes.dex */
public class C20349U6 {
    /* JADX INFO: renamed from: a */
    public boolean m131443a(@Nullable File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return file.mkdir();
        }
        if (file.isDirectory()) {
            return true;
        }
        if (file.delete()) {
            return file.mkdir();
        }
        return false;
    }
}
