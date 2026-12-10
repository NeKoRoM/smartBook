package com.facebook.ads.redexgen.core;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8018Fz {
    public static String[] A08 = {"NNB71xZWHcIAwa9uUtpvwNL455Xxeezs", "7QOt3X2j", "TEDKkRRul1WFzr82L9WTKNimJ5QIfSph", "GWtDxnTfe2ZoKDGEH1yJGGpEeFzji6Jf", "njyHzmlo1StOJj3vanJMJLtGSQUoz0PU", "cTvWCqBujMq", "198fKajelm", "8OSCnn3izS8kyTjbgbfvgF"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final List<C8017Fy> A06 = new ArrayList();
    public final List<SpannableString> A07 = new ArrayList();
    public final StringBuilder A05 = new StringBuilder();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final C8011Fs A05() {
        float f3;
        int i3;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i6 = 0; i6 < this.A07.size(); i6++) {
            spannableStringBuilder.append((CharSequence) this.A07.get(i6));
            if (A08[6].length() == 28) {
                throw new RuntimeException();
            }
            A08[3] = "0i5SpG4mJJwZoEfMhPDQtpKHtdTcA678";
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append((CharSequence) A00());
        if (spannableStringBuilder.length() == 0) {
            if (A08[6].length() != 28) {
                A08[1] = "KIRLj8L4";
                return null;
            }
            throw new RuntimeException();
        }
        int i7 = this.A02 + this.A04;
        int length = (32 - i7) - spannableStringBuilder.length();
        int i8 = i7 - length;
        if (this.A00 == 2 && (Math.abs(i8) < 3 || length < 0)) {
            f3 = 0.5f;
            i3 = 1;
        } else if (this.A00 != 2 || i8 <= 0) {
            f3 = (0.8f * (i7 / 32.0f)) + 0.1f;
            i3 = 0;
        } else {
            int i9 = 32 - length;
            if (A08[6].length() == 28) {
                throw new RuntimeException();
            }
            A08[7] = "W8LcHLOSVpSJo4o2Kc3V";
            f3 = (0.8f * (i9 / 32.0f)) + 0.1f;
            i3 = 2;
        }
        if (this.A00 == 1 || this.A03 > 7) {
            i4 = 2;
            if (A08[4].charAt(14) != 'q') {
                A08[6] = "a3l";
                i5 = (this.A03 - 15) - 2;
            } else {
                A08[1] = "rc69nRKD";
                i5 = (this.A03 - 6) - 1;
            }
        } else {
            i4 = 0;
            i5 = this.A03;
        }
        return new C8011Fs(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i5, 1, i4, f3, i3, Float.MIN_VALUE);
    }

    public C8018Fz(int i3, int i4) {
        A09(i3);
        A0A(i4);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    private final SpannableString A00() {
        int i3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.A05);
        int length = spannableStringBuilder.length();
        int nextPosition = -1;
        int i4 = -1;
        int i5 = 0;
        int nextColor = -1;
        boolean z2 = false;
        int i6 = -1;
        for (int color = 0; color < this.A06.size(); color++) {
            C8017Fy c8017Fy = this.A06.get(color);
            boolean z3 = c8017Fy.A02;
            int i7 = c8017Fy.A01;
            if (i7 != 8) {
                z2 = i7 == 7;
                if (i7 != 7) {
                    i6 = C73865A.A0J()[i7];
                }
            }
            int italicStartPosition = c8017Fy.A00;
            if (color + 1 < this.A06.size()) {
                i3 = this.A06.get(color + 1).A00;
            } else {
                i3 = length;
            }
            if (italicStartPosition != i3) {
                if (A08[1].length() != 8) {
                    throw new RuntimeException();
                }
                A08[5] = "9lS1kLk5";
                if (nextPosition != -1 && !z3) {
                    A02(spannableStringBuilder, nextPosition, italicStartPosition);
                    nextPosition = -1;
                } else if (A08[6].length() != 28) {
                    String[] strArr = A08;
                    strArr[0] = "nC0EGBHyGvmdBobVRqQD9SZ4g56V8B8j";
                    strArr[2] = "GZRnbLGejQQShSAr4hqHwh7J75aAFy3E";
                    if (nextPosition == -1) {
                        if (z3) {
                            nextPosition = italicStartPosition;
                        }
                    }
                } else {
                    A08[7] = "XDY74LPdJmawI5RQjl07s4D069q";
                    if (nextPosition == -1) {
                        if (z3) {
                            nextPosition = italicStartPosition;
                        }
                    }
                }
                if (i4 != -1 && !z2) {
                    A01(spannableStringBuilder, i4, italicStartPosition);
                    i4 = -1;
                } else if (i4 == -1 && z2) {
                    i4 = italicStartPosition;
                }
                if (i6 != nextColor) {
                    A03(spannableStringBuilder, i5, italicStartPosition, nextColor);
                    nextColor = i6;
                    i5 = italicStartPosition;
                }
            }
        }
        if (nextPosition != -1 && nextPosition != length) {
            A02(spannableStringBuilder, nextPosition, length);
        }
        if (i4 != -1 && i4 != length) {
            A01(spannableStringBuilder, i4, length);
        }
        if (i5 != length) {
            A03(spannableStringBuilder, i5, length, nextColor);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public static void A01(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
    }

    public static void A02(SpannableStringBuilder spannableStringBuilder, int i3, int i4) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
    }

    public static void A03(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5) {
        if (i5 == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i5), i3, i4, 33);
    }

    public final int A04() {
        return this.A03;
    }

    public final void A06() {
        int length = this.A05.length();
        if (length > 0) {
            int length2 = length - 1;
            this.A05.delete(length2, length);
            int length3 = this.A06.size();
            for (int i3 = length3 - 1; i3 >= 0; i3--) {
                C8017Fy c8017Fy = this.A06.get(i3);
                int length4 = c8017Fy.A00;
                if (length4 == length) {
                    int length5 = c8017Fy.A00;
                    c8017Fy.A00 = length5 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void A07() {
        this.A07.add(A00());
        this.A05.setLength(0);
        this.A06.clear();
        int iMin = Math.min(this.A01, this.A03);
        while (numRows >= iMin) {
            this.A07.remove(0);
        }
    }

    public final void A08(char c3) {
        this.A05.append(c3);
    }

    public final void A09(int i3) {
        this.A00 = i3;
        this.A06.clear();
        this.A07.clear();
        this.A05.setLength(0);
        this.A03 = 15;
        this.A02 = 0;
        this.A04 = 0;
    }

    public final void A0A(int i3) {
        this.A01 = i3;
    }

    public final void A0B(int i3) {
        this.A02 = i3;
    }

    public final void A0C(int i3) {
        this.A03 = i3;
    }

    public final void A0D(int i3) {
        this.A04 = i3;
    }

    public final void A0E(int i3, boolean z2) {
        this.A06.add(new C8017Fy(i3, z2, this.A05.length()));
    }

    public final boolean A0F() {
        return this.A06.isEmpty() && this.A07.isEmpty() && this.A05.length() == 0;
    }

    public final String toString() {
        return this.A05.toString();
    }
}
