package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
final class zzt {

    /* JADX INFO: renamed from: a */
    private final Context f85619a;

    zzt(Context context) {
        this.f85619a = context;
    }

    /* JADX INFO: renamed from: b */
    private static long m78998b(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jM78998b = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jM78998b += m78998b(file2);
            }
        }
        return jM78998b;
    }

    /* JADX INFO: renamed from: a */
    final long m78999a() {
        return m78998b(new File(this.f85619a.getFilesDir(), "assetpacks"));
    }
}
