package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.PathMatcher;

/* JADX INFO: loaded from: classes8.dex */
public class PathMatcherFileFilter extends AbstractFileFilter {

    /* JADX INFO: renamed from: d */
    private final PathMatcher f184793d;

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file != null && matches(file.toPath());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, java.nio.file.PathMatcher
    public boolean matches(Path path) {
        return this.f184793d.matches(path);
    }
}
