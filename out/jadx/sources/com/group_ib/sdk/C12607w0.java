package com.group_ib.sdk;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.group_ib.sdk.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12607w0 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]", file.getName());
    }
}
