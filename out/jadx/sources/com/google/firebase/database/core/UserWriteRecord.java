package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.Node;

/* JADX INFO: loaded from: classes13.dex */
public final class UserWriteRecord {

    /* JADX INFO: renamed from: a */
    private final long f90539a;

    /* JADX INFO: renamed from: b */
    private final Path f90540b;

    /* JADX INFO: renamed from: c */
    private final Node f90541c;

    /* JADX INFO: renamed from: d */
    private final CompoundWrite f90542d;

    /* JADX INFO: renamed from: e */
    private final boolean f90543e;

    public UserWriteRecord(long j3, Path path, CompoundWrite compoundWrite) {
        this.f90539a = j3;
        this.f90540b = path;
        this.f90541c = null;
        this.f90542d = compoundWrite;
        this.f90543e = true;
    }

    public UserWriteRecord(long j3, Path path, Node node, boolean z2) {
        this.f90539a = j3;
        this.f90540b = path;
        this.f90541c = node;
        this.f90542d = null;
        this.f90543e = z2;
    }

    /* JADX INFO: renamed from: a */
    public CompoundWrite m84408a() {
        CompoundWrite compoundWrite = this.f90542d;
        if (compoundWrite != null) {
            return compoundWrite;
        }
        throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
    }

    /* JADX INFO: renamed from: b */
    public Node m84409b() {
        Node node = this.f90541c;
        if (node != null) {
            return node;
        }
        throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
    }

    /* JADX INFO: renamed from: c */
    public Path m84410c() {
        return this.f90540b;
    }

    /* JADX INFO: renamed from: d */
    public long m84411d() {
        return this.f90539a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84412e() {
        return this.f90541c != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UserWriteRecord.class != obj.getClass()) {
            return false;
        }
        UserWriteRecord userWriteRecord = (UserWriteRecord) obj;
        if (this.f90539a != userWriteRecord.f90539a || !this.f90540b.equals(userWriteRecord.f90540b) || this.f90543e != userWriteRecord.f90543e) {
            return false;
        }
        Node node = this.f90541c;
        if (node == null ? userWriteRecord.f90541c != null : !node.equals(userWriteRecord.f90541c)) {
            return false;
        }
        CompoundWrite compoundWrite = this.f90542d;
        CompoundWrite compoundWrite2 = userWriteRecord.f90542d;
        return compoundWrite == null ? compoundWrite2 == null : compoundWrite.equals(compoundWrite2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m84413f() {
        return this.f90543e;
    }

    public int hashCode() {
        int iHashCode = ((((Long.valueOf(this.f90539a).hashCode() * 31) + Boolean.valueOf(this.f90543e).hashCode()) * 31) + this.f90540b.hashCode()) * 31;
        Node node = this.f90541c;
        int iHashCode2 = (iHashCode + (node != null ? node.hashCode() : 0)) * 31;
        CompoundWrite compoundWrite = this.f90542d;
        return iHashCode2 + (compoundWrite != null ? compoundWrite.hashCode() : 0);
    }

    public String toString() {
        return "UserWriteRecord{id=" + this.f90539a + " path=" + this.f90540b + " visible=" + this.f90543e + " overwrite=" + this.f90541c + " merge=" + this.f90542d + "}";
    }
}
