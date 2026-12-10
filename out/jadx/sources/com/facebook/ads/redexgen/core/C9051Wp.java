package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9051Wp implements InterfaceC8078Gz {
    public static byte[] A0L;
    public static String[] A0M = {"UrMCnkXccBalFC8HN9WCBLbox3X", "dRv2Z9", "bDdSrUcUzo1kmxfMgj3oH3iXU8Cz", "fEcMQ3SzKJYU9tWNHDoWDVYLkgWB8X3t", "PaXpl3O9a7f217zDSW3nSwn08nRWKu6e", "5K8mm", "Bluxfawih5IcbVckq", "oeBNeOrgZeyvX0HRTMFnCChFZXWKqMG2"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public InterfaceC8078Gz A07;
    public C8108HT A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final InterfaceC8078Gz A0D;
    public final InterfaceC8078Gz A0E;
    public final InterfaceC8078Gz A0F;
    public final InterfaceC8104HP A0G;
    public final InterfaceC8106HR A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0M[7].charAt(18) == 'n') {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[5] = "1vZeu";
            strArr[1] = "9LB3fH";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i7 = (bArrCopyOfRange[i6] - i5) - 75;
            String[] strArr2 = A0M;
            if (strArr2[5].length() == strArr2[1].length()) {
                throw new RuntimeException();
            }
            A0M[2] = "cFY8xftPDAVu85oO173navidMiHt";
            bArrCopyOfRange[i6] = (byte) i7;
            i6++;
        }
    }

    public static void A06() {
        A0L = new byte[]{-51, -52, -95, -65, -63, -58, -61, -62, -96, -41, -46, -61, -47, -80, -61, -65, -62};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        try {
            this.A09 = AbstractC8110HV.A02(c8082h3);
            this.A06 = c8082h3.A04;
            this.A05 = A01(this.A0G, this.A09, this.A06);
            this.A00 = c8082h3.A00;
            this.A03 = c8082h3.A03;
            this.A0B = A00(c8082h3) != -1;
            boolean z2 = this.A0B;
            if (c8082h3.A02 != -1 || this.A0B) {
                this.A01 = c8082h3.A02;
            } else {
                this.A01 = this.A0G.A6u(this.A09);
                if (this.A01 != -1) {
                    this.A01 -= c8082h3.A03;
                    if (this.A01 <= 0) {
                        throw new C8079H0(0);
                    }
                }
            }
            A08(false);
            return this.A01;
        } catch (IOException e3) {
            A07(e3);
            throw e3;
        }
    }

    static {
        A06();
    }

    public C9051Wp(InterfaceC8104HP interfaceC8104HP, InterfaceC8078Gz interfaceC8078Gz, InterfaceC8078Gz interfaceC8078Gz2, InterfaceC8076Gx interfaceC8076Gx, int i3, InterfaceC8106HR interfaceC8106HR) {
        this.A0G = interfaceC8104HP;
        this.A0D = interfaceC8078Gz2;
        this.A0I = (i3 & 1) != 0;
        this.A0K = (i3 & 2) != 0;
        this.A0J = (i3 & 4) != 0;
        this.A0F = interfaceC8078Gz;
        if (interfaceC8076Gx != null) {
            this.A0E = new C9054Ws(interfaceC8078Gz, interfaceC8076Gx);
        } else {
            this.A0E = null;
        }
        this.A0H = interfaceC8106HR;
    }

    private int A00(C8082H3 c8082h3) {
        if (this.A0K && this.A0C) {
            return 0;
        }
        if (this.A0J && c8082h3.A02 == -1) {
            return 1;
        }
        return -1;
    }

    public static Uri A01(InterfaceC8104HP interfaceC8104HP, String str, Uri uri) {
        InterfaceC8114HZ contentMetadata = interfaceC8104HP.A6v(str);
        Uri uriA01 = AbstractC8115Ha.A01(contentMetadata);
        return uriA01 == null ? uri : uriA01;
    }

    private void A03() throws IOException {
        if (this.A07 == null) {
            return;
        }
        try {
            this.A07.close();
            this.A07 = null;
            if (A0M[0].length() == 24) {
                throw new RuntimeException();
            }
            A0M[6] = "QoSQ";
            this.A0A = false;
            if (this.A08 != null) {
                this.A0G.AF2(this.A08);
                this.A08 = null;
            }
        } catch (Throwable th) {
            this.A07 = null;
            this.A0A = false;
            if (this.A08 != null) {
                this.A0G.AF2(this.A08);
                this.A08 = null;
            }
            throw th;
        }
    }

    private void A04() {
        if (0 != 0 && this.A04 > 0) {
            this.A0G.A6d();
            throw new NullPointerException(A02(0, 17, 19));
        }
    }

    private void A05() throws IOException {
        this.A01 = 0L;
        if (A0C()) {
            this.A0G.AGN(this.A09, this.A03);
        }
    }

    private void A07(IOException iOException) {
        if (A0A() || (iOException instanceof C8102HN)) {
            this.A0C = true;
        }
    }

    private void A08(boolean z2) throws IOException {
        C8108HT c8108htAGw;
        long jMin;
        C8082H3 c8082h3;
        InterfaceC8078Gz nextDataSource;
        long j3;
        if (this.A0B) {
            c8108htAGw = null;
        } else if (this.A0I) {
            try {
                c8108htAGw = this.A0G.AGw(this.A09, this.A03);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            c8108htAGw = this.A0G.AGx(this.A09, this.A03);
        }
        if (c8108htAGw == null) {
            nextDataSource = this.A0F;
            c8082h3 = new C8082H3(this.A06, this.A03, this.A01, this.A09, this.A00);
        } else if (c8108htAGw.A05) {
            Uri uriFromFile = Uri.fromFile(c8108htAGw.A03);
            long j4 = this.A03 - c8108htAGw.A02;
            long jMin2 = c8108htAGw.A01 - j4;
            if (this.A01 != -1) {
                jMin2 = Math.min(jMin2, this.A01);
            }
            c8082h3 = new C8082H3(uriFromFile, this.A03, j4, jMin2, this.A09, this.A00);
            nextDataSource = this.A0D;
        } else {
            if (c8108htAGw.A02()) {
                jMin = this.A01;
            } else {
                jMin = c8108htAGw.A01;
                if (this.A01 != -1) {
                    long length = this.A01;
                    jMin = Math.min(jMin, length);
                }
            }
            c8082h3 = new C8082H3(this.A06, this.A03, jMin, this.A09, this.A00);
            if (this.A0E != null) {
                nextDataSource = this.A0E;
            } else {
                nextDataSource = this.A0F;
                this.A0G.AF2(c8108htAGw);
                c8108htAGw = null;
            }
        }
        if (!this.A0B && nextDataSource == this.A0F) {
            long j5 = this.A03;
            if (A0M[6].length() != 12) {
                A0M[6] = "p5EQIcrIdk611KGKEjqGxcWasTL";
                j3 = j5 + 102400;
            }
            throw new RuntimeException();
        }
        j3 = Long.MAX_VALUE;
        this.A02 = j3;
        if (z2) {
            AbstractC8120Hf.A04(A09());
            if (nextDataSource == this.A0F) {
                return;
            }
            try {
                A03();
            } catch (Throwable th) {
                if (c8108htAGw.A01()) {
                    this.A0G.AF2(c8108htAGw);
                }
                throw th;
            }
        }
        if (c8108htAGw != null && c8108htAGw.A01()) {
            this.A08 = c8108htAGw;
        }
        this.A07 = nextDataSource;
        this.A0A = c8082h3.A02 == -1;
        long jAEE = nextDataSource.AEE(c8082h3);
        C8116Hb mutations = new C8116Hb();
        if (this.A0A && jAEE != -1) {
            this.A01 = jAEE;
            long length2 = this.A03;
            if (A0M[2].length() == 28) {
                String[] strArr = A0M;
                strArr[3] = "FVh5FgWCovtJ16SB4dV0NFQsQCOStobl";
                strArr[4] = "W34lmKPADTxVjAICliDlMevzRY7gU29F";
                AbstractC8115Ha.A05(mutations, length2 + this.A01);
            }
            throw new RuntimeException();
        }
        if (A0B()) {
            this.A05 = this.A07.A8c();
            if (true ^ this.A06.equals(this.A05)) {
                AbstractC8115Ha.A06(mutations, this.A05);
            } else {
                AbstractC8115Ha.A04(mutations);
            }
        }
        boolean isRedirected = A0C();
        if (isRedirected) {
            this.A0G.A3w(this.A09, mutations);
        }
    }

    private boolean A09() {
        return this.A07 == this.A0F;
    }

    private boolean A0A() {
        return this.A07 == this.A0D;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        return this.A07 == this.A0E;
    }

    public static boolean A0D(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof C8079H0) && ((C8079H0) cause).A00 == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        try {
            A03();
        } catch (IOException e3) {
            A07(e3);
            throw e3;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        if (this.A01 == 0) {
            return -1;
        }
        try {
            if (this.A03 >= this.A02) {
                A08(true);
            }
            int i5 = this.A07.read(bArr, i3, i4);
            if (i5 != -1) {
                if (A0A()) {
                    this.A04 += (long) i5;
                }
                this.A03 += (long) i5;
                if (this.A01 != -1) {
                    this.A01 -= (long) i5;
                }
            } else if (this.A0A) {
                A05();
            } else if (this.A01 > 0 || this.A01 == -1) {
                A03();
                A08(false);
                return read(bArr, i3, i4);
            }
            return i5;
        } catch (IOException e3) {
            if (this.A0A) {
                boolean zA0D = A0D(e3);
                String[] strArr = A0M;
                if (strArr[5].length() == strArr[1].length()) {
                    throw new RuntimeException();
                }
                A0M[6] = "d45piyjFs6M";
                if (zA0D) {
                    A05();
                    return -1;
                }
            }
            A07(e3);
            throw e3;
        }
    }
}
