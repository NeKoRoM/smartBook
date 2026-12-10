package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public class JvmNameResolverBase implements NameResolver {

    /* JADX INFO: renamed from: d */
    public static final Companion f178735d = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final String f178736e;

    /* JADX INFO: renamed from: f */
    private static final List f178737f;

    /* JADX INFO: renamed from: g */
    private static final Map f178738g;

    /* JADX INFO: renamed from: a */
    private final String[] f178739a;

    /* JADX INFO: renamed from: b */
    private final Set f178740b;

    /* JADX INFO: renamed from: c */
    private final List f178741c;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f178742a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f178742a = iArr;
        }
    }

    static {
        String strE0 = CollectionsKt.m151091E0(CollectionsKt.m151045q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f178736e = strE0;
        List listQ = CollectionsKt.m151045q(strE0 + "/Any", strE0 + "/Nothing", strE0 + "/Unit", strE0 + "/Throwable", strE0 + "/Number", strE0 + "/Byte", strE0 + "/Double", strE0 + "/Float", strE0 + "/Int", strE0 + "/Long", strE0 + "/Short", strE0 + "/Boolean", strE0 + "/Char", strE0 + "/CharSequence", strE0 + "/String", strE0 + "/Comparable", strE0 + "/Enum", strE0 + "/Array", strE0 + "/ByteArray", strE0 + "/DoubleArray", strE0 + "/FloatArray", strE0 + "/IntArray", strE0 + "/LongArray", strE0 + "/ShortArray", strE0 + "/BooleanArray", strE0 + "/CharArray", strE0 + "/Cloneable", strE0 + "/Annotation", strE0 + "/collections/Iterable", strE0 + "/collections/MutableIterable", strE0 + "/collections/Collection", strE0 + "/collections/MutableCollection", strE0 + "/collections/List", strE0 + "/collections/MutableList", strE0 + "/collections/Set", strE0 + "/collections/MutableSet", strE0 + "/collections/Map", strE0 + "/collections/MutableMap", strE0 + "/collections/Map.Entry", strE0 + "/collections/MutableMap.MutableEntry", strE0 + "/collections/Iterator", strE0 + "/collections/MutableIterator", strE0 + "/collections/ListIterator", strE0 + "/collections/MutableListIterator");
        f178737f = listQ;
        Iterable<IndexedValue> iterableX1 = CollectionsKt.m151155x1(listQ);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(iterableX1, 10)), 16));
        for (IndexedValue indexedValue : iterableX1) {
            linkedHashMap.put((String) indexedValue.m151182d(), Integer.valueOf(indexedValue.m151181c()));
        }
        f178738g = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set localNameIndices, List records) {
        Intrinsics.m151744j(strings, "strings");
        Intrinsics.m151744j(localNameIndices, "localNameIndices");
        Intrinsics.m151744j(records, "records");
        this.f178739a = strings;
        this.f178740b = localNameIndices;
        this.f178741c = records;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo155391a(int i3) {
        return getString(i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo155392b(int i3) {
        return this.f178740b.contains(Integer.valueOf(i3));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i3) {
        String string;
        JvmProtoBuf.StringTableTypes.Record record = (JvmProtoBuf.StringTableTypes.Record) this.f178741c.get(i3);
        if (record.m155562M()) {
            string = record.m155555F();
        } else if (record.m155560K()) {
            List list = f178737f;
            int size = list.size();
            int iM155551B = record.m155551B();
            if (iM155551B < 0 || iM155551B >= size) {
                string = this.f178739a[i3];
            } else {
                string = (String) list.get(record.m155551B());
            }
        } else {
            string = this.f178739a[i3];
        }
        if (record.m155557H() >= 2) {
            List substringIndexList = record.m155558I();
            Intrinsics.m151743i(substringIndexList, "substringIndexList");
            Integer begin = (Integer) substringIndexList.get(0);
            Integer end = (Integer) substringIndexList.get(1);
            Intrinsics.m151743i(begin, "begin");
            if (begin.intValue() >= 0) {
                int iIntValue = begin.intValue();
                Intrinsics.m151743i(end, "end");
                if (iIntValue <= end.intValue() && end.intValue() <= string.length()) {
                    Intrinsics.m151743i(string, "string");
                    string = string.substring(begin.intValue(), end.intValue());
                    Intrinsics.m151743i(string, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        String string2 = string;
        if (record.m155553D() >= 2) {
            List replaceCharList = record.m155554E();
            Intrinsics.m151743i(replaceCharList, "replaceCharList");
            Integer num = (Integer) replaceCharList.get(0);
            Integer num2 = (Integer) replaceCharList.get(1);
            Intrinsics.m151743i(string2, "string");
            string2 = StringsKt.m157962I(string2, (char) num.intValue(), (char) num2.intValue(), false, 4, null);
        }
        String string3 = string2;
        JvmProtoBuf.StringTableTypes.Record.Operation operationM155550A = record.m155550A();
        if (operationM155550A == null) {
            operationM155550A = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i4 = WhenMappings.f178742a[operationM155550A.ordinal()];
        if (i4 == 2) {
            Intrinsics.m151743i(string3, "string");
            string3 = StringsKt.m157962I(string3, '$', '.', false, 4, null);
        } else if (i4 == 3) {
            if (string3.length() >= 2) {
                Intrinsics.m151743i(string3, "string");
                string3 = string3.substring(1, string3.length() - 1);
                Intrinsics.m151743i(string3, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String string4 = string3;
            Intrinsics.m151743i(string4, "string");
            string3 = StringsKt.m157962I(string4, '$', '.', false, 4, null);
        }
        Intrinsics.m151743i(string3, "string");
        return string3;
    }
}
