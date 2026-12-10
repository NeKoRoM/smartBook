package net.lingala.zip4j.exception;

/* JADX INFO: loaded from: classes5.dex */
public class ZipException extends Exception {

    /* JADX INFO: renamed from: b */
    private int f183583b;

    public ZipException() {
        this.f183583b = -1;
    }

    public ZipException(String str) {
        super(str);
        this.f183583b = -1;
    }

    public ZipException(String str, int i3) {
        super(str);
        this.f183583b = i3;
    }

    public ZipException(String str, Throwable th) {
        super(str, th);
        this.f183583b = -1;
    }

    public ZipException(String str, Throwable th, int i3) {
        super(str, th);
        this.f183583b = i3;
    }

    public ZipException(Throwable th) {
        super(th);
        this.f183583b = -1;
    }
}
