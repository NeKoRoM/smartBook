package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class Table {

    /* JADX INFO: renamed from: a */
    protected int f37456a;

    /* JADX INFO: renamed from: b */
    protected ByteBuffer f37457b;

    /* JADX INFO: renamed from: c */
    private int f37458c;

    /* JADX INFO: renamed from: d */
    private int f37459d;

    /* JADX INFO: renamed from: e */
    Utf8 f37460e = Utf8.m30625a();

    /* JADX INFO: renamed from: androidx.emoji2.text.flatbuffer.Table$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C22891 implements Comparator<Integer> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ByteBuffer f37461b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Table f37462c;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return this.f37462c.m30623f(num, num2, this.f37461b);
        }
    }

    /* JADX INFO: renamed from: a */
    protected int m30618a(int i3) {
        return i3 + this.f37457b.getInt(i3);
    }

    /* JADX INFO: renamed from: b */
    protected int m30619b(int i3) {
        if (i3 < this.f37459d) {
            return this.f37457b.getShort(this.f37458c + i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m30620c(int i3, ByteBuffer byteBuffer) {
        this.f37457b = byteBuffer;
        if (byteBuffer == null) {
            this.f37456a = 0;
            this.f37458c = 0;
            this.f37459d = 0;
        } else {
            this.f37456a = i3;
            int i4 = i3 - byteBuffer.getInt(i3);
            this.f37458c = i4;
            this.f37459d = this.f37457b.getShort(i4);
        }
    }

    /* JADX INFO: renamed from: d */
    protected int m30621d(int i3) {
        int i4 = i3 + this.f37456a;
        return i4 + this.f37457b.getInt(i4) + 4;
    }

    /* JADX INFO: renamed from: e */
    protected int m30622e(int i3) {
        int i4 = i3 + this.f37456a;
        return this.f37457b.getInt(i4 + this.f37457b.getInt(i4));
    }

    /* JADX INFO: renamed from: f */
    protected int m30623f(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }
}
