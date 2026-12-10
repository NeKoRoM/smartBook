package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4w */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73724w {
    public static byte[] A09;
    public static String[] A0A = {"", "d6jyZ4YF4aAx6mY2oyMV8cMH3x1tTmGX", "6ShmsSFKDmdiSeaEbVJI0pMmhv", "Jy6CLSdjiTJVmxisrmhO9od6ZqYVQGpz", "aKDRqPZxmSwbRmY5O7VQCqOvGq0yRVmO", "vr6xx06LqTBYtEPA9ZzozSqPDwzkbNaY", "Y84hViIy7qYskGYmJ3QVEouknT", ""};
    public C73714v A01;
    public AbstractC738054 A04;
    public final /* synthetic */ C7980FL A08;
    public final ArrayList<AbstractC738256> A05 = new ArrayList<>();
    public ArrayList<AbstractC738256> A02 = null;
    public final ArrayList<AbstractC738256> A06 = new ArrayList<>();
    public final List<AbstractC738256> A07 = Collections.unmodifiableList(this.A05);
    public int A03 = 2;
    public int A00 = 2;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A09 = new byte[]{113, 56, 34, Ascii.DLE, 37, 37, 48, 50, 57, 52, 53, 107, 56, 86, 17, Ascii.CAN, Ascii.CAN, Ascii.f52480CR, Ascii.ESC, 10, 68, 32, 39, 41, 64, 125, 108, 100, 41, 106, 102, 124, 103, 125, 51, 79, 72, Ascii.NAK, Ascii.DC2, 7, Ascii.DC2, 3, 92, 121, 91, 86, 86, 95, 94, Ascii.SUB, 73, 89, 72, 91, 74, Ascii.SUB, 76, 83, 95, 77, Ascii.SUB, 77, 83, 78, 82, Ascii.SUB, 91, 84, Ascii.SUB, 83, 84, 76, 91, 86, 83, 94, Ascii.SUB, 76, 83, 95, 77, Ascii.DC4, Ascii.SUB, 115, 84, 76, 91, 86, 83, 94, Ascii.SUB, 76, 83, 95, 77, 73, Ascii.SUB, 89, 91, 84, 84, 85, 78, Ascii.SUB, 88, 95, Ascii.SUB, 72, 95, 79, 73, 95, 94, Ascii.SUB, 92, 72, 85, 87, Ascii.SUB, 73, 89, 72, 91, 74, Ascii.SYN, Ascii.SUB, 78, 82, 95, 67, Ascii.SUB, 73, 82, 85, 79, 86, 94, Ascii.SUB, 72, 95, 88, 85, 79, 84, 94, Ascii.SUB, 92, 72, 85, 87, Ascii.SUB, 72, 95, 89, 67, 89, 86, 95, 72, Ascii.SUB, 74, 85, 85, 86, Ascii.DC4, 116, 83, 94, 82, 83, 78, 84, 78, 73, 88, 83, 94, 68, Ascii.f52484GS, 89, 88, 73, 88, 94, 73, 88, 89, 19, Ascii.f52484GS, 116, 83, 75, 92, 81, 84, 89, Ascii.f52484GS, 84, 73, 88, 80, Ascii.f52484GS, 77, 82, 78, 84, 73, 84, 82, 83, Ascii.f52484GS, Ascii.f52492US, 56, 53, 57, 56, 37, Utf8.REPLACEMENT_BYTE, 37, 34, 51, 56, 53, 47, 118, 50, 51, 34, 51, 53, 34, 51, 50, 120, 118, Ascii.f52492US, 56, 32, 55, 58, Utf8.REPLACEMENT_BYTE, 50, 118, 32, Utf8.REPLACEMENT_BYTE, 51, 33, 118, 62, 57, 58, 50, 51, 36, 118, 55, 50, 55, 38, 34, 51, 36, 118, 38, 57, 37, Utf8.REPLACEMENT_BYTE, 34, Utf8.REPLACEMENT_BYTE, 57, 56, 89, 126, 102, 113, 124, 121, 116, 48, 121, 100, 117, 125, 48, 96, Ascii.DEL, 99, 121, 100, 121, Ascii.DEL, 126, 48, Ascii.DC2, 34, 51, 32, 49, 49, 36, 37, 97, 46, 51, 97, 32, 53, 53, 32, 34, 41, 36, 37, 97, 55, 40, 36, 54, 50, 97, 44, 32, 56, 97, 47, 46, 53, 97, 35, 36, 97, 51, 36, 34, 56, 34, 45, 36, 37, 111, 97, 40, 50, Ascii.DC2, 34, 51, 32, 49, 123, 108, 85, 72, Ascii.CAN, 92, 93, 76, 89, 91, 80, 93, 92, Ascii.CAN, 78, 81, 93, 79, Ascii.CAN, 75, 80, 87, 77, 84, 92, Ascii.CAN, 90, 93, Ascii.CAN, 74, 93, 85, 87, 78, 93, 92, Ascii.CAN, 94, 74, 87, 85, Ascii.CAN, 106, 93, 91, 65, 91, 84, 93, 74, 110, 81, 93, 79, Ascii.CAN, 90, 93, 94, 87, 74, 93, Ascii.CAN, 81, 76, Ascii.CAN, 91, 89, 86, Ascii.CAN, 90, 93, Ascii.CAN, 74, 93, 91, 65, 91, 84, 93, 92, 2, Ascii.CAN, 87, 113, 122, 106, 109, 100, 35, 119, 108, 35, 113, 102, 96, 122, 96, 111, 102, 35, 98, 109, 35, 106, 100, 109, 108, 113, 102, 103, 35, 117, 106, 102, 116, 35, 107, 108, 111, 103, 102, 113, 45, 35, 90, 108, 118, 35, 112, 107, 108, 118, 111, 103, 35, 101, 106, 113, 112, 119, 35, 96, 98, 111, 111, 35, 112, 119, 108, 115, 74, 100, 109, 108, 113, 106, 109, 100, 85, 106, 102, 116, 43, 117, 106, 102, 116, 42, 35, 97, 102, 101, 108, 113, 102, 35, 96, 98, 111, 111, 106, 109, 100, 35, 113, 102, 96, 122, 96, 111, 102, 45, 48, 50, 35, 1, 62, 50, 32, 17, 56, 37, 7, 56, 36, 62, 35, 62, 56, 57, Ascii.SYN, 57, 51, 3, 46, 39, 50, Ascii.f52484GS, Ascii.DLE, 8, Ascii.f52488RS, 4, 5, 81, Ascii.CAN, Ascii.f52492US, Ascii.NAK, Ascii.DC4, 9, 81, 2, Ascii.f52481EM, Ascii.f52488RS, 4, Ascii.f52484GS, Ascii.NAK, 81, Ascii.f52492US, Ascii.f52488RS, 5, 81, 19, Ascii.DC4, 81, 92, 64, 81, Ascii.DLE, Ascii.ETB, 5, Ascii.DC4, 3, 81, 4, Ascii.f52492US, Ascii.f52481EM, Ascii.CAN, Ascii.NAK, Ascii.CAN, Ascii.f52492US, Ascii.SYN, 81, Ascii.DLE, 81, 7, Ascii.CAN, Ascii.DC4, 6, 75, 69, 68, 124, 67, 79, 93, 120, 79, 73, 83, 73, 70, 79, 78};
    }

    static {
        A05();
    }

    public C73724w(C7980FL c7980fl) {
        this.A08 = c7980fl;
    }

    private final View A00(int i3, boolean z2) {
        return A0I(i3, z2, Long.MAX_VALUE).A0H;
    }

    private final AbstractC738256 A01(int i3) {
        int size;
        int iA04;
        if (this.A02 == null || (size = this.A02.size()) == 0) {
            return null;
        }
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC738256 abstractC738256 = this.A02.get(i4);
            if (!abstractC738256.A0g()) {
                int i5 = abstractC738256.A0I();
                if (i5 == i3) {
                    abstractC738256.A0T(32);
                    return abstractC738256;
                }
            }
        }
        if (this.A08.A04.A0A() && (iA04 = this.A08.A00.A04(i3)) > 0) {
            int offsetPosition = this.A08.A04.A0E();
            if (iA04 < offsetPosition) {
                long jA04 = this.A08.A04.A04(iA04);
                for (int i6 = 0; i6 < size; i6++) {
                    AbstractC738256 abstractC738257 = this.A02.get(i6);
                    if (!abstractC738257.A0g() && abstractC738257.A0K() == jA04) {
                        abstractC738257.A0T(32);
                        return abstractC738257;
                    }
                }
            }
        }
        return null;
    }

    private final AbstractC738256 A02(int i3, boolean z2) {
        View viewA08;
        int size = this.A05.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC738256 abstractC738256 = this.A05.get(i4);
            if (!abstractC738256.A0g()) {
                int scrapCount = abstractC738256.A0I();
                if (scrapCount == i3 && !abstractC738256.A0Z() && (this.A08.A0s.A09 || !abstractC738256.A0a())) {
                    abstractC738256.A0T(32);
                    return abstractC738256;
                }
            }
        }
        if (!z2 && (viewA08 = this.A08.A01.A08(i3)) != null) {
            AbstractC738256 abstractC738256A0F = C7980FL.A0F(viewA08);
            this.A08.A01.A0G(viewA08);
            int iA07 = this.A08.A01.A07(viewA08);
            if (iA07 != -1) {
                this.A08.A01.A0C(iA07);
                A0S(viewA08);
                abstractC738256A0F.A0T(8224);
                return abstractC738256A0F;
            }
            throw new IllegalStateException(A04(565, 52, 123) + abstractC738256A0F + this.A08.A1H());
        }
        int size2 = this.A06.size();
        for (int i5 = 0; i5 < size2; i5++) {
            AbstractC738256 holder = this.A06.get(i5);
            String[] strArr = A0A;
            String str = strArr[7];
            String str2 = strArr[0];
            int cacheSize = str.length();
            int scrapCount2 = str2.length();
            if (cacheSize != scrapCount2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[4] = "JIr6ryR6hWTh2WYmHdarh5TP4xAypylw";
            strArr2[1] = "npmC62BAQEqZygYceoAiNhkQGghR92x0";
            if (!holder.A0Z()) {
                int scrapCount3 = holder.A0I();
                if (scrapCount3 == i3) {
                    if (!z2) {
                        this.A06.remove(i5);
                    }
                    return holder;
                }
            }
        }
        return null;
    }

    private final AbstractC738256 A03(long j3, int i3, boolean z2) {
        int count = this.A05.size();
        for (int i4 = count - 1; i4 >= 0; i4--) {
            AbstractC738256 abstractC738256 = this.A05.get(i4);
            if (abstractC738256.A0K() == j3 && !abstractC738256.A0g()) {
                int count2 = abstractC738256.A0H();
                if (i3 == count2) {
                    abstractC738256.A0T(32);
                    boolean zA0a = abstractC738256.A0a();
                    String[] strArr = A0A;
                    String str = strArr[2];
                    String str2 = strArr[6];
                    int i5 = str.length();
                    int count3 = str2.length();
                    if (i5 == count3) {
                        String[] strArr2 = A0A;
                        strArr2[4] = "3Wf6vMFZ4V6K3VYEAeXlgILB3Kqn8tmj";
                        strArr2[1] = "2gRFj7AUivxslEY3Do0gPT185jjA6g6i";
                        if (zA0a && !this.A08.A0s.A07()) {
                            abstractC738256.A0U(2, 14);
                        }
                        return abstractC738256;
                    }
                } else if (z2) {
                    continue;
                } else {
                    this.A05.remove(i4);
                    C7980FL c7980fl = this.A08;
                    View view = abstractC738256.A0H;
                    String[] strArr3 = A0A;
                    String str3 = strArr3[7];
                    String str4 = strArr3[0];
                    int i6 = str3.length();
                    int count4 = str4.length();
                    if (i6 == count4) {
                        String[] strArr4 = A0A;
                        strArr4[5] = "QSy8SYzj9TGZXONlvrRd2Hl7xNggaX2t";
                        strArr4[3] = "FStY7c67BTbAcWAeNWEJdNOuKPlMCdqH";
                        c7980fl.removeDetachedView(view, false);
                        A0R(abstractC738256.A0H);
                    }
                }
                throw new RuntimeException();
            }
        }
        int count5 = this.A06.size();
        for (int i7 = count5 - 1; i7 >= 0; i7--) {
            AbstractC738256 abstractC738257 = this.A06.get(i7);
            if (abstractC738257.A0K() == j3) {
                int count6 = abstractC738257.A0H();
                if (i3 == count6) {
                    if (!z2) {
                        this.A06.remove(i7);
                    }
                    return abstractC738257;
                }
                if (!z2) {
                    A07(i7);
                    String[] strArr5 = A0A;
                    String str5 = strArr5[7];
                    String str6 = strArr5[0];
                    int cacheSize = str5.length();
                    int count7 = str6.length();
                    if (cacheSize != count7) {
                        throw new RuntimeException();
                    }
                    String[] strArr6 = A0A;
                    strArr6[2] = "Px4MCeB3tpw5Kws4bgsL6OQ2tD";
                    strArr6[6] = "cZzmTfGm3PDqBsfSjCaAnG9aB7";
                    return null;
                }
            }
        }
        return null;
    }

    private final void A06() {
        int count = this.A06.size();
        for (int count2 = count - 1; count2 >= 0; count2--) {
            A07(count2);
        }
        this.A06.clear();
        if (C7980FL.A1E) {
            this.A08.A02.A02();
        }
    }

    private final void A07(int i3) {
        A0Z(this.A06.get(i3), true);
        this.A06.remove(i3);
    }

    private void A08(ViewGroup viewGroup, boolean z2) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                A08((ViewGroup) childAt, true);
            }
        }
        if (!z2) {
            return;
        }
        if (viewGroup.getVisibility() == 4) {
            viewGroup.setVisibility(0);
            viewGroup.setVisibility(4);
        } else {
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }
    }

    private void A09(AbstractC738256 abstractC738256) {
        if (this.A08.A1o()) {
            View view = abstractC738256.A0H;
            if (AbstractC72833T.A00(view) == 0) {
                AbstractC72833T.A09(view, 1);
            }
            if (AbstractC72833T.A0F(view)) {
                return;
            }
            String[] strArr = A0A;
            if (strArr[4].charAt(14) != strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "r5izwM6EITTd8J0QgfTuliuK3Ylx6gnH";
            strArr2[3] = "CLm8SGIYJT8sX0J5oMrTiG0qZUHKeksn";
            abstractC738256.A0T(Http2.INITIAL_MAX_FRAME_SIZE);
            AbstractC72833T.A0B(view, this.A08.A09.A0A());
        }
    }

    private void A0A(AbstractC738256 abstractC738256) {
        if (abstractC738256.A0H instanceof ViewGroup) {
            A08((ViewGroup) abstractC738256.A0H, false);
        }
    }

    private final void A0B(AbstractC738256 abstractC738256) {
        if (0 != 0) {
            throw new NullPointerException(A04(IronSourceError.ERROR_BN_BANNER_CONTAINER_IS_NULL, 14, 32));
        }
        if (this.A08.A0s != null) {
            this.A08.A0t.A0B(abstractC738256);
        }
    }

    private final boolean A0C(AbstractC738256 abstractC738256) {
        if (abstractC738256.A0a()) {
            return this.A08.A0s.A07();
        }
        if (abstractC738256.A03 >= 0 && abstractC738256.A03 < this.A08.A04.A0E()) {
            if (!this.A08.A0s.A07()) {
                int iA03 = this.A08.A04.A03(abstractC738256.A03);
                int type = abstractC738256.A0H();
                if (iA03 != type) {
                    return false;
                }
            }
            return !this.A08.A04.A0A() || abstractC738256.A0K() == this.A08.A04.A04(abstractC738256.A03);
        }
        throw new IndexOutOfBoundsException(A04(211, 60, 92) + abstractC738256 + this.A08.A1H());
    }

    private boolean A0D(AbstractC738256 abstractC738256, int i3, int i4, long j3) {
        abstractC738256.A08 = this.A08;
        int iA0H = abstractC738256.A0H();
        long nanoTime = this.A08.getNanoTime();
        if (j3 != Long.MAX_VALUE && !this.A01.A0A(iA0H, nanoTime, j3)) {
            return false;
        }
        this.A08.A04.A09(abstractC738256, i3);
        this.A01.A05(abstractC738256.A0H(), this.A08.getNanoTime() - nanoTime);
        A09(abstractC738256);
        if (this.A08.A0s.A07()) {
            abstractC738256.A04 = i4;
            return true;
        }
        return true;
    }

    public final int A0E() {
        return this.A05.size();
    }

    public final View A0F(int i3) {
        return this.A05.get(i3).A0H;
    }

    public final View A0G(int i3) {
        return A00(i3, false);
    }

    public final C73714v A0H() {
        if (this.A01 == null) {
            this.A01 = new C73714v();
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0261  */
    /* JADX WARN: Code duplicated, block: B:103:0x0264  */
    /* JADX WARN: Code duplicated, block: B:105:0x026a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0276  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:87:0x0204  */
    /* JADX WARN: Code duplicated, block: B:93:0x021a  */
    /* JADX WARN: Code duplicated, block: B:94:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0236  */
    /* JADX WARN: Code duplicated, block: B:98:0x0244  */
    /* JADX WARN: Code duplicated, block: B:99:0x0252  */
    public final AbstractC738256 A0I(int i3, boolean z2, long j3) {
        boolean zA0D;
        ViewGroup.LayoutParams layoutParams;
        boolean zCheckLayoutParams;
        String[] strArr;
        C73654p c73654p;
        int iA04;
        C7980FL c7980flA0H;
        if (i3 >= 0 && i3 < this.A08.A0s.A03()) {
            boolean z3 = false;
            AbstractC738256 abstractC738256A05 = null;
            boolean fromScrapOrHiddenOrCache = this.A08.A0s.A07();
            if (fromScrapOrHiddenOrCache) {
                abstractC738256A05 = A01(i3);
                z3 = abstractC738256A05 != null;
            }
            if (abstractC738256A05 == null && (abstractC738256A05 = A02(i3, z2)) != null) {
                boolean fromScrapOrHiddenOrCache2 = A0C(abstractC738256A05);
                if (!fromScrapOrHiddenOrCache2) {
                    if (!z2) {
                        String[] strArr2 = A0A;
                        if (strArr2[2].length() == strArr2[6].length()) {
                            String[] strArr3 = A0A;
                            strArr3[7] = "";
                            strArr3[0] = "";
                            abstractC738256A05.A0T(4);
                            boolean fromScrapOrHiddenOrCache3 = abstractC738256A05.A0b();
                            if (fromScrapOrHiddenOrCache3) {
                                this.A08.removeDetachedView(abstractC738256A05.A0H, false);
                                abstractC738256A05.A0S();
                            } else {
                                boolean fromScrapOrHiddenOrCache4 = abstractC738256A05.A0g();
                                if (fromScrapOrHiddenOrCache4) {
                                    abstractC738256A05.A0O();
                                }
                            }
                            A0X(abstractC738256A05);
                        }
                    }
                    abstractC738256A05 = null;
                } else {
                    z3 = true;
                }
                if (abstractC738256A05 == null) {
                    iA04 = this.A08.A00.A04(i3);
                    if (iA04 >= 0) {
                    }
                    throw new IndexOutOfBoundsException(A04(165, 46, 55) + i3 + A04(13, 8, 116) + iA04 + A04(35, 8, 108) + this.A08.A0s.A03() + this.A08.A1H());
                }
                if (z3) {
                    abstractC738256A05.A0U(0, Segment.SIZE);
                    if (this.A08.A0s.A0C) {
                        int changeFlags = AbstractC73604k.A00(abstractC738256A05);
                        C73594j info = this.A08.A05.A09(this.A08.A0s, abstractC738256A05, changeFlags | 4096, abstractC738256A05.A0L());
                        this.A08.A1i(abstractC738256A05, info);
                    }
                }
                zA0D = false;
                if (!this.A08.A0s.A07()) {
                    if (abstractC738256A05.A0Y()) {
                        zA0D = A0D(abstractC738256A05, this.A08.A00.A04(i3), i3, j3);
                    } else {
                        zA0D = A0D(abstractC738256A05, this.A08.A00.A04(i3), i3, j3);
                    }
                } else if (abstractC738256A05.A0Y()) {
                    zA0D = A0D(abstractC738256A05, this.A08.A00.A04(i3), i3, j3);
                } else {
                    zA0D = A0D(abstractC738256A05, this.A08.A00.A04(i3), i3, j3);
                }
                layoutParams = abstractC738256A05.A0H.getLayoutParams();
                if (layoutParams == null) {
                    c73654p = (C73654p) this.A08.generateDefaultLayoutParams();
                    abstractC738256A05.A0H.setLayoutParams(c73654p);
                } else {
                    zCheckLayoutParams = this.A08.checkLayoutParams(layoutParams);
                    strArr = A0A;
                    if (strArr[5].charAt(9) != strArr[3].charAt(9)) {
                        String[] strArr4 = A0A;
                        strArr4[2] = "zCboBEvvN0uPYmtuolLcQSfyvv";
                        strArr4[6] = "oQlbeeNPYINxaBCA8kGLswkn0x";
                        if (!zCheckLayoutParams) {
                            c73654p = (C73654p) this.A08.generateLayoutParams(layoutParams);
                            abstractC738256A05.A0H.setLayoutParams(c73654p);
                        } else {
                            c73654p = (C73654p) layoutParams;
                        }
                    } else {
                        String[] strArr5 = A0A;
                        strArr5[7] = "";
                        strArr5[0] = "";
                        if (!zCheckLayoutParams) {
                            c73654p = (C73654p) this.A08.generateLayoutParams(layoutParams);
                            abstractC738256A05.A0H.setLayoutParams(c73654p);
                        } else {
                            c73654p = (C73654p) layoutParams;
                        }
                    }
                }
                c73654p.A00 = abstractC738256A05;
                c73654p.A02 = !z3 && zA0D;
                return abstractC738256A05;
            }
            if (abstractC738256A05 == null) {
                iA04 = this.A08.A00.A04(i3);
                if (iA04 >= 0 || iA04 >= this.A08.A04.A0E()) {
                    throw new IndexOutOfBoundsException(A04(165, 46, 55) + i3 + A04(13, 8, 116) + iA04 + A04(35, 8, 108) + this.A08.A0s.A03() + this.A08.A1H());
                }
                int offsetPosition = this.A08.A04.A03(iA04);
                boolean fromScrapOrHiddenOrCache5 = this.A08.A04.A0A();
                if (fromScrapOrHiddenOrCache5 && (abstractC738256A05 = A03(this.A08.A04.A04(iA04), offsetPosition, z2)) != null) {
                    abstractC738256A05.A03 = iA04;
                    z3 = true;
                }
                if (abstractC738256A05 == null && 0 != 0) {
                    throw new NullPointerException(A04(540, 25, 93));
                }
                if (abstractC738256A05 == null && (abstractC738256A05 = A0H().A03(offsetPosition)) != null) {
                    abstractC738256A05.A0Q();
                    boolean fromScrapOrHiddenOrCache6 = C7980FL.A1C;
                    if (fromScrapOrHiddenOrCache6) {
                        A0A(abstractC738256A05);
                    }
                }
                if (abstractC738256A05 == null) {
                    long nanoTime = this.A08.getNanoTime();
                    String[] strArr6 = A0A;
                    if (strArr6[4].charAt(14) == strArr6[1].charAt(14)) {
                        String[] strArr7 = A0A;
                        strArr7[5] = "boNM8OY2bTpFYgdjXbnYcgq0xZrcwPhs";
                        strArr7[3] = "UkhWCoe8HTTYlCSa40rnYF5pqDe823no";
                        if (j3 != Long.MAX_VALUE) {
                            boolean fromScrapOrHiddenOrCache7 = this.A01.A0B(offsetPosition, nanoTime, j3);
                            if (!fromScrapOrHiddenOrCache7) {
                                return null;
                            }
                        }
                        abstractC738256A05 = this.A08.A04.A05(this.A08, offsetPosition);
                        boolean fromScrapOrHiddenOrCache8 = C7980FL.A1E;
                        if (fromScrapOrHiddenOrCache8 && (c7980flA0H = C7980FL.A0H(abstractC738256A05.A0H)) != null) {
                            abstractC738256A05.A09 = new WeakReference<>(c7980flA0H);
                        }
                        this.A01.A06(offsetPosition, this.A08.getNanoTime() - nanoTime);
                    }
                }
            }
            if (z3 && !this.A08.A0s.A07() && abstractC738256A05.A0i(Segment.SIZE)) {
                abstractC738256A05.A0U(0, Segment.SIZE);
                if (this.A08.A0s.A0C) {
                    int changeFlags2 = AbstractC73604k.A00(abstractC738256A05);
                    C73594j info2 = this.A08.A05.A09(this.A08.A0s, abstractC738256A05, changeFlags2 | 4096, abstractC738256A05.A0L());
                    this.A08.A1i(abstractC738256A05, info2);
                }
            }
            zA0D = false;
            if (!this.A08.A0s.A07() && abstractC738256A05.A0Y()) {
                abstractC738256A05.A04 = i3;
            } else if (abstractC738256A05.A0Y() || abstractC738256A05.A0e() || abstractC738256A05.A0Z()) {
                zA0D = A0D(abstractC738256A05, this.A08.A00.A04(i3), i3, j3);
            }
            layoutParams = abstractC738256A05.A0H.getLayoutParams();
            if (layoutParams == null) {
                c73654p = (C73654p) this.A08.generateDefaultLayoutParams();
                abstractC738256A05.A0H.setLayoutParams(c73654p);
            } else {
                zCheckLayoutParams = this.A08.checkLayoutParams(layoutParams);
                strArr = A0A;
                if (strArr[5].charAt(9) != strArr[3].charAt(9)) {
                    String[] strArr8 = A0A;
                    strArr8[2] = "zCboBEvvN0uPYmtuolLcQSfyvv";
                    strArr8[6] = "oQlbeeNPYINxaBCA8kGLswkn0x";
                    if (!zCheckLayoutParams) {
                        c73654p = (C73654p) this.A08.generateLayoutParams(layoutParams);
                        abstractC738256A05.A0H.setLayoutParams(c73654p);
                    } else {
                        c73654p = (C73654p) layoutParams;
                    }
                } else {
                    String[] strArr9 = A0A;
                    strArr9[7] = "";
                    strArr9[0] = "";
                    if (!zCheckLayoutParams) {
                        c73654p = (C73654p) this.A08.generateLayoutParams(layoutParams);
                        abstractC738256A05.A0H.setLayoutParams(c73654p);
                    } else {
                        c73654p = (C73654p) layoutParams;
                    }
                }
            }
            c73654p.A00 = abstractC738256A05;
            c73654p.A02 = !z3 && zA0D;
            return abstractC738256A05;
            throw new RuntimeException();
        }
        throw new IndexOutOfBoundsException(A04(271, 22, 26) + i3 + A04(12, 1, 26) + i3 + A04(21, 14, 3) + this.A08.A0s.A03() + this.A08.A1H());
    }

    public final List<AbstractC738256> A0J() {
        return this.A07;
    }

    public final void A0K() {
        int size = this.A06.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A06.get(i3).A0M();
        }
        int i4 = this.A05.size();
        for (int scrapCount = 0; scrapCount < i4; scrapCount++) {
            this.A05.get(scrapCount).A0M();
        }
        if (this.A02 != null) {
            int changedScrapCount = this.A02.size();
            for (int scrapCount2 = 0; scrapCount2 < changedScrapCount; scrapCount2++) {
                this.A02.get(scrapCount2).A0M();
            }
        }
    }

    public final void A0L() {
        this.A05.clear();
        if (this.A02 != null) {
            this.A02.clear();
        }
    }

    public final void A0M() {
        int size = this.A06.size();
        for (int i3 = 0; i3 < size; i3++) {
            C73654p c73654p = (C73654p) this.A06.get(i3).A0H.getLayoutParams();
            if (c73654p != null) {
                c73654p.A01 = true;
            }
        }
    }

    public final void A0N() {
        if (this.A08.A04 != null && this.A08.A04.A0A()) {
            int size = this.A06.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC738256 abstractC738256 = this.A06.get(i3);
                if (abstractC738256 != null) {
                    abstractC738256.A0T(6);
                    abstractC738256.A0W(null);
                }
            }
            return;
        }
        A06();
    }

    public final void A0O() {
        int i3 = this.A08.A06 != null ? this.A08.A06.A00 : 0;
        int extraCache = this.A03;
        this.A00 = extraCache + i3;
        int extraCache2 = this.A06.size();
        for (int i4 = extraCache2 - 1; i4 >= 0; i4--) {
            int size = this.A06.size();
            int i5 = this.A00;
            String[] strArr = A0A;
            String str = strArr[5];
            String str2 = strArr[3];
            int i6 = str.charAt(9);
            int extraCache3 = str2.charAt(9);
            if (i6 != extraCache3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "FM5srU9o6TBj8QlSYYqmaX9MZyJMPTMr";
            strArr2[3] = "mnADOFh1HT7Eu0tfTP5EsiAEmob0QgOc";
            if (size > i5) {
                A07(i4);
            } else {
                return;
            }
        }
    }

    public final void A0P() {
        this.A05.clear();
        A06();
    }

    public final void A0Q(int i3) {
        this.A03 = i3;
        A0O();
    }

    public final void A0R(View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        abstractC738256A0F.A0F = null;
        abstractC738256A0F.A0G = false;
        abstractC738256A0F.A0O();
        A0X(abstractC738256A0F);
    }

    public final void A0S(View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F.A0i(12) || !abstractC738256A0F.A0d() || this.A08.A1w(abstractC738256A0F)) {
            if (!abstractC738256A0F.A0Z() || abstractC738256A0F.A0a() || this.A08.A04.A0A()) {
                abstractC738256A0F.A0V(this, false);
                this.A05.add(abstractC738256A0F);
                return;
            }
            throw new IllegalArgumentException(A04(43, 122, 48) + this.A08.A1H());
        }
        if (this.A02 == null) {
            this.A02 = new ArrayList<>();
        }
        abstractC738256A0F.A0V(this, true);
        this.A02.add(abstractC738256A0F);
    }

    public final void A0T(View view) {
        AbstractC738256 abstractC738256A0F = C7980FL.A0F(view);
        if (abstractC738256A0F.A0c()) {
            this.A08.removeDetachedView(view, false);
        }
        if (abstractC738256A0F.A0b()) {
            abstractC738256A0F.A0S();
        } else if (abstractC738256A0F.A0g()) {
            abstractC738256A0F.A0O();
        }
        A0X(abstractC738256A0F);
    }

    public final void A0U(AbstractC73524c abstractC73524c, AbstractC73524c abstractC73524c2, boolean z2) {
        A0P();
        A0H().A08(abstractC73524c, abstractC73524c2, z2);
    }

    public final void A0V(C73714v c73714v) {
        if (this.A01 != null) {
            this.A01.A04();
        }
        this.A01 = c73714v;
        if (c73714v != null) {
            C73714v c73714v2 = this.A01;
            AbstractC73524c adapter = this.A08.getAdapter();
            String[] strArr = A0A;
            if (strArr[2].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[4] = "lsZK0accpgBQgJYjkQv5Abfcayw6pcR0";
            strArr2[1] = "Z7g3Rn3k4gV3vNYe90sCMa52PcoBzFf1";
            c73714v2.A07(adapter);
        }
    }

    public final void A0W(AbstractC738054 abstractC738054) {
        this.A04 = abstractC738054;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[LOOP:0: B:47:0x0102->B:60:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[EDGE_INSN: B:65:0x0118->B:50:0x0118 BREAK  A[LOOP:0: B:47:0x0102->B:60:0x0137], SYNTHETIC] */
    public final void A0X(AbstractC738256 abstractC738256) {
        boolean transientStatePreventsRecycling;
        boolean transientStatePreventsRecycling2;
        int size;
        String[] strArr;
        boolean transientStatePreventsRecycling3;
        boolean transientStatePreventsRecycling4;
        int i3;
        boolean transientStatePreventsRecycling5;
        if (abstractC738256.A0b() || abstractC738256.A0H.getParent() != null) {
            throw new IllegalArgumentException(A04(293, 56, 75) + abstractC738256.A0b() + A04(0, 12, 91) + (abstractC738256.A0H.getParent() != null) + this.A08.A1H());
        }
        boolean zA0c = abstractC738256.A0c();
        String[] strArr2 = A0A;
        if (strArr2[4].charAt(14) == strArr2[1].charAt(14)) {
            String[] strArr3 = A0A;
            strArr3[2] = "XmVzY8sdohxIZJ5Ojk7HGi6GVO";
            strArr3[6] = "m3xjIJQIi7Ro4dRZ8OgPCgQ0SJ";
            if (!zA0c) {
                if (abstractC738256.A0f()) {
                    throw new IllegalArgumentException(A04(430, InterfaceC13347c3.d.b.f99517h, 9) + this.A08.A1H());
                }
                boolean zA09 = abstractC738256.A09();
                if (this.A08.A04 != null && zA09) {
                    boolean transientStatePreventsRecycling6 = this.A08.A04.A0B(abstractC738256);
                    if (transientStatePreventsRecycling6) {
                        transientStatePreventsRecycling = true;
                    } else {
                        transientStatePreventsRecycling = false;
                    }
                } else {
                    transientStatePreventsRecycling = false;
                }
                int targetCacheIndex = 0;
                boolean z2 = false;
                if (transientStatePreventsRecycling) {
                    if (this.A00 > 0) {
                        transientStatePreventsRecycling2 = abstractC738256.A0i(IronSourceError.ERROR_CAPPED_PER_SESSION);
                        if (!transientStatePreventsRecycling2) {
                            size = this.A06.size();
                            if (size >= this.A00) {
                                A07(0);
                                size--;
                            }
                            strArr = A0A;
                            if (strArr[5].charAt(9) == strArr[3].charAt(9)) {
                                String[] strArr4 = A0A;
                                strArr4[4] = "Q1OZT6LnkVYbRcYxNkw6Mn7gWXto99yC";
                                strArr4[1] = "RVxEgLz70808ymY8dF1xTnmhZlFYlEUe";
                                transientStatePreventsRecycling3 = C7980FL.A1E;
                                if (transientStatePreventsRecycling3) {
                                    transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC738256.A03);
                                    if (!transientStatePreventsRecycling4) {
                                        i3 = size - 1;
                                        while (i3 >= 0) {
                                            transientStatePreventsRecycling5 = this.A08.A02.A05(this.A06.get(i3).A03);
                                            if (!transientStatePreventsRecycling5) {
                                                break;
                                                break;
                                            }
                                            i3--;
                                        }
                                        size = i3 + 1;
                                    }
                                }
                                this.A06.add(size, abstractC738256);
                                targetCacheIndex = 1;
                            }
                        }
                    }
                    if (targetCacheIndex == 0) {
                        A0Z(abstractC738256, true);
                        z2 = true;
                    }
                } else {
                    boolean transientStatePreventsRecycling7 = abstractC738256.A0h();
                    if (transientStatePreventsRecycling7) {
                        if (this.A00 > 0) {
                            transientStatePreventsRecycling2 = abstractC738256.A0i(IronSourceError.ERROR_CAPPED_PER_SESSION);
                            if (!transientStatePreventsRecycling2) {
                                size = this.A06.size();
                                if (size >= this.A00 && size > 0) {
                                    A07(0);
                                    size--;
                                }
                                strArr = A0A;
                                if (strArr[5].charAt(9) == strArr[3].charAt(9)) {
                                    String[] strArr5 = A0A;
                                    strArr5[4] = "Q1OZT6LnkVYbRcYxNkw6Mn7gWXto99yC";
                                    strArr5[1] = "RVxEgLz70808ymY8dF1xTnmhZlFYlEUe";
                                    transientStatePreventsRecycling3 = C7980FL.A1E;
                                    if (transientStatePreventsRecycling3 && size > 0) {
                                        transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC738256.A03);
                                        if (!transientStatePreventsRecycling4) {
                                            i3 = size - 1;
                                            while (i3 >= 0) {
                                                transientStatePreventsRecycling5 = this.A08.A02.A05(this.A06.get(i3).A03);
                                                if (!transientStatePreventsRecycling5) {
                                                    break;
                                                } else {
                                                    i3--;
                                                }
                                            }
                                            size = i3 + 1;
                                        }
                                    }
                                    this.A06.add(size, abstractC738256);
                                    targetCacheIndex = 1;
                                }
                            }
                        }
                        if (targetCacheIndex == 0) {
                            A0Z(abstractC738256, true);
                            z2 = true;
                        }
                    }
                }
                this.A08.A0t.A0B(abstractC738256);
                if (targetCacheIndex == 0 && !z2 && zA09) {
                    abstractC738256.A08 = null;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException(A04(349, 81, 50) + abstractC738256 + this.A08.A1H());
        }
        throw new RuntimeException();
    }

    public final void A0Y(AbstractC738256 abstractC738256) {
        if (abstractC738256.A0G) {
            ArrayList<AbstractC738256> arrayList = this.A02;
            String[] strArr = A0A;
            if (strArr[7].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[2] = "g9dUUHlnr2dNWy2bvXbXpUnxFV";
            strArr2[6] = "1VljHDZyW4yQ7QRXruVc6WBcEp";
            arrayList.remove(abstractC738256);
        } else {
            this.A05.remove(abstractC738256);
        }
        abstractC738256.A0F = null;
        abstractC738256.A0G = false;
        abstractC738256.A0O();
    }

    public final void A0Z(AbstractC738256 abstractC738256, boolean z2) {
        C7980FL.A0s(abstractC738256);
        if (abstractC738256.A0i(Http2.INITIAL_MAX_FRAME_SIZE)) {
            abstractC738256.A0U(0, Http2.INITIAL_MAX_FRAME_SIZE);
            AbstractC72833T.A0B(abstractC738256.A0H, null);
        }
        if (z2) {
            A0B(abstractC738256);
        }
        abstractC738256.A08 = null;
        A0H().A09(abstractC738256);
    }
}
