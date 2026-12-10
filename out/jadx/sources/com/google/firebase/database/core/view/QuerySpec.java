package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Index;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public final class QuerySpec {

    /* JADX INFO: renamed from: a */
    private final Path f90716a;

    /* JADX INFO: renamed from: b */
    private final QueryParams f90717b;

    public QuerySpec(Path path, QueryParams queryParams) {
        this.f90716a = path;
        this.f90717b = queryParams;
    }

    /* JADX INFO: renamed from: a */
    public static QuerySpec m84689a(Path path) {
        return new QuerySpec(path, QueryParams.f90703i);
    }

    /* JADX INFO: renamed from: b */
    public static QuerySpec m84690b(Path path, Map map) {
        return new QuerySpec(path, QueryParams.m84671a(map));
    }

    /* JADX INFO: renamed from: c */
    public Index m84691c() {
        return this.f90717b.m84673b();
    }

    /* JADX INFO: renamed from: d */
    public QueryParams m84692d() {
        return this.f90717b;
    }

    /* JADX INFO: renamed from: e */
    public Path m84693e() {
        return this.f90716a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || QuerySpec.class != obj.getClass()) {
            return false;
        }
        QuerySpec querySpec = (QuerySpec) obj;
        return this.f90716a.equals(querySpec.f90716a) && this.f90717b.equals(querySpec.f90717b);
    }

    /* JADX INFO: renamed from: f */
    public boolean m84694f() {
        return this.f90717b.m84684m();
    }

    /* JADX INFO: renamed from: g */
    public boolean m84695g() {
        return this.f90717b.m84686o();
    }

    public int hashCode() {
        return (this.f90716a.hashCode() * 31) + this.f90717b.hashCode();
    }

    public String toString() {
        return this.f90716a + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f90717b;
    }
}
