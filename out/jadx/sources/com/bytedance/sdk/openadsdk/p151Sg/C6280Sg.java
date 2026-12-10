package com.bytedance.sdk.openadsdk.p151Sg;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Sg.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C6280Sg extends YFl {
    private volatile boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private int f65247Sg;

    /* JADX INFO: renamed from: tN */
    private int f65248tN;

    public C6280Sg(int i3, int i4) {
        this.f65247Sg = 15;
        this.f65248tN = 3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f65247Sg = i3;
        this.f65248tN = i4;
    }

    public C6280Sg(int i3, int i4, boolean z2) {
        this.f65247Sg = 15;
        this.f65248tN = 3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f65247Sg = i3;
        this.f65248tN = i4;
        this.AlY = z2;
    }

    private void AlY(List<File> list) {
        long jM57989Sg;
        int size;
        boolean zYFl;
        if (list != null) {
            try {
                if (list.size() == 0 || (zYFl = YFl((jM57989Sg = m57989Sg(list)), (size = list.size())))) {
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !zYFl) {
                        ((Long) entry.getKey()).longValue();
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            jM57989Sg -= length;
                        }
                        if (YFl(file2, jM57989Sg, size)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m57987tN(List<File> list) {
        long jM57989Sg = m57989Sg(list);
        int size = list.size();
        if (YFl(jM57989Sg, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jM57989Sg -= length;
            }
            if (YFl(file, jM57989Sg, size)) {
                return;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p151Sg.YFl
    protected void YFl(List<File> list) {
        if (!this.AlY) {
            m57987tN(list);
        } else {
            AlY(list);
            this.AlY = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p151Sg.YFl
    protected boolean YFl(long j3, int i3) {
        return i3 <= this.f65247Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.p151Sg.YFl
    protected boolean YFl(File file, long j3, int i3) {
        return i3 <= this.f65248tN;
    }
}
