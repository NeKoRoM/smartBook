package com.facebook.ads.redexgen.core;

import android.text.SpannableStringBuilder;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9076XE implements InterfaceC8012Ft {
    public static byte[] A04;
    public static String[] A05 = {"cgQiINiiVsu26aPZ9Pgp8V4pQLBJh1", "STqVvaQvfsIBxOWUdRx7t9fX4dhB6WaE", "l10Uc2sObXQrfE5LSRWaITwRG6VP7m3G", "Li97firq2k3yJwXt43iS9teS3vokxfgN", "lEAcrUgQN40rK9SSjAwJ22cZB26GWfbz", "JzhYJjhyCfpGQZW0XGEf9gVBtclqQrE4", "eZRWN9ebZjj6lHeH8Be", "xK8S8Vs0X7"};
    public final int A00;
    public final List<C9077XF> A01;
    public final long[] A02;
    public final long[] A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{65};
    }

    static {
        A01();
    }

    public C9076XE(List<C9077XF> list) {
        this.A01 = list;
        this.A00 = list.size();
        this.A02 = new long[this.A00 * 2];
        for (int i3 = 0; i3 < cueIndex; i3++) {
            C9077XF c9077xf = list.get(i3);
            int i4 = i3 * 2;
            this.A02[i4] = c9077xf.A01;
            int arrayIndex = i4 + 1;
            this.A02[arrayIndex] = c9077xf.A00;
        }
        this.A03 = Arrays.copyOf(this.A02, this.A02.length);
        Arrays.sort(this.A03);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final List<C8011Fs> A6x(long j3) {
        ArrayList arrayList = null;
        C9077XF c9077xf = null;
        SpannableStringBuilder spannableStringBuilder = null;
        int i3 = 0;
        while (true) {
            int i4 = this.A00;
            if (A05[7].length() == 14) {
                throw new RuntimeException();
            }
            A05[4] = "jlPWqnSdxT0Usk6otqcOvu4ShZWMKlZ7";
            if (i3 < i4) {
                if (this.A02[i3 * 2] <= j3 && j3 < this.A02[(i3 * 2) + 1]) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    C9077XF c9077xf2 = this.A01.get(i3);
                    if (c9077xf2.A00()) {
                        if (c9077xf == null) {
                            c9077xf = c9077xf2;
                        } else {
                            String strA00 = A00(0, 1, BuildConfig.API_LEVEL);
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append(c9077xf.A0C).append((CharSequence) strA00).append(c9077xf2.A0C);
                            } else {
                                spannableStringBuilder.append((CharSequence) strA00).append(c9077xf2.A0C);
                            }
                        }
                    } else {
                        arrayList.add(c9077xf2);
                    }
                }
                i3++;
            } else {
                if (spannableStringBuilder != null) {
                    arrayList.add(new C9077XF(spannableStringBuilder));
                } else if (c9077xf != null) {
                    arrayList.add(c9077xf);
                }
                if (arrayList != null) {
                    return arrayList;
                }
                return Collections.emptyList();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final long A7O(int i3) {
        boolean z2 = true;
        AbstractC8120Hf.A03(i3 >= 0);
        if (i3 >= this.A03.length) {
            z2 = false;
        }
        AbstractC8120Hf.A03(z2);
        return this.A03[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7P() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7r(long j3) {
        int iA0A = AbstractC8161IK.A0A(this.A03, j3, false, false);
        int index = this.A03.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
