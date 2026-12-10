package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class Path implements Iterable<ChildKey>, Comparable<Path> {

    /* JADX INFO: renamed from: f */
    private static final Path f90326f = new Path("");

    /* JADX INFO: renamed from: b */
    private final ChildKey[] f90327b;

    /* JADX INFO: renamed from: c */
    private final int f90328c;

    /* JADX INFO: renamed from: d */
    private final int f90329d;

    public Path(String str) {
        String[] strArrSplit = str.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1);
        int i3 = 0;
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                i3++;
            }
        }
        this.f90327b = new ChildKey[i3];
        int i4 = 0;
        for (String str3 : strArrSplit) {
            if (str3.length() > 0) {
                this.f90327b[i4] = ChildKey.m84775d(str3);
                i4++;
            }
        }
        this.f90328c = 0;
        this.f90329d = this.f90327b.length;
    }

    public Path(List list) {
        this.f90327b = new ChildKey[list.size()];
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            this.f90327b[i3] = ChildKey.m84775d((String) it.next());
            i3++;
        }
        this.f90328c = 0;
        this.f90329d = list.size();
    }

    public Path(ChildKey... childKeyArr) {
        this.f90327b = (ChildKey[]) Arrays.copyOf(childKeyArr, childKeyArr.length);
        this.f90328c = 0;
        this.f90329d = childKeyArr.length;
        for (ChildKey childKey : childKeyArr) {
            Utilities.m84588g(childKey != null, "Can't construct a path with a null value!");
        }
    }

    private Path(ChildKey[] childKeyArr, int i3, int i4) {
        this.f90327b = childKeyArr;
        this.f90328c = i3;
        this.f90329d = i4;
    }

    /* JADX INFO: renamed from: m */
    public static Path m84184m() {
        return f90326f;
    }

    /* JADX INFO: renamed from: s */
    public static Path m84185s(Path path, Path path2) {
        ChildKey childKeyM84192n = path.m84192n();
        ChildKey childKeyM84192n2 = path2.m84192n();
        if (childKeyM84192n == null) {
            return path2;
        }
        if (childKeyM84192n.equals(childKeyM84192n2)) {
            return m84185s(path.m84194u(), path2.m84194u());
        }
        throw new DatabaseException("INTERNAL ERROR: " + path2 + " is not contained in " + path);
    }

    /* JADX INFO: renamed from: e */
    public List m84186e() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<ChildKey> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m84779b());
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Path)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Path path = (Path) obj;
        if (size() != path.size()) {
            return false;
        }
        int i3 = this.f90328c;
        for (int i4 = path.f90328c; i3 < this.f90329d && i4 < path.f90329d; i4++) {
            if (!this.f90327b[i3].equals(path.f90327b[i4])) {
                return false;
            }
            i3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public Path m84187g(Path path) {
        int size = size() + path.size();
        ChildKey[] childKeyArr = new ChildKey[size];
        System.arraycopy(this.f90327b, this.f90328c, childKeyArr, 0, size());
        System.arraycopy(path.f90327b, path.f90328c, childKeyArr, size(), path.size());
        return new Path(childKeyArr, 0, size);
    }

    /* JADX INFO: renamed from: h */
    public Path m84188h(ChildKey childKey) {
        int size = size();
        int i3 = size + 1;
        ChildKey[] childKeyArr = new ChildKey[i3];
        System.arraycopy(this.f90327b, this.f90328c, childKeyArr, 0, size);
        childKeyArr[size] = childKey;
        return new Path(childKeyArr, 0, i3);
    }

    public int hashCode() {
        int iHashCode = 0;
        for (int i3 = this.f90328c; i3 < this.f90329d; i3++) {
            iHashCode = (iHashCode * 37) + this.f90327b[i3].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.f90328c >= this.f90329d;
    }

    @Override // java.lang.Iterable
    public Iterator<ChildKey> iterator() {
        return new Iterator<ChildKey>() { // from class: com.google.firebase.database.core.Path.1

            /* JADX INFO: renamed from: b */
            int f90330b;

            {
                this.f90330b = Path.this.f90328c;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChildKey next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more elements.");
                }
                ChildKey[] childKeyArr = Path.this.f90327b;
                int i3 = this.f90330b;
                ChildKey childKey = childKeyArr[i3];
                this.f90330b = i3 + 1;
                return childKey;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f90330b < Path.this.f90329d;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Can't remove component from immutable Path!");
            }
        };
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(Path path) {
        int i3;
        int i4 = this.f90328c;
        int i5 = path.f90328c;
        while (true) {
            i3 = this.f90329d;
            if (i4 >= i3 || i5 >= path.f90329d) {
                break;
            }
            int iCompareTo = this.f90327b[i4].compareTo(path.f90327b[i5]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i4++;
            i5++;
        }
        if (i4 == i3 && i5 == path.f90329d) {
            return 0;
        }
        return i4 == i3 ? -1 : 1;
    }

    /* JADX INFO: renamed from: k */
    public boolean m84190k(Path path) {
        if (size() > path.size()) {
            return false;
        }
        int i3 = this.f90328c;
        int i4 = path.f90328c;
        while (i3 < this.f90329d) {
            if (!this.f90327b[i3].equals(path.f90327b[i4])) {
                return false;
            }
            i3++;
            i4++;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public ChildKey m84191l() {
        if (isEmpty()) {
            return null;
        }
        return this.f90327b[this.f90329d - 1];
    }

    /* JADX INFO: renamed from: n */
    public ChildKey m84192n() {
        if (isEmpty()) {
            return null;
        }
        return this.f90327b[this.f90328c];
    }

    /* JADX INFO: renamed from: p */
    public Path m84193p() {
        if (isEmpty()) {
            return null;
        }
        return new Path(this.f90327b, this.f90328c, this.f90329d - 1);
    }

    public int size() {
        return this.f90329d - this.f90328c;
    }

    public String toString() {
        if (isEmpty()) {
            return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = this.f90328c; i3 < this.f90329d; i3++) {
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            sb.append(this.f90327b[i3].m84779b());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public Path m84194u() {
        int i3 = this.f90328c;
        if (!isEmpty()) {
            i3++;
        }
        return new Path(this.f90327b, i3, this.f90329d);
    }

    /* JADX INFO: renamed from: v */
    public String m84195v() {
        if (isEmpty()) {
            return UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = this.f90328c; i3 < this.f90329d; i3++) {
            if (i3 > this.f90328c) {
                sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            }
            sb.append(this.f90327b[i3].m84779b());
        }
        return sb.toString();
    }
}
