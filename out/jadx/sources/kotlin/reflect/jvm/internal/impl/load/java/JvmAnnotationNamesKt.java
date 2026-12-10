package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes11.dex */
public final class JvmAnnotationNamesKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f177384a;

    /* JADX INFO: renamed from: b */
    private static final FqName f177385b;

    /* JADX INFO: renamed from: c */
    private static final FqName f177386c;

    /* JADX INFO: renamed from: d */
    private static final FqName f177387d;

    /* JADX INFO: renamed from: e */
    private static final FqName f177388e;

    /* JADX INFO: renamed from: f */
    private static final FqName f177389f;

    /* JADX INFO: renamed from: g */
    private static final List f177390g;

    /* JADX INFO: renamed from: h */
    private static final FqName f177391h;

    /* JADX INFO: renamed from: i */
    private static final FqName f177392i;

    /* JADX INFO: renamed from: j */
    private static final List f177393j;

    /* JADX INFO: renamed from: k */
    private static final FqName f177394k;

    /* JADX INFO: renamed from: l */
    private static final FqName f177395l;

    /* JADX INFO: renamed from: m */
    private static final FqName f177396m;

    /* JADX INFO: renamed from: n */
    private static final FqName f177397n;

    /* JADX INFO: renamed from: o */
    private static final Set f177398o;

    /* JADX INFO: renamed from: p */
    private static final Set f177399p;

    /* JADX INFO: renamed from: q */
    private static final Set f177400q;

    /* JADX INFO: renamed from: r */
    private static final Map f177401r;

    static {
        FqName fqName = new FqName("org.jspecify.nullness.Nullable");
        f177384a = fqName;
        f177385b = new FqName("org.jspecify.nullness.NullnessUnspecified");
        FqName fqName2 = new FqName("org.jspecify.nullness.NullMarked");
        f177386c = fqName2;
        FqName fqName3 = new FqName("org.jspecify.annotations.Nullable");
        f177387d = fqName3;
        f177388e = new FqName("org.jspecify.annotations.NullnessUnspecified");
        FqName fqName4 = new FqName("org.jspecify.annotations.NullMarked");
        f177389f = fqName4;
        List listQ = CollectionsKt.m151045q(JvmAnnotationNames.f177373l, new FqName("androidx.annotation.Nullable"), new FqName("android.support.annotation.Nullable"), new FqName("android.annotation.Nullable"), new FqName("com.android.annotations.Nullable"), new FqName("org.eclipse.jdt.annotation.Nullable"), new FqName("org.checkerframework.checker.nullness.qual.Nullable"), new FqName("javax.annotation.Nullable"), new FqName("javax.annotation.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"), new FqName("edu.umd.cs.findbugs.annotations.Nullable"), new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"), new FqName("io.reactivex.annotations.Nullable"), new FqName("io.reactivex.rxjava3.annotations.Nullable"));
        f177390g = listQ;
        FqName fqName5 = new FqName("javax.annotation.Nonnull");
        f177391h = fqName5;
        f177392i = new FqName("javax.annotation.CheckForNull");
        List listQ2 = CollectionsKt.m151045q(JvmAnnotationNames.f177372k, new FqName("edu.umd.cs.findbugs.annotations.NonNull"), new FqName("androidx.annotation.NonNull"), new FqName("android.support.annotation.NonNull"), new FqName("android.annotation.NonNull"), new FqName("com.android.annotations.NonNull"), new FqName("org.eclipse.jdt.annotation.NonNull"), new FqName("org.checkerframework.checker.nullness.qual.NonNull"), new FqName("lombok.NonNull"), new FqName("io.reactivex.annotations.NonNull"), new FqName("io.reactivex.rxjava3.annotations.NonNull"));
        f177393j = listQ2;
        FqName fqName6 = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        f177394k = fqName6;
        FqName fqName7 = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        f177395l = fqName7;
        FqName fqName8 = new FqName("androidx.annotation.RecentlyNullable");
        f177396m = fqName8;
        FqName fqName9 = new FqName("androidx.annotation.RecentlyNonNull");
        f177397n = fqName9;
        f177398o = SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151250m(SetsKt.m151249l(SetsKt.m151250m(SetsKt.m151249l(new LinkedHashSet(), listQ), fqName5), listQ2), fqName6), fqName7), fqName8), fqName9), fqName), fqName2), fqName3), fqName4);
        f177399p = SetsKt.m151246i(JvmAnnotationNames.f177375n, JvmAnnotationNames.f177376o);
        f177400q = SetsKt.m151246i(JvmAnnotationNames.f177374m, JvmAnnotationNames.f177377p);
        f177401r = MapsKt.m151210o(TuplesKt.m150704a(JvmAnnotationNames.f177365d, StandardNames.FqNames.f176512H), TuplesKt.m150704a(JvmAnnotationNames.f177367f, StandardNames.FqNames.f176520L), TuplesKt.m150704a(JvmAnnotationNames.f177369h, StandardNames.FqNames.f176583y), TuplesKt.m150704a(JvmAnnotationNames.f177370i, StandardNames.FqNames.f176524P));
    }

    /* JADX INFO: renamed from: a */
    public static final FqName m153445a() {
        return f177397n;
    }

    /* JADX INFO: renamed from: b */
    public static final FqName m153446b() {
        return f177396m;
    }

    /* JADX INFO: renamed from: c */
    public static final FqName m153447c() {
        return f177395l;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m153448d() {
        return f177394k;
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m153449e() {
        return f177392i;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m153450f() {
        return f177391h;
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m153451g() {
        return f177387d;
    }

    /* JADX INFO: renamed from: h */
    public static final FqName m153452h() {
        return f177388e;
    }

    /* JADX INFO: renamed from: i */
    public static final FqName m153453i() {
        return f177389f;
    }

    /* JADX INFO: renamed from: j */
    public static final FqName m153454j() {
        return f177384a;
    }

    /* JADX INFO: renamed from: k */
    public static final FqName m153455k() {
        return f177385b;
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m153456l() {
        return f177386c;
    }

    /* JADX INFO: renamed from: m */
    public static final Set m153457m() {
        return f177400q;
    }

    /* JADX INFO: renamed from: n */
    public static final List m153458n() {
        return f177393j;
    }

    /* JADX INFO: renamed from: o */
    public static final List m153459o() {
        return f177390g;
    }

    /* JADX INFO: renamed from: p */
    public static final Set m153460p() {
        return f177399p;
    }
}
