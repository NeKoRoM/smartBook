package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.D7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7861D7 {
    public static String[] A0I = {"8M5RodlOPQ7x9uL", "BFvJ4Vglp8cDeiQE6xUhfEubFpJPL", "BZYHRobTnsNNM90MGp0ZS9IN9yxyVYRA", "frsVK1FdvBngWEpFEgXb3j2VH3I0QFcs", "HR9vdMTLLE1L", "IHA7NybIhxX3WQx4UeYLmhksL6wDXcjz", "KpIVD0zBVazWxl2jPlpRDfEez76Qp1Fs", "SrFaCaqx6zHunknjrTMn1T9PINlSt0tm"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final InterfaceC7801C9 A0E;
    public final boolean A0G;
    public final boolean A0H;
    public final SparseArray<C8140Hz> A0D = new SparseArray<>();
    public final SparseArray<C8139Hy> A0C = new SparseArray<>();
    public C7860D6 A06 = new C7860D6();
    public C7860D6 A07 = new C7860D6();
    public byte[] A0B = new byte[128];
    public final C8146I5 A0F = new C8146I5(this.A0B, 0, 0);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A06(byte[] bArr, int i3, int i4) {
        if (this.A08) {
            int i5 = i4 - i3;
            if (this.A0B.length < this.A00 + i5) {
                this.A0B = Arrays.copyOf(this.A0B, (this.A00 + i5) * 2);
            }
            System.arraycopy(bArr, i3, this.A0B, this.A00, i5);
            this.A00 += i5;
            this.A0F.A08(this.A0B, 0, this.A00);
            if (this.A0F.A0B(8)) {
                this.A0F.A06();
                int iA05 = this.A0F.A05(2);
                this.A0F.A07(5);
                if (this.A0F.A09()) {
                    this.A0F.A04();
                    if (this.A0F.A09()) {
                        int iA04 = this.A0F.A04();
                        if (!this.A0H) {
                            this.A08 = false;
                            this.A07.A03(iA04);
                            return;
                        }
                        if (this.A0F.A09()) {
                            int iA06 = this.A0F.A04();
                            if (this.A0C.indexOfKey(iA06) < 0) {
                                this.A08 = false;
                                return;
                            }
                            C8139Hy c8139Hy = this.A0C.get(iA06);
                            C8140Hz c8140Hz = this.A0D.get(c8139Hy.A01);
                            if (A0I[1].length() == 29) {
                                A0I[1] = "jUrYfFWx4oU0PZ0BHu9RO88HJSHdN";
                                C8140Hz c8140Hz2 = c8140Hz;
                                if (c8140Hz2.A09) {
                                    if (!this.A0F.A0B(2)) {
                                        return;
                                    } else {
                                        this.A0F.A07(2);
                                    }
                                }
                                if (!this.A0F.A0B(c8140Hz2.A01)) {
                                    return;
                                }
                                boolean zA0A = false;
                                boolean z2 = false;
                                boolean zA0A2 = false;
                                int iA07 = this.A0F.A05(c8140Hz2.A01);
                                if (!c8140Hz2.A08) {
                                    if (!this.A0F.A0B(1)) {
                                        return;
                                    }
                                    zA0A = this.A0F.A0A();
                                    if (zA0A) {
                                        if (!this.A0F.A0B(1)) {
                                            return;
                                        }
                                        zA0A2 = this.A0F.A0A();
                                        z2 = true;
                                    }
                                }
                                int i6 = this.A01;
                                if (A0I[3].charAt(28) != 'b') {
                                    A0I[1] = "tJyNa4tKeVwhmsG7D71bzYfBkrrYu";
                                    boolean z3 = i6 == 5;
                                    int iA08 = 0;
                                    if (z3) {
                                        if (!this.A0F.A09()) {
                                            return;
                                        } else {
                                            iA08 = this.A0F.A04();
                                        }
                                    }
                                    int iA09 = 0;
                                    int iA03 = 0;
                                    int iA010 = 0;
                                    int iA011 = 0;
                                    if (c8140Hz2.A04 == 0) {
                                        if (!this.A0F.A0B(c8140Hz2.A03)) {
                                            return;
                                        }
                                        iA09 = this.A0F.A05(c8140Hz2.A03);
                                        if (c8139Hy.A02 && !zA0A) {
                                            if (!this.A0F.A09()) {
                                                return;
                                            } else {
                                                iA03 = this.A0F.A03();
                                            }
                                        }
                                    } else if (c8140Hz2.A04 == 1 && !c8140Hz2.A07) {
                                        if (!this.A0F.A09()) {
                                            return;
                                        }
                                        iA010 = this.A0F.A03();
                                        if (c8139Hy.A02 && !zA0A) {
                                            if (!this.A0F.A09()) {
                                                return;
                                            } else {
                                                iA011 = this.A0F.A03();
                                            }
                                        }
                                    }
                                    this.A07.A04(c8140Hz2, iA05, iA04, iA07, iA06, zA0A, z2, zA0A2, z3, iA08, iA09, iA03, iA010, iA011);
                                    this.A08 = false;
                                    return;
                                }
                            }
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public C7861D7(InterfaceC7801C9 interfaceC7801C9, boolean z2, boolean z3) {
        this.A0E = interfaceC7801C9;
        this.A0G = z2;
        this.A0H = z3;
        A01();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A00(int i3) {
        boolean z2 = this.A0A;
        this.A0E.AFw(this.A05, z2 ? 1 : 0, (int) (this.A02 - this.A04), i3, null);
    }

    public final void A01() {
        this.A08 = false;
        this.A09 = false;
        this.A07.A02();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    public final void A02(long j3, int i3) {
        boolean z2 = false;
        if (this.A01 == 9 || (this.A0H && this.A07.A00(this.A06))) {
            if (this.A09) {
                A00(i3 + ((int) (j3 - this.A02)));
            }
            this.A04 = this.A02;
            this.A05 = this.A03;
            this.A0A = false;
            this.A09 = true;
        }
        boolean z3 = this.A0A;
        if (this.A01 != 5) {
            boolean z4 = this.A0G;
            if (A0I[6].charAt(8) != 'V') {
                throw new RuntimeException();
            }
            A0I[3] = "z8bmRlUG76wDgBp2wvrB0MWrv7DjKXuA";
            if (z4 && this.A01 == 1 && this.A07.A05()) {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        this.A0A = z3 | z2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void A03(long j3, int i3, long j4) {
        int i4;
        String[] strArr;
        this.A01 = i3;
        this.A03 = j4;
        this.A02 = j3;
        if (this.A0G) {
            int i5 = this.A01;
            if (A0I[6].charAt(8) != 'V') {
                throw new RuntimeException();
            }
            A0I[1] = "fGRgHSleOioyqPSfalDbi2Th0ZNuk";
            if (i5 != 1) {
                if (this.A0H) {
                    return;
                }
                i4 = this.A01;
                strArr = A0I;
                if (strArr[5].charAt(7) != strArr[7].charAt(7)) {
                    String[] strArr2 = A0I;
                    strArr2[5] = "RFfCf2nIAPbpjmPVi3fM6FAtUM60qcZF";
                    strArr2[7] = "7JLfCVxHN71IMtTwiclOJwxf6r9fSssd";
                    if (i4 != 5) {
                        if (this.A01 != 1 && this.A01 != 2) {
                            return;
                        }
                    }
                } else {
                    A0I[1] = "b1mBfirkBaoBPCNGYKaBtwPuSeSHS";
                    if (i4 != 5) {
                        if (this.A01 != 1) {
                            return;
                        }
                    }
                }
            }
        } else {
            if (this.A0H) {
                return;
            }
            i4 = this.A01;
            strArr = A0I;
            if (strArr[5].charAt(7) != strArr[7].charAt(7)) {
                String[] strArr3 = A0I;
                strArr3[5] = "RFfCf2nIAPbpjmPVi3fM6FAtUM60qcZF";
                strArr3[7] = "7JLfCVxHN71IMtTwiclOJwxf6r9fSssd";
                if (i4 != 5) {
                    if (this.A01 != 1) {
                        return;
                    }
                }
            } else {
                A0I[1] = "b1mBfirkBaoBPCNGYKaBtwPuSeSHS";
                if (i4 != 5) {
                    if (this.A01 != 1) {
                        return;
                    }
                }
            }
        }
        C7860D6 c7860d6 = this.A06;
        C7860D6 newSliceHeader = this.A07;
        this.A06 = newSliceHeader;
        this.A07 = c7860d6;
        C7860D6 newSliceHeader2 = this.A07;
        newSliceHeader2.A02();
        this.A00 = 0;
        this.A08 = true;
    }

    public final void A04(C8139Hy c8139Hy) {
        this.A0C.append(c8139Hy.A00, c8139Hy);
    }

    public final void A05(C8140Hz c8140Hz) {
        this.A0D.append(c8140Hz.A05, c8140Hz);
    }

    public final boolean A07() {
        return this.A0H;
    }
}
