package com.facebook.ads.redexgen.core;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9071X9 implements InterfaceC8078Gz {
    public static byte[] A07;
    public static String[] A08 = {"Qq", "sLav", "xXJIeuat1Un3oETUCUBgWYVlLTYdvUXR", "pXicUG6N1XHbCG5QhjJ94uJ", "HKhocTo1", "Z1k35KQ5uMLjnmzbQjJ", "rJGKNzEqvOEIyk4kxb4", "sIOIMXdckNxf1vD7TuVkHKtZXYRsYSsj"};
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public FileInputStream A03;
    public boolean A04;
    public final ContentResolver A05;
    public final InterfaceC8100HL<? super C9071X9> A06;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{105, 69, 95, 70, 78, 10, 68, 69, 94, 10, 69, 90, 79, 68, 10, 76, 67, 70, 79, 10, 78, 79, 89, 73, 88, 67, 90, 94, 69, 88, 10, 76, 69, 88, Ascii.DLE, 10, 50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws C8074Gv {
        try {
            this.A02 = c8082h3.A04;
            this.A01 = this.A05.openAssetFileDescriptor(this.A02, A00(36, 1, 106));
            if (this.A01 == null) {
                throw new FileNotFoundException(A00(0, 36, 0) + this.A02);
            }
            this.A03 = new FileInputStream(this.A01.getFileDescriptor());
            long startOffset = this.A01.getStartOffset();
            long jSkip = this.A03.skip(c8082h3.A03 + startOffset) - startOffset;
            if (jSkip != c8082h3.A03) {
                throw new EOFException();
            }
            if (c8082h3.A02 != -1) {
                this.A00 = c8082h3.A02;
            } else {
                long length = this.A01.getLength();
                if (length == -1) {
                    FileChannel channel = this.A03.getChannel();
                    long size = channel.size();
                    this.A00 = size != 0 ? size - channel.position() : -1L;
                } else {
                    this.A00 = length - jSkip;
                }
            }
            this.A04 = true;
            if (this.A06 != null) {
                this.A06.ADs(this, c8082h3);
            }
            return this.A00;
        } catch (IOException e3) {
            throw new C8074Gv(e3);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.ContentDataSource> */
    public C9071X9(Context context, InterfaceC8100HL<? super C9071X9> interfaceC8100HL) {
        this.A05 = context.getContentResolver();
        this.A06 = interfaceC8100HL;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A02;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004b */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws C8074Gv {
        this.A02 = null;
        try {
            if (this.A03 != null) {
                this.A03.close();
            }
            this.A03 = null;
            try {
                try {
                    if (this.A01 != null) {
                        this.A01.close();
                    }
                    this.A01 = null;
                    if (this.A04) {
                        this.A04 = false;
                        if (this.A06 != null) {
                            this.A06.ADr(this);
                        }
                    }
                } catch (IOException e3) {
                    throw new C8074Gv(e3);
                }
            } catch (Throwable th) {
                this.A01 = null;
                if (this.A04) {
                    this.A04 = false;
                    if (this.A06 != null) {
                        this.A06.ADr(this);
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new C8074Gv(e4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        if (this.A00 == 0) {
            return -1;
        }
        try {
            if (this.A00 != -1) {
                i4 = (int) Math.min(this.A00, i4);
            }
            int i5 = this.A03.read(bArr, i3, i4);
            if (i5 == -1) {
                if (this.A00 == -1) {
                    return -1;
                }
                throw new C8074Gv(new EOFException());
            }
            if (this.A00 != -1) {
                this.A00 -= (long) i5;
            }
            if (this.A06 != null) {
                this.A06.ABS(this, i5);
            }
            return i5;
        } catch (IOException e3) {
            throw new C8074Gv(e3);
        }
    }
}
