package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SignatureBuildingComponents {

    /* JADX INFO: renamed from: a */
    public static final SignatureBuildingComponents f177932a = new SignatureBuildingComponents();

    private SignatureBuildingComponents() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final String m154207c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: renamed from: b */
    public final String[] m154208b(String... signatures) {
        Intrinsics.m151744j(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: d */
    public final Set m154209d(String internalName, String... signatures) {
        Intrinsics.m151744j(internalName, "internalName");
        Intrinsics.m151744j(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public final Set m154210e(String name, String... signatures) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(signatures, "signatures");
        return m154209d(m154213h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: f */
    public final Set m154211f(String name, String... signatures) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(signatures, "signatures");
        return m154209d(m154214i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: g */
    public final String m154212g(String name) {
        Intrinsics.m151744j(name, "name");
        return "java/util/function/" + name;
    }

    /* JADX INFO: renamed from: h */
    public final String m154213h(String name) {
        Intrinsics.m151744j(name, "name");
        return "java/lang/" + name;
    }

    /* JADX INFO: renamed from: i */
    public final String m154214i(String name) {
        Intrinsics.m151744j(name, "name");
        return "java/util/" + name;
    }

    /* JADX INFO: renamed from: j */
    public final String m154215j(String name, List parameters, String ret) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(ret, "ret");
        return name + '(' + CollectionsKt.m151091E0(parameters, "", null, null, 0, null, new Function1<String, CharSequence>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents$jvmDescriptor$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(String it) {
                Intrinsics.m151744j(it, "it");
                return SignatureBuildingComponents.f177932a.m154207c(it);
            }
        }, 30, null) + ')' + m154207c(ret);
    }

    /* JADX INFO: renamed from: k */
    public final String m154216k(String internalName, String jvmDescriptor) {
        Intrinsics.m151744j(internalName, "internalName");
        Intrinsics.m151744j(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
}
