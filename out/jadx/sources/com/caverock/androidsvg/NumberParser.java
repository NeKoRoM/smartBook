package com.caverock.androidsvg;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes2.dex */
class NumberParser {

    /* JADX INFO: renamed from: b */
    private static final float[] f67707b = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};

    /* JADX INFO: renamed from: c */
    private static final float[] f67708c = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};

    /* JADX INFO: renamed from: a */
    private int f67709a;

    NumberParser() {
    }

    /* JADX INFO: renamed from: a */
    int m60285a() {
        return this.f67709a;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x008a A[EDGE_INSN: B:108:0x008a->B:42:0x008a BREAK  A[LOOP:0: B:13:0x0032->B:41:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0100 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX INFO: renamed from: b */
    float m60286b(String str, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        float f3;
        char cCharAt;
        int i12;
        char cCharAt2;
        boolean z4;
        boolean z5;
        int i13;
        int i14;
        int i15;
        char cCharAt3;
        char cCharAt4;
        this.f67709a = i3;
        if (i3 >= i4) {
            return Float.NaN;
        }
        char cCharAt5 = str.charAt(i3);
        if (cCharAt5 != '+') {
            if (cCharAt5 != '-') {
                z2 = false;
            } else {
                z2 = true;
            }
            int i16 = this.f67709a;
            long j3 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z3 = false;
            i8 = 0;
            while (true) {
                i9 = this.f67709a;
                if (i9 >= i4) {
                    break;
                }
                cCharAt4 = str.charAt(i9);
                if (cCharAt4 != '0') {
                    if (i5 == 0) {
                        i7++;
                    } else {
                        i6++;
                    }
                } else if (cCharAt4 < '1' && cCharAt4 <= '9') {
                    int i17 = i5 + i6;
                    while (i6 > 0) {
                        if (j3 > 922337203685477580L) {
                            return Float.NaN;
                        }
                        j3 *= 10;
                        i6--;
                    }
                    if (j3 > 922337203685477580L) {
                        return Float.NaN;
                    }
                    j3 = (j3 * 10) + ((long) (cCharAt4 - '0'));
                    i5 = i17 + 1;
                    if (j3 < 0) {
                        return Float.NaN;
                    }
                } else {
                    if (cCharAt4 != '.' || z3) {
                        break;
                    }
                    i8 = this.f67709a - i16;
                    z3 = true;
                }
                this.f67709a++;
            }
            if (!z3 && this.f67709a == i8 + 1) {
                return Float.NaN;
            }
            if (i5 == 0) {
                if (i7 == 0) {
                    return Float.NaN;
                }
                i5 = 1;
            }
            if (z3) {
                i6 = (i8 - i7) - i5;
            }
            i10 = this.f67709a;
            if (i10 < i4 && ((cCharAt = str.charAt(i10)) == 'E' || cCharAt == 'e')) {
                i12 = this.f67709a + 1;
                this.f67709a = i12;
                if (i12 == i4) {
                    return Float.NaN;
                }
                cCharAt2 = str.charAt(i12);
                if (cCharAt2 != '+') {
                    if (cCharAt2 != '-') {
                        switch (cCharAt2) {
                            case '0':
                            case '1':
                            case '2':
                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                            case IronSourceConstants.SET_USER_ID /* 52 */:
                            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                z4 = false;
                                z5 = false;
                                break;
                            default:
                                this.f67709a--;
                                z4 = false;
                                z5 = true;
                                break;
                        }
                    } else {
                        z4 = true;
                    }
                    if (!z5) {
                        i13 = this.f67709a;
                        i14 = 0;
                        while (true) {
                            i15 = this.f67709a;
                            if (i15 >= i4 && (cCharAt3 = str.charAt(i15)) >= '0' && cCharAt3 <= '9') {
                                if (i14 > 922337203685477580L) {
                                    return Float.NaN;
                                }
                                i14 = (i14 * 10) + (cCharAt3 - '0');
                                this.f67709a++;
                            }
                        }
                        if (this.f67709a == i13) {
                            return Float.NaN;
                        }
                        if (z4) {
                            i6 -= i14;
                        } else {
                            i6 += i14;
                        }
                    }
                } else {
                    z4 = false;
                }
                this.f67709a++;
                z5 = false;
                if (!z5) {
                    i13 = this.f67709a;
                    i14 = 0;
                    while (true) {
                        i15 = this.f67709a;
                        if (i15 >= i4) {
                        }
                        i14 = (i14 * 10) + (cCharAt3 - '0');
                        this.f67709a++;
                    }
                    if (this.f67709a == i13) {
                        return Float.NaN;
                    }
                    if (z4) {
                        i6 -= i14;
                    } else {
                        i6 += i14;
                    }
                }
            }
            i11 = i5 + i6;
            if (i11 <= 39 || i11 < -44) {
                return Float.NaN;
            }
            long j4 = j3;
            float f4 = j4;
            if (j4 != 0) {
                if (i6 > 0) {
                    f3 = f67707b[i6];
                } else if (i6 < 0) {
                    if (i6 < -38) {
                        f4 = (float) (((double) f4) * 1.0E-20d);
                        i6 += 20;
                    }
                    f3 = f67708c[-i6];
                }
                f4 *= f3;
            }
            return z2 ? -f4 : f4;
        }
        z2 = false;
        this.f67709a++;
        int i18 = this.f67709a;
        long j5 = 0;
        i5 = 0;
        i6 = 0;
        i7 = 0;
        z3 = false;
        i8 = 0;
        while (true) {
            i9 = this.f67709a;
            if (i9 >= i4) {
                break;
                break;
            }
            cCharAt4 = str.charAt(i9);
            if (cCharAt4 != '0') {
                if (cCharAt4 < '1') {
                }
                if (cCharAt4 != '.') {
                    break;
                }
                break;
                break;
            }
            if (i5 == 0) {
                i7++;
            } else {
                i6++;
            }
            this.f67709a++;
        }
        if (!z3) {
        }
        if (i5 == 0) {
            if (i7 == 0) {
                return Float.NaN;
            }
            i5 = 1;
        }
        if (z3) {
            i6 = (i8 - i7) - i5;
        }
        i10 = this.f67709a;
        if (i10 < i4) {
            i12 = this.f67709a + 1;
            this.f67709a = i12;
            if (i12 == i4) {
                return Float.NaN;
            }
            cCharAt2 = str.charAt(i12);
            if (cCharAt2 != '+') {
                if (cCharAt2 != '-') {
                    switch (cCharAt2) {
                        case '0':
                        case '1':
                        case '2':
                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        case IronSourceConstants.SET_USER_ID /* 52 */:
                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                            z4 = false;
                            z5 = false;
                            break;
                        default:
                            this.f67709a--;
                            z4 = false;
                            z5 = true;
                            break;
                    }
                } else {
                    z4 = true;
                }
                if (!z5) {
                    i13 = this.f67709a;
                    i14 = 0;
                    while (true) {
                        i15 = this.f67709a;
                        if (i15 >= i4) {
                        }
                        i14 = (i14 * 10) + (cCharAt3 - '0');
                        this.f67709a++;
                    }
                    if (this.f67709a == i13) {
                        return Float.NaN;
                    }
                    if (z4) {
                        i6 -= i14;
                    } else {
                        i6 += i14;
                    }
                }
            } else {
                z4 = false;
            }
            this.f67709a++;
            z5 = false;
            if (!z5) {
                i13 = this.f67709a;
                i14 = 0;
                while (true) {
                    i15 = this.f67709a;
                    if (i15 >= i4) {
                    }
                    i14 = (i14 * 10) + (cCharAt3 - '0');
                    this.f67709a++;
                }
                if (this.f67709a == i13) {
                    return Float.NaN;
                }
                if (z4) {
                    i6 -= i14;
                } else {
                    i6 += i14;
                }
            }
        }
        i11 = i5 + i6;
        if (i11 <= 39) {
        }
        return Float.NaN;
    }
}
