package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;

/* JADX INFO: loaded from: classes13.dex */
public final class ParsedUrl {

    /* JADX INFO: renamed from: a */
    public RepoInfo f90646a;

    /* JADX INFO: renamed from: b */
    public Path f90647b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ParsedUrl.class != obj.getClass()) {
            return false;
        }
        ParsedUrl parsedUrl = (ParsedUrl) obj;
        if (this.f90646a.equals(parsedUrl.f90646a)) {
            return this.f90647b.equals(parsedUrl.f90647b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f90646a.hashCode() * 31) + this.f90647b.hashCode();
    }
}
