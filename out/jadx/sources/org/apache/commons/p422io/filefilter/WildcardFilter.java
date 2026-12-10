package org.apache.commons.p422io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.FilenameUtils;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class WildcardFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final String[] f184811d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ boolean m162497r(File file, String str) {
        return FilenameUtils.m162230h(file.getName(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m162499t(Path path, String str) {
        return FilenameUtils.m162230h(Objects.toString(path.getFileName(), null), str);
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(final Path path, BasicFileAttributes basicFileAttributes) {
        return Files.isDirectory(path, new LinkOption[0]) ? FileVisitResult.TERMINATE : AbstractFileFilter.m162436j(Stream.of((Object[]) this.f184811d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.d0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return WildcardFilter.m162499t(path, (String) obj);
            }
        }));
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(final File file) {
        if (file.isDirectory()) {
            return false;
        }
        return Stream.of((Object[]) this.f184811d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.b0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return WildcardFilter.m162497r(file, (String) obj);
            }
        });
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, final String str) {
        if (file == null || !new File(file, str).isDirectory()) {
            return Stream.of((Object[]) this.f184811d).anyMatch(new Predicate() { // from class: org.apache.commons.io.filefilter.c0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return FilenameUtils.m162230h(str, (String) obj);
                }
            });
        }
        return false;
    }
}
