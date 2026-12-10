package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8032GD {
    public static String[] A09 = {"RyObx4fDrpMWT", "FTMxUhOCMkhRoWZqBhU38SM6oI7g2M2", "2MJEizeCZp5uxdCnXqOwiW6KQOsM6Mkf", "FGlKPE9c96UBdMv9ez6ncjACQS1IUqcl", "lhmVeVrWicrlRI5i333Om88pysxYtUVV", "IdMgaNLr90DZkQ3EJ6nC", "kLSN0JGedbjQkgataaBmJ9dDQG5h9BL", "R6VLxz3UdMSFOznv3qvHILfZYgKZO5A0"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final C8145I4 A07 = new C8145I4();
    public final int[] A08 = new int[256];

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C8145I4 c8145i4, int i3) {
        int totalLength;
        if (i3 < 4) {
            return;
        }
        c8145i4.A0Z(3);
        int i4 = i3 - 4;
        if ((c8145i4.A0E() & 128) != 0) {
            if (i4 < 7 || (totalLength = c8145i4.A0G()) < 4) {
                return;
            }
            this.A01 = c8145i4.A0I();
            this.A00 = c8145i4.A0I();
            this.A07.A0W(totalLength - 4);
            i4 -= 7;
        }
        int bytesToRead = this.A07.A06();
        int iA07 = this.A07.A07();
        String[] strArr = A09;
        String str = strArr[6];
        String str2 = strArr[1];
        int length = str.length();
        int position = str2.length();
        if (length != position) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[3] = "GogXbqDElCJhME8HyW7iX3mlv0t9khKj";
        strArr2[4] = "UXOJdmjGs2LP9mzRUQfP3v2dC8BVV8MN";
        if (bytesToRead < iA07 && i4 > 0) {
            int iMin = Math.min(i4, iA07 - bytesToRead);
            c8145i4.A0c(this.A07.A00, bytesToRead, iMin);
            this.A07.A0Y(bytesToRead + iMin);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(C8145I4 c8145i4, int i3) {
        if (i3 < 19) {
            return;
        }
        this.A05 = c8145i4.A0I();
        this.A04 = c8145i4.A0I();
        c8145i4.A0Z(11);
        this.A02 = c8145i4.A0I();
        this.A03 = c8145i4.A0I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(C8145I4 c8145i4, int i3) {
        if (i3 % 5 != 2) {
            return;
        }
        c8145i4.A0Z(2);
        Arrays.fill(this.A08, 0);
        int i4 = i3 / 5;
        for (int index = 0; index < i4; index++) {
            int iA0E = c8145i4.A0E();
            int a3 = c8145i4.A0E();
            int iA0E2 = c8145i4.A0E();
            int iA0E3 = c8145i4.A0E();
            int entryCount = iA0E2 - 128;
            int i5 = (int) (((double) a3) + (((double) entryCount) * 1.402d));
            int g3 = (int) ((((double) a3) - (((double) (iA0E3 - 128)) * 0.34414d)) - (((double) (iA0E2 - 128)) * 0.71414d));
            int entryCount2 = c8145i4.A0E() << 24;
            this.A08[iA0E] = entryCount2 | (AbstractC8161IK.A06(i5, 0, 255) << 16) | (AbstractC8161IK.A06(g3, 0, 255) << 8) | AbstractC8161IK.A06((int) (((double) a3) + (((double) (iA0E3 - 128)) * 1.772d)), 0, 255);
        }
        this.A06 = true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    public final C8011Fs A06() {
        int colorIndex;
        int i3;
        if (this.A05 == 0 || this.A04 == 0 || this.A01 == 0) {
            return null;
        }
        int i4 = this.A00;
        String[] strArr = A09;
        if (strArr[5].length() == strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[5] = "QuakJopv7bib0A0WzDaD";
        strArr2[0] = "ZVTWG90UWhIb2";
        if (i4 != 0) {
            int iA07 = this.A07.A07();
            String[] strArr3 = A09;
            if (strArr3[7].charAt(5) != strArr3[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A09;
            strArr4[5] = "urIoQhn3muBr6cGkyY6P";
            strArr4[0] = "XNwzbjBmz8FwR";
            if (iA07 == 0 || this.A07.A06() != this.A07.A07() || !this.A06) {
                return null;
            }
            this.A07.A0Y(0);
            int[] iArr = new int[this.A01 * this.A00];
            int runLength = 0;
            while (runLength < iArr.length) {
                int argbBitmapDataIndex = this.A07.A0E();
                if (argbBitmapDataIndex != 0) {
                    int[] argbBitmapData = this.A08;
                    iArr[runLength] = argbBitmapData[argbBitmapDataIndex];
                    runLength++;
                } else {
                    int iA0E = this.A07.A0E();
                    if (iA0E != 0) {
                        if ((iA0E & 64) == 0) {
                            colorIndex = iA0E & 63;
                        } else {
                            int colorIndex2 = (iA0E & 63) << 8;
                            colorIndex = colorIndex2 | this.A07.A0E();
                        }
                        int color = iA0E & 128;
                        String[] strArr5 = A09;
                        if (strArr5[7].charAt(5) == strArr5[2].charAt(5)) {
                            String[] strArr6 = A09;
                            strArr6[6] = "h6JekcFzsTFu5KNkyPFbxDZu66bzIHF";
                            strArr6[1] = "W6t2vKaLS4um3MbbUQzXnPCaVdOtQDV";
                            if (color == 0) {
                                i3 = 0;
                            } else {
                                i3 = this.A08[this.A07.A0E()];
                            }
                        } else if (color == 0) {
                            i3 = 0;
                        } else {
                            i3 = this.A08[this.A07.A0E()];
                        }
                        Arrays.fill(iArr, runLength, runLength + colorIndex, i3);
                        runLength += colorIndex;
                    }
                }
            }
            return new C8011Fs(Bitmap.createBitmap(iArr, this.A01, this.A00, Bitmap.Config.ARGB_8888), this.A02 / this.A05, 0, this.A03 / this.A04, 0, this.A01 / this.A05, this.A00 / this.A04);
        }
        return null;
    }

    public final void A07() {
        this.A05 = 0;
        this.A04 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A00 = 0;
        this.A07.A0W(0);
        this.A06 = false;
    }
}
