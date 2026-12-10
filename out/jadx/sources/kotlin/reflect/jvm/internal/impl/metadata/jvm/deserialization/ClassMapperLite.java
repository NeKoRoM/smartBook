package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class ClassMapperLite {

    /* JADX INFO: renamed from: a */
    public static final ClassMapperLite f178718a = new ClassMapperLite();

    /* JADX INFO: renamed from: b */
    private static final String f178719b = CollectionsKt.m151091E0(CollectionsKt.m151045q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c */
    private static final Map f178720c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listQ = CollectionsKt.m151045q("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM151463c = ProgressionUtilKt.m151463c(0, listQ.size() - 1, 2);
        if (iM151463c >= 0) {
            int i3 = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f178719b;
                sb.append(str);
                sb.append('/');
                sb.append((String) listQ.get(i3));
                int i4 = i3 + 1;
                linkedHashMap.put(sb.toString(), listQ.get(i4));
                linkedHashMap.put(str + '/' + ((String) listQ.get(i3)) + "Array", '[' + ((String) listQ.get(i4)));
                if (i3 == iM151463c) {
                    break;
                } else {
                    i3 += 2;
                }
            }
        }
        linkedHashMap.put(f178719b + "/Unit", "V");
        m155587a(linkedHashMap, "Any", "java/lang/Object");
        m155587a(linkedHashMap, "Nothing", "java/lang/Void");
        m155587a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : CollectionsKt.m151045q("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m155587a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : CollectionsKt.m151045q("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m155587a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m155587a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m155587a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m155587a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m155587a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m155587a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i5 = 0; i5 < 23; i5++) {
            StringBuilder sb2 = new StringBuilder();
            String str4 = f178719b;
            sb2.append(str4);
            sb2.append("/jvm/functions/Function");
            sb2.append(i5);
            m155587a(linkedHashMap, "Function" + i5, sb2.toString());
            m155587a(linkedHashMap, "reflect/KFunction" + i5, str4 + "/reflect/KFunction");
        }
        for (String str5 : CollectionsKt.m151045q("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m155587a(linkedHashMap, str5 + ".Companion", f178719b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f178720c = linkedHashMap;
    }

    private ClassMapperLite() {
    }

    /* JADX INFO: renamed from: a */
    private static final void m155587a(Map map, String str, String str2) {
        map.put(f178719b + '/' + str, 'L' + str2 + ';');
    }

    /* JADX INFO: renamed from: b */
    public static final String m155588b(String classId) {
        Intrinsics.m151744j(classId, "classId");
        String str = (String) f178720c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + StringsKt.m157962I(classId, '.', '$', false, 4, null) + ';';
    }
}
