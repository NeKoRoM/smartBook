package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class JvmBuiltInsSignatures {

    /* JADX INFO: renamed from: a */
    public static final JvmBuiltInsSignatures f176717a;

    /* JADX INFO: renamed from: b */
    private static final Set f176718b;

    /* JADX INFO: renamed from: c */
    private static final Set f176719c;

    /* JADX INFO: renamed from: d */
    private static final Set f176720d;

    /* JADX INFO: renamed from: e */
    private static final Set f176721e;

    /* JADX INFO: renamed from: f */
    private static final Set f176722f;

    /* JADX INFO: renamed from: g */
    private static final Set f176723g;

    static {
        JvmBuiltInsSignatures jvmBuiltInsSignatures = new JvmBuiltInsSignatures();
        f176717a = jvmBuiltInsSignatures;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
        f176718b = SetsKt.m151250m(signatureBuildingComponents.m154211f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f176719c = SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(jvmBuiltInsSignatures.m152653b(), signatureBuildingComponents.m154211f("List", "sort(Ljava/util/Comparator;)V")), signatureBuildingComponents.m154210e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), signatureBuildingComponents.m154210e("Double", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m154210e("Float", "isInfinite()Z", "isNaN()Z")), signatureBuildingComponents.m154210e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), signatureBuildingComponents.m154210e("CharSequence", "isEmpty()Z"));
        f176720d = SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(SetsKt.m151249l(signatureBuildingComponents.m154210e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), signatureBuildingComponents.m154211f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), signatureBuildingComponents.m154210e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), signatureBuildingComponents.m154210e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), signatureBuildingComponents.m154211f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), signatureBuildingComponents.m154211f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), signatureBuildingComponents.m154211f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f176721e = SetsKt.m151249l(SetsKt.m151249l(signatureBuildingComponents.m154211f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), signatureBuildingComponents.m154211f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), signatureBuildingComponents.m154211f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set setM152652a = jvmBuiltInsSignatures.m152652a();
        String[] strArrM154208b = signatureBuildingComponents.m154208b("D");
        Set setL = SetsKt.m151249l(setM152652a, signatureBuildingComponents.m154210e("Float", (String[]) Arrays.copyOf(strArrM154208b, strArrM154208b.length)));
        String[] strArrM154208b2 = signatureBuildingComponents.m154208b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f176722f = SetsKt.m151249l(setL, signatureBuildingComponents.m154210e("String", (String[]) Arrays.copyOf(strArrM154208b2, strArrM154208b2.length)));
        String[] strArrM154208b3 = signatureBuildingComponents.m154208b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f176723g = signatureBuildingComponents.m154210e("Throwable", (String[]) Arrays.copyOf(strArrM154208b3, strArrM154208b3.length));
    }

    private JvmBuiltInsSignatures() {
    }

    /* JADX INFO: renamed from: a */
    private final Set m152652a() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BYTE;
        List listQ = CollectionsKt.m151045q(JvmPrimitiveType.BOOLEAN, jvmPrimitiveType, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, jvmPrimitiveType, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            String strM155666b = ((JvmPrimitiveType) it.next()).m156668i().m155636g().m155666b();
            Intrinsics.m151743i(strM155666b, "it.wrapperFqName.shortName().asString()");
            String[] strArrM154208b = signatureBuildingComponents.m154208b("Ljava/lang/String;");
            CollectionsKt.m151060E(linkedHashSet, signatureBuildingComponents.m154210e(strM155666b, (String[]) Arrays.copyOf(strArrM154208b, strArrM154208b.length)));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    private final Set m152653b() {
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
        List<JvmPrimitiveType> listQ = CollectionsKt.m151045q(JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JvmPrimitiveType jvmPrimitiveType : listQ) {
            String strM155666b = jvmPrimitiveType.m156668i().m155636g().m155666b();
            Intrinsics.m151743i(strM155666b, "it.wrapperFqName.shortName().asString()");
            CollectionsKt.m151060E(linkedHashSet, signatureBuildingComponents.m154210e(strM155666b, jvmPrimitiveType.m156666e() + "Value()" + jvmPrimitiveType.m156665d()));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public final Set m152654c() {
        return f176718b;
    }

    /* JADX INFO: renamed from: d */
    public final Set m152655d() {
        return f176722f;
    }

    /* JADX INFO: renamed from: e */
    public final Set m152656e() {
        return f176719c;
    }

    /* JADX INFO: renamed from: f */
    public final Set m152657f() {
        return f176721e;
    }

    /* JADX INFO: renamed from: g */
    public final Set m152658g() {
        return f176723g;
    }

    /* JADX INFO: renamed from: h */
    public final Set m152659h() {
        return f176720d;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m152660i(FqNameUnsafe fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return Intrinsics.m151739e(fqName, StandardNames.FqNames.f176551i) || StandardNames.m152482e(fqName);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m152661j(FqNameUnsafe fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        if (m152660i(fqName)) {
            return true;
        }
        ClassId classIdM152580n = JavaToKotlinClassMap.f176642a.m152580n(fqName);
        if (classIdM152580n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(classIdM152580n.m155620b().m155631b()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
