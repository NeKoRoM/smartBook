package org.apache.commons.p422io.comparator;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes6.dex */
public class PathFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final Comparator f184696c;

    /* JADX INFO: renamed from: d */
    public static final Comparator f184697d;

    /* JADX INFO: renamed from: f */
    public static final Comparator f184698f;

    /* JADX INFO: renamed from: g */
    public static final Comparator f184699g;

    /* JADX INFO: renamed from: h */
    public static final Comparator f184700h;

    /* JADX INFO: renamed from: i */
    public static final Comparator f184701i;

    /* JADX INFO: renamed from: b */
    private final IOCase f184702b;

    static {
        PathFileComparator pathFileComparator = new PathFileComparator();
        f184696c = pathFileComparator;
        f184697d = new ReverseFileComparator(pathFileComparator);
        PathFileComparator pathFileComparator2 = new PathFileComparator(IOCase.INSENSITIVE);
        f184698f = pathFileComparator2;
        f184699g = new ReverseFileComparator(pathFileComparator2);
        PathFileComparator pathFileComparator3 = new PathFileComparator(IOCase.SYSTEM);
        f184700h = pathFileComparator3;
        f184701i = new ReverseFileComparator(pathFileComparator3);
    }

    public PathFileComparator() {
        this.f184702b = IOCase.SENSITIVE;
    }

    public PathFileComparator(IOCase iOCase) {
        this.f184702b = IOCase.m162233j(iOCase, IOCase.SENSITIVE);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f184702b.m162234b(file.getPath(), file2.getPath());
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + "[ioCase=" + this.f184702b + C14170v8.i.f104248e;
    }
}
