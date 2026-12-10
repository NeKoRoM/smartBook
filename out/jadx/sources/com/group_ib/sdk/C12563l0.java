package com.group_ib.sdk;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: com.group_ib.sdk.l0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C12563l0 {

    /* JADX INFO: renamed from: a */
    public final File f94304a;

    /* JADX INFO: renamed from: b */
    public final String f94305b;

    /* JADX INFO: renamed from: c */
    public String f94306c = null;

    /* JADX INFO: renamed from: d */
    public BufferedWriter f94307d = null;

    /* JADX INFO: renamed from: com.group_ib.sdk.l0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".db");
        }
    }

    public C12563l0(MobileSdkService mobileSdkService) {
        File file = new File(mobileSdkService.getCacheDir() + File.separator + "logs");
        this.f94304a = file;
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        this.f94305b = file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public final String m89063a() {
        String name;
        File[] fileArrListFiles = this.f94304a.listFiles(new a());
        if (fileArrListFiles != null) {
            long j3 = Long.MIN_VALUE;
            name = null;
            for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                long jLastModified = fileArrListFiles[i3].lastModified();
                if (jLastModified > j3) {
                    name = fileArrListFiles[i3].getName();
                    j3 = jLastModified;
                }
            }
            for (int i4 = 0; i4 < fileArrListFiles.length; i4++) {
                if (fileArrListFiles[i4].lastModified() != j3) {
                    fileArrListFiles[i4].delete();
                }
            }
        } else {
            name = null;
        }
        if (name == null) {
            return null;
        }
        return this.f94305b + File.separator + name;
    }

    /* JADX INFO: renamed from: b */
    public final void m89064b(long j3, String str) {
        if (this.f94307d != null) {
            try {
                C12572n1.m89100n("PackageDb", "Package removed: " + str + " at " + j3);
                this.f94307d.write("D," + str + StringUtils.COMMA + j3 + '\n');
                this.f94307d.flush();
            } catch (Exception e3) {
                C12572n1.m89095i("PackageDb", "failed to update packages cache", e3);
            }
        }
    }
}
