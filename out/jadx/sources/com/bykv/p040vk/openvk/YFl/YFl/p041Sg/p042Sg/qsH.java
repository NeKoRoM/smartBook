package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes14.dex */
class qsH {

    /* JADX INFO: renamed from: a */
    private final RandomAccessFile f62167a;

    static class YFl extends Exception {
        YFl(Throwable th) {
            super(th);
        }
    }

    qsH(File file, String str) throws YFl {
        try {
            this.f62167a = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e3) {
            throw new YFl(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    int m55502a(byte[] bArr) throws YFl {
        try {
            return this.f62167a.read(bArr);
        } catch (IOException e3) {
            throw new YFl(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    void m55503b() {
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55643s(this.f62167a);
    }

    /* JADX INFO: renamed from: c */
    void m55504c(long j3) throws YFl {
        try {
            this.f62167a.seek(j3);
        } catch (IOException e3) {
            throw new YFl(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    void m55505d(byte[] bArr, int i3, int i4) throws YFl {
        try {
            this.f62167a.write(bArr, i3, i4);
        } catch (IOException e3) {
            throw new YFl(e3);
        }
    }
}
