package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7935Ec implements Handler.Callback, InterfaceC9093XV, InterfaceC8066Gn, InterfaceC7953Eu, InterfaceC76499e, InterfaceC7681AB {
    public static byte[] A0V;
    public static String[] A0W = {"P6YxoLhkz5ibpkstopVZVyommDCQ", "ATQddAIWQ0owYjgYaCgc", "Qvf", "B0i3rKbSIcl8mqFdJDuay5LNvvemcw4", "y6g4Ls3CGE757uBbH2iTCdPLcyck5fnI", "NEX", "Ls5ai4PwJPSlX5bzXjpt", "Xwhc7JDkSZbpBXzUBO5xvnc0Yvh1Hw2q"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C76619q A04;
    public C7671A1 A05;
    public InterfaceC7954Ev A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public InterfaceC9193ZA[] A0C;
    public final long A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final C9196ZD A0G;
    public final InterfaceC9194ZB A0H;
    public final InterfaceC76669w A0J;
    public final C7690AK A0L;
    public final C7691AL A0M;
    public final AbstractC8067Go A0N;
    public final C8068Gp A0O;
    public final InterfaceC8123Hi A0P;
    public final InterfaceC8133Hs A0Q;
    public final ArrayList<C76599o> A0R;
    public final boolean A0S;
    public final InterfaceC9193ZA[] A0T;
    public final InterfaceC7685AF[] A0U;
    public final C76699z A0K = new C76699z();
    public C7688AI A06 = C7688AI.A04;
    public final C76609p A0I = new C76609p();

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0V, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A07() throws IOException, C76529h {
        int i3;
        boolean zA0q;
        long jAHK = this.A0P.AHK();
        A0I();
        if (!this.A0K.A0P()) {
            A0B();
            A0R(jAHK, 10L);
            return;
        }
        C76679x c76679xA0G = this.A0K.A0G();
        AbstractC8158IH.A02(A06(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 10, 16));
        A0J();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c76679xA0G.A08.A5W(this.A05.A0A - this.A0D, this.A0S);
        boolean z2 = true;
        boolean z3 = true;
        for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
            interfaceC9193ZA.AFe(this.A03, jElapsedRealtime);
            boolean z4 = true;
            z2 = z2 && interfaceC9193ZA.A9Q();
            boolean z5 = interfaceC9193ZA.A9b() || interfaceC9193ZA.A9Q() || A0s(interfaceC9193ZA);
            if (!z5) {
                interfaceC9193ZA.AAp();
            }
            if (!z3 || !z5) {
                z4 = false;
            }
            z3 = z4;
        }
        if (!z3) {
            A0B();
        }
        long j3 = c76679xA0G.A02.A01;
        if (z2 && (j3 == C16907C.TIME_UNSET || j3 <= this.A05.A0A)) {
            C76689y c76689y = c76679xA0G.A02;
            String[] strArr = A0W;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0W[0] = "Jetupjz9YDH8zyEe9OFamNP6TeLH";
            if (c76689y.A05) {
                A0N(4);
                A0H();
            } else if (this.A05.A00 == 2) {
                i3 = this.A05.A00;
                if (A0W[1].length() != 3) {
                    A0W[0] = "AAnoVYdXRR9Z0xg61VjEQGKk3Qvi";
                    if (i3 == 3) {
                        if (this.A0C.length == 0) {
                            zA0q = A0q();
                            if (A0W[1].length() != 3) {
                                A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            } else {
                                A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            }
                        } else if (!z3) {
                            this.A09 = this.A08;
                            A0N(2);
                            A0H();
                        }
                    }
                } else {
                    A0W[0] = "vWon1jvwIqd7kbhWH87t3P4BvJQh";
                    if (i3 == 3) {
                        if (this.A0C.length == 0) {
                            zA0q = A0q();
                            if (A0W[1].length() != 3) {
                                A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            } else {
                                A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            }
                        } else if (!z3) {
                            this.A09 = this.A08;
                            A0N(2);
                            A0H();
                        }
                    }
                }
            } else {
                i3 = this.A05.A00;
                if (A0W[1].length() != 3) {
                    A0W[0] = "AAnoVYdXRR9Z0xg61VjEQGKk3Qvi";
                    if (i3 == 3) {
                        if (this.A0C.length == 0) {
                            zA0q = A0q();
                            if (A0W[1].length() != 3) {
                                A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            } else {
                                A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            }
                        } else if (!z3) {
                            this.A09 = this.A08;
                            A0N(2);
                            A0H();
                        }
                    }
                } else {
                    A0W[0] = "vWon1jvwIqd7kbhWH87t3P4BvJQh";
                    if (i3 == 3) {
                        if (this.A0C.length == 0) {
                            zA0q = A0q();
                            if (A0W[1].length() != 3) {
                                A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            } else {
                                A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                                if (!zA0q) {
                                    this.A09 = this.A08;
                                    A0N(2);
                                    A0H();
                                }
                            }
                        } else if (!z3) {
                            this.A09 = this.A08;
                            A0N(2);
                            A0H();
                        }
                    }
                }
            }
        } else if (this.A05.A00 == 2 || !A0u(z3)) {
            i3 = this.A05.A00;
            if (A0W[1].length() != 3) {
                A0W[0] = "AAnoVYdXRR9Z0xg61VjEQGKk3Qvi";
                if (i3 == 3) {
                    if (this.A0C.length == 0) {
                        zA0q = A0q();
                        if (A0W[1].length() != 3) {
                            A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                            if (!zA0q) {
                                this.A09 = this.A08;
                                A0N(2);
                                A0H();
                            }
                        } else {
                            A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                            if (!zA0q) {
                                this.A09 = this.A08;
                                A0N(2);
                                A0H();
                            }
                        }
                    } else if (!z3) {
                        this.A09 = this.A08;
                        A0N(2);
                        A0H();
                    }
                }
            } else {
                A0W[0] = "vWon1jvwIqd7kbhWH87t3P4BvJQh";
                if (i3 == 3) {
                    if (this.A0C.length == 0) {
                        zA0q = A0q();
                        if (A0W[1].length() != 3) {
                            A0W[7] = "Pg4wdYPbV6RAArZs6bIYTAeWks45Tt58";
                            if (!zA0q) {
                                this.A09 = this.A08;
                                A0N(2);
                                A0H();
                            }
                        } else {
                            A0W[3] = "J56eYHViHFeMgD9oGoA5EmJCsj5r0jg";
                            if (!zA0q) {
                                this.A09 = this.A08;
                                A0N(2);
                                A0H();
                            }
                        }
                    } else if (!z3) {
                        this.A09 = this.A08;
                        A0N(2);
                        A0H();
                    }
                }
            }
        } else {
            A0N(3);
            if (this.A08) {
                A0G();
            }
        }
        if (this.A05.A00 == 2) {
            for (InterfaceC9193ZA interfaceC9193ZA2 : this.A0C) {
                interfaceC9193ZA2.AAp();
            }
        }
        if ((this.A08 && this.A05.A00 == 3) || this.A05.A00 == 2) {
            A0R(jAHK, 10L);
        } else if (this.A0C.length == 0 || this.A05.A00 == 4) {
            this.A0Q.AFb(2);
        } else {
            A0R(jAHK, 1000L);
        }
        AbstractC8158IH.A00();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0E() throws C76529h {
        if (this.A0K.A0P()) {
            float f3 = this.A0G.A85().A01;
            C76679x c76679xA0H = this.A0K.A0H();
            boolean z2 = true;
            for (C76679x c76679xA0G = this.A0K.A0G(); c76679xA0G != null && c76679xA0G.A06; c76679xA0G = c76679xA0G.A01) {
                if (c76679xA0G.A0I(f3)) {
                    String[] strArr = A0W;
                    if (strArr[5].length() != strArr[2].length()) {
                        throw new RuntimeException();
                    }
                    A0W[6] = "6mKidZrYKow0BOAnF1OB";
                    if (z2) {
                        C76679x c76679xA0G2 = this.A0K.A0G();
                        boolean zA0S = this.A0K.A0S(c76679xA0G2);
                        boolean[] zArr = new boolean[this.A0T.length];
                        long jA0B = c76679xA0G2.A0B(this.A05.A0A, zA0S, zArr);
                        A0i(c76679xA0G2.A03, c76679xA0G2.A04);
                        if (this.A05.A00 != 4 && jA0B != this.A05.A0A) {
                            this.A05 = this.A05.A04(this.A05.A04, jA0B, this.A05.A01);
                            this.A0I.A04(4);
                            A0P(jA0B);
                        }
                        int i3 = 0;
                        boolean[] zArr2 = new boolean[this.A0T.length];
                        for (int i4 = 0; i4 < this.A0T.length; i4++) {
                            InterfaceC9193ZA interfaceC9193ZA = this.A0T[i4];
                            zArr2[i4] = interfaceC9193ZA.A8P() != 0;
                            InterfaceC7975FG interfaceC7975FG = c76679xA0G2.A0A[i4];
                            if (interfaceC7975FG != null) {
                                i3++;
                            }
                            if (zArr2[i4]) {
                                if (interfaceC7975FG != interfaceC9193ZA.A8S()) {
                                    A0b(interfaceC9193ZA);
                                } else if (zArr[i4]) {
                                    interfaceC9193ZA.AFr(this.A03);
                                }
                            }
                        }
                        this.A05 = this.A05.A05(c76679xA0G2.A03, c76679xA0G2.A04);
                        A0p(zArr2, i3);
                    } else {
                        this.A0K.A0S(c76679xA0G);
                        if (c76679xA0G.A06) {
                            c76679xA0G.A0A(Math.max(c76679xA0G.A02.A03, c76679xA0G.A08(this.A03)), false);
                            A0i(c76679xA0G.A03, c76679xA0G.A04);
                        }
                    }
                    if (this.A05.A00 != 4) {
                        A09();
                        A0J();
                        this.A0Q.AGD(2);
                        return;
                    }
                    return;
                }
                if (c76679xA0G == c76679xA0H) {
                    z2 = false;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0211  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0I() throws IOException, C76529h {
        C7935Ec c7935Ec = this;
        if (c7935Ec.A07 == null) {
            return;
        }
        int i3 = c7935Ec.A01;
        if (A0W[0].length() == 28) {
            A0W[6] = "8D1ARm0ZBQnnZCNoomKo";
            if (i3 > 0) {
                c7935Ec.A07.AAo();
                return;
            }
            A0C();
            C76679x c76679xA0F = c7935Ec.A0K.A0F();
            if (c76679xA0F == null || c76679xA0F.A0H()) {
                c7935Ec.A0k(false);
            } else if (!c7935Ec.A05.A08) {
                A09();
            }
            if (!c7935Ec.A0K.A0P()) {
                return;
            }
            C76679x c76679xA0G = c7935Ec.A0K.A0G();
            C76699z c76699z = c7935Ec.A0K;
            if (A0W[3].length() != 1) {
                A0W[1] = "ouJLsfuj4L5l2nuVgaPcx";
                C76679x c76679xA0H = c76699z.A0H();
                boolean z2 = false;
                while (c7935Ec.A08 && c76679xA0G != c76679xA0H && c7935Ec.A03 >= c76679xA0G.A01.A00) {
                    if (z2) {
                        A0A();
                    }
                    C76689y c76689y = c76679xA0G.A02;
                    if (A0W[1].length() == 3) {
                        throw new RuntimeException();
                    }
                    A0W[7] = "0M30bmT4hYz4ZuhjE8LXlv6wVKZ562xO";
                    int i4 = c76689y.A06 ? 0 : 3;
                    C76679x c76679x = c76679xA0G;
                    c76679xA0G = c7935Ec.A0K.A0C();
                    c7935Ec.A0V(c76679x);
                    c7935Ec.A05 = c7935Ec.A05.A04(c76679xA0G.A02.A04, c76679xA0G.A02.A03, c76679xA0G.A02.A00);
                    c7935Ec.A0I.A04(i4);
                    A0J();
                    z2 = true;
                }
                if (c76679xA0H.A02.A05) {
                    for (int i5 = 0; i5 < c7935Ec.A0T.length; i5++) {
                        InterfaceC9193ZA interfaceC9193ZA = c7935Ec.A0T[i5];
                        InterfaceC7975FG interfaceC7975FG = c76679xA0H.A0A[i5];
                        if (interfaceC7975FG != null && interfaceC9193ZA.A8S() == interfaceC7975FG) {
                            boolean zA8z = interfaceC9193ZA.A8z();
                            if (A0W[7].charAt(28) == 'w') {
                                throw new RuntimeException();
                            }
                            A0W[6] = "vXr9IuCvwlwtM4B4RQ4o";
                            if (zA8z) {
                                interfaceC9193ZA.AGO();
                            }
                        }
                    }
                    return;
                }
                if (c76679xA0H.A01 == null) {
                    return;
                }
                C76679x c76679x2 = c76679xA0H.A01;
                if (A0W[7].charAt(28) != 'w') {
                    A0W[3] = "jJFxzY6mdlXoyZQ0oDOcGo2";
                    if (!c76679x2.A06) {
                        return;
                    }
                } else {
                    A0W[1] = "I";
                    if (!c76679x2.A06) {
                        return;
                    }
                }
                int i6 = 0;
                while (true) {
                    int length = c7935Ec.A0T.length;
                    String[] strArr = A0W;
                    if (strArr[5].length() != strArr[2].length()) {
                        break;
                    }
                    String[] strArr2 = A0W;
                    strArr2[5] = "x3P";
                    strArr2[2] = "8Ip";
                    if (i6 >= length) {
                        C8068Gp c8068Gp = c76679xA0H.A04;
                        C76679x c76679xA0D = c7935Ec.A0K.A0D();
                        C8068Gp c8068Gp2 = c76679xA0D.A04;
                        boolean z3 = c76679xA0D.A08.AEo() != C16907C.TIME_UNSET;
                        int i7 = 0;
                        while (i7 < c7935Ec.A0T.length) {
                            InterfaceC9193ZA interfaceC9193ZA2 = c7935Ec.A0T[i7];
                            if (c8068Gp.A00(i7)) {
                                if (z3) {
                                    interfaceC9193ZA2.AGO();
                                } else if (interfaceC9193ZA2.A9N()) {
                                    continue;
                                } else {
                                    InterfaceC8064Gl interfaceC8064GlA00 = c8068Gp2.A01.A00(i7);
                                    boolean zA00 = c8068Gp2.A00(i7);
                                    boolean z4 = c7935Ec.A0U[i7].A8a() == 5;
                                    C7686AG c7686ag = c8068Gp.A03[i7];
                                    C7686AG c7686ag2 = c8068Gp2.A03[i7];
                                    if (zA00) {
                                        boolean zEquals = c7686ag2.equals(c7686ag);
                                        if (A0W[0].length() != 28) {
                                            throw new RuntimeException();
                                        }
                                        A0W[1] = "RcCRQWS";
                                        if (!zEquals || z4) {
                                            interfaceC9193ZA2.AGO();
                                        } else {
                                            interfaceC9193ZA2.AFh(A0v(interfaceC8064GlA00), c76679xA0D.A0A[i7], c76679xA0D.A07());
                                        }
                                    } else {
                                        interfaceC9193ZA2.AGO();
                                    }
                                }
                            }
                            i7++;
                            c7935Ec = this;
                        }
                        return;
                    }
                    InterfaceC9193ZA interfaceC9193ZA3 = c7935Ec.A0T[i6];
                    InterfaceC7975FG interfaceC7975FG2 = c76679xA0H.A0A[i6];
                    if (interfaceC9193ZA3.A8S() != interfaceC7975FG2) {
                        return;
                    }
                    if (interfaceC7975FG2 != null && !interfaceC9193ZA3.A8z()) {
                        return;
                    } else {
                        i6++;
                    }
                }
            }
        }
        throw new RuntimeException();
    }

    public static void A0K() {
        A0V = new byte[]{-59, -8, -17, -48, -20, -31, -7, -27, -14, -55, -19, -16, -20, -55, -18, -12, -27, -14, -18, -31, -20, -74, -23, -32, -63, -35, -46, -22, -42, -29, -70, -34, -31, -35, -70, -33, -27, -42, -29, -33, -46, -35, -85, -71, -46, -33, -43, -35, -42, -29, -85, -55, -48, -47, -44, -53, -48, -55, -126, -49, -57, -43, -43, -61, -55, -57, -43, -126, -43, -57, -48, -42, -126, -61, -56, -42, -57, -44, -126, -44, -57, -50, -57, -61, -43, -57, -112, 5, 42, 48, 33, 46, 42, Ascii.f52484GS, 40, -36, 46, 49, 42, 48, 37, 41, 33, -36, 33, 46, 46, 43, 46, -22, Ascii.ETB, 51, 40, 64, 41, 40, 42, 50, -25, 44, 57, 57, 54, 57, -11, -17, Ascii.f52493VT, 17, Ascii.f52490SO, -1, 1, -68, 1, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52493VT, Ascii.f52490SO, -54, -61, -28, -33, -32, -112, -42, -47, -39, -36, -43, -44, -98, -50, -39, -67, -39, -41, -49, -63, -39, -36, -43};
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01e3, code lost:
    
        if (r6 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e9, code lost:
    
        if (r9.A01() == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01eb, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ed, code lost:
    
        r14.A05 = r14.A05.A04(r9, A02(r9, r1), r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f9, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01fa, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0203, code lost:
    
        if (r6 == false) goto L77;
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0S(C76589n c76589n) throws C76529h {
        if (c76589n.A01 != this.A07) {
            return;
        }
        AbstractC7692AM abstractC7692AM = this.A05.A03;
        AbstractC7692AM abstractC7692AM2 = c76589n.A00;
        Object obj = c76589n.A02;
        this.A0K.A0N(abstractC7692AM2);
        this.A05 = this.A05.A03(abstractC7692AM2, obj);
        A0F();
        if (this.A01 > 0) {
            this.A0I.A03(this.A01);
            this.A01 = 0;
            if (this.A04 == null) {
                if (this.A05.A02 == C16907C.TIME_UNSET) {
                    if (abstractC7692AM2.A0E()) {
                        A08();
                        return;
                    }
                    Pair<Integer, Long> pairA05 = A05(abstractC7692AM2, abstractC7692AM2.A05(this.A0B), C16907C.TIME_UNSET);
                    int iIntValue = ((Integer) pairA05.first).intValue();
                    long jLongValue = ((Long) pairA05.second).longValue();
                    C7952Et c7952EtA0L = this.A0K.A0L(iIntValue, jLongValue);
                    this.A05 = this.A05.A04(c7952EtA0L, c7952EtA0L.A01() ? 0L : jLongValue, jLongValue);
                    return;
                }
                return;
            }
            Pair<Integer, Long> pairA04 = A04(this.A04, true);
            if (A0W[3].length() != 1) {
                A0W[0] = "A4WswBfUPgH0eK889Twm6xcf29tt";
                this.A04 = null;
                if (pairA04 == null) {
                    A08();
                    return;
                }
                int iIntValue2 = ((Integer) pairA04.first).intValue();
                long jLongValue2 = ((Long) pairA04.second).longValue();
                C7952Et c7952EtA0L2 = this.A0K.A0L(iIntValue2, jLongValue2);
                this.A05 = this.A05.A04(c7952EtA0L2, c7952EtA0L2.A01() ? 0L : jLongValue2, jLongValue2);
                return;
            }
        } else {
            int i3 = this.A05.A04.A02;
            long j3 = this.A05.A01;
            if (!abstractC7692AM.A0E()) {
                C76679x c76679xA0E = this.A0K.A0E();
                int iA04 = abstractC7692AM2.A04(c76679xA0E == null ? abstractC7692AM.A0A(i3, this.A0L, true).A03 : c76679xA0E.A09);
                if (iA04 != -1) {
                    if (iA04 != i3) {
                        this.A05 = this.A05.A01(iA04);
                    }
                    C7952Et c7952Et = this.A05.A04;
                    if (c7952Et.A01()) {
                        C7952Et c7952EtA0L3 = this.A0K.A0L(iA04, j3);
                        boolean zEquals = c7952EtA0L3.equals(c7952Et);
                        String[] strArr = A0W;
                        if (strArr[5].length() != strArr[2].length()) {
                            A0W[0] = "w9UaPxjzUMnbLxrOC5RyR6aSqRWK";
                        } else {
                            A0W[7] = "CrKixgnMYTd0duWjm1C02lLmQdQo8tCF";
                        }
                    }
                    if (this.A0K.A0U(c7952Et, this.A03)) {
                        return;
                    }
                    A0j(false);
                    return;
                }
                int iA01 = A01(i3, abstractC7692AM, abstractC7692AM2);
                if (iA01 == -1) {
                    A08();
                    return;
                }
                Pair<Integer, Long> pairA06 = A05(abstractC7692AM2, abstractC7692AM2.A09(iA01, this.A0L).A00, C16907C.TIME_UNSET);
                int iIntValue3 = ((Integer) pairA06.first).intValue();
                long jLongValue3 = ((Long) pairA06.second).longValue();
                C7952Et c7952EtA0L4 = this.A0K.A0L(iIntValue3, jLongValue3);
                abstractC7692AM2.A0A(iIntValue3, this.A0L, true);
                if (c76679xA0E != null) {
                    Object obj2 = this.A0L.A03;
                    c76679xA0E.A02 = c76679xA0E.A02.A00(-1);
                    while (c76679xA0E.A01 != null) {
                        c76679xA0E = c76679xA0E.A01;
                        if (c76679xA0E.A09.equals(obj2)) {
                            c76679xA0E.A02 = this.A0K.A0J(c76679xA0E.A02, iIntValue3);
                        } else {
                            c76679xA0E.A02 = c76679xA0E.A02.A00(-1);
                        }
                    }
                }
                this.A05 = this.A05.A04(c7952EtA0L4, A02(c7952EtA0L4, c7952EtA0L4.A01() ? 0L : jLongValue3), jLongValue3);
                return;
            }
            if (abstractC7692AM2.A0E()) {
                return;
            }
            C7952Et c7952EtA0L5 = this.A0K.A0L(i3, j3);
            C7671A1 c7671a1 = this.A05;
            if (A0W[7].charAt(28) != 'w') {
                String[] strArr2 = A0W;
                strArr2[5] = "rHW";
                strArr2[2] = "pVj";
                this.A05 = c7671a1.A04(c7952EtA0L5, c7952EtA0L5.A01() ? 0L : j3, j3);
                return;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0T(C76619q c76619q) throws Throwable {
        long jLongValue;
        C7952Et c7952EtA0L;
        long jLongValue2;
        boolean z2;
        this.A0I.A03(1);
        Pair<Integer, Long> pairA04 = A04(c76619q, true);
        if (pairA04 == null) {
            c7952EtA0L = new C7952Et(A00());
            jLongValue2 = C16907C.TIME_UNSET;
            jLongValue = C16907C.TIME_UNSET;
            z2 = true;
        } else {
            int iIntValue = ((Integer) pairA04.first).intValue();
            jLongValue = ((Long) pairA04.second).longValue();
            c7952EtA0L = this.A0K.A0L(iIntValue, jLongValue);
            if (c7952EtA0L.A01()) {
                jLongValue2 = 0;
                z2 = true;
            } else {
                jLongValue2 = ((Long) pairA04.second).longValue();
                z2 = c76619q.A01 == C16907C.TIME_UNSET;
                if (A0W[0].length() != 28) {
                    throw new RuntimeException();
                }
                A0W[1] = "UuoINsjc5lh8rbqPpYkSw8";
            }
        }
        try {
            try {
                if (this.A07 == null || this.A01 > 0) {
                    this.A04 = c76619q;
                } else {
                    try {
                        if (jLongValue2 == C16907C.TIME_UNSET) {
                            A0N(4);
                            A0o(false, true, false);
                        } else {
                            long jA6L = jLongValue2;
                            if (c7952EtA0L.equals(this.A05.A04)) {
                                C76679x c76679xA0G = this.A0K.A0G();
                                if (c76679xA0G != null && jA6L != 0) {
                                    jA6L = c76679xA0G.A08.A6L(jA6L, this.A06);
                                }
                                if (AbstractC76469b.A01(jA6L) == AbstractC76469b.A01(this.A05.A0A)) {
                                    this.A05 = this.A05.A04(c7952EtA0L, this.A05.A0A, jLongValue);
                                    if (z2) {
                                        this.A0I.A04(2);
                                        return;
                                    }
                                    return;
                                }
                            }
                            long jA02 = A02(c7952EtA0L, jA6L);
                            z2 |= jLongValue2 != jA02;
                            jLongValue2 = jA02;
                        }
                    } catch (Throwable th) {
                        th = th;
                        this.A05 = this.A05.A04(c7952EtA0L, jLongValue2, jLongValue);
                        if (z2) {
                            this.A0I.A04(2);
                        }
                        throw th;
                    }
                }
                this.A05 = this.A05.A04(c7952EtA0L, jLongValue2, jLongValue);
                if (z2) {
                    C76609p c76609p = this.A0I;
                    if (A0W[7].charAt(28) == 'w') {
                        c76609p.A04(2);
                    } else {
                        A0W[7] = "XXfS5SPGFZLKGuN4beZnLDpFPKgKSg7e";
                        c76609p.A04(2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static {
        A0K();
    }

    public C7935Ec(InterfaceC9193ZA[] interfaceC9193ZAArr, AbstractC8067Go abstractC8067Go, C8068Gp c8068Gp, InterfaceC76669w interfaceC76669w, boolean z2, int i3, boolean z3, Handler handler, InterfaceC9194ZB interfaceC9194ZB, InterfaceC8123Hi interfaceC8123Hi) {
        this.A0T = interfaceC9193ZAArr;
        this.A0N = abstractC8067Go;
        this.A0O = c8068Gp;
        this.A0J = interfaceC76669w;
        this.A08 = z2;
        this.A02 = i3;
        this.A0B = z3;
        this.A0E = handler;
        this.A0H = interfaceC9194ZB;
        this.A0P = interfaceC8123Hi;
        this.A0D = interfaceC76669w.A6T();
        this.A0S = interfaceC76669w.AFs();
        this.A05 = new C7671A1(AbstractC7692AM.A01, C16907C.TIME_UNSET, TrackGroupArray.A04, c8068Gp);
        this.A0U = new InterfaceC7685AF[interfaceC9193ZAArr.length];
        for (int i4 = 0; i4 < interfaceC9193ZAArr.length; i4++) {
            interfaceC9193ZAArr[i4].AGS(i4);
            this.A0U[i4] = interfaceC9193ZAArr[i4].A6g();
        }
        this.A0G = new C9196ZD(this, interfaceC8123Hi);
        this.A0R = new ArrayList<>();
        this.A0C = new InterfaceC9193ZA[0];
        this.A0M = new C7691AL();
        this.A0L = new C7690AK();
        abstractC8067Go.A00(this);
        this.A0F = new HandlerThread(A06(21, 29, 23), -16);
        this.A0F.start();
        this.A0Q = interfaceC8123Hi.A4y(this.A0F.getLooper(), this);
    }

    private int A00() {
        AbstractC7692AM abstractC7692AM = this.A05.A03;
        if (abstractC7692AM.A0E()) {
            return 0;
        }
        C7691AL c7691alA0B = abstractC7692AM.A0B(abstractC7692AM.A05(this.A0B), this.A0M);
        if (A0W[3].length() == 1) {
            throw new RuntimeException();
        }
        A0W[7] = "PHJg0XpOhfW99vW7Kex5sTOYyXlu8lIY";
        return c7691alA0B.A00;
    }

    private int A01(int i3, AbstractC7692AM abstractC7692AM, AbstractC7692AM abstractC7692AM2) {
        int iA03 = i3;
        int maxIterations = -1;
        int iA00 = abstractC7692AM.A00();
        for (int i4 = 0; i4 < iA00 && maxIterations == -1; i4++) {
            iA03 = abstractC7692AM.A03(iA03, this.A0L, this.A0M, this.A02, this.A0B);
            if (iA03 == -1) {
                break;
            }
            maxIterations = abstractC7692AM2.A04(abstractC7692AM.A0A(iA03, this.A0L, true).A03);
        }
        return maxIterations;
    }

    private long A02(C7952Et c7952Et, long j3) throws C76529h {
        return A03(c7952Et, j3, this.A0K.A0G() != this.A0K.A0H());
    }

    private long A03(C7952Et c7952Et, long j3, boolean z2) throws C76529h {
        A0H();
        this.A09 = false;
        A0N(2);
        C76679x c76679xA0G = this.A0K.A0G();
        C76679x c76679xA0C = c76679xA0G;
        while (c76679xA0C != null) {
            if (A0t(c7952Et, j3, c76679xA0C)) {
                this.A0K.A0S(c76679xA0C);
                break;
            }
            c76679xA0C = this.A0K.A0C();
        }
        if (c76679xA0G != c76679xA0C || z2) {
            for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
                A0b(interfaceC9193ZA);
            }
            this.A0C = new InterfaceC9193ZA[0];
            c76679xA0G = null;
        }
        if (c76679xA0C != null) {
            A0V(c76679xA0G);
            if (c76679xA0C.A05) {
                j3 = c76679xA0C.A08.AGB(j3);
                c76679xA0C.A08.A5W(j3 - this.A0D, this.A0S);
            }
            A0P(j3);
            if (A0W[3].length() == 1) {
                throw new RuntimeException();
            }
            A0W[0] = "LTHjNlNPyjt4lBWFjaooWNRC6TUk";
            A09();
        } else {
            this.A0K.A0O(true);
            A0P(j3);
        }
        this.A0Q.AGD(2);
        return j3;
    }

    private Pair<Integer, Long> A04(C76619q c76619q, boolean z2) {
        int iA01;
        AbstractC7692AM abstractC7692AM = this.A05.A03;
        AbstractC7692AM abstractC7692AM2 = c76619q.A02;
        if (abstractC7692AM.A0E()) {
            return null;
        }
        if (abstractC7692AM2.A0E()) {
            abstractC7692AM2 = abstractC7692AM;
        }
        try {
            Pair<Integer, Long> pairA07 = abstractC7692AM2.A07(this.A0M, this.A0L, c76619q.A00, c76619q.A01);
            if (abstractC7692AM == abstractC7692AM2) {
                return pairA07;
            }
            int iA04 = abstractC7692AM.A04(abstractC7692AM2.A0A(((Integer) pairA07.first).intValue(), this.A0L, true).A03);
            if (iA04 != -1) {
                return Pair.create(Integer.valueOf(iA04), (Long) pairA07.second);
            }
            if (!z2 || (iA01 = A01(((Integer) pairA07.first).intValue(), abstractC7692AM2, abstractC7692AM)) == -1) {
                return null;
            }
            return A05(abstractC7692AM, abstractC7692AM.A09(iA01, this.A0L).A00, C16907C.TIME_UNSET);
        } catch (IndexOutOfBoundsException unused) {
            throw new C76659v(abstractC7692AM, c76619q.A00, c76619q.A01);
        }
    }

    private Pair<Integer, Long> A05(AbstractC7692AM abstractC7692AM, int i3, long j3) {
        return abstractC7692AM.A07(this.A0M, this.A0L, i3, j3);
    }

    private void A08() {
        A0N(4);
        A0o(false, true, false);
    }

    private void A09() {
        C76679x c76679xA0F = this.A0K.A0F();
        long nextLoadPositionUs = c76679xA0F.A06();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            A0k(false);
            return;
        }
        boolean zAGi = this.A0J.AGi(nextLoadPositionUs - c76679xA0F.A08(this.A03), this.A0G.A85().A01);
        A0k(zAGi);
        if (zAGi) {
            c76679xA0F.A0F(this.A03);
        }
    }

    private void A0A() {
        int i3;
        if (this.A0I.A06(this.A05)) {
            Handler handler = this.A0E;
            int i4 = this.A0I.A01;
            if (this.A0I.A03) {
                C76609p c76609p = this.A0I;
                if (A0W[1].length() == 3) {
                    throw new RuntimeException();
                }
                A0W[1] = "RB7sIkNoTcpey07ODT8uORIhWJm";
                i3 = c76609p.A00;
            } else {
                i3 = -1;
            }
            handler.obtainMessage(0, i4, i3, this.A05).sendToTarget();
            this.A0I.A05(this.A05);
        }
    }

    private void A0B() throws IOException {
        C76679x c76679xA0F = this.A0K.A0F();
        C76679x c76679xA0H = this.A0K.A0H();
        if (c76679xA0F != null) {
            boolean z2 = c76679xA0F.A06;
            if (A0W[4].charAt(4) == 'c') {
                throw new RuntimeException();
            }
            A0W[7] = "N5Rg0nMtUPutdorU0pcWvntmMyKPkn9g";
            if (!z2) {
                if (c76679xA0H != null) {
                    C76679x loadingPeriodHolder = c76679xA0H.A01;
                    if (loadingPeriodHolder != c76679xA0F) {
                        return;
                    }
                }
                for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
                    if (!interfaceC9193ZA.A8z()) {
                        return;
                    }
                }
                c76679xA0F.A08.AAn();
            }
        }
    }

    private void A0C() throws IOException {
        this.A0K.A0M(this.A03);
        if (this.A0K.A0Q()) {
            C76689y c76689yA0I = this.A0K.A0I(this.A03, this.A05);
            String[] strArr = A0W;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0W[3] = "fu6rtQYuGz66gCmV8yC70qEpQFTVY";
            if (c76689yA0I == null) {
                this.A07.AAo();
                return;
            }
            InterfaceC9092XU mediaPeriod = this.A0K.A0K(this.A0U, this.A0N, this.A0J.A6O(), this.A07, this.A05.A03.A0A(c76689yA0I.A04.A02, this.A0L, true).A03, c76689yA0I);
            mediaPeriod.AEX(this, c76689yA0I.A03);
            A0k(true);
        }
    }

    private void A0D() {
        A0o(true, true, true);
        this.A0J.ADK();
        A0N(1);
        this.A0F.quit();
        synchronized (this) {
            this.A0A = true;
            notifyAll();
        }
    }

    private void A0F() {
        for (int size = this.A0R.size() - 1; size >= 0; size--) {
            if (!A0r(this.A0R.get(size))) {
                this.A0R.get(size).A03.A0A(false);
                this.A0R.remove(size);
            }
        }
        Collections.sort(this.A0R);
    }

    private void A0G() throws C76529h {
        this.A09 = false;
        this.A0G.A05();
        for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
            interfaceC9193ZA.start();
        }
    }

    private void A0H() throws C76529h {
        this.A0G.A06();
        for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
            A0c(interfaceC9193ZA);
        }
    }

    private void A0J() throws C76529h {
        long jA0C;
        if (!this.A0K.A0P()) {
            return;
        }
        C76679x c76679xA0G = this.A0K.A0G();
        long jAEo = c76679xA0G.A08.AEo();
        if (jAEo != C16907C.TIME_UNSET) {
            A0P(jAEo);
            if (jAEo != this.A05.A0A) {
                this.A05 = this.A05.A04(this.A05.A04, jAEo, this.A05.A01);
                this.A0I.A04(4);
            }
        } else {
            this.A03 = this.A0G.A04();
            long jA08 = c76679xA0G.A08(this.A03);
            A0Q(this.A05.A0A, jA08);
            this.A05.A0A = jA08;
        }
        C7671A1 c7671a1 = this.A05;
        if (this.A0C.length == 0) {
            jA0C = c76679xA0G.A02.A01;
        } else {
            jA0C = c76679xA0G.A0C(true);
        }
        c7671a1.A09 = jA0C;
    }

    private void A0L(float f3) {
        for (C76679x c76679xA0E = this.A0K.A0E(); c76679xA0E != null; c76679xA0E = c76679xA0E.A01) {
            C8068Gp c8068Gp = c76679xA0E.A04;
            String[] strArr = A0W;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[5] = "3Do";
            strArr2[2] = "at3";
            if (c8068Gp != null) {
                for (InterfaceC8064Gl interfaceC8064Gl : c76679xA0E.A04.A01.A01()) {
                    if (interfaceC8064Gl != null) {
                        interfaceC8064Gl.AD5(f3);
                    }
                }
            }
        }
    }

    private void A0M(int i3) throws C76529h {
        this.A02 = i3;
        if (!this.A0K.A0R(i3)) {
            A0j(true);
        }
    }

    private void A0N(int i3) {
        if (this.A05.A00 != i3) {
            this.A05 = this.A05.A02(i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    private void A0O(int i3, boolean z2, int i4) throws C76529h {
        boolean z3;
        boolean z4;
        C76679x c76679xA0G = this.A0K.A0G();
        InterfaceC9193ZA interfaceC9193ZA = this.A0T[i3];
        this.A0C[i4] = interfaceC9193ZA;
        if (interfaceC9193ZA.A8P() == 0) {
            C7686AG c7686ag = c76679xA0G.A04.A03[i3];
            Format[] formatArrA0v = A0v(c76679xA0G.A04.A01.A00(i3));
            if (this.A08) {
                int i5 = this.A05.A00;
                if (A0W[1].length() == 3) {
                    throw new RuntimeException();
                }
                A0W[4] = "QRz84tIq3wllCeb1capmh87EbVgo0fYM";
                if (i5 == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (A0W[0].length() != 28) {
                A0W[1] = "nWHC8GobiUTV1BRDhLkuPrvX5";
                if (!z2) {
                    z4 = z3;
                }
                interfaceC9193ZA.A5r(c7686ag, formatArrA0v, c76679xA0G.A0A[i3], this.A03, z4, c76679xA0G.A07());
                this.A0G.A09(interfaceC9193ZA);
                if (z3) {
                    interfaceC9193ZA.start();
                }
            }
            String[] strArr = A0W;
            strArr[5] = "o7g";
            strArr[2] = "UGX";
            if (!z2) {
                if (z3) {
                }
            }
            interfaceC9193ZA.A5r(c7686ag, formatArrA0v, c76679xA0G.A0A[i3], this.A03, z4, c76679xA0G.A07());
            this.A0G.A09(interfaceC9193ZA);
            if (z3) {
                interfaceC9193ZA.start();
            }
            interfaceC9193ZA.A5r(c7686ag, formatArrA0v, c76679xA0G.A0A[i3], this.A03, z4, c76679xA0G.A07());
            this.A0G.A09(interfaceC9193ZA);
            if (z3) {
                interfaceC9193ZA.start();
            }
        }
    }

    private void A0P(long j3) throws C76529h {
        if (this.A0K.A0P()) {
            j3 = this.A0K.A0G().A09(j3);
        }
        this.A03 = j3;
        this.A0G.A07(this.A03);
        for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
            interfaceC9193ZA.AFr(this.A03);
            if (A0W[7].charAt(28) == 'w') {
                throw new RuntimeException();
            }
            A0W[6] = "Dkk1xe1nETG6SQ7gXcWE";
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    private void A0Q(long j3, long j4) throws C76529h {
        C76599o c76599o;
        C76599o nextInfo;
        int currentPeriodIndex;
        if (this.A0R.isEmpty() || this.A05.A04.A01()) {
            return;
        }
        if (this.A05.A02 == j3) {
            if (A0W[3].length() == 1) {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[5] = "UYO";
            strArr[2] = "0LN";
            j3--;
        }
        int i3 = this.A05.A04.A02;
        int currentPeriodIndex2 = this.A00;
        if (currentPeriodIndex2 > 0) {
            ArrayList<C76599o> arrayList = this.A0R;
            int currentPeriodIndex3 = this.A00;
            c76599o = arrayList.get(currentPeriodIndex3 - 1);
        } else {
            c76599o = null;
        }
        while (c76599o != null && (c76599o.A00 > i3 || (c76599o.A00 == i3 && c76599o.A01 > j3))) {
            int currentPeriodIndex4 = this.A00;
            this.A00 = currentPeriodIndex4 - 1;
            int currentPeriodIndex5 = this.A00;
            if (currentPeriodIndex5 > 0) {
                ArrayList<C76599o> arrayList2 = this.A0R;
                int currentPeriodIndex6 = this.A00;
                c76599o = arrayList2.get(currentPeriodIndex6 - 1);
            } else {
                c76599o = null;
            }
        }
        int i4 = this.A00;
        int currentPeriodIndex7 = this.A0R.size();
        if (i4 < currentPeriodIndex7) {
            ArrayList<C76599o> arrayList3 = this.A0R;
            int i5 = this.A00;
            if (A0W[3].length() != 1) {
                A0W[0] = "c0Vil5lboCNidZY6BmCz1ZEz0EcK";
                nextInfo = arrayList3.get(i5);
            } else {
                C76599o nextInfo2 = arrayList3.get(i5);
                nextInfo = nextInfo2;
            }
        } else {
            nextInfo = null;
        }
        while (nextInfo != null && nextInfo.A02 != null) {
            int i6 = nextInfo.A00;
            if (A0W[4].charAt(4) == 'c') {
                if (i6 >= i3) {
                    currentPeriodIndex = nextInfo.A00;
                    if (currentPeriodIndex != i3) {
                        break;
                    }
                    break;
                    break;
                }
            } else {
                A0W[0] = "lW6wsMvGZaRYePqR3daIBDekJBJt";
                if (i6 >= i3) {
                    currentPeriodIndex = nextInfo.A00;
                    if (currentPeriodIndex != i3 || nextInfo.A01 > j3) {
                        break;
                    }
                }
            }
            int currentPeriodIndex8 = this.A00;
            this.A00 = currentPeriodIndex8 + 1;
            int i7 = this.A00;
            int currentPeriodIndex9 = this.A0R.size();
            if (i7 < currentPeriodIndex9) {
                ArrayList<C76599o> arrayList4 = this.A0R;
                int currentPeriodIndex10 = this.A00;
                C76599o nextInfo3 = arrayList4.get(currentPeriodIndex10);
                nextInfo = nextInfo3;
            } else {
                nextInfo = null;
            }
        }
        while (nextInfo != null && nextInfo.A02 != null) {
            int currentPeriodIndex11 = nextInfo.A00;
            if (currentPeriodIndex11 == i3 && nextInfo.A01 > j3 && nextInfo.A01 <= j4) {
                A0Z(nextInfo.A03);
                if (nextInfo.A03.A0B() || nextInfo.A03.A0D()) {
                    ArrayList<C76599o> arrayList5 = this.A0R;
                    int currentPeriodIndex12 = this.A00;
                    arrayList5.remove(currentPeriodIndex12);
                } else {
                    int currentPeriodIndex13 = this.A00;
                    this.A00 = currentPeriodIndex13 + 1;
                }
                int i8 = this.A00;
                int currentPeriodIndex14 = this.A0R.size();
                if (i8 < currentPeriodIndex14) {
                    ArrayList<C76599o> arrayList6 = this.A0R;
                    int currentPeriodIndex15 = this.A00;
                    C76599o nextInfo4 = arrayList6.get(currentPeriodIndex15);
                    nextInfo = nextInfo4;
                } else {
                    nextInfo = null;
                }
            } else {
                return;
            }
        }
    }

    private void A0R(long j3, long j4) {
        this.A0Q.AFb(2);
        this.A0Q.AGE(2, j3 + j4);
    }

    private void A0V(C76679x c76679x) throws C76529h {
        C76679x c76679xA0G = this.A0K.A0G();
        if (c76679xA0G == null || c76679x == c76679xA0G) {
            return;
        }
        int i3 = 0;
        boolean[] zArr = new boolean[this.A0T.length];
        for (int i4 = 0; i4 < this.A0T.length; i4++) {
            InterfaceC9193ZA interfaceC9193ZA = this.A0T[i4];
            zArr[i4] = interfaceC9193ZA.A8P() != 0;
            if (c76679xA0G.A04.A00(i4)) {
                i3++;
            }
            if (zArr[i4] && (!c76679xA0G.A04.A00(i4) || (interfaceC9193ZA.A9N() && interfaceC9193ZA.A8S() == c76679x.A0A[i4]))) {
                A0b(interfaceC9193ZA);
            }
        }
        this.A05 = this.A05.A05(c76679xA0G.A03, c76679xA0G.A04);
        A0p(zArr, i3);
    }

    private void A0W(C7672A2 c7672a2) {
        this.A0G.AGa(c7672a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0X(C7683AD c7683ad) throws C76529h {
        if (c7683ad.A0D()) {
            return;
        }
        try {
            c7683ad.A04().A8t(c7683ad.A00(), c7683ad.A09());
        } finally {
            c7683ad.A0A(true);
        }
    }

    private void A0Y(C7683AD c7683ad) throws C76529h {
        if (c7683ad.A02() == C16907C.TIME_UNSET) {
            A0Z(c7683ad);
            return;
        }
        if (this.A07 != null) {
            int i3 = this.A01;
            if (A0W[0].length() != 28) {
                throw new RuntimeException();
            }
            A0W[1] = "o1ZfKzJk47hV";
            if (i3 <= 0) {
                C76599o c76599o = new C76599o(c7683ad);
                if (!A0r(c76599o)) {
                    if (A0W[7].charAt(28) != 'w') {
                        A0W[3] = "aTDMkEWwCUERProrJoKbugoPR0RLmehL";
                        c7683ad.A0A(false);
                        return;
                    } else {
                        A0W[7] = "nEAZXjO4i2eVoKfOQOzMBl4A0pmuVndx";
                        c7683ad.A0A(false);
                        return;
                    }
                }
                ArrayList<C76599o> arrayList = this.A0R;
                if (A0W[7].charAt(28) == 'w') {
                    A0W[7] = "fj1HQu0C9Tc3paKg3KNI1jKNCUFeknU2";
                    arrayList.add(c76599o);
                    Collections.sort(this.A0R);
                    return;
                } else {
                    A0W[6] = "0jg7HAqbvnSBdqVDarqZ";
                    arrayList.add(c76599o);
                    Collections.sort(this.A0R);
                    return;
                }
            }
        }
        this.A0R.add(new C76599o(c7683ad));
    }

    private void A0Z(C7683AD c7683ad) throws C76529h {
        if (c7683ad.A03().getLooper() == this.A0Q.A7j()) {
            A0X(c7683ad);
            if (this.A05.A00 == 3 || this.A05.A00 == 2) {
                this.A0Q.AGD(2);
                return;
            }
            return;
        }
        this.A0Q.AB1(15, c7683ad).sendToTarget();
    }

    private void A0a(final C7683AD c7683ad) {
        c7683ad.A03().post(new Runnable() { // from class: com.facebook.ads.redexgen.X.9m
            public static byte[] A02;
            public static String[] A03 = {"vvB9T8WK7bT4nFgbnm6TlGuNwpdmRtb5", "Hfw1oyg0BzWOVhb4zu8ELKkOELcM4f2B", "gmAcFU6mn3n0PFSsnO8fNJkU01ktZa8U", "xgpG2bMc1aVEQfTVOGXM8sfGOtJMcFPH", "2GhavpyJFuEpD", "Q3SxFnadra2JweXV0TQ7pCIkPNwW6CrH", "wegMd5NqqvgJ45W9ANASZrnEtp1A2mXR", "ALPTKzTzzHlEJ12cQtwgMkt"};

            public static String A00(int i3, int i4, int i5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
                for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
                    int i7 = (bArrCopyOfRange[i6] ^ i5) ^ 5;
                    String[] strArr = A03;
                    if (strArr[3].charAt(9) != strArr[5].charAt(9)) {
                        throw new RuntimeException();
                    }
                    A03[4] = "6EUX3tXbFxVZ50ys6tGf1eJDZb";
                    bArrCopyOfRange[i6] = (byte) i7;
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A02 = new byte[]{103, 90, 77, 114, 78, 67, 91, 71, 80, 107, 79, 82, 78, 107, 76, 86, 71, 80, 76, 67, 78, 70, 125, 118, 107, 99, 118, 112, 103, 118, 119, 51, 118, 97, 97, 124, 97, 51, 119, 118, Ascii.DEL, 122, 101, 118, 97, 122, 125, 116, 51, 126, 118, 96, 96, 114, 116, 118, 51, 124, 125, 51, 118, 107, 103, 118, 97, 125, 114, Ascii.DEL, 51, 103, 123, 97, 118, 114, 119, 61};
            }

            static {
                A01();
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (AbstractC8286KQ.A02(this)) {
                    return;
                }
                try {
                    try {
                        this.A00.A0X(c7683ad);
                    } catch (C76529h e3) {
                        Log.e(A00(0, 21, 39), A00(21, 55, 22), e3);
                        throw new RuntimeException(e3);
                    }
                } catch (Throwable th) {
                    AbstractC8286KQ.A00(th, this);
                }
            }
        });
    }

    private void A0b(InterfaceC9193ZA interfaceC9193ZA) throws C76529h {
        this.A0G.A08(interfaceC9193ZA);
        A0c(interfaceC9193ZA);
        interfaceC9193ZA.A5U();
    }

    private void A0c(InterfaceC9193ZA interfaceC9193ZA) throws C76529h {
        if (interfaceC9193ZA.A8P() == 2) {
            interfaceC9193ZA.stop();
        }
    }

    private void A0d(C7688AI c7688ai) {
        this.A06 = c7688ai;
    }

    private void A0e(InterfaceC9092XU interfaceC9092XU) {
        if (!this.A0K.A0T(interfaceC9092XU)) {
            return;
        }
        this.A0K.A0M(this.A03);
        A09();
    }

    private void A0f(InterfaceC9092XU interfaceC9092XU) throws C76529h {
        if (!this.A0K.A0T(interfaceC9092XU)) {
            return;
        }
        C76679x c76679xA0F = this.A0K.A0F();
        c76679xA0F.A0E(this.A0G.A85().A01);
        A0i(c76679xA0F.A03, c76679xA0F.A04);
        if (!this.A0K.A0P()) {
            C76679x loadingPeriodHolder = this.A0K.A0C();
            A0P(loadingPeriodHolder.A02.A03);
            A0V(null);
        }
        A09();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7976FH
    /* JADX INFO: renamed from: A0g, reason: merged with bridge method [inline-methods] */
    public final void ABd(InterfaceC9092XU interfaceC9092XU) {
        this.A0Q.AB1(10, interfaceC9092XU).sendToTarget();
    }

    private void A0h(InterfaceC7954Ev interfaceC7954Ev, boolean z2, boolean z3) {
        this.A01++;
        A0o(true, z2, z3);
        this.A0J.onPrepared();
        this.A07 = interfaceC7954Ev;
        A0N(2);
        interfaceC7954Ev.AEa(this.A0H, true, this);
        this.A0Q.AGD(2);
    }

    private void A0i(TrackGroupArray trackGroupArray, C8068Gp c8068Gp) {
        this.A0J.ADq(this.A0T, trackGroupArray, c8068Gp.A01);
    }

    private void A0j(boolean z2) throws C76529h {
        C7952Et c7952Et = this.A0K.A0G().A02.A04;
        long jA03 = A03(c7952Et, this.A05.A0A, true);
        if (jA03 != this.A05.A0A) {
            this.A05 = this.A05.A04(c7952Et, jA03, this.A05.A01);
            if (z2) {
                C76609p c76609p = this.A0I;
                if (A0W[7].charAt(28) == 'w') {
                    throw new RuntimeException();
                }
                A0W[6] = "WBZ5bLJSEJN5yb0YmqU0";
                c76609p.A04(4);
            }
        }
    }

    private void A0k(boolean z2) {
        if (this.A05.A08 != z2) {
            this.A05 = this.A05.A06(z2);
        }
    }

    private void A0l(boolean z2) throws C76529h {
        this.A09 = false;
        this.A08 = z2;
        if (!z2) {
            A0H();
            A0J();
        } else if (this.A05.A00 == 3) {
            A0G();
            this.A0Q.AGD(2);
        } else {
            if (this.A05.A00 != 2) {
                return;
            }
            this.A0Q.AGD(2);
        }
    }

    private void A0m(boolean z2) throws C76529h {
        this.A0B = z2;
        if (!this.A0K.A0V(z2)) {
            A0j(true);
        }
    }

    private void A0n(boolean z2, boolean z3) {
        A0o(true, z2, z2);
        this.A0I.A03(this.A01 + (z3 ? 1 : 0));
        this.A01 = 0;
        this.A0J.ADi();
        A0N(1);
    }

    private void A0o(boolean z2, boolean z3, boolean z4) {
        Object obj;
        long j3;
        C8068Gp c8068Gp;
        this.A0Q.AFb(2);
        this.A09 = false;
        this.A0G.A06();
        this.A03 = 0L;
        for (InterfaceC9193ZA interfaceC9193ZA : this.A0C) {
            try {
                A0b(interfaceC9193ZA);
            } catch (C76529h | RuntimeException e3) {
                Log.e(A06(0, 21, 38), A06(TsExtractor.TS_STREAM_TYPE_DTS, 12, 22), e3);
            }
        }
        this.A0C = new InterfaceC9193ZA[0];
        this.A0K.A0O(!z3);
        A0k(false);
        if (z3) {
            this.A04 = null;
        }
        if (z4) {
            this.A0K.A0N(AbstractC7692AM.A01);
            Iterator<C76599o> it = this.A0R.iterator();
            while (it.hasNext()) {
                it.next().A03.A0A(false);
            }
            this.A0R.clear();
            this.A00 = 0;
        }
        AbstractC7692AM abstractC7692AM = z4 ? AbstractC7692AM.A01 : this.A05.A03;
        if (z4) {
            obj = null;
        } else {
            obj = this.A05.A07;
        }
        C7952Et c7952Et = z3 ? new C7952Et(A00()) : this.A05.A04;
        long j4 = C16907C.TIME_UNSET;
        if (z3) {
            j3 = -9223372036854775807L;
        } else {
            j3 = this.A05.A0A;
        }
        if (!z3) {
            j4 = this.A05.A01;
        }
        int i3 = this.A05.A00;
        TrackGroupArray trackGroupArray = z4 ? TrackGroupArray.A04 : this.A05.A05;
        if (z4) {
            c8068Gp = this.A0O;
        } else {
            c8068Gp = this.A05.A06;
        }
        this.A05 = new C7671A1(abstractC7692AM, obj, c7952Et, j3, j4, i3, false, trackGroupArray, c8068Gp);
        if (z2) {
            InterfaceC7954Ev interfaceC7954Ev = this.A07;
            if (A0W[7].charAt(28) == 'w') {
                throw new RuntimeException();
            }
            A0W[0] = "lRj2b7Ec0CIz5iiX5eE2KmWgCFvN";
            if (interfaceC7954Ev != null) {
                this.A07.AF4(this);
                this.A07 = null;
            }
        }
    }

    private void A0p(boolean[] zArr, int i3) throws C76529h {
        this.A0C = new InterfaceC9193ZA[i3];
        int i4 = 0;
        C76679x c76679xA0G = this.A0K.A0G();
        for (int i5 = 0; i5 < enabledRendererCount; i5++) {
            if (c76679xA0G.A04.A00(i5)) {
                boolean z2 = zArr[i5];
                int i6 = i4 + 1;
                if (A0W[4].charAt(4) == 'c') {
                    throw new RuntimeException();
                }
                A0W[6] = "b6AxkSDoOdacq7WM3wR6";
                A0O(i5, z2, i4);
                i4 = i6;
            }
        }
    }

    private boolean A0q() {
        C76679x c76679xA0G = this.A0K.A0G();
        long j3 = c76679xA0G.A02.A01;
        if (j3 != C16907C.TIME_UNSET) {
            long playingPeriodDurationUs = this.A05.A0A;
            if (playingPeriodDurationUs >= j3) {
                C76679x playingPeriodHolder = c76679xA0G.A01;
                if (playingPeriodHolder != null) {
                    C76679x playingPeriodHolder2 = c76679xA0G.A01;
                    if (!playingPeriodHolder2.A06) {
                        C76679x playingPeriodHolder3 = c76679xA0G.A01;
                        if (playingPeriodHolder3.A02.A04.A01()) {
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean A0r(C76599o c76599o) {
        if (c76599o.A02 == null) {
            Pair<Integer, Long> pairA04 = A04(new C76619q(c76599o.A03.A08(), c76599o.A03.A01(), AbstractC76469b.A00(c76599o.A03.A02())), false);
            if (pairA04 == null) {
                return false;
            }
            c76599o.A01(((Integer) pairA04.first).intValue(), ((Long) pairA04.second).longValue(), this.A05.A03.A0A(((Integer) pairA04.first).intValue(), this.A0L, true).A03);
        } else {
            int iA04 = this.A05.A03.A04(c76599o.A02);
            if (iA04 == -1) {
                return false;
            }
            c76599o.A00 = iA04;
        }
        return true;
    }

    private boolean A0s(InterfaceC9193ZA interfaceC9193ZA) {
        C76679x c76679xA0H = this.A0K.A0H();
        C76679x readingPeriodHolder = c76679xA0H.A01;
        if (readingPeriodHolder != null) {
            C76679x readingPeriodHolder2 = c76679xA0H.A01;
            if (readingPeriodHolder2.A06 && interfaceC9193ZA.A8z()) {
                return true;
            }
        }
        return false;
    }

    private boolean A0t(C7952Et c7952Et, long j3, C76679x c76679x) {
        if (c7952Et.equals(c76679x.A02.A04) && c76679x.A06) {
            this.A05.A03.A09(c76679x.A02.A04.A02, this.A0L);
            int iA04 = this.A0L.A04(j3);
            if (iA04 == -1 || this.A0L.A09(iA04) == c76679x.A02.A02) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean A0u(boolean z2) {
        if (this.A0C.length == 0) {
            return A0q();
        }
        if (!z2) {
            return false;
        }
        if (!this.A05.A08) {
            return true;
        }
        C76679x c76679xA0F = this.A0K.A0F();
        long jA0C = c76679xA0F.A0C(!c76679xA0F.A02.A05);
        if (jA0C != Long.MIN_VALUE) {
            InterfaceC76669w interfaceC76669w = this.A0J;
            long jA08 = jA0C - c76679xA0F.A08(this.A03);
            String[] strArr = A0W;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0W[6] = "2cwTC9SumZz3To3yr3ji";
            if (!interfaceC76669w.AGl(jA08, this.A0G.A85().A01, this.A09)) {
                return false;
            }
        }
        return true;
    }

    public static Format[] A0v(InterfaceC8064Gl interfaceC8064Gl) {
        int length = interfaceC8064Gl != null ? interfaceC8064Gl.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i3 = 0; i3 < length; i3++) {
            Format formatA7U = interfaceC8064Gl.A7U(i3);
            if (A0W[3].length() == 1) {
                throw new RuntimeException();
            }
            A0W[6] = "MMfeLMq0kgXNQLSglZMb";
            formatArr[i3] = formatA7U;
        }
        return formatArr;
    }

    public final Looper A0w() {
        return this.A0F.getLooper();
    }

    public final synchronized void A0x() {
        if (this.A0A) {
            return;
        }
        this.A0Q.AGD(7);
        boolean z2 = false;
        while (!wasInterrupted) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z2 = true;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    public final void A0y(AbstractC7692AM abstractC7692AM, int i3, long j3) {
        this.A0Q.AB1(3, new C76619q(abstractC7692AM, i3, j3)).sendToTarget();
    }

    public final void A0z(InterfaceC7954Ev interfaceC7954Ev, boolean z2, boolean z3) {
        this.A0Q.AB0(0, z2 ? 1 : 0, z3 ? 1 : 0, interfaceC7954Ev).sendToTarget();
    }

    public final void A10(boolean z2) {
        this.A0Q.AAz(1, z2 ? 1 : 0, 0).sendToTarget();
    }

    public final void A11(boolean z2) {
        this.A0Q.AAz(6, z2 ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC76499e
    public final void AD4(C7672A2 c7672a2) {
        this.A0E.obtainMessage(1, c7672a2).sendToTarget();
        A0L(c7672a2.A01);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9093XV
    public final void ADC(InterfaceC9092XU interfaceC9092XU) {
        this.A0Q.AB1(9, interfaceC9092XU).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7953Eu
    public final void ADd(InterfaceC7954Ev interfaceC7954Ev, AbstractC7692AM abstractC7692AM, Object obj) {
        this.A0Q.AB1(8, new C76589n(interfaceC7954Ev, abstractC7692AM, obj)).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7681AB
    public final synchronized void AGF(C7683AD c7683ad) {
        if (this.A0A) {
            Log.w(A06(0, 21, 38), A06(50, 37, 8));
            c7683ad.A0A(false);
        } else {
            this.A0Q.AB1(14, c7683ad).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        String strA06 = A06(0, 21, 38);
        try {
            switch (message.what) {
                case 0:
                    A0h((InterfaceC7954Ev) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    A0l(message.arg1 != 0);
                    break;
                case 2:
                    A07();
                    break;
                case 3:
                    A0T((C76619q) message.obj);
                    break;
                case 4:
                    A0W((C7672A2) message.obj);
                    break;
                case 5:
                    A0d((C7688AI) message.obj);
                    break;
                case 6:
                    A0n(message.arg1 != 0, true);
                    break;
                case 7:
                    A0D();
                    return true;
                case 8:
                    A0S((C76589n) message.obj);
                    break;
                case 9:
                    A0f((InterfaceC9092XU) message.obj);
                    break;
                case 10:
                    A0e((InterfaceC9092XU) message.obj);
                    break;
                case 11:
                    A0E();
                    break;
                case 12:
                    A0M(message.arg1);
                    break;
                case 13:
                    A0m(message.arg1 != 0);
                    break;
                case 14:
                    A0Y((C7683AD) message.obj);
                    break;
                case 15:
                    A0a((C7683AD) message.obj);
                    break;
                default:
                    return false;
            }
            A0A();
        } catch (C76529h e3) {
            Log.e(strA06, A06(InterfaceC13347c3.d.b.f99517h, 15, InterfaceC13347c3.d.b.f99516g), e3);
            A0n(false, false);
            this.A0E.obtainMessage(2, e3).sendToTarget();
            A0A();
        } catch (IOException e4) {
            Log.e(strA06, A06(125, 13, 66), e4);
            A0n(false, false);
            this.A0E.obtainMessage(2, C76529h.A00(e4)).sendToTarget();
            A0A();
        } catch (RuntimeException e5) {
            Log.e(strA06, A06(87, 23, 98), e5);
            A0n(false, false);
            this.A0E.obtainMessage(2, C76529h.A02(e5)).sendToTarget();
            String[] strArr = A0W;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0W[4] = "bcAD6CyDV16TZBS92I3KgCtMo20e3K69";
            A0A();
        }
        return true;
    }
}
