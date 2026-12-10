package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9115Xu implements InterfaceC7865DB {
    public static String[] A05 = {"aP5GMSbD9QVFje8cvlJudvi", "v6g8RP6NFwbqUpEKT7m8cJ2SogJSEfCl", "rQjBsbRQOzHAzNkuuqgehlew1XIqGU75", "eWDxd4p30EKOq2xQ4gEUcg97qw6dkh7r", "MMC4dVZNvWGdUjptuQtqV3wHkQKcWIXe", "aXp7xXci8Aq", "23LTrnxfULtk6fqi77xeMop", "anndeE2GIgf"};
    public final int A00;
    public final /* synthetic */ C9114Xt A04;
    public final C8144I3 A03 = new C8144I3(new byte[5]);
    public final SparseArray<InterfaceC7872DI> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A4n(C8145I4 c8145i4) {
        C8157IG c8157ig;
        if (c8145i4.A0E() != 2) {
            return;
        }
        if (this.A04.A05 == 1 || this.A04.A05 == 2 || this.A04.A01 == 1) {
            c8157ig = (C8157IG) this.A04.A0B.get(0);
        } else {
            c8157ig = new C8157IG(((C8157IG) this.A04.A0B.get(0)).A03());
            this.A04.A0B.add(c8157ig);
        }
        c8145i4.A0Z(2);
        int iA0I = c8145i4.A0I();
        int i3 = 5;
        c8145i4.A0Z(5);
        c8145i4.A0a(this.A03, 2);
        int i4 = 4;
        this.A03.A08(4);
        int i5 = 12;
        c8145i4.A0Z(this.A03.A04(12));
        int i6 = 21;
        if (this.A04.A05 == 2 && this.A04.A03 == null) {
            this.A04.A03 = this.A04.A09.A55(21, new C7869DF(21, null, null, new byte[0]));
            this.A04.A03.A9F(c8157ig, this.A04.A02, new C7871DH(iA0I, 21, Segment.SIZE));
        }
        this.A01.clear();
        this.A02.clear();
        int iA04 = c8145i4.A04();
        while (iA04 > 0) {
            c8145i4.A0a(this.A03, i3);
            int iA05 = this.A03.A04(8);
            this.A03.A08(3);
            int iA06 = this.A03.A04(13);
            this.A03.A08(i4);
            int iA07 = this.A03.A04(i5);
            C7869DF c7869dfA00 = A00(c8145i4, iA07);
            if (iA05 == 6) {
                iA05 = c7869dfA00.A00;
            }
            iA04 -= iA07 + 5;
            int i7 = this.A04.A05 == 2 ? iA05 : iA06;
            if (!this.A04.A07.get(i7)) {
                InterfaceC7872DI interfaceC7872DIA55 = (this.A04.A05 == 2 && iA05 == i6) ? this.A04.A03 : this.A04.A09.A55(iA05, c7869dfA00);
                if (this.A04.A05 != 2 || iA06 < this.A02.get(i7, Segment.SIZE)) {
                    SparseIntArray sparseIntArray = this.A02;
                    if (A05[4].charAt(28) != 'W') {
                        throw new RuntimeException();
                    }
                    A05[4] = "tBuL7tHRZRPagGiu85nRQrAYjGR6WmAc";
                    sparseIntArray.put(i7, iA06);
                    this.A01.put(i7, interfaceC7872DIA55);
                }
            }
            i3 = 5;
            i4 = 4;
            i5 = 12;
            i6 = 21;
        }
        int size = this.A02.size();
        for (int i8 = 0; i8 < size; i8++) {
            int iKeyAt = this.A02.keyAt(i8);
            SparseBooleanArray sparseBooleanArray = this.A04.A07;
            if (A05[4].charAt(28) != 'W') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[5] = "OdJcp2etIVA";
            strArr[7] = "ISrtKVg7zHb";
            sparseBooleanArray.put(iKeyAt, true);
            InterfaceC7872DI interfaceC7872DIValueAt = this.A01.valueAt(i8);
            if (interfaceC7872DIValueAt != null) {
                if (interfaceC7872DIValueAt != this.A04.A03) {
                    interfaceC7872DIValueAt.A9F(c8157ig, this.A04.A02, new C7871DH(iA0I, iKeyAt, Segment.SIZE));
                }
                this.A04.A06.put(this.A02.valueAt(i8), interfaceC7872DIValueAt);
            }
        }
        if (this.A04.A05 == 2) {
            if (this.A04.A04) {
                return;
            }
            this.A04.A02.A5u();
            this.A04.A01 = 0;
            this.A04.A04 = true;
            return;
        }
        this.A04.A06.remove(this.A00);
        this.A04.A01 = this.A04.A05 != 1 ? this.A04.A01 - 1 : 0;
        if (this.A04.A01 == 0) {
            this.A04.A02.A5u();
            this.A04.A04 = true;
        }
    }

    public C9115Xu(C9114Xt c9114Xt, int i3) {
        this.A04 = c9114Xt;
        this.A00 = i3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0049 A[SYNTHETIC] */
    private C7869DF A00(C8145I4 c8145i4, int i3) {
        int iA06 = c8145i4.A06();
        int i4 = iA06 + i3;
        int descriptorTag = -1;
        String strTrim = null;
        ArrayList arrayList = null;
        while (true) {
            int iA07 = c8145i4.A06();
            int descriptorsStartPosition = A05[4].charAt(28);
            if (descriptorsStartPosition != 87) {
                throw new RuntimeException();
            }
            A05[4] = "SrIpxGiPfGiAJEdHZUftjoGvUVPpWobB";
            if (iA07 < i4) {
                int iA0E = c8145i4.A0E();
                int iA08 = c8145i4.A06() + c8145i4.A0E();
                if (iA0E == 5) {
                    long jA0M = c8145i4.A0M();
                    if (jA0M != C9114Xt.A06()) {
                        long j3 = C9114Xt.A0G;
                        String[] strArr = A05;
                        String str = strArr[5];
                        String str2 = strArr[7];
                        int descriptorsStartPosition2 = str.length();
                        if (descriptorsStartPosition2 != str2.length()) {
                            String[] strArr2 = A05;
                            strArr2[5] = "4Omy7owK9uP";
                            strArr2[7] = "TrdkNfShwCJ";
                            if (jA0M == j3) {
                                descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                            } else if (jA0M == C9114Xt.A0H) {
                                descriptorTag = 36;
                            }
                        } else {
                            A05[4] = "BSNYThemH9cXFs6eaR5l1YwoHCaMWzYO";
                            if (jA0M == j3) {
                                descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                            } else if (jA0M == C9114Xt.A0H) {
                                descriptorTag = 36;
                            }
                        }
                    } else {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_AC3;
                    }
                } else if (iA0E == 106) {
                    descriptorTag = TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (iA0E == 122) {
                    descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else {
                    String[] strArr3 = A05;
                    String str3 = strArr3[5];
                    String str4 = strArr3[7];
                    int descriptorsStartPosition3 = str3.length();
                    if (descriptorsStartPosition3 != str4.length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr4 = A05;
                    strArr4[1] = "8LkMam0ZqCGQ6NVF4AK0cQ7o6sgWqWvR";
                    strArr4[3] = "ZfVtxeYnYYOw989DTOuhcT77eFlSAu1r";
                    if (iA0E == 123) {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iA0E == 10) {
                        strTrim = c8145i4.A0S(3).trim();
                    } else if (iA0E == 89) {
                        descriptorTag = 89;
                        arrayList = new ArrayList();
                        while (c8145i4.A06() < iA08) {
                            String strTrim2 = c8145i4.A0S(3).trim();
                            int iA0E2 = c8145i4.A0E();
                            byte[] bArr = new byte[4];
                            c8145i4.A0c(bArr, 0, 4);
                            arrayList.add(new C7868DE(strTrim2, iA0E2, bArr));
                        }
                    }
                }
                c8145i4.A0Z(iA08 - c8145i4.A06());
            } else {
                c8145i4.A0Y(i4);
                return new C7869DF(descriptorTag, strTrim, arrayList, Arrays.copyOfRange(c8145i4.A00, iA06, i4));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A9F(C8157IG c8157ig, InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
    }
}
