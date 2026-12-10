package kotlin.reflect.jvm.internal.impl.util;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes8.dex */
public final class OperatorNameConventions {

    /* JADX INFO: renamed from: A */
    public static final Name f180146A;

    /* JADX INFO: renamed from: B */
    public static final Name f180147B;

    /* JADX INFO: renamed from: C */
    public static final Name f180148C;

    /* JADX INFO: renamed from: D */
    public static final Name f180149D;

    /* JADX INFO: renamed from: E */
    public static final Name f180150E;

    /* JADX INFO: renamed from: F */
    public static final Name f180151F;

    /* JADX INFO: renamed from: G */
    public static final Name f180152G;

    /* JADX INFO: renamed from: H */
    public static final Name f180153H;

    /* JADX INFO: renamed from: I */
    public static final Name f180154I;

    /* JADX INFO: renamed from: J */
    public static final Name f180155J;

    /* JADX INFO: renamed from: K */
    public static final Name f180156K;

    /* JADX INFO: renamed from: L */
    public static final Name f180157L;

    /* JADX INFO: renamed from: M */
    public static final Name f180158M;

    /* JADX INFO: renamed from: N */
    public static final Name f180159N;

    /* JADX INFO: renamed from: O */
    public static final Name f180160O;

    /* JADX INFO: renamed from: P */
    public static final Name f180161P;

    /* JADX INFO: renamed from: Q */
    public static final Set f180162Q;

    /* JADX INFO: renamed from: R */
    public static final Set f180163R;

    /* JADX INFO: renamed from: S */
    public static final Set f180164S;

    /* JADX INFO: renamed from: T */
    public static final Set f180165T;

    /* JADX INFO: renamed from: U */
    public static final Set f180166U;

    /* JADX INFO: renamed from: V */
    public static final Set f180167V;

    /* JADX INFO: renamed from: W */
    public static final Set f180168W;

    /* JADX INFO: renamed from: a */
    public static final OperatorNameConventions f180169a = new OperatorNameConventions();

    /* JADX INFO: renamed from: b */
    public static final Name f180170b;

    /* JADX INFO: renamed from: c */
    public static final Name f180171c;

    /* JADX INFO: renamed from: d */
    public static final Name f180172d;

    /* JADX INFO: renamed from: e */
    public static final Name f180173e;

    /* JADX INFO: renamed from: f */
    public static final Name f180174f;

    /* JADX INFO: renamed from: g */
    public static final Name f180175g;

    /* JADX INFO: renamed from: h */
    public static final Name f180176h;

    /* JADX INFO: renamed from: i */
    public static final Name f180177i;

    /* JADX INFO: renamed from: j */
    public static final Name f180178j;

    /* JADX INFO: renamed from: k */
    public static final Name f180179k;

    /* JADX INFO: renamed from: l */
    public static final Name f180180l;

    /* JADX INFO: renamed from: m */
    public static final Name f180181m;

    /* JADX INFO: renamed from: n */
    public static final Name f180182n;

    /* JADX INFO: renamed from: o */
    public static final Name f180183o;

    /* JADX INFO: renamed from: p */
    public static final Regex f180184p;

    /* JADX INFO: renamed from: q */
    public static final Name f180185q;

    /* JADX INFO: renamed from: r */
    public static final Name f180186r;

    /* JADX INFO: renamed from: s */
    public static final Name f180187s;

    /* JADX INFO: renamed from: t */
    public static final Name f180188t;

    /* JADX INFO: renamed from: u */
    public static final Name f180189u;

    /* JADX INFO: renamed from: v */
    public static final Name f180190v;

    /* JADX INFO: renamed from: w */
    public static final Name f180191w;

    /* JADX INFO: renamed from: x */
    public static final Name f180192x;

    /* JADX INFO: renamed from: y */
    public static final Name f180193y;

    /* JADX INFO: renamed from: z */
    public static final Name f180194z;

    static {
        Name nameM155663g = Name.m155663g("getValue");
        Intrinsics.m151743i(nameM155663g, "identifier(\"getValue\")");
        f180170b = nameM155663g;
        Name nameM155663g2 = Name.m155663g("setValue");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"setValue\")");
        f180171c = nameM155663g2;
        Name nameM155663g3 = Name.m155663g("provideDelegate");
        Intrinsics.m151743i(nameM155663g3, "identifier(\"provideDelegate\")");
        f180172d = nameM155663g3;
        Name nameM155663g4 = Name.m155663g("equals");
        Intrinsics.m151743i(nameM155663g4, "identifier(\"equals\")");
        f180173e = nameM155663g4;
        Name nameM155663g5 = Name.m155663g("hashCode");
        Intrinsics.m151743i(nameM155663g5, "identifier(\"hashCode\")");
        f180174f = nameM155663g5;
        Name nameM155663g6 = Name.m155663g("compareTo");
        Intrinsics.m151743i(nameM155663g6, "identifier(\"compareTo\")");
        f180175g = nameM155663g6;
        Name nameM155663g7 = Name.m155663g("contains");
        Intrinsics.m151743i(nameM155663g7, "identifier(\"contains\")");
        f180176h = nameM155663g7;
        Name nameM155663g8 = Name.m155663g("invoke");
        Intrinsics.m151743i(nameM155663g8, "identifier(\"invoke\")");
        f180177i = nameM155663g8;
        Name nameM155663g9 = Name.m155663g("iterator");
        Intrinsics.m151743i(nameM155663g9, "identifier(\"iterator\")");
        f180178j = nameM155663g9;
        Name nameM155663g10 = Name.m155663g("get");
        Intrinsics.m151743i(nameM155663g10, "identifier(\"get\")");
        f180179k = nameM155663g10;
        Name nameM155663g11 = Name.m155663g("set");
        Intrinsics.m151743i(nameM155663g11, "identifier(\"set\")");
        f180180l = nameM155663g11;
        Name nameM155663g12 = Name.m155663g("next");
        Intrinsics.m151743i(nameM155663g12, "identifier(\"next\")");
        f180181m = nameM155663g12;
        Name nameM155663g13 = Name.m155663g("hasNext");
        Intrinsics.m151743i(nameM155663g13, "identifier(\"hasNext\")");
        f180182n = nameM155663g13;
        Name nameM155663g14 = Name.m155663g("toString");
        Intrinsics.m151743i(nameM155663g14, "identifier(\"toString\")");
        f180183o = nameM155663g14;
        f180184p = new Regex("component\\d+");
        Name nameM155663g15 = Name.m155663g("and");
        Intrinsics.m151743i(nameM155663g15, "identifier(\"and\")");
        f180185q = nameM155663g15;
        Name nameM155663g16 = Name.m155663g("or");
        Intrinsics.m151743i(nameM155663g16, "identifier(\"or\")");
        f180186r = nameM155663g16;
        Name nameM155663g17 = Name.m155663g("xor");
        Intrinsics.m151743i(nameM155663g17, "identifier(\"xor\")");
        f180187s = nameM155663g17;
        Name nameM155663g18 = Name.m155663g("inv");
        Intrinsics.m151743i(nameM155663g18, "identifier(\"inv\")");
        f180188t = nameM155663g18;
        Name nameM155663g19 = Name.m155663g("shl");
        Intrinsics.m151743i(nameM155663g19, "identifier(\"shl\")");
        f180189u = nameM155663g19;
        Name nameM155663g20 = Name.m155663g("shr");
        Intrinsics.m151743i(nameM155663g20, "identifier(\"shr\")");
        f180190v = nameM155663g20;
        Name nameM155663g21 = Name.m155663g("ushr");
        Intrinsics.m151743i(nameM155663g21, "identifier(\"ushr\")");
        f180191w = nameM155663g21;
        Name nameM155663g22 = Name.m155663g("inc");
        Intrinsics.m151743i(nameM155663g22, "identifier(\"inc\")");
        f180192x = nameM155663g22;
        Name nameM155663g23 = Name.m155663g("dec");
        Intrinsics.m151743i(nameM155663g23, "identifier(\"dec\")");
        f180193y = nameM155663g23;
        Name nameM155663g24 = Name.m155663g("plus");
        Intrinsics.m151743i(nameM155663g24, "identifier(\"plus\")");
        f180194z = nameM155663g24;
        Name nameM155663g25 = Name.m155663g("minus");
        Intrinsics.m151743i(nameM155663g25, "identifier(\"minus\")");
        f180146A = nameM155663g25;
        Name nameM155663g26 = Name.m155663g("not");
        Intrinsics.m151743i(nameM155663g26, "identifier(\"not\")");
        f180147B = nameM155663g26;
        Name nameM155663g27 = Name.m155663g("unaryMinus");
        Intrinsics.m151743i(nameM155663g27, "identifier(\"unaryMinus\")");
        f180148C = nameM155663g27;
        Name nameM155663g28 = Name.m155663g("unaryPlus");
        Intrinsics.m151743i(nameM155663g28, "identifier(\"unaryPlus\")");
        f180149D = nameM155663g28;
        Name nameM155663g29 = Name.m155663g("times");
        Intrinsics.m151743i(nameM155663g29, "identifier(\"times\")");
        f180150E = nameM155663g29;
        Name nameM155663g30 = Name.m155663g(TtmlNode.TAG_DIV);
        Intrinsics.m151743i(nameM155663g30, "identifier(\"div\")");
        f180151F = nameM155663g30;
        Name nameM155663g31 = Name.m155663g("mod");
        Intrinsics.m151743i(nameM155663g31, "identifier(\"mod\")");
        f180152G = nameM155663g31;
        Name nameM155663g32 = Name.m155663g("rem");
        Intrinsics.m151743i(nameM155663g32, "identifier(\"rem\")");
        f180153H = nameM155663g32;
        Name nameM155663g33 = Name.m155663g("rangeTo");
        Intrinsics.m151743i(nameM155663g33, "identifier(\"rangeTo\")");
        f180154I = nameM155663g33;
        Name nameM155663g34 = Name.m155663g("rangeUntil");
        Intrinsics.m151743i(nameM155663g34, "identifier(\"rangeUntil\")");
        f180155J = nameM155663g34;
        Name nameM155663g35 = Name.m155663g("timesAssign");
        Intrinsics.m151743i(nameM155663g35, "identifier(\"timesAssign\")");
        f180156K = nameM155663g35;
        Name nameM155663g36 = Name.m155663g("divAssign");
        Intrinsics.m151743i(nameM155663g36, "identifier(\"divAssign\")");
        f180157L = nameM155663g36;
        Name nameM155663g37 = Name.m155663g("modAssign");
        Intrinsics.m151743i(nameM155663g37, "identifier(\"modAssign\")");
        f180158M = nameM155663g37;
        Name nameM155663g38 = Name.m155663g("remAssign");
        Intrinsics.m151743i(nameM155663g38, "identifier(\"remAssign\")");
        f180159N = nameM155663g38;
        Name nameM155663g39 = Name.m155663g("plusAssign");
        Intrinsics.m151743i(nameM155663g39, "identifier(\"plusAssign\")");
        f180160O = nameM155663g39;
        Name nameM155663g40 = Name.m155663g("minusAssign");
        Intrinsics.m151743i(nameM155663g40, "identifier(\"minusAssign\")");
        f180161P = nameM155663g40;
        f180162Q = SetsKt.m151246i(nameM155663g22, nameM155663g23, nameM155663g28, nameM155663g27, nameM155663g26, nameM155663g18);
        f180163R = SetsKt.m151246i(nameM155663g28, nameM155663g27, nameM155663g26, nameM155663g18);
        Set setI = SetsKt.m151246i(nameM155663g29, nameM155663g24, nameM155663g25, nameM155663g30, nameM155663g31, nameM155663g32, nameM155663g33, nameM155663g34);
        f180164S = setI;
        Set setI2 = SetsKt.m151246i(nameM155663g15, nameM155663g16, nameM155663g17, nameM155663g18, nameM155663g19, nameM155663g20, nameM155663g21);
        f180165T = setI2;
        f180166U = SetsKt.m151249l(SetsKt.m151249l(setI, setI2), SetsKt.m151246i(nameM155663g4, nameM155663g7, nameM155663g6));
        f180167V = SetsKt.m151246i(nameM155663g35, nameM155663g36, nameM155663g37, nameM155663g38, nameM155663g39, nameM155663g40);
        f180168W = SetsKt.m151246i(nameM155663g, nameM155663g2, nameM155663g3);
    }

    private OperatorNameConventions() {
    }
}
