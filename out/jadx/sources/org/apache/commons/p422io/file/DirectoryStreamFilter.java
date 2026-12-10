package org.apache.commons.p422io.file;

import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes4.dex */
public class DirectoryStreamFilter implements DirectoryStream.Filter<Path> {

    /* JADX INFO: renamed from: a */
    private final PathFilter f184735a;

    /* JADX INFO: renamed from: a */
    public boolean m162368a(Path path) {
        return this.f184735a.mo162369a(path, PathUtils.m162402y(path, PathUtils.f184743g)) == FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.DirectoryStream.Filter
    public /* bridge */ /* synthetic */ boolean accept(Path path) {
        return m162368a(AbstractC26038b.m165422a(path));
    }
}
