package org.apache.commons.p422io.comparator;

import com.json.C14170v8;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;
import org.apache.commons.p422io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SizeFileComparator extends AbstractFileComparator implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final Comparator f184704c;

    /* JADX INFO: renamed from: d */
    public static final Comparator f184705d;

    /* JADX INFO: renamed from: f */
    public static final Comparator f184706f;

    /* JADX INFO: renamed from: g */
    public static final Comparator f184707g;

    /* JADX INFO: renamed from: b */
    private final boolean f184708b;

    static {
        SizeFileComparator sizeFileComparator = new SizeFileComparator();
        f184704c = sizeFileComparator;
        f184705d = new ReverseFileComparator(sizeFileComparator);
        SizeFileComparator sizeFileComparator2 = new SizeFileComparator(true);
        f184706f = sizeFileComparator2;
        f184707g = new ReverseFileComparator(sizeFileComparator2);
    }

    public SizeFileComparator() {
        this.f184708b = false;
    }

    public SizeFileComparator(boolean z2) {
        this.f184708b = z2;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        long length;
        long length2;
        if (file.isDirectory()) {
            length = (this.f184708b && file.exists()) ? FileUtils.m162222u(file) : 0L;
        } else {
            length = file.length();
        }
        if (file2.isDirectory()) {
            length2 = (this.f184708b && file2.exists()) ? FileUtils.m162222u(file2) : 0L;
        } else {
            length2 = file2.length();
        }
        long j3 = length - length2;
        if (j3 < 0) {
            return -1;
        }
        return j3 > 0 ? 1 : 0;
    }

    @Override // org.apache.commons.p422io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + "[sumDirectoryContents=" + this.f184708b + C14170v8.i.f104248e;
    }
}
