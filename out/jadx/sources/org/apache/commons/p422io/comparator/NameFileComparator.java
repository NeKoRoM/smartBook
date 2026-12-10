package org.apache.commons.p422io.comparator;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import org.apache.commons.p422io.IOCase;

/* JADX INFO: loaded from: classes13.dex */
public class NameFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final Comparator f184689c;

    /* JADX INFO: renamed from: d */
    public static final Comparator f184690d;

    /* JADX INFO: renamed from: f */
    public static final Comparator f184691f;

    /* JADX INFO: renamed from: g */
    public static final Comparator f184692g;

    /* JADX INFO: renamed from: h */
    public static final Comparator f184693h;

    /* JADX INFO: renamed from: i */
    public static final Comparator f184694i;

    /* JADX INFO: renamed from: b */
    private final IOCase f184695b;

    static {
        NameFileComparator nameFileComparator = new NameFileComparator();
        f184689c = nameFileComparator;
        f184690d = new ReverseFileComparator(nameFileComparator);
        NameFileComparator nameFileComparator2 = new NameFileComparator(IOCase.INSENSITIVE);
        f184691f = nameFileComparator2;
        f184692g = new ReverseFileComparator(nameFileComparator2);
        NameFileComparator nameFileComparator3 = new NameFileComparator(IOCase.SYSTEM);
        f184693h = nameFileComparator3;
        f184694i = new ReverseFileComparator(nameFileComparator3);
    }

    public NameFileComparator() {
        this.f184695b = IOCase.SENSITIVE;
    }

    public NameFileComparator(IOCase iOCase) {
        this.f184695b = IOCase.m162233j(iOCase, IOCase.SENSITIVE);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return this.f184695b.m162234b(file.getName(), file2.getName());
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + "[ioCase=" + this.f184695b + C14170v8.i.f104248e;
    }
}
