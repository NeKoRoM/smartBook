package com.mbridge.msdk.foundation.tools;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ao */
/* JADX INFO: loaded from: classes11.dex */
final class C16498ao implements FastKV.InterfaceC16473a<Set<String>> {

    /* JADX INFO: renamed from: a */
    static final C16498ao f123568a = new C16498ao();

    private C16498ao() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16473a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set<String> mo112856a(byte[] bArr, int i3, int i4) {
        int i5;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i4 > 0) {
            C16519q c16519q = new C16519q(bArr, i3);
            int i6 = i3 + i4;
            while (true) {
                i5 = c16519q.f123638b;
                if (i5 >= i6) {
                    break;
                }
                byte[] bArr2 = c16519q.f123637a;
                int i7 = i5 + 1;
                c16519q.f123638b = i7;
                int i8 = bArr2[i5];
                if ((i8 >> 7) != 0) {
                    int i9 = i5 + 2;
                    c16519q.f123638b = i9;
                    i8 = (i8 & 127) | (bArr2[i7] << 7);
                    if ((i8 >> 14) != 0) {
                        int i10 = i8 & 16383;
                        int i11 = i5 + 3;
                        c16519q.f123638b = i11;
                        int i12 = i10 | (bArr2[i9] << 14);
                        if ((i12 >> 21) == 0) {
                            i8 = i12;
                        } else {
                            int i13 = i5 + 4;
                            c16519q.f123638b = i13;
                            i8 = (bArr2[i11] << 21) | (i12 & 2097151);
                            if ((i8 >> 28) != 0) {
                                c16519q.f123638b = i5 + 5;
                                i8 = (268435455 & i8) | (bArr2[i13] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(c16519q.m113156a(i8));
            }
            if (i5 != i6) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16473a
    /* JADX INFO: renamed from: a */
    public final String mo112857a() {
        return "StringSet";
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16473a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] mo112858a(Set<String> set) {
        int i3;
        Set<String> set2 = set;
        if (set2.isEmpty()) {
            return new byte[0];
        }
        int size = set2.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i4 = 0;
        int i5 = 0;
        for (String str : set2) {
            if (str == null) {
                i4 += 5;
                iArr[i5] = -1;
            } else {
                int iM113152a = C16519q.m113152a(str);
                strArr[i5] = str;
                iArr[i5] = iM113152a;
                if ((iM113152a >> 7) == 0) {
                    i3 = 1;
                } else if ((iM113152a >> 14) == 0) {
                    i3 = 2;
                } else if ((iM113152a >> 21) == 0) {
                    i3 = 3;
                } else {
                    i3 = (iM113152a >> 28) == 0 ? 4 : 5;
                }
                i4 += i3 + iM113152a;
            }
            i5++;
        }
        C16519q c16519q = new C16519q(i4);
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = iArr[i6];
            int i8 = c16519q.f123638b;
            int i9 = i7;
            while ((i9 & (-128)) != 0) {
                c16519q.f123637a[i8] = (byte) ((i9 & 127) | 128);
                i9 >>>= 7;
                i8++;
            }
            c16519q.f123637a[i8] = (byte) i9;
            c16519q.f123638b = i8 + 1;
            if (i7 >= 0) {
                c16519q.m113165b(strArr[i6]);
            }
        }
        return c16519q.f123637a;
    }
}
