package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes.dex */
class InflaterDynHeader {

    /* JADX INFO: renamed from: l */
    private static final int[] f183874l = {3, 3, 11};

    /* JADX INFO: renamed from: m */
    private static final int[] f183875m = {2, 3, 7};

    /* JADX INFO: renamed from: n */
    private static final int[] f183876n = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* JADX INFO: renamed from: a */
    private byte[] f183877a;

    /* JADX INFO: renamed from: b */
    private byte[] f183878b;

    /* JADX INFO: renamed from: c */
    private InflaterHuffmanTree f183879c;

    /* JADX INFO: renamed from: d */
    private int f183880d;

    /* JADX INFO: renamed from: e */
    private int f183881e;

    /* JADX INFO: renamed from: f */
    private int f183882f;

    /* JADX INFO: renamed from: g */
    private int f183883g;

    /* JADX INFO: renamed from: h */
    private int f183884h;

    /* JADX INFO: renamed from: i */
    private int f183885i;

    /* JADX INFO: renamed from: j */
    private byte f183886j;

    /* JADX INFO: renamed from: k */
    private int f183887k;

    /* JADX INFO: renamed from: a */
    public InflaterHuffmanTree m161658a() {
        int i3 = this.f183882f;
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f183878b, this.f183881e, bArr, 0, i3);
        return new InflaterHuffmanTree(bArr);
    }

    /* JADX INFO: renamed from: b */
    public InflaterHuffmanTree m161659b() {
        int i3 = this.f183881e;
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f183878b, 0, bArr, 0, i3);
        return new InflaterHuffmanTree(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b A[LOOP:3: B:22:0x005e->B:27:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[LOOP:1: B:47:0x00db->B:49:0x00df, LOOP_START, PHI: r1
      0x00db: PHI (r1v11 int) = (r1v10 int), (r1v14 int) binds: [B:46:0x00d9, B:49:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00df A[LOOP:1: B:47:0x00db->B:49:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed A[EDGE_INSN: B:77:0x00ed->B:50:0x00ed BREAK  A[LOOP:1: B:47:0x00db->B:49:0x00df], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a9 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public boolean m161660c(StreamManipulator streamManipulator) throws DataFormatException {
        int iM161685f;
        int iM161685f2;
        int iM161662b;
        int i3;
        int i4;
        int iM161685f3;
        int i5;
        int i6;
        while (true) {
            int i7 = this.f183880d;
            if (i7 == 0) {
                int iM161685f4 = streamManipulator.m161685f(5);
                this.f183881e = iM161685f4;
                if (iM161685f4 < 0) {
                    return false;
                }
                this.f183881e = iM161685f4 + 257;
                streamManipulator.m161681b(5);
                this.f183880d = 1;
            } else if (i7 != 1) {
                if (i7 == 2) {
                    iM161685f = streamManipulator.m161685f(4);
                    this.f183883g = iM161685f;
                    if (iM161685f < 0) {
                        return false;
                    }
                    this.f183883g = iM161685f + 4;
                    streamManipulator.m161681b(4);
                    this.f183877a = new byte[19];
                    this.f183887k = 0;
                    this.f183880d = 3;
                    while (this.f183887k < this.f183883g) {
                        iM161685f2 = streamManipulator.m161685f(3);
                        if (iM161685f2 < 0) {
                            return false;
                        }
                        streamManipulator.m161681b(3);
                        byte[] bArr = this.f183877a;
                        int[] iArr = f183876n;
                        int i8 = this.f183887k;
                        bArr[iArr[i8]] = (byte) iM161685f2;
                        this.f183887k = i8 + 1;
                    }
                    this.f183879c = new InflaterHuffmanTree(this.f183877a);
                    this.f183877a = null;
                    this.f183887k = 0;
                    this.f183880d = 4;
                    do {
                        iM161662b = this.f183879c.m161662b(streamManipulator);
                        if ((iM161662b & (-16)) == 0) {
                            byte[] bArr2 = this.f183878b;
                            int i9 = this.f183887k;
                            i3 = i9 + 1;
                            this.f183887k = i3;
                            byte b3 = (byte) iM161662b;
                            this.f183886j = b3;
                            bArr2[i9] = b3;
                        } else {
                            if (iM161662b < 0) {
                                return false;
                            }
                            if (iM161662b >= 17) {
                                this.f183886j = (byte) 0;
                            } else if (this.f183887k == 0) {
                                throw new DataFormatException();
                            }
                            this.f183885i = iM161662b - 16;
                            this.f183880d = 5;
                            i4 = f183875m[this.f183885i];
                            iM161685f3 = streamManipulator.m161685f(i4);
                            if (iM161685f3 < 0) {
                                return false;
                            }
                            streamManipulator.m161681b(i4);
                            i5 = iM161685f3 + f183874l[this.f183885i];
                            if (this.f183887k + i5 > this.f183884h) {
                                throw new DataFormatException();
                            }
                            while (true) {
                                i6 = i5 - 1;
                                if (i5 <= 0) {
                                    break;
                                    break;
                                }
                                byte[] bArr3 = this.f183878b;
                                int i10 = this.f183887k;
                                this.f183887k = i10 + 1;
                                bArr3[i10] = this.f183886j;
                                i5 = i6;
                            }
                            if (this.f183887k == this.f183884h) {
                                return true;
                            }
                            this.f183880d = 4;
                        }
                    } while (i3 != this.f183884h);
                    return true;
                }
                if (i7 == 3) {
                    while (this.f183887k < this.f183883g) {
                        iM161685f2 = streamManipulator.m161685f(3);
                        if (iM161685f2 < 0) {
                            return false;
                        }
                        streamManipulator.m161681b(3);
                        byte[] bArr4 = this.f183877a;
                        int[] iArr2 = f183876n;
                        int i11 = this.f183887k;
                        bArr4[iArr2[i11]] = (byte) iM161685f2;
                        this.f183887k = i11 + 1;
                    }
                    this.f183879c = new InflaterHuffmanTree(this.f183877a);
                    this.f183877a = null;
                    this.f183887k = 0;
                    this.f183880d = 4;
                    do {
                        iM161662b = this.f183879c.m161662b(streamManipulator);
                        if ((iM161662b & (-16)) == 0) {
                            byte[] bArr5 = this.f183878b;
                            int i12 = this.f183887k;
                            i3 = i12 + 1;
                            this.f183887k = i3;
                            byte b4 = (byte) iM161662b;
                            this.f183886j = b4;
                            bArr5[i12] = b4;
                        } else {
                            if (iM161662b < 0) {
                                return false;
                            }
                            if (iM161662b >= 17) {
                                this.f183886j = (byte) 0;
                            } else if (this.f183887k == 0) {
                                throw new DataFormatException();
                            }
                            this.f183885i = iM161662b - 16;
                            this.f183880d = 5;
                            i4 = f183875m[this.f183885i];
                            iM161685f3 = streamManipulator.m161685f(i4);
                            if (iM161685f3 < 0) {
                                return false;
                            }
                            streamManipulator.m161681b(i4);
                            i5 = iM161685f3 + f183874l[this.f183885i];
                            if (this.f183887k + i5 > this.f183884h) {
                                throw new DataFormatException();
                            }
                            while (true) {
                                i6 = i5 - 1;
                                if (i5 <= 0) {
                                    break;
                                    break;
                                }
                                byte[] bArr6 = this.f183878b;
                                int i13 = this.f183887k;
                                this.f183887k = i13 + 1;
                                bArr6[i13] = this.f183886j;
                                i5 = i6;
                            }
                            if (this.f183887k == this.f183884h) {
                                return true;
                            }
                            this.f183880d = 4;
                        }
                    } while (i3 != this.f183884h);
                    return true;
                }
                if (i7 == 4) {
                    do {
                        iM161662b = this.f183879c.m161662b(streamManipulator);
                        if ((iM161662b & (-16)) == 0) {
                            byte[] bArr7 = this.f183878b;
                            int i14 = this.f183887k;
                            i3 = i14 + 1;
                            this.f183887k = i3;
                            byte b5 = (byte) iM161662b;
                            this.f183886j = b5;
                            bArr7[i14] = b5;
                        } else {
                            if (iM161662b < 0) {
                                return false;
                            }
                            if (iM161662b >= 17) {
                                this.f183886j = (byte) 0;
                            } else if (this.f183887k == 0) {
                                throw new DataFormatException();
                            }
                            this.f183885i = iM161662b - 16;
                            this.f183880d = 5;
                            i4 = f183875m[this.f183885i];
                            iM161685f3 = streamManipulator.m161685f(i4);
                            if (iM161685f3 < 0) {
                                return false;
                            }
                            streamManipulator.m161681b(i4);
                            i5 = iM161685f3 + f183874l[this.f183885i];
                            if (this.f183887k + i5 > this.f183884h) {
                                throw new DataFormatException();
                            }
                            while (true) {
                                i6 = i5 - 1;
                                if (i5 <= 0) {
                                    break;
                                    break;
                                }
                                byte[] bArr8 = this.f183878b;
                                int i15 = this.f183887k;
                                this.f183887k = i15 + 1;
                                bArr8[i15] = this.f183886j;
                                i5 = i6;
                            }
                            if (this.f183887k == this.f183884h) {
                                return true;
                            }
                            this.f183880d = 4;
                        }
                    } while (i3 != this.f183884h);
                    return true;
                }
                if (i7 != 5) {
                    continue;
                } else {
                    i4 = f183875m[this.f183885i];
                    iM161685f3 = streamManipulator.m161685f(i4);
                    if (iM161685f3 < 0) {
                        return false;
                    }
                    streamManipulator.m161681b(i4);
                    i5 = iM161685f3 + f183874l[this.f183885i];
                    if (this.f183887k + i5 > this.f183884h) {
                        throw new DataFormatException();
                    }
                    while (true) {
                        i6 = i5 - 1;
                        if (i5 <= 0) {
                            break;
                        }
                        byte[] bArr9 = this.f183878b;
                        int i16 = this.f183887k;
                        this.f183887k = i16 + 1;
                        bArr9[i16] = this.f183886j;
                        i5 = i6;
                    }
                    if (this.f183887k == this.f183884h) {
                        return true;
                    }
                    this.f183880d = 4;
                }
            }
            int iM161685f5 = streamManipulator.m161685f(5);
            this.f183882f = iM161685f5;
            if (iM161685f5 < 0) {
                return false;
            }
            this.f183882f = iM161685f5 + 1;
            streamManipulator.m161681b(5);
            int i17 = this.f183881e + this.f183882f;
            this.f183884h = i17;
            this.f183878b = new byte[i17];
            this.f183880d = 2;
            iM161685f = streamManipulator.m161685f(4);
            this.f183883g = iM161685f;
            if (iM161685f < 0) {
                return false;
            }
            this.f183883g = iM161685f + 4;
            streamManipulator.m161681b(4);
            this.f183877a = new byte[19];
            this.f183887k = 0;
            this.f183880d = 3;
            while (this.f183887k < this.f183883g) {
                iM161685f2 = streamManipulator.m161685f(3);
                if (iM161685f2 < 0) {
                    return false;
                }
                streamManipulator.m161681b(3);
                byte[] bArr10 = this.f183877a;
                int[] iArr3 = f183876n;
                int i18 = this.f183887k;
                bArr10[iArr3[i18]] = (byte) iM161685f2;
                this.f183887k = i18 + 1;
            }
            this.f183879c = new InflaterHuffmanTree(this.f183877a);
            this.f183877a = null;
            this.f183887k = 0;
            this.f183880d = 4;
            do {
                iM161662b = this.f183879c.m161662b(streamManipulator);
                if ((iM161662b & (-16)) == 0) {
                    byte[] bArr11 = this.f183878b;
                    int i19 = this.f183887k;
                    i3 = i19 + 1;
                    this.f183887k = i3;
                    byte b6 = (byte) iM161662b;
                    this.f183886j = b6;
                    bArr11[i19] = b6;
                } else {
                    if (iM161662b < 0) {
                        return false;
                    }
                    if (iM161662b >= 17) {
                        this.f183886j = (byte) 0;
                    } else if (this.f183887k == 0) {
                        throw new DataFormatException();
                    }
                    this.f183885i = iM161662b - 16;
                    this.f183880d = 5;
                    i4 = f183875m[this.f183885i];
                    iM161685f3 = streamManipulator.m161685f(i4);
                    if (iM161685f3 < 0) {
                        return false;
                    }
                    streamManipulator.m161681b(i4);
                    i5 = iM161685f3 + f183874l[this.f183885i];
                    if (this.f183887k + i5 > this.f183884h) {
                        throw new DataFormatException();
                    }
                    while (true) {
                        i6 = i5 - 1;
                        if (i5 <= 0) {
                            break;
                            break;
                        }
                        byte[] bArr12 = this.f183878b;
                        int i110 = this.f183887k;
                        this.f183887k = i110 + 1;
                        bArr12[i110] = this.f183886j;
                        i5 = i6;
                    }
                    if (this.f183887k == this.f183884h) {
                        return true;
                    }
                    this.f183880d = 4;
                }
            } while (i3 != this.f183884h);
            return true;
        }
    }
}
