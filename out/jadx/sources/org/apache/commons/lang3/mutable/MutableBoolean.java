package org.apache.commons.lang3.mutable;

import java.io.Serializable;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: loaded from: classes9.dex */
public class MutableBoolean implements Mutable<Boolean>, Serializable, Comparable<MutableBoolean> {

    /* JADX INFO: renamed from: b */
    private boolean f185686b;

    /* JADX INFO: renamed from: a */
    public boolean m163330a() {
        return this.f185686b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableBoolean mutableBoolean) {
        return BooleanUtils.m163045a(this.f185686b, mutableBoolean.f185686b);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableBoolean) && this.f185686b == ((MutableBoolean) obj).m163330a();
    }

    public int hashCode() {
        return (this.f185686b ? Boolean.TRUE : Boolean.FALSE).hashCode();
    }

    public String toString() {
        return String.valueOf(this.f185686b);
    }
}
