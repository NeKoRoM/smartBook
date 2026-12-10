package androidx.browser.trusted;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class TokenContents {

    /* JADX INFO: renamed from: a */
    private final byte[] f3799a;

    /* JADX INFO: renamed from: b */
    private String f3800b;

    /* JADX INFO: renamed from: c */
    private List f3801c;

    private TokenContents(byte[] bArr, String str, List list) {
        this.f3799a = bArr;
        this.f3800b = str;
        this.f3801c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            this.f3801c.add(Arrays.copyOf(bArr2, bArr2.length));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m2086b(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i3 = 0; i3 < Math.min(bArr.length, bArr2.length); i3++) {
            byte b3 = bArr[i3];
            byte b4 = bArr2[i3];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    static TokenContents m2087c(String str, List list) {
        return new TokenContents(m2088d(str, list), str, list);
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m2088d(String str, List list) throws IOException {
        Collections.sort(list, new Comparator() { // from class: androidx.browser.trusted.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TokenContents.m2086b((byte[]) obj, (byte[]) obj2);
            }
        });
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: g */
    private void m2089g() throws IOException {
        if (this.f3800b != null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.f3799a));
        this.f3800b = dataInputStream.readUTF();
        int i3 = dataInputStream.readInt();
        this.f3801c = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = dataInputStream.readInt();
            byte[] bArr = new byte[i5];
            if (dataInputStream.read(bArr) != i5) {
                throw new IllegalStateException("Could not read fingerprint");
            }
            this.f3801c.add(bArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public byte[] m2090e(int i3) throws IOException {
        m2089g();
        List list = this.f3801c;
        if (list != null) {
            return Arrays.copyOf((byte[]) list.get(i3), ((byte[]) this.f3801c.get(i3)).length);
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TokenContents.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3799a, ((TokenContents) obj).f3799a);
    }

    /* JADX INFO: renamed from: f */
    public String m2091f() throws IOException {
        m2089g();
        String str = this.f3800b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return Arrays.hashCode(this.f3799a);
    }
}
