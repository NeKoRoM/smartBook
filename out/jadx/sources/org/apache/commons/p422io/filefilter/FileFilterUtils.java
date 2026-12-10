package org.apache.commons.p422io.filefilter;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes11.dex */
public class FileFilterUtils {

    /* JADX INFO: renamed from: a */
    private static final IOFileFilter f184782a = m162462d(m162459a(m162460b(), m162461c("CVS")));

    /* JADX INFO: renamed from: b */
    private static final IOFileFilter f184783b = m162462d(m162459a(m162460b(), m162461c(".svn")));

    /* JADX INFO: renamed from: a */
    public static IOFileFilter m162459a(IOFileFilter... iOFileFilterArr) {
        return new AndFileFilter(m162463e(iOFileFilterArr));
    }

    /* JADX INFO: renamed from: b */
    public static IOFileFilter m162460b() {
        return DirectoryFileFilter.f184771d;
    }

    /* JADX INFO: renamed from: c */
    public static IOFileFilter m162461c(String str) {
        return new NameFileFilter(str);
    }

    /* JADX INFO: renamed from: d */
    public static IOFileFilter m162462d(IOFileFilter iOFileFilter) {
        return iOFileFilter.negate();
    }

    /* JADX INFO: renamed from: e */
    public static List m162463e(IOFileFilter... iOFileFilterArr) {
        Objects.requireNonNull(iOFileFilterArr, "filters");
        return (List) Stream.of((Object[]) iOFileFilterArr).map(new Function() { // from class: org.apache.commons.io.filefilter.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                IOFileFilter iOFileFilter = (IOFileFilter) obj;
                Objects.requireNonNull(iOFileFilter);
                return iOFileFilter;
            }
        }).collect(Collectors.toList());
    }
}
