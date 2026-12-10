package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r3 */
/* JADX INFO: loaded from: classes10.dex */
public class C24410r3 implements InterfaceC24436s3 {

    /* JADX INFO: renamed from: a */
    public final int f165631a;

    public C24410r3(int i3) {
        this.f165631a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC24436s3 m145760a(InterfaceC24436s3... interfaceC24436s3Arr) {
        return new C24410r3(m145761b(interfaceC24436s3Arr));
    }

    /* JADX INFO: renamed from: b */
    public static int m145761b(InterfaceC24436s3... interfaceC24436s3Arr) {
        int bytesTruncated = 0;
        for (InterfaceC24436s3 interfaceC24436s3 : interfaceC24436s3Arr) {
            if (interfaceC24436s3 != null) {
                bytesTruncated = interfaceC24436s3.getBytesTruncated() + bytesTruncated;
            }
        }
        return bytesTruncated;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24436s3
    public final int getBytesTruncated() {
        return this.f165631a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.f165631a + '}';
    }
}
