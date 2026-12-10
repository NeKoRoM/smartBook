package net.lingala.zip4j.crypto.PBKDF2;

/* JADX INFO: loaded from: classes10.dex */
public class PBKDF2Parameters {

    /* JADX INFO: renamed from: a */
    protected byte[] f183562a;

    /* JADX INFO: renamed from: b */
    protected int f183563b;

    /* JADX INFO: renamed from: c */
    protected String f183564c;

    /* JADX INFO: renamed from: d */
    protected String f183565d;

    /* JADX INFO: renamed from: e */
    protected byte[] f183566e = null;

    public PBKDF2Parameters(String str, String str2, byte[] bArr, int i3) {
        this.f183564c = str;
        this.f183565d = str2;
        this.f183562a = bArr;
        this.f183563b = i3;
    }

    /* JADX INFO: renamed from: a */
    public String m161230a() {
        return this.f183564c;
    }

    /* JADX INFO: renamed from: b */
    public String m161231b() {
        return this.f183565d;
    }

    /* JADX INFO: renamed from: c */
    public int m161232c() {
        return this.f183563b;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m161233d() {
        return this.f183562a;
    }
}
