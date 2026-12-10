package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ed */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7936Ed implements InterfaceC9194ZB {
    public static byte[] A0M;
    public static String[] A0N = {"w8VAAYxajCwIoAYYjD3lLavMTkUOaMKn", "LsuplI2AFLx33t6glLoweUUwBxsDM6eJ", "n5ZpgNe8kAkQTw0twR8R0sU4HpYvcw33", "rwAXW1DnXASIJgDkZIisH2bihwrxiuKR", "nh92Wxhsr0aH2lO7Xy4xTBv2WwV0hwN3", "", "RFoFjGknfB0i2", "f5Io1mcG5jEJO"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public C76529h A05;
    public C7671A1 A06;
    public C7672A2 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Handler A0C;
    public final Handler A0D;
    public final C7935Ec A0E;
    public final C7690AK A0F;
    public final C7691AL A0G;
    public final AbstractC8067Go A0H;
    public final C8068Gp A0I;
    public final ArrayDeque<C76569l> A0J;
    public final CopyOnWriteArraySet<InterfaceC7675A5> A0K;
    public final InterfaceC9193ZA[] A0L;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0M, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0M = new byte[]{-35, Ascii.CAN, -48, 3, -6, -37, -9, -20, 4, -16, -3, -44, -8, -5, -9, 37, 88, 79, 48, 76, 65, 89, 69, 82, 44, 73, 66, Ascii.f52489SI, Ascii.DC2, Ascii.f52490SO, Ascii.CAN, Ascii.f52490SO, Ascii.DC4, 4, 41, 36, 47, -37, -64, -45, -38, -45, -49, -31, -45, -114, Ascii.f52490SO, -35, -96, -37, 34, Ascii.DC4, Ascii.DC4, Ascii.SUB, 3, Ascii.f52488RS, -49, Ascii.CAN, Ascii.SYN, Ascii.f52484GS, Ascii.f52488RS, 33, Ascii.DC4, 19, -49, 17, Ascii.DC4, Ascii.DC2, Ascii.DLE, 36, 34, Ascii.DC4, -49, Ascii.DLE, Ascii.f52484GS, -49, Ascii.DLE, 19, -49, Ascii.CAN, 34, -49, Ascii.f52492US, Ascii.ESC, Ascii.DLE, 40, Ascii.CAN, Ascii.f52484GS, Ascii.SYN};
    }

    static {
        A03();
    }

    public C7936Ed(InterfaceC9193ZA[] interfaceC9193ZAArr, AbstractC8067Go abstractC8067Go, InterfaceC76669w interfaceC76669w, InterfaceC8123Hi interfaceC8123Hi) {
        Log.i(A02(2, 13, 30), A02(33, 5, 78) + Integer.toHexString(System.identityHashCode(this)) + A02(0, 2, 80) + A02(15, 18, BuildConfig.API_LEVEL) + A02(47, 3, 19) + AbstractC8161IK.A04 + A02(46, 1, 68));
        AbstractC8120Hf.A04(interfaceC9193ZAArr.length > 0);
        this.A0L = (InterfaceC9193ZA[]) AbstractC8120Hf.A01(interfaceC9193ZAArr);
        this.A0H = (AbstractC8067Go) AbstractC8120Hf.A01(abstractC8067Go);
        this.A0A = false;
        this.A03 = 0;
        this.A0B = false;
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0I = new C8068Gp(new C7686AG[interfaceC9193ZAArr.length], new InterfaceC8064Gl[interfaceC9193ZAArr.length], null);
        this.A0G = new C7691AL();
        this.A0F = new C7690AK();
        this.A07 = C7672A2.A05;
        final Looper looperMyLooper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
        this.A0C = new Handler(looperMyLooper) { // from class: com.facebook.ads.redexgen.X.9k
            @Override // android.os.Handler
            public final void handleMessage(Message msg) throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return;
                }
                try {
                    this.A00.A0A(msg);
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                }
            }
        };
        this.A06 = new C7671A1(AbstractC7692AM.A01, 0L, TrackGroupArray.A04, this.A0I);
        this.A0J = new ArrayDeque<>();
        this.A0E = new C7935Ec(interfaceC9193ZAArr, abstractC8067Go, this.A0I, interfaceC76669w, this.A0A, this.A03, this.A0B, this.A0C, this, interfaceC8123Hi);
        this.A0D = new Handler(this.A0E.A0w());
    }

    private long A00(long j3) {
        long jA01 = AbstractC76469b.A01(j3);
        if (!this.A06.A04.A01()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            long positionMs = this.A0F.A08();
            return jA01 + positionMs;
        }
        return jA01;
    }

    private C7671A1 A01(boolean z2, boolean z3, int i3) {
        C8068Gp c8068Gp;
        if (z2) {
            this.A01 = 0;
            this.A00 = 0;
            this.A04 = 0L;
        } else {
            this.A01 = A74();
            this.A00 = A07();
            this.A04 = A71();
        }
        AbstractC7692AM abstractC7692AM = z3 ? AbstractC7692AM.A01 : this.A06.A03;
        Object obj = z3 ? null : this.A06.A07;
        C7952Et c7952Et = this.A06.A04;
        long j3 = this.A06.A02;
        long j4 = this.A06.A01;
        TrackGroupArray trackGroupArray = z3 ? TrackGroupArray.A04 : this.A06.A05;
        if (z3) {
            c8068Gp = this.A0I;
        } else {
            c8068Gp = this.A06.A06;
        }
        return new C7671A1(abstractC7692AM, obj, c7952Et, j3, j4, i3, false, trackGroupArray, c8068Gp);
    }

    private void A04(C7671A1 c7671a1, int i3, boolean z2, int i4) {
        int i5;
        C7671A1 c7671a1A04 = c7671a1;
        this.A02 -= i3;
        if (this.A02 == 0) {
            if (c7671a1A04.A02 == C16907C.TIME_UNSET) {
                c7671a1A04 = c7671a1A04.A04(c7671a1A04.A04, 0L, c7671a1A04.A01);
            }
            if ((!this.A06.A03.A0E() || this.A08) && c7671a1A04.A03.A0E()) {
                this.A00 = 0;
                this.A01 = 0;
                if (A0N[2].charAt(11) == 'f') {
                    throw new RuntimeException();
                }
                A0N[2] = "I0z9XBogSeP4xaPMoEVv8Y3CsXKu0t6N";
                this.A04 = 0L;
            }
            if (this.A08) {
                i5 = 0;
            } else {
                i5 = 2;
            }
            boolean z3 = this.A09;
            this.A08 = false;
            this.A09 = false;
            A05(c7671a1A04, z2, i4, i5, z3, false);
        }
    }

    private void A05(final C7671A1 c7671a1, final boolean z2, final int i3, final int i4, final boolean z3, final boolean z4) {
        boolean z5 = !this.A0J.isEmpty();
        ArrayDeque<C76569l> arrayDeque = this.A0J;
        final C7671A1 c7671a2 = this.A06;
        final CopyOnWriteArraySet<InterfaceC7675A5> copyOnWriteArraySet = this.A0K;
        final AbstractC8067Go abstractC8067Go = this.A0H;
        final boolean z6 = this.A0A;
        arrayDeque.addLast((C76569l) new Object(c7671a1, c7671a2, copyOnWriteArraySet, abstractC8067Go, z2, i3, i4, z3, z6, z4) { // from class: com.facebook.ads.redexgen.X.9l
            public static String[] A0C = {"KYzLQiBmn0FiQRjPmzMoZyTMXJUCYazH", "8ZWwkBEIP5GpfkYlq", "GsiX37b8ObJA1d3iwpzM", "DZldgTYE3duYcDTffrrsish34ss3C", "owziJE4ETQEY5DqdH7kHnL5e4jEZYH", "elngO9mL6FpjJEe4il6taIIRZ5n02WzG", "vc3a7vRG", "Ibw5ifPZZc9LdA"};
            public final int A00;
            public final int A01;
            public final C7671A1 A02;
            public final AbstractC8067Go A03;
            public final Set<InterfaceC7675A5> A04;
            public final boolean A05;
            public final boolean A06;
            public final boolean A07;
            public final boolean A08;
            public final boolean A09;
            public final boolean A0A;
            public final boolean A0B;

            {
                this.A02 = c7671a1;
                this.A04 = copyOnWriteArraySet;
                this.A03 = abstractC8067Go;
                this.A08 = z2;
                this.A00 = i3;
                this.A01 = i4;
                this.A09 = z3;
                this.A06 = z6;
                this.A07 = z4 || c7671a2.A00 != c7671a1.A00;
                this.A0A = (c7671a2.A03 == c7671a1.A03 && c7671a2.A07 == c7671a1.A07) ? false : true;
                this.A05 = c7671a2.A08 != c7671a1.A08;
                this.A0B = c7671a2.A06 != c7671a1.A06;
            }

            public final void A00() {
                Iterator<InterfaceC7675A5> it;
                if (this.A0A || this.A01 == 0) {
                    Iterator<InterfaceC7675A5> it2 = this.A04.iterator();
                    while (it2.hasNext()) {
                        it2.next().ADm(this.A02.A03, this.A02.A07, this.A01);
                    }
                }
                if (this.A08) {
                    for (InterfaceC7675A5 listener : this.A04) {
                        listener.ADA(this.A00);
                    }
                }
                boolean z7 = this.A0B;
                if (A0C[0].charAt(4) == 'F') {
                    throw new RuntimeException();
                }
                A0C[0] = "NSO1YjE0K80ooc4jlLY2PvdGV0yqHKRo";
                if (z7) {
                    this.A03.A0U(this.A02.A06.A02);
                    Set<InterfaceC7675A5> set = this.A04;
                    String[] strArr = A0C;
                    if (strArr[1].length() != strArr[2].length()) {
                        A0C[0] = "IX8AzuZF3sh97knAPev8KtZkbQXBOL0k";
                        it = set.iterator();
                    } else {
                        String[] strArr2 = A0C;
                        strArr2[7] = "IystOXtUMajZr4";
                        strArr2[6] = "BmaC5zCJ";
                        it = set.iterator();
                    }
                    while (it.hasNext()) {
                        it.next().ADp(this.A02.A05, this.A02.A06.A01);
                    }
                }
                if (this.A05) {
                    for (InterfaceC7675A5 listener2 : this.A04) {
                        listener2.ACY(this.A02.A08);
                    }
                }
                if (this.A07) {
                    Iterator<InterfaceC7675A5> it3 = this.A04.iterator();
                    while (it3.hasNext()) {
                        it3.next().AD8(this.A06, this.A02.A00);
                    }
                }
                boolean z8 = this.A09;
                if (A0C[5].charAt(19) == 't') {
                    String[] strArr3 = A0C;
                    strArr3[3] = "rZ5iCKv2iyJCL3c8gXhMhKHhXlzWd";
                    strArr3[4] = "JkBTkyzl6HurESuXa9ju20RiiMzRa3";
                    if (!z8) {
                        return;
                    }
                } else if (!z8) {
                    return;
                }
                Iterator<InterfaceC7675A5> it4 = this.A04.iterator();
                while (it4.hasNext()) {
                    it4.next().ADX();
                }
            }
        });
        this.A06 = c7671a1;
        if (z5) {
            return;
        }
        while (!this.A0J.isEmpty()) {
            this.A0J.peekFirst().A00();
            this.A0J.removeFirst();
        }
    }

    private boolean A06() {
        return this.A06.A03.A0E() || this.A02 > 0;
    }

    public final int A07() {
        if (A06()) {
            return this.A00;
        }
        return this.A06.A04.A02;
    }

    public final void A08(int i3) {
        A09(i3, C16907C.TIME_UNSET);
    }

    public final void A09(int i3, long j3) {
        long jA00;
        AbstractC7692AM abstractC7692AM = this.A06.A03;
        if (i3 < 0 || (!abstractC7692AM.A0E() && i3 >= abstractC7692AM.A01())) {
            throw new C76659v(abstractC7692AM, i3, j3);
        }
        this.A09 = true;
        this.A02++;
        if (A0B()) {
            Log.w(A02(2, 13, 30), A02(50, 39, 66));
            this.A0C.obtainMessage(0, 1, -1, this.A06).sendToTarget();
            return;
        }
        this.A01 = i3;
        if (abstractC7692AM.A0E()) {
            this.A04 = j3 == C16907C.TIME_UNSET ? 0L : j3;
            this.A00 = 0;
        } else {
            if (j3 == C16907C.TIME_UNSET) {
                jA00 = abstractC7692AM.A0B(i3, this.A0G).A01();
            } else {
                jA00 = AbstractC76469b.A00(j3);
            }
            Pair<Integer, Long> pairA07 = abstractC7692AM.A07(this.A0G, this.A0F, i3, jA00);
            this.A04 = AbstractC76469b.A01(jA00);
            this.A00 = ((Integer) pairA07.first).intValue();
        }
        this.A0E.A0y(abstractC7692AM, i3, AbstractC76469b.A00(j3));
        Iterator<InterfaceC7675A5> it = this.A0K.iterator();
        while (it.hasNext()) {
            it.next().ADA(1);
        }
    }

    public final void A0A(Message message) {
        switch (message.what) {
            case 0:
                A04((C7671A1) message.obj, message.arg1, message.arg2 != -1, message.arg2);
                return;
            case 1:
                C7672A2 c7672a2 = (C7672A2) message.obj;
                C7672A2 playbackParameters = this.A07;
                if (!playbackParameters.equals(c7672a2)) {
                    this.A07 = c7672a2;
                    for (InterfaceC7675A5 interfaceC7675A5 : this.A0K) {
                        String[] strArr = A0N;
                        if (strArr[3].charAt(18) == strArr[0].charAt(18)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0N;
                        strArr2[1] = "Rx35SoFeg5J49OemA5SmkfILnHIw2zPV";
                        strArr2[4] = "AOCcqe8qUBOiNNfFwZNpwcN90njeUUle";
                        interfaceC7675A5.AD4(c7672a2);
                    }
                    return;
                }
                return;
            case 2:
                C76529h c76529h = (C76529h) message.obj;
                this.A05 = c76529h;
                Iterator<InterfaceC7675A5> it = this.A0K.iterator();
                while (it.hasNext()) {
                    it.next().AD6(c76529h);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    public final boolean A0B() {
        return !A06() && this.A06.A04.A01();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void A3m(InterfaceC7675A5 interfaceC7675A5) {
        this.A0K.add(interfaceC7675A5);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9194ZB
    public final C7683AD A51(InterfaceC7682AC interfaceC7682AC) {
        return new C7683AD(this.A0E, interfaceC7682AC, this.A06.A03, A74(), this.A0D);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final int A6Z() {
        long jA6a = A6a();
        long jA7E = A7E();
        if (jA6a == C16907C.TIME_UNSET || jA7E == C16907C.TIME_UNSET) {
            return 0;
        }
        if (jA7E == 0) {
            return 100;
        }
        return AbstractC8161IK.A06((int) ((100 * jA6a) / jA7E), 0, 100);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final long A6a() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A09);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final long A6w() {
        if (A0B()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            return this.A0F.A08() + AbstractC76469b.A01(this.A06.A01);
        }
        return A71();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final int A6y() {
        if (A0B()) {
            return this.A06.A04.A00;
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final int A6z() {
        if (!A0B()) {
            return -1;
        }
        C7952Et c7952Et = this.A06.A04;
        String[] strArr = A0N;
        if (strArr[1].charAt(26) == strArr[4].charAt(26)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0N;
        strArr2[6] = "CcD4McdZf45PB";
        strArr2[7] = "2ShBxbZH9Pfqw";
        return c7952Et.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final long A71() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A0A);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final AbstractC7692AM A73() {
        return this.A06.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final int A74() {
        if (A06()) {
            int i3 = this.A01;
            String[] strArr = A0N;
            if (strArr[1].charAt(26) == strArr[4].charAt(26)) {
                throw new RuntimeException();
            }
            A0N[5] = "";
            return i3;
        }
        return this.A06.A03.A09(this.A06.A04.A02, this.A0F).A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final long A7E() {
        AbstractC7692AM abstractC7692AM = this.A06.A03;
        if (abstractC7692AM.A0E()) {
            return C16907C.TIME_UNSET;
        }
        if (A0B()) {
            C7952Et c7952Et = this.A06.A04;
            abstractC7692AM.A09(c7952Et.A02, this.A0F);
            return AbstractC76469b.A01(this.A0F.A0A(c7952Et.A00, c7952Et.A01));
        }
        return abstractC7692AM.A0B(A74(), this.A0G).A02();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final boolean A84() {
        return this.A0A;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9194ZB
    public final void AEY(InterfaceC7954Ev interfaceC7954Ev, boolean z2, boolean z3) {
        this.A05 = null;
        C7671A1 c7671a1A01 = A01(z2, z3, 2);
        this.A08 = true;
        this.A02++;
        this.A0E.A0z(interfaceC7954Ev, z2, z3);
        A05(c7671a1A01, false, 4, 1, false, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void AEy() {
        StringBuilder sbAppend = new StringBuilder().append(A02(38, 8, 1)).append(Integer.toHexString(System.identityHashCode(this))).append(A02(0, 2, 80)).append(A02(15, 18, BuildConfig.API_LEVEL));
        String strA02 = A02(47, 3, 19);
        Log.i(A02(2, 13, 30), sbAppend.append(strA02).append(AbstractC8161IK.A04).append(strA02).append(C76629r.A00()).append(A02(46, 1, 68)).toString());
        this.A0E.A0x();
        this.A0C.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void AG9(long j3) {
        A09(A74(), j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void AGA() {
        A08(A74());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void AGZ(boolean z2) {
        if (this.A0A != z2) {
            this.A0A = z2;
            this.A0E.A10(z2);
            A05(this.A06, false, 4, 1, false, true);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7680AA
    public final void AH2(boolean z2) {
        if (z2) {
            this.A05 = null;
        }
        C7671A1 c7671a1A01 = A01(z2, z2, 1);
        this.A02++;
        this.A0E.A11(z2);
        A05(c7671a1A01, false, 4, 1, false, false);
    }
}
