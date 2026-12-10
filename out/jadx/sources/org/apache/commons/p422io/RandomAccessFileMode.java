package org.apache.commons.p422io;

import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes10.dex */
public enum RandomAccessFileMode {
    READ_ONLY("r"),
    READ_WRITE("rw"),
    READ_WRITE_SYNC_ALL("rws"),
    READ_WRITE_SYNC_CONTENT("rwd");


    /* JADX INFO: renamed from: b */
    private final String f184650b;

    RandomAccessFileMode(String str) {
        this.f184650b = str;
    }

    /* JADX INFO: renamed from: b */
    public RandomAccessFile m162281b(File file) {
        return new RandomAccessFile(file, this.f184650b);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f184650b;
    }
}
