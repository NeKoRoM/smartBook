package com.google.firebase.database.connection;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class CompoundHash {

    /* JADX INFO: renamed from: a */
    private final List f90123a;

    /* JADX INFO: renamed from: b */
    private final List f90124b;

    public CompoundHash(List list, List list2) {
        if (list.size() != list2.size() - 1) {
            throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
        }
        this.f90123a = list;
        this.f90124b = list2;
    }

    /* JADX INFO: renamed from: a */
    public List m83895a() {
        return Collections.unmodifiableList(this.f90124b);
    }

    /* JADX INFO: renamed from: b */
    public List m83896b() {
        return Collections.unmodifiableList(this.f90123a);
    }
}
