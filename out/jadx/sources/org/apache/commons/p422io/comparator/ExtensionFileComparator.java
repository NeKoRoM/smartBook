package org.apache.commons.p422io.comparator;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import org.apache.commons.p422io.FilenameUtils;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes12.dex */
public class ExtensionFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final Comparator f184680c;

    /* JADX INFO: renamed from: d */
    public static final Comparator f184681d;

    /* JADX INFO: renamed from: f */
    public static final Comparator f184682f;

    /* JADX INFO: renamed from: g */
    public static final Comparator f184683g;

    /* JADX INFO: renamed from: h */
    public static final Comparator f184684h;

    /* JADX INFO: renamed from: i */
    public static final Comparator f184685i;

    /* JADX INFO: renamed from: b */
    private final IOCase f184686b;

    static {
        ExtensionFileComparator extensionFileComparator = new ExtensionFileComparator();
        f184680c = extensionFileComparator;
        f184681d = new ReverseFileComparator(extensionFileComparator);
        ExtensionFileComparator extensionFileComparator2 = new ExtensionFileComparator(IOCase.INSENSITIVE);
        f184682f = extensionFileComparator2;
        f184683g = new ReverseFileComparator(extensionFileComparator2);
        ExtensionFileComparator extensionFileComparator3 = new ExtensionFileComparator(IOCase.SYSTEM);
        f184684h = extensionFileComparator3;
        f184685i = new ReverseFileComparator(extensionFileComparator3);
    }

    public ExtensionFileComparator() {
        this.f184686b = IOCase.SENSITIVE;
    }

    public ExtensionFileComparator(IOCase iOCase) {
        this.f184686b = IOCase.m162233j(iOCase, IOCase.SENSITIVE);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f184686b.m162234b(FilenameUtils.m162225c(file.getName()), FilenameUtils.m162225c(file2.getName()));
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + "[ioCase=" + this.f184686b + C14170v8.i.f104248e;
    }
}
