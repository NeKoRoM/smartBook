package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class TextEmphasis {

    /* JADX INFO: renamed from: d */
    private static final Pattern f79070d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e */
    private static final ImmutableSet f79071e = ImmutableSet.m80300C("auto", "none");

    /* JADX INFO: renamed from: f */
    private static final ImmutableSet f79072f = ImmutableSet.m80301D("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g */
    private static final ImmutableSet f79073g = ImmutableSet.m80300C("filled", "open");

    /* JADX INFO: renamed from: h */
    private static final ImmutableSet f79074h = ImmutableSet.m80301D("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f79075a;

    /* JADX INFO: renamed from: b */
    public final int f79076b;

    /* JADX INFO: renamed from: c */
    public final int f79077c;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i3, int i4, int i5) {
        this.f79075a = i3;
        this.f79076b = i4;
        this.f79077c = i5;
    }

    /* JADX INFO: renamed from: a */
    public static TextEmphasis m72421a(String str) {
        if (str == null) {
            return null;
        }
        String strM79169e = Ascii.m79169e(str.trim());
        if (strM79169e.isEmpty()) {
            return null;
        }
        return m72422b(ImmutableSet.m80313x(TextUtils.split(strM79169e, f79070d)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX INFO: renamed from: b */
    private static TextEmphasis m72422b(ImmutableSet immutableSet) {
        byte b3;
        int i3;
        String str;
        int iHashCode;
        String str2 = (String) Iterables.m80392h(Sets.m80989g(f79074h, immutableSet), "outside");
        int iHashCode2 = str2.hashCode();
        int i4 = 2;
        byte b4 = 0;
        int i5 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals("after")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
            } else if (str2.equals("outside")) {
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (str2.equals("before")) {
            b3 = 2;
        } else {
            b3 = -1;
        }
        if (b3 != 0) {
            i3 = b3 != 1 ? 1 : -2;
        } else {
            i3 = 2;
        }
        Sets.SetView setViewM80989g = Sets.m80989g(f79071e, immutableSet);
        if (!setViewM80989g.isEmpty()) {
            String str3 = (String) setViewM80989g.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i5 = 0;
            }
            return new TextEmphasis(i5, 0, i3);
        }
        Sets.SetView setViewM80989g2 = Sets.m80989g(f79073g, immutableSet);
        Sets.SetView setViewM80989g3 = Sets.m80989g(f79072f, immutableSet);
        if (setViewM80989g2.isEmpty() && setViewM80989g3.isEmpty()) {
            return new TextEmphasis(-1, 0, i3);
        }
        String str4 = (String) Iterables.m80392h(setViewM80989g2, "filled");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            int i6 = (iHashCode4 == 3417674 && str4.equals("open")) ? 2 : 1;
            str = (String) Iterables.m80392h(setViewM80989g3, "circle");
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals("dot")) {
                        b4 = -1;
                    }
                } else if (str.equals("sesame")) {
                    b4 = 1;
                } else {
                    b4 = -1;
                }
            } else if (str.equals("circle")) {
                b4 = 2;
            } else {
                b4 = -1;
            }
            if (b4 != 0) {
                if (b4 != 1) {
                    i4 = 1;
                } else {
                    i4 = 3;
                }
            }
            return new TextEmphasis(i4, i6, i3);
        }
        str4.equals("filled");
        str = (String) Iterables.m80392h(setViewM80989g3, "circle");
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b4 = -1;
                } else {
                    b4 = -1;
                }
            } else if (str.equals("sesame")) {
                b4 = 1;
            } else {
                b4 = -1;
            }
        } else if (str.equals("circle")) {
            b4 = 2;
        } else {
            b4 = -1;
        }
        if (b4 != 0) {
            if (b4 != 1) {
                i4 = 1;
            } else {
                i4 = 3;
            }
        }
        return new TextEmphasis(i4, i6, i3);
    }
}
