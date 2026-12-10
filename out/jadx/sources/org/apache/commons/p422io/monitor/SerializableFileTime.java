package org.apache.commons.p422io.monitor;

import java.io.Serializable;
import java.nio.file.attribute.FileTime;
import java.util.Objects;
import org.apache.commons.p422io.file.attribute.FileTimes;

/* JADX INFO: loaded from: classes5.dex */
final class SerializableFileTime implements Serializable {

    /* JADX INFO: renamed from: c */
    static final SerializableFileTime f185149c = new SerializableFileTime(FileTimes.f184751a);

    /* JADX INFO: renamed from: b */
    private FileTime f185150b;

    public SerializableFileTime(FileTime fileTime) {
        Objects.requireNonNull(fileTime);
        this.f185150b = AbstractC25660k.m162880a(fileTime);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SerializableFileTime) {
            return Objects.equals(this.f185150b, ((SerializableFileTime) obj).f185150b);
        }
        return false;
    }

    public int hashCode() {
        return this.f185150b.hashCode();
    }

    public String toString() {
        return this.f185150b.toString();
    }
}
