package com.bykv.p040vk.openvk.preload.geckox.p066a;

import com.bykv.p040vk.openvk.preload.geckox.p081g.C5644a;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5645b;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5646c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5658b;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.geckox.utils.ExecutorC5661e;
import com.bykv.p040vk.openvk.preload.geckox.utils.ExecutorC5665i;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5597c {
    /* JADX INFO: renamed from: a */
    private static List<File> m56014a(File[] fileArr) {
        long j3;
        ArrayList<File> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        File file = null;
        long j4 = -1;
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (name.endsWith("--updating")) {
                arrayList.add(file2);
            } else if (name.endsWith("--pending-delete")) {
                m56015a(file2);
            } else {
                try {
                    long j5 = Long.parseLong(name);
                    if (j5 > j4) {
                        if (file != null) {
                            try {
                                arrayList2.add(file);
                            } catch (Exception unused) {
                                j4 = j5;
                                m56015a(file2);
                            }
                        }
                        file = file2;
                        j4 = j5;
                    } else {
                        arrayList2.add(file2);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (File file3 : arrayList) {
            String name2 = file3.getName();
            int iIndexOf = name2.indexOf("--updating");
            if (iIndexOf == -1) {
                m56015a(file3);
            } else {
                try {
                    j3 = Long.parseLong(name2.substring(0, iIndexOf));
                } catch (NumberFormatException e3) {
                    e3.printStackTrace();
                    j3 = -1;
                }
                if (j3 <= j4) {
                    m56015a(file3);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    private static void m56015a(final File file) {
        ExecutorC5661e.m56127a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                C5659c.m56122a(file);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m56016a(final String str) {
        ExecutorC5665i.m56131a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5597c.m56018c(str);
                } catch (Throwable th) {
                    C5658b.m56119a(new RuntimeException("delete old channel version failed，path：" + str, th));
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56017b(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append("update.lock");
            C5644a c5644aM56071a = C5644a.m56071a(sb.toString());
            if (c5644aM56071a == null) {
                return true;
            }
            try {
                C5645b c5645bM56073a = C5645b.m56073a(str + str2 + "select.lock");
                try {
                    C5659c.m56124c(new File(str));
                } catch (Throwable unused) {
                }
                c5645bM56073a.m56074a();
                return true;
            } finally {
                c5644aM56071a.m56072a();
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m56018c(String str) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("update.lock");
        C5644a c5644aM56071a = C5644a.m56071a(sb.toString());
        if (c5644aM56071a != null) {
            try {
                C5645b c5645bM56073a = C5645b.m56073a(str + str2 + "select.lock");
                try {
                    File[] fileArrListFiles = new File(str).listFiles(new FileFilter() { // from class: com.bykv.vk.openvk.preload.geckox.a.c.2
                        @Override // java.io.FileFilter
                        public final boolean accept(File file) {
                            return file.isDirectory();
                        }
                    });
                    List<File> listM56014a = (fileArrListFiles == null || fileArrListFiles.length == 0 || fileArrListFiles.length == 1) ? null : m56014a(fileArrListFiles);
                    if (listM56014a != null && !listM56014a.isEmpty()) {
                        Iterator<File> it = listM56014a.iterator();
                        while (it.hasNext()) {
                            C5646c.m56077c(it.next().getAbsolutePath() + File.separator + "using.lock");
                        }
                        c5645bM56073a.m56074a();
                        c5644aM56071a.m56072a();
                        return;
                    }
                    c5645bM56073a.m56074a();
                    c5644aM56071a.m56072a();
                } catch (Throwable th) {
                    c5645bM56073a.m56074a();
                    throw th;
                }
            } catch (Throwable th2) {
                c5644aM56071a.m56072a();
                throw th2;
            }
        }
    }
}
