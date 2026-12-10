package org.apache.commons.p422io.file;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes11.dex */
@FunctionalInterface
public interface PathFilter {
    /* JADX INFO: renamed from: a */
    FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes);
}
