package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class SpecialNames {

    /* JADX INFO: renamed from: a */
    public static final SpecialNames f178770a = new SpecialNames();

    /* JADX INFO: renamed from: b */
    public static final Name f178771b;

    /* JADX INFO: renamed from: c */
    public static final Name f178772c;

    /* JADX INFO: renamed from: d */
    public static final Name f178773d;

    /* JADX INFO: renamed from: e */
    public static final Name f178774e;

    /* JADX INFO: renamed from: f */
    public static final Name f178775f;

    /* JADX INFO: renamed from: g */
    public static final Name f178776g;

    /* JADX INFO: renamed from: h */
    public static final Name f178777h;

    /* JADX INFO: renamed from: i */
    public static final Name f178778i;

    /* JADX INFO: renamed from: j */
    public static final Name f178779j;

    /* JADX INFO: renamed from: k */
    public static final Name f178780k;

    /* JADX INFO: renamed from: l */
    public static final Name f178781l;

    /* JADX INFO: renamed from: m */
    public static final Name f178782m;

    /* JADX INFO: renamed from: n */
    public static final Name f178783n;

    /* JADX INFO: renamed from: o */
    public static final Name f178784o;

    /* JADX INFO: renamed from: p */
    public static final Name f178785p;

    /* JADX INFO: renamed from: q */
    public static final Name f178786q;

    /* JADX INFO: renamed from: r */
    public static final Name f178787r;

    static {
        Name nameM155665j = Name.m155665j("<no name provided>");
        Intrinsics.m151743i(nameM155665j, "special(\"<no name provided>\")");
        f178771b = nameM155665j;
        Name nameM155665j2 = Name.m155665j("<root package>");
        Intrinsics.m151743i(nameM155665j2, "special(\"<root package>\")");
        f178772c = nameM155665j2;
        Name nameM155663g = Name.m155663g("Companion");
        Intrinsics.m151743i(nameM155663g, "identifier(\"Companion\")");
        f178773d = nameM155663g;
        Name nameM155663g2 = Name.m155663g("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
        f178774e = nameM155663g2;
        Name nameM155665j3 = Name.m155665j("<anonymous>");
        Intrinsics.m151743i(nameM155665j3, "special(ANONYMOUS_STRING)");
        f178775f = nameM155665j3;
        Name nameM155665j4 = Name.m155665j("<unary>");
        Intrinsics.m151743i(nameM155665j4, "special(\"<unary>\")");
        f178776g = nameM155665j4;
        Name nameM155665j5 = Name.m155665j("<unary-result>");
        Intrinsics.m151743i(nameM155665j5, "special(\"<unary-result>\")");
        f178777h = nameM155665j5;
        Name nameM155665j6 = Name.m155665j("<this>");
        Intrinsics.m151743i(nameM155665j6, "special(\"<this>\")");
        f178778i = nameM155665j6;
        Name nameM155665j7 = Name.m155665j("<init>");
        Intrinsics.m151743i(nameM155665j7, "special(\"<init>\")");
        f178779j = nameM155665j7;
        Name nameM155665j8 = Name.m155665j("<iterator>");
        Intrinsics.m151743i(nameM155665j8, "special(\"<iterator>\")");
        f178780k = nameM155665j8;
        Name nameM155665j9 = Name.m155665j("<destruct>");
        Intrinsics.m151743i(nameM155665j9, "special(\"<destruct>\")");
        f178781l = nameM155665j9;
        Name nameM155665j10 = Name.m155665j("<local>");
        Intrinsics.m151743i(nameM155665j10, "special(\"<local>\")");
        f178782m = nameM155665j10;
        Name nameM155665j11 = Name.m155665j("<unused var>");
        Intrinsics.m151743i(nameM155665j11, "special(\"<unused var>\")");
        f178783n = nameM155665j11;
        Name nameM155665j12 = Name.m155665j("<set-?>");
        Intrinsics.m151743i(nameM155665j12, "special(\"<set-?>\")");
        f178784o = nameM155665j12;
        Name nameM155665j13 = Name.m155665j("<array>");
        Intrinsics.m151743i(nameM155665j13, "special(\"<array>\")");
        f178785p = nameM155665j13;
        Name nameM155665j14 = Name.m155665j("<receiver>");
        Intrinsics.m151743i(nameM155665j14, "special(\"<receiver>\")");
        f178786q = nameM155665j14;
        Name nameM155665j15 = Name.m155665j("<get-entries>");
        Intrinsics.m151743i(nameM155665j15, "special(\"<get-entries>\")");
        f178787r = nameM155665j15;
    }

    private SpecialNames() {
    }

    /* JADX INFO: renamed from: b */
    public static final Name m155672b(Name name) {
        return (name == null || name.m155669h()) ? f178774e : name;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m155673a(Name name) {
        Intrinsics.m151744j(name, "name");
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        return strM155666b.length() > 0 && !name.m155669h();
    }
}
