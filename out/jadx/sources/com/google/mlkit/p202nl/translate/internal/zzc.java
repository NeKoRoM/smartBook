package com.google.mlkit.p202nl.translate.internal;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzc {
    /* JADX INFO: renamed from: a */
    static synchronized void m87925a(File file) {
        try {
            if (file.exists()) {
                if (!file.isDirectory()) {
                    throw new IOException(String.valueOf(file).concat(" exists, but is not a directory"));
                }
            } else if (!file.mkdirs()) {
                throw new IOException("Can not create directory ".concat(String.valueOf(file)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static boolean m87927c(File file, boolean z2) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m87927c(file2, true);
            }
        }
        return !z2 || file.delete();
    }
}
