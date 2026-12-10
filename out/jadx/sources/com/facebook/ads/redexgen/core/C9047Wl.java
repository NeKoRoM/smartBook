package com.facebook.ads.redexgen.core;

import android.os.ConditionVariable;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9047Wl implements InterfaceC8104HP {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"a", "OPKdUZ", "FA3afr", "VpzN4TRMQVrL1VTjAcAjDBVhYJ", "1", "v", "FJC", "ewZDjNMmwL0Ej173ZiyKA"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final InterfaceC9049Wn A02;
    public final C8112HX A03;
    public final File A04;
    public final HashMap<String, ArrayList<InterfaceC8103HO>> A05;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A07 = new byte[]{Ascii.f52490SO, 33, 32, 59, 39, 42, 61, 111, Ascii.f52483FS, 38, 34, Utf8.REPLACEMENT_BYTE, 35, 42, Ascii.f52482FF, 46, 44, 39, 42, 111, 38, 33, 60, 59, 46, 33, 44, 42, 111, 58, 60, 42, 60, 111, 59, 39, 42, 111, 41, 32, 35, 43, 42, 61, 117, 111, 115, 73, 77, 80, 76, 69, 99, 65, 67, 72, 69, 9, 51, 55, 42, 54, Utf8.REPLACEMENT_BYTE, Ascii.f52481EM, 59, 57, 50, Utf8.REPLACEMENT_BYTE, 116, 51, 52, 51, 46, 51, 59, 54, 51, 32, Utf8.REPLACEMENT_BYTE, 114, 115, 123, 92, 71, 90, 65, 70, 79, 8, 65, 70, 76, 77, 80, 8, 78, 65, 68, 77, 8, 78, 73, 65, 68, 77, 76, 37, 39, 37, 46, 35, 34, Ascii.f52481EM, 37, 41, 40, 50, 35, 40, 50, Ascii.f52481EM, 47, 40, 34, 35, 62, 104, 35, 62, 47};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized void A4j(File file) throws C8102HN {
        AbstractC8120Hf.A04(!this.A01);
        C9046Wk c9046WkA00 = C9046Wk.A00(file, this.A03);
        AbstractC8120Hf.A04(c9046WkA00 != null);
        C8111HW c8111hwA09 = this.A03.A09(c9046WkA00.A04);
        AbstractC8120Hf.A01(c8111hwA09);
        AbstractC8120Hf.A04(c8111hwA09.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA00 = AbstractC8115Ha.A00(c8111hwA09.A05());
            if (jA00 != -1) {
                AbstractC8120Hf.A04(c9046WkA00.A02 + c9046WkA00.A01 <= jA00);
            }
            A0A(c9046WkA00);
            this.A03.A0G();
            notifyAll();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized NavigableSet<C8108HT> A6f(String str) {
        C8111HW c8111hwA09;
        AbstractC8120Hf.A04(!this.A01);
        c8111hwA09 = this.A03.A09(str);
        return (c8111hwA09 == null || c8111hwA09.A0C()) ? new TreeSet() : new TreeSet((Collection) c8111hwA09.A08());
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public C9047Wl(File file, InterfaceC9049Wn interfaceC9049Wn) {
        this(file, interfaceC9049Wn, null, false);
    }

    public C9047Wl(File file, InterfaceC9049Wn interfaceC9049Wn, C8112HX c8112hx) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = interfaceC9049Wn;
            this.A03 = c8112hx;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new C8117Hc(this, A03(57, 24, 14), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 27) + file);
    }

    public C9047Wl(File file, InterfaceC9049Wn interfaceC9049Wn, byte[] bArr, boolean z2) {
        this(file, interfaceC9049Wn, new C8112HX(file, bArr, z2));
    }

    private C9046Wk A00(String str, long j3) throws C8102HN {
        C9046Wk span;
        C8111HW c8111hwA09 = this.A03.A09(str);
        if (c8111hwA09 == null) {
            return C9046Wk.A02(str, j3);
        }
        while (true) {
            span = c8111hwA09.A06(j3);
            if (!span.A05 || span.A03.exists()) {
                break;
            }
            A05();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized C9046Wk AGw(String str, long j3) throws InterruptedException, C8102HN {
        C9046Wk span;
        while (true) {
            span = AGx(str, j3);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized C9046Wk AGx(String str, long j3) throws C8102HN {
        AbstractC8120Hf.A04(!this.A01);
        C9046Wk c9046WkA00 = A00(str, j3);
        if (c9046WkA00.A05) {
            C9046Wk cacheSpan = this.A03.A09(str).A07(c9046WkA00);
            A0C(c9046WkA00, cacheSpan);
            return cacheSpan;
        }
        C8111HW c8111hwA0A = this.A03.A0A(str);
        if (c8111hwA0A.A0D()) {
            return null;
        }
        c8111hwA0A.A0B(true);
        return c9046WkA00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] fileArrListFiles = this.A04.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals(A03(106, 24, 18))) {
                C9046Wk c9046WkA00 = file.length() > 0 ? C9046Wk.A00(file, this.A03) : null;
                if (c9046WkA00 != null) {
                    A0A(c9046WkA00);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (C8102HN e3) {
            Log.e(A03(46, 11, 116), A03(81, 25, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), e3);
        }
    }

    private void A05() throws C8102HN {
        ArrayList arrayList = new ArrayList();
        Iterator<C8111HW> it = this.A03.A0D().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A08;
            if (strArr[4].length() == strArr[3].length()) {
                break;
            }
            A08[7] = "8RyyWH2sXbvtcybyvpgGuaSQPyMb";
            if (!zHasNext) {
                int i3 = 0;
                while (true) {
                    int size = arrayList.size();
                    int i4 = A08[7].length();
                    if (i4 == 7) {
                        String[] strArr2 = A08;
                        strArr2[1] = "FKJgoO";
                        strArr2[2] = "R9ON5m";
                        if (i3 >= size) {
                            break;
                        }
                        A08((C8108HT) arrayList.get(i3), false);
                        i3++;
                    } else {
                        A08[6] = "axYd4LGkVmpVYJMnCXpGOxz9igUktz";
                        if (i3 >= size) {
                            break;
                        }
                        A08((C8108HT) arrayList.get(i3), false);
                        i3++;
                    }
                }
                this.A03.A0F();
                this.A03.A0G();
                return;
            }
            C8111HW next = it.next();
            String[] strArr3 = A08;
            if (strArr3[4].length() == strArr3[3].length()) {
                break;
            }
            String[] strArr4 = A08;
            strArr4[5] = "W";
            strArr4[0] = "2";
            for (C9046Wk c9046Wk : next.A08()) {
                if (!c9046Wk.A03.exists()) {
                    arrayList.add(c9046Wk);
                }
            }
        }
        throw new RuntimeException();
    }

    private void A07(C8108HT c8108ht) {
        ArrayList<InterfaceC8103HO> arrayList = this.A05.get(c8108ht.A04);
        if (arrayList != null) {
            for (int i3 = arrayList.size() - 1; i3 >= 0; i3--) {
                arrayList.get(i3).ADf(this, c8108ht);
            }
        }
        this.A02.ADf(this, c8108ht);
    }

    private void A08(C8108HT c8108ht, boolean z2) throws C8102HN {
        C8111HW c8111hwA09 = this.A03.A09(c8108ht.A04);
        if (c8111hwA09 == null || !c8111hwA09.A0E(c8108ht)) {
            return;
        }
        long j3 = this.A00;
        String[] strArr = A08;
        if (strArr[4].length() != strArr[3].length()) {
            A08[7] = "C0qeCah7HNN5stexeGpu3wCMBFxC7Qm";
            this.A00 = j3 - c8108ht.A01;
            if (z2) {
                try {
                    this.A03.A0H(c8111hwA09.A03);
                    this.A03.A0G();
                } catch (Throwable th) {
                    A07(c8108ht);
                    throw th;
                }
            }
            A07(c8108ht);
            if (A08[7].length() != 7) {
                String[] strArr2 = A08;
                strArr2[1] = "Fhpc7L";
                strArr2[2] = "T7IVuP";
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A0A(C9046Wk c9046Wk) {
        this.A03.A0A(c9046Wk.A04).A09(c9046Wk);
        this.A00 += c9046Wk.A01;
        A0B(c9046Wk);
    }

    private void A0B(C9046Wk c9046Wk) {
        ArrayList<InterfaceC8103HO> arrayList = this.A05.get(c9046Wk.A04);
        if (arrayList != null) {
            for (int i3 = arrayList.size() - 1; i3 >= 0; i3--) {
                arrayList.get(i3).ADe(this, c9046Wk);
            }
        }
        this.A02.ADe(this, c9046Wk);
    }

    private void A0C(C9046Wk c9046Wk, C8108HT c8108ht) {
        ArrayList<InterfaceC8103HO> arrayList = this.A05.get(c9046Wk.A04);
        if (arrayList != null) {
            for (int i3 = arrayList.size() - 1; i3 >= 0; i3--) {
                arrayList.get(i3).ADg(this, c9046Wk, c8108ht);
            }
        }
        this.A02.ADg(this, c9046Wk, c8108ht);
    }

    public static synchronized boolean A0D(File file) {
        if (A06) {
            return true;
        }
        return A09.add(file.getAbsoluteFile());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized void A3w(String str, C8116Hb c8116Hb) throws C8102HN {
        AbstractC8120Hf.A04(!this.A01);
        this.A03.A0I(str, c8116Hb);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized long A6d() {
        AbstractC8120Hf.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized long A6e(String str, long j3, long j4) {
        C8111HW cachedContent;
        AbstractC8120Hf.A04(!this.A01);
        cachedContent = this.A03.A09(str);
        return cachedContent != null ? cachedContent.A04(j3, j4) : -j4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized long A6u(String str) {
        return AbstractC8115Ha.A00(A6v(str));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized InterfaceC8114HZ A6v(String str) {
        AbstractC8120Hf.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized void AF2(C8108HT c8108ht) {
        AbstractC8120Hf.A04(!this.A01);
        C8111HW c8111hwA09 = this.A03.A09(c8108ht.A04);
        AbstractC8120Hf.A01(c8111hwA09);
        AbstractC8120Hf.A04(c8111hwA09.A0D());
        c8111hwA09.A0B(false);
        this.A03.A0H(c8111hwA09.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized void AFc(C8108HT c8108ht) throws C8102HN {
        AbstractC8120Hf.A04(!this.A01);
        A08(c8108ht, true);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized void AGN(String str, long j3) throws C8102HN {
        C8116Hb mutations = new C8116Hb();
        AbstractC8115Ha.A05(mutations, j3);
        A3w(str, mutations);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8104HP
    public final synchronized File AGu(String str, long j3, long j4) throws C8102HN {
        C8111HW c8111hwA09;
        AbstractC8120Hf.A04(!this.A01);
        c8111hwA09 = this.A03.A09(str);
        AbstractC8120Hf.A01(c8111hwA09);
        AbstractC8120Hf.A04(c8111hwA09.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.ADh(this, str, j3, j4);
        return C9046Wk.A04(this.A04, c8111hwA09.A02, j3, System.currentTimeMillis());
    }
}
