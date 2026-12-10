package org.apache.commons.p422io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import org.apache.commons.p422io.ByteOrderMark;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes14.dex */
public class BOMInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: k */
    private static final Comparator f184880k = Comparator.comparing(new Function() { // from class: org.apache.commons.io.input.g
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Integer.valueOf(((ByteOrderMark) obj).m162178c());
        }
    }).reversed();

    /* JADX INFO: renamed from: b */
    private final List f184881b;

    /* JADX INFO: renamed from: c */
    private ByteOrderMark f184882c;

    /* JADX INFO: renamed from: d */
    private int f184883d;

    /* JADX INFO: renamed from: f */
    private int f184884f;

    /* JADX INFO: renamed from: g */
    private int[] f184885g;

    /* JADX INFO: renamed from: h */
    private final boolean f184886h;

    /* JADX INFO: renamed from: i */
    private boolean f184887i;

    /* JADX INFO: renamed from: j */
    private int f184888j;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder extends AbstractStreamBuilder<BOMInputStream, Builder> {

        /* JADX INFO: renamed from: m */
        private static final ByteOrderMark[] f184889m = {ByteOrderMark.f184558d};

        /* JADX INFO: renamed from: k */
        private ByteOrderMark[] f184890k;

        /* JADX INFO: renamed from: l */
        private boolean f184891l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public BOMInputStream get() {
            return new BOMInputStream(m162312m(), this.f184891l, this.f184890k);
        }
    }

    public BOMInputStream(InputStream inputStream, boolean z2, ByteOrderMark... byteOrderMarkArr) {
        super(inputStream);
        if (IOUtils.m162246A(byteOrderMarkArr) == 0) {
            throw new IllegalArgumentException("No BOMs specified");
        }
        this.f184886h = z2;
        List listAsList = Arrays.asList(byteOrderMarkArr);
        listAsList.sort(f184880k);
        this.f184881b = listAsList;
    }

    /* JADX INFO: renamed from: e */
    private ByteOrderMark m162621e() {
        return (ByteOrderMark) this.f184881b.stream().filter(new Predicate() { // from class: org.apache.commons.io.input.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f185095a.m162622i((ByteOrderMark) obj);
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m162622i(ByteOrderMark byteOrderMark) {
        for (int i3 = 0; i3 < byteOrderMark.m162178c(); i3++) {
            if (byteOrderMark.m162176a(i3) != this.f184885g[i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private int m162623j() {
        m162624g();
        int i3 = this.f184883d;
        if (i3 >= this.f184884f) {
            return -1;
        }
        int[] iArr = this.f184885g;
        this.f184883d = i3 + 1;
        return iArr[i3];
    }

    /* JADX INFO: renamed from: g */
    public ByteOrderMark m162624g() {
        if (this.f184885g == null) {
            this.f184884f = 0;
            this.f184885g = new int[((ByteOrderMark) this.f184881b.get(0)).m162178c()];
            int i3 = 0;
            while (true) {
                int[] iArr = this.f184885g;
                if (i3 >= iArr.length) {
                    break;
                }
                iArr[i3] = ((FilterInputStream) this).in.read();
                this.f184884f++;
                if (this.f184885g[i3] < 0) {
                    break;
                }
                i3++;
            }
            ByteOrderMark byteOrderMarkM162621e = m162621e();
            this.f184882c = byteOrderMarkM162621e;
            if (byteOrderMarkM162621e != null && !this.f184886h) {
                if (byteOrderMarkM162621e.m162178c() < this.f184885g.length) {
                    this.f184883d = this.f184882c.m162178c();
                } else {
                    this.f184884f = 0;
                }
            }
        }
        return this.f184882c;
    }

    /* JADX INFO: renamed from: h */
    public String m162625h() {
        m162624g();
        ByteOrderMark byteOrderMark = this.f184882c;
        if (byteOrderMark == null) {
            return null;
        }
        return byteOrderMark.m162177b();
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        this.f184888j = this.f184883d;
        this.f184887i = this.f184885g == null;
        ((FilterInputStream) this).in.mark(i3);
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int iM162623j = m162623j();
        return iM162623j >= 0 ? iM162623j : ((FilterInputStream) this).in.read();
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int iM162623j = 0;
        int i5 = 0;
        while (i4 > 0 && iM162623j >= 0) {
            iM162623j = m162623j();
            if (iM162623j >= 0) {
                bArr[i3] = (byte) (iM162623j & 255);
                i4--;
                i5++;
                i3++;
            }
        }
        int i6 = ((FilterInputStream) this).in.read(bArr, i3, i4);
        if (i6 >= 0) {
            return i5 + i6;
        }
        if (i5 > 0) {
            return i5;
        }
        return -1;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            this.f184883d = this.f184888j;
            if (this.f184887i) {
                this.f184885g = null;
            }
            ((FilterInputStream) this).in.reset();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        long j4;
        int i3 = 0;
        while (true) {
            j4 = i3;
            if (j3 <= j4 || m162623j() < 0) {
                break;
            }
            i3++;
        }
        return ((FilterInputStream) this).in.skip(j3 - j4) + j4;
    }
}
