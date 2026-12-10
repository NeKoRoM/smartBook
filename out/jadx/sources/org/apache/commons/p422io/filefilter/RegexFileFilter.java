package org.apache.commons.p422io.filefilter;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.Function;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public class RegexFileFilter extends AbstractFileFilter implements Serializable {

    /* JADX INFO: renamed from: d */
    private final Pattern f184797d;

    /* JADX INFO: renamed from: f */
    private final transient Function f184798f;

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, org.apache.commons.p422io.file.PathFilter
    /* JADX INFO: renamed from: a */
    public FileVisitResult mo162369a(Path path, BasicFileAttributes basicFileAttributes) {
        String str = (String) this.f184798f.apply(path);
        return m162444k(str != null && this.f184797d.matcher(str).matches());
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter, org.apache.commons.p422io.filefilter.IOFileFilter, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.f184797d.matcher(str).matches();
    }

    @Override // org.apache.commons.p422io.filefilter.AbstractFileFilter
    public String toString() {
        return "RegexFileFilter [pattern=" + this.f184797d + C14170v8.i.f104248e;
    }
}
