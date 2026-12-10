package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QueryParams;

/* JADX INFO: loaded from: classes9.dex */
public class OperationSource {

    /* JADX INFO: renamed from: d */
    public static final OperationSource f90590d = new OperationSource(Source.User, null, false);

    /* JADX INFO: renamed from: e */
    public static final OperationSource f90591e = new OperationSource(Source.Server, null, false);

    /* JADX INFO: renamed from: a */
    private final Source f90592a;

    /* JADX INFO: renamed from: b */
    private final QueryParams f90593b;

    /* JADX INFO: renamed from: c */
    private final boolean f90594c;

    /* JADX INFO: loaded from: classes3.dex */
    private enum Source {
        User,
        Server
    }

    public OperationSource(Source source, QueryParams queryParams, boolean z2) {
        this.f90592a = source;
        this.f90593b = queryParams;
        this.f90594c = z2;
        Utilities.m84587f(!z2 || m84464c());
    }

    /* JADX INFO: renamed from: a */
    public static OperationSource m84462a(QueryParams queryParams) {
        return new OperationSource(Source.Server, queryParams, true);
    }

    /* JADX INFO: renamed from: b */
    public QueryParams m84463b() {
        return this.f90593b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84464c() {
        return this.f90592a == Source.Server;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84465d() {
        return this.f90592a == Source.User;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84466e() {
        return this.f90594c;
    }

    public String toString() {
        return "OperationSource{source=" + this.f90592a + ", queryParams=" + this.f90593b + ", tagged=" + this.f90594c + '}';
    }
}
