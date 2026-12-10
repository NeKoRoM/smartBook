package com.unity3d.ads.core.extensions;

import java.io.File;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"getDirectorySize", "", "Ljava/io/File;", "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FileExtensionsKt {
    public static final long getDirectorySize(@NotNull File file) {
        File[] fileArrListFiles;
        Intrinsics.m151744j(file, "<this>");
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(file);
        while (!linkedList.isEmpty()) {
            File file2 = (File) linkedList.remove(0);
            if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File child : fileArrListFiles) {
                    if (child.isDirectory()) {
                        Intrinsics.m151743i(child, "child");
                        linkedList.add(child);
                    } else {
                        length += child.length();
                    }
                }
            }
        }
        return length;
    }
}
