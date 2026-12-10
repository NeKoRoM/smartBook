package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Name {

    /* JADX INFO: renamed from: a */
    protected final String f69897a;

    /* JADX INFO: renamed from: b */
    protected final int f69898b;

    protected Name(String str, int i3) {
        this.f69897a = str;
        this.f69898b = i3;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.f69898b;
    }

    public String toString() {
        return this.f69897a;
    }
}
