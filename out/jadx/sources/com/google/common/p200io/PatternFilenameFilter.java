package com.google.common.p200io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class PatternFilenameFilter implements FilenameFilter {

    /* JADX INFO: renamed from: b */
    private final Pattern f87862b;

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.f87862b.matcher(str).matches();
    }
}
