package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.66 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C744466 extends AbstractC7937Ee implements Handler.Callback {
    public static String[] A0D = {"3hA3hEaqtnmobtKNR2kBBTtved21rXwe", "d00WeJBXtxGdjHumPCogae6hmL", "V3BKelPK", "LQ7ajOPvMri4UVBGHGKq5A2XMp5US8wn", "aO3vNkBPz686GW1RQIhbehKuZYa8jCXF", "", "AGk0mWwzzGVlhCwytPNvLIpQoO", "GzTesuYtGJubeKMXgzMFnLbwnyU"};
    public int A00;
    public int A01;
    public Format A02;
    public InterfaceC9088XQ A03;
    public C7878DO A04;
    public AbstractC7876DM A05;
    public AbstractC7876DM A06;
    public boolean A07;
    public boolean A08;
    public final Handler A09;
    public final C76649u A0A;
    public final InterfaceC8014Fv A0B;
    public final InterfaceC8015Fw A0C;

    public C744466(InterfaceC8015Fw interfaceC8015Fw, Looper looper) {
        this(interfaceC8015Fw, looper, InterfaceC8014Fv.A00);
    }

    public C744466(InterfaceC8015Fw interfaceC8015Fw, Looper looper, InterfaceC8014Fv interfaceC8014Fv) {
        super(3);
        this.A0C = (InterfaceC8015Fw) AbstractC8120Hf.A01(interfaceC8015Fw);
        this.A09 = looper == null ? null : new Handler(looper, this);
        this.A0B = interfaceC8014Fv;
        this.A0A = new C76649u();
    }

    private long A00() {
        if (this.A01 == -1 || this.A01 >= this.A06.A7P()) {
            return Long.MAX_VALUE;
        }
        return this.A06.A7O(this.A01);
    }

    private void A01() {
        A06(Collections.emptyList());
    }

    private void A02() {
        this.A04 = null;
        this.A01 = -1;
        if (this.A06 != null) {
            this.A06.A08();
            this.A06 = null;
        }
        if (this.A05 != null) {
            this.A05.A08();
            this.A05 = null;
        }
    }

    private void A03() {
        A02();
        this.A03.AEy();
        this.A03 = null;
        this.A00 = 0;
    }

    private void A04() {
        A03();
        this.A03 = this.A0B.A4v(this.A02);
    }

    private void A05(List<C8011Fs> list) {
        this.A0C.ABg(list);
    }

    private void A06(List<C8011Fs> list) {
        if (this.A09 != null) {
            this.A09.obtainMessage(0, list).sendToTarget();
        } else {
            A05(list);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A15() {
        this.A02 = null;
        A01();
        A03();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A16(long j3, boolean z2) {
        A01();
        this.A07 = false;
        this.A08 = false;
        if (this.A00 != 0) {
            A04();
        } else {
            A02();
            this.A03.flush();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A18(Format[] formatArr, long j3) throws C76529h {
        this.A02 = formatArr[0];
        if (this.A03 != null) {
            this.A00 = 1;
        } else {
            this.A03 = this.A0B.A4v(this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A9Q() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A9b() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AFe(long j3, long j4) throws Exception {
        AbstractC7876DM abstractC7876DM;
        String[] strArr;
        if (this.A08) {
            return;
        }
        if (this.A05 == null) {
            this.A03.AGb(j3);
            try {
                this.A05 = this.A03.A5R();
            } catch (C8013Fu e3) {
                throw C76529h.A01(e3, A0z());
            }
        }
        if (A8P() != 2) {
            return;
        }
        boolean z2 = false;
        AbstractC7876DM abstractC7876DM2 = this.A06;
        String[] strArr2 = A0D;
        if (strArr2[5].length() == strArr2[2].length()) {
            throw new RuntimeException();
        }
        A0D[7] = "HaKpHtSAcDStHfDy2x825hXC7ny";
        if (abstractC7876DM2 != null) {
            long jA00 = A00();
            while (jA00 <= j3) {
                this.A01++;
                jA00 = A00();
                z2 = true;
            }
        }
        if (this.A05 != null) {
            boolean textRendererNeedsUpdate = this.A05.A04();
            if (!textRendererNeedsUpdate) {
                long j5 = ((AbstractC9178Yv) this.A05).A01;
                if (A0D[4].charAt(24) != 'c') {
                    String[] strArr3 = A0D;
                    strArr3[5] = "";
                    strArr3[2] = "4FVTQdFf";
                    if (j5 <= j3) {
                        abstractC7876DM = this.A06;
                        strArr = A0D;
                        if (strArr[1].length() != strArr[6].length()) {
                            String[] strArr4 = A0D;
                            strArr4[5] = "";
                            strArr4[2] = "cCkc8Lor";
                            if (abstractC7876DM != null) {
                                this.A06.A08();
                            }
                        } else {
                            String[] strArr5 = A0D;
                            strArr5[5] = "";
                            strArr5[2] = "MHQEiJiB";
                            if (abstractC7876DM != null) {
                                this.A06.A08();
                            }
                        }
                        this.A06 = this.A05;
                        this.A05 = null;
                        this.A01 = this.A06.A7r(j3);
                        z2 = true;
                    }
                } else if (j5 <= j3) {
                    abstractC7876DM = this.A06;
                    strArr = A0D;
                    if (strArr[1].length() != strArr[6].length()) {
                        String[] strArr6 = A0D;
                        strArr6[5] = "";
                        strArr6[2] = "cCkc8Lor";
                        if (abstractC7876DM != null) {
                            this.A06.A08();
                        }
                    } else {
                        String[] strArr7 = A0D;
                        strArr7[5] = "";
                        strArr7[2] = "MHQEiJiB";
                        if (abstractC7876DM != null) {
                            this.A06.A08();
                        }
                    }
                    this.A06 = this.A05;
                    this.A05 = null;
                    this.A01 = this.A06.A7r(j3);
                    z2 = true;
                }
            } else if (!z2 && A00() == Long.MAX_VALUE) {
                if (this.A00 == 2) {
                    A04();
                } else {
                    A02();
                    if (A0D[4].charAt(24) == 'c') {
                        throw new RuntimeException();
                    }
                    String[] strArr8 = A0D;
                    strArr8[5] = "";
                    strArr8[2] = "Cihemvvi";
                    this.A08 = true;
                }
            }
        }
        if (z2) {
            A06(this.A06.A6x(j3));
        }
        if (this.A00 == 2) {
            return;
        }
        while (true) {
            try {
                boolean textRendererNeedsUpdate2 = this.A07;
                if (!textRendererNeedsUpdate2) {
                    if (this.A04 == null) {
                        this.A04 = this.A03.A5Q();
                        if (this.A04 == null) {
                            return;
                        }
                    }
                    if (this.A00 == 1) {
                        this.A04.A02(4);
                        this.A03.AEj(this.A04);
                        this.A04 = null;
                        this.A00 = 2;
                        return;
                    }
                    int iA11 = A11(this.A0A, this.A04, false);
                    if (iA11 == -4) {
                        boolean textRendererNeedsUpdate3 = this.A04.A04();
                        if (textRendererNeedsUpdate3) {
                            this.A07 = true;
                        } else {
                            this.A04.A00 = this.A0A.A00.A0G;
                            this.A04.A08();
                        }
                        this.A03.AEj(this.A04);
                        this.A04 = null;
                    } else if (iA11 == -3) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (C8013Fu e4) {
                throw C76529h.A01(e4, A0z());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7685AF
    public final int AH6(Format format) {
        if (this.A0B.AH7(format)) {
            return AbstractC7937Ee.A0y(null, format.A0H) ? 4 : 2;
        }
        if (!AbstractC8138Hx.A0A(format.A0O)) {
            return 0;
        }
        if (A0D[4].charAt(24) == 'c') {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[5] = "";
        strArr[2] = "jIB0EZuh";
        return 1;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                List<C8011Fs> list = (List) message.obj;
                if (A0D[4].charAt(24) == 'c') {
                    throw new RuntimeException();
                }
                String[] strArr = A0D;
                strArr[1] = "331Gsuq8S7wfWBS8jIctkbUTPr";
                strArr[6] = "KHUhuMJXaiRGhsQX4fJpTr5XSi";
                A05(list);
                return true;
            default:
                throw new IllegalStateException();
        }
    }
}
