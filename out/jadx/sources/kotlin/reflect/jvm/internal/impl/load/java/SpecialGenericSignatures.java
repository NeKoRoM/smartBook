package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a */
    public static final Companion f177418a = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final List f177419b;

    /* JADX INFO: renamed from: c */
    private static final List f177420c;

    /* JADX INFO: renamed from: d */
    private static final List f177421d;

    /* JADX INFO: renamed from: e */
    private static final Map f177422e;

    /* JADX INFO: renamed from: f */
    private static final Map f177423f;

    /* JADX INFO: renamed from: g */
    private static final Set f177424g;

    /* JADX INFO: renamed from: h */
    private static final Set f177425h;

    /* JADX INFO: renamed from: i */
    private static final Companion.NameAndSignature f177426i;

    /* JADX INFO: renamed from: j */
    private static final Map f177427j;

    /* JADX INFO: renamed from: k */
    private static final Map f177428k;

    /* JADX INFO: renamed from: l */
    private static final List f177429l;

    /* JADX INFO: renamed from: m */
    private static final Map f177430m;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Companion {

        /* JADX INFO: loaded from: classes.dex */
        public static final class NameAndSignature {

            /* JADX INFO: renamed from: a */
            private final Name f177431a;

            /* JADX INFO: renamed from: b */
            private final String f177432b;

            public NameAndSignature(Name name, String signature) {
                Intrinsics.m151744j(name, "name");
                Intrinsics.m151744j(signature, "signature");
                this.f177431a = name;
                this.f177432b = signature;
            }

            /* JADX INFO: renamed from: a */
            public final Name m153507a() {
                return this.f177431a;
            }

            /* JADX INFO: renamed from: b */
            public final String m153508b() {
                return this.f177432b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NameAndSignature)) {
                    return false;
                }
                NameAndSignature nameAndSignature = (NameAndSignature) obj;
                return Intrinsics.m151739e(this.f177431a, nameAndSignature.f177431a) && Intrinsics.m151739e(this.f177432b, nameAndSignature.f177432b);
            }

            public int hashCode() {
                return (this.f177431a.hashCode() * 31) + this.f177432b.hashCode();
            }

            public String toString() {
                return "NameAndSignature(name=" + this.f177431a + ", signature=" + this.f177432b + ')';
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public final NameAndSignature m153495m(String str, String str2, String str3, String str4) {
            Name nameM155663g = Name.m155663g(str2);
            Intrinsics.m151743i(nameM155663g, "identifier(name)");
            return new NameAndSignature(nameM155663g, SignatureBuildingComponents.f177932a.m154216k(str, str2 + '(' + str3 + ')' + str4));
        }

        /* JADX INFO: renamed from: b */
        public final Name m153496b(Name name) {
            Intrinsics.m151744j(name, "name");
            return (Name) m153500f().get(name);
        }

        /* JADX INFO: renamed from: c */
        public final List m153497c() {
            return SpecialGenericSignatures.f177420c;
        }

        /* JADX INFO: renamed from: d */
        public final Set m153498d() {
            return SpecialGenericSignatures.f177424g;
        }

        /* JADX INFO: renamed from: e */
        public final Set m153499e() {
            return SpecialGenericSignatures.f177425h;
        }

        /* JADX INFO: renamed from: f */
        public final Map m153500f() {
            return SpecialGenericSignatures.f177430m;
        }

        /* JADX INFO: renamed from: g */
        public final List m153501g() {
            return SpecialGenericSignatures.f177429l;
        }

        /* JADX INFO: renamed from: h */
        public final NameAndSignature m153502h() {
            return SpecialGenericSignatures.f177426i;
        }

        /* JADX INFO: renamed from: i */
        public final Map m153503i() {
            return SpecialGenericSignatures.f177423f;
        }

        /* JADX INFO: renamed from: j */
        public final Map m153504j() {
            return SpecialGenericSignatures.f177428k;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m153505k(Name name) {
            Intrinsics.m151744j(name, "<this>");
            return m153501g().contains(name);
        }

        /* JADX INFO: renamed from: l */
        public final SpecialSignatureInfo m153506l(String builtinSignature) {
            Intrinsics.m151744j(builtinSignature, "builtinSignature");
            if (m153497c().contains(builtinSignature)) {
                return SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
            }
            return ((TypeSafeBarrierDescription) MapsKt.m151207l(m153503i(), builtinSignature)) == TypeSafeBarrierDescription.f177439c ? SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum SpecialSignatureInfo {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);


        /* JADX INFO: renamed from: b */
        private final String f177437b;

        /* JADX INFO: renamed from: c */
        private final boolean f177438c;

        SpecialSignatureInfo(String str, boolean z2) {
            this.f177437b = str;
            this.f177438c = z2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class TypeSafeBarrierDescription {

        /* JADX INFO: renamed from: c */
        public static final TypeSafeBarrierDescription f177439c = new TypeSafeBarrierDescription("NULL", 0, null);

        /* JADX INFO: renamed from: d */
        public static final TypeSafeBarrierDescription f177440d = new TypeSafeBarrierDescription("INDEX", 1, -1);

        /* JADX INFO: renamed from: f */
        public static final TypeSafeBarrierDescription f177441f = new TypeSafeBarrierDescription("FALSE", 2, Boolean.FALSE);

        /* JADX INFO: renamed from: g */
        public static final TypeSafeBarrierDescription f177442g = new MAP_GET_OR_DEFAULT("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: h */
        private static final /* synthetic */ TypeSafeBarrierDescription[] f177443h = m153510a();

        /* JADX INFO: renamed from: b */
        private final Object f177444b;

        /* JADX INFO: loaded from: classes7.dex */
        static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
            /* JADX WARN: Illegal instructions before constructor call */
            MAP_GET_OR_DEFAULT(String str, int i3) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i3, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private TypeSafeBarrierDescription(String str, int i3, Object obj) {
            super(str, i3);
            this.f177444b = obj;
        }

        public /* synthetic */ TypeSafeBarrierDescription(String str, int i3, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i3, obj);
        }

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ TypeSafeBarrierDescription[] m153510a() {
            return new TypeSafeBarrierDescription[]{f177439c, f177440d, f177441f, f177442g};
        }

        public static TypeSafeBarrierDescription valueOf(String str) {
            return (TypeSafeBarrierDescription) Enum.valueOf(TypeSafeBarrierDescription.class, str);
        }

        public static TypeSafeBarrierDescription[] values() {
            return (TypeSafeBarrierDescription[]) f177443h.clone();
        }
    }

    static {
        Set<String> setI = SetsKt.m151246i("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setI, 10));
        for (String str : setI) {
            Companion companion = f177418a;
            String strM156665d = JvmPrimitiveType.BOOLEAN.m156665d();
            Intrinsics.m151743i(strM156665d, "BOOLEAN.desc");
            arrayList.add(companion.m153495m("java/util/Collection", str, "Ljava/util/Collection;", strM156665d));
        }
        f177419b = arrayList;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Companion.NameAndSignature) it.next()).m153508b());
        }
        f177420c = arrayList3;
        List list = f177419b;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Companion.NameAndSignature) it2.next()).m153507a().m155666b());
        }
        f177421d = arrayList4;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
        Companion companion2 = f177418a;
        String strM154214i = signatureBuildingComponents.m154214i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String strM156665d2 = jvmPrimitiveType.m156665d();
        Intrinsics.m151743i(strM156665d2, "BOOLEAN.desc");
        Companion.NameAndSignature nameAndSignatureM153495m = companion2.m153495m(strM154214i, "contains", "Ljava/lang/Object;", strM156665d2);
        TypeSafeBarrierDescription typeSafeBarrierDescription = TypeSafeBarrierDescription.f177441f;
        Pair pairM150704a = TuplesKt.m150704a(nameAndSignatureM153495m, typeSafeBarrierDescription);
        String strM154214i2 = signatureBuildingComponents.m154214i("Collection");
        String strM156665d3 = jvmPrimitiveType.m156665d();
        Intrinsics.m151743i(strM156665d3, "BOOLEAN.desc");
        Pair pairM150704a2 = TuplesKt.m150704a(companion2.m153495m(strM154214i2, "remove", "Ljava/lang/Object;", strM156665d3), typeSafeBarrierDescription);
        String strM154214i3 = signatureBuildingComponents.m154214i("Map");
        String strM156665d4 = jvmPrimitiveType.m156665d();
        Intrinsics.m151743i(strM156665d4, "BOOLEAN.desc");
        Pair pairM150704a3 = TuplesKt.m150704a(companion2.m153495m(strM154214i3, "containsKey", "Ljava/lang/Object;", strM156665d4), typeSafeBarrierDescription);
        String strM154214i4 = signatureBuildingComponents.m154214i("Map");
        String strM156665d5 = jvmPrimitiveType.m156665d();
        Intrinsics.m151743i(strM156665d5, "BOOLEAN.desc");
        Pair pairM150704a4 = TuplesKt.m150704a(companion2.m153495m(strM154214i4, "containsValue", "Ljava/lang/Object;", strM156665d5), typeSafeBarrierDescription);
        String strM154214i5 = signatureBuildingComponents.m154214i("Map");
        String strM156665d6 = jvmPrimitiveType.m156665d();
        Intrinsics.m151743i(strM156665d6, "BOOLEAN.desc");
        Pair pairM150704a5 = TuplesKt.m150704a(companion2.m153495m(strM154214i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strM156665d6), typeSafeBarrierDescription);
        Pair pairM150704a6 = TuplesKt.m150704a(companion2.m153495m(signatureBuildingComponents.m154214i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), TypeSafeBarrierDescription.f177442g);
        Companion.NameAndSignature nameAndSignatureM153495m2 = companion2.m153495m(signatureBuildingComponents.m154214i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        TypeSafeBarrierDescription typeSafeBarrierDescription2 = TypeSafeBarrierDescription.f177439c;
        Pair pairM150704a7 = TuplesKt.m150704a(nameAndSignatureM153495m2, typeSafeBarrierDescription2);
        Pair pairM150704a8 = TuplesKt.m150704a(companion2.m153495m(signatureBuildingComponents.m154214i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), typeSafeBarrierDescription2);
        String strM154214i6 = signatureBuildingComponents.m154214i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String strM156665d7 = jvmPrimitiveType2.m156665d();
        Intrinsics.m151743i(strM156665d7, "INT.desc");
        Companion.NameAndSignature nameAndSignatureM153495m3 = companion2.m153495m(strM154214i6, "indexOf", "Ljava/lang/Object;", strM156665d7);
        TypeSafeBarrierDescription typeSafeBarrierDescription3 = TypeSafeBarrierDescription.f177440d;
        Pair pairM150704a9 = TuplesKt.m150704a(nameAndSignatureM153495m3, typeSafeBarrierDescription3);
        String strM154214i7 = signatureBuildingComponents.m154214i("List");
        String strM156665d8 = jvmPrimitiveType2.m156665d();
        Intrinsics.m151743i(strM156665d8, "INT.desc");
        Map mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, pairM150704a6, pairM150704a7, pairM150704a8, pairM150704a9, TuplesKt.m150704a(companion2.m153495m(strM154214i7, "lastIndexOf", "Ljava/lang/Object;", strM156665d8), typeSafeBarrierDescription3));
        f177422e = mapO;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapO.size()));
        for (Map.Entry entry : mapO.entrySet()) {
            linkedHashMap.put(((Companion.NameAndSignature) entry.getKey()).m153508b(), entry.getValue());
        }
        f177423f = linkedHashMap;
        Set setL = SetsKt.m151249l(f177422e.keySet(), f177419b);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(setL, 10));
        Iterator it3 = setL.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((Companion.NameAndSignature) it3.next()).m153507a());
        }
        f177424g = CollectionsKt.m151147t1(arrayList5);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.m151055y(setL, 10));
        Iterator it4 = setL.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((Companion.NameAndSignature) it4.next()).m153508b());
        }
        f177425h = CollectionsKt.m151147t1(arrayList6);
        Companion companion3 = f177418a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String strM156665d9 = jvmPrimitiveType3.m156665d();
        Intrinsics.m151743i(strM156665d9, "INT.desc");
        Companion.NameAndSignature nameAndSignatureM153495m4 = companion3.m153495m("java/util/List", "removeAt", strM156665d9, "Ljava/lang/Object;");
        f177426i = nameAndSignatureM153495m4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f177932a;
        String strM154213h = signatureBuildingComponents2.m154213h("Number");
        String strM156665d10 = JvmPrimitiveType.BYTE.m156665d();
        Intrinsics.m151743i(strM156665d10, "BYTE.desc");
        Pair pairM150704a10 = TuplesKt.m150704a(companion3.m153495m(strM154213h, "toByte", "", strM156665d10), Name.m155663g("byteValue"));
        String strM154213h2 = signatureBuildingComponents2.m154213h("Number");
        String strM156665d11 = JvmPrimitiveType.SHORT.m156665d();
        Intrinsics.m151743i(strM156665d11, "SHORT.desc");
        Pair pairM150704a11 = TuplesKt.m150704a(companion3.m153495m(strM154213h2, "toShort", "", strM156665d11), Name.m155663g("shortValue"));
        String strM154213h3 = signatureBuildingComponents2.m154213h("Number");
        String strM156665d12 = jvmPrimitiveType3.m156665d();
        Intrinsics.m151743i(strM156665d12, "INT.desc");
        Pair pairM150704a12 = TuplesKt.m150704a(companion3.m153495m(strM154213h3, "toInt", "", strM156665d12), Name.m155663g("intValue"));
        String strM154213h4 = signatureBuildingComponents2.m154213h("Number");
        String strM156665d13 = JvmPrimitiveType.LONG.m156665d();
        Intrinsics.m151743i(strM156665d13, "LONG.desc");
        Pair pairM150704a13 = TuplesKt.m150704a(companion3.m153495m(strM154213h4, "toLong", "", strM156665d13), Name.m155663g("longValue"));
        String strM154213h5 = signatureBuildingComponents2.m154213h("Number");
        String strM156665d14 = JvmPrimitiveType.FLOAT.m156665d();
        Intrinsics.m151743i(strM156665d14, "FLOAT.desc");
        Pair pairM150704a14 = TuplesKt.m150704a(companion3.m153495m(strM154213h5, "toFloat", "", strM156665d14), Name.m155663g("floatValue"));
        String strM154213h6 = signatureBuildingComponents2.m154213h("Number");
        String strM156665d15 = JvmPrimitiveType.DOUBLE.m156665d();
        Intrinsics.m151743i(strM156665d15, "DOUBLE.desc");
        Pair pairM150704a15 = TuplesKt.m150704a(companion3.m153495m(strM154213h6, "toDouble", "", strM156665d15), Name.m155663g("doubleValue"));
        Pair pairM150704a16 = TuplesKt.m150704a(nameAndSignatureM153495m4, Name.m155663g("remove"));
        String strM154213h7 = signatureBuildingComponents2.m154213h("CharSequence");
        String strM156665d16 = jvmPrimitiveType3.m156665d();
        Intrinsics.m151743i(strM156665d16, "INT.desc");
        String strM156665d17 = JvmPrimitiveType.CHAR.m156665d();
        Intrinsics.m151743i(strM156665d17, "CHAR.desc");
        Map mapO2 = MapsKt.m151210o(pairM150704a10, pairM150704a11, pairM150704a12, pairM150704a13, pairM150704a14, pairM150704a15, pairM150704a16, TuplesKt.m150704a(companion3.m153495m(strM154213h7, "get", strM156665d16, strM156665d17), Name.m155663g("charAt")));
        f177427j = mapO2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(mapO2.size()));
        for (Map.Entry entry2 : mapO2.entrySet()) {
            linkedHashMap2.put(((Companion.NameAndSignature) entry2.getKey()).m153508b(), entry2.getValue());
        }
        f177428k = linkedHashMap2;
        Set setKeySet = f177427j.keySet();
        ArrayList arrayList7 = new ArrayList(CollectionsKt.m151055y(setKeySet, 10));
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            arrayList7.add(((Companion.NameAndSignature) it5.next()).m153507a());
        }
        f177429l = arrayList7;
        Set<Map.Entry> setEntrySet = f177427j.entrySet();
        ArrayList<Pair> arrayList8 = new ArrayList(CollectionsKt.m151055y(setEntrySet, 10));
        for (Map.Entry entry3 : setEntrySet) {
            arrayList8.add(new Pair(((Companion.NameAndSignature) entry3.getKey()).m153507a(), entry3.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList8, 10)), 16));
        for (Pair pair : arrayList8) {
            linkedHashMap3.put((Name) pair.m150682f(), (Name) pair.m150681e());
        }
        f177430m = linkedHashMap3;
    }
}
