package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ConstantValueFactory {

    /* JADX INFO: renamed from: a */
    public static final ConstantValueFactory f179238a = new ConstantValueFactory();

    private ConstantValueFactory() {
    }

    /* JADX INFO: renamed from: a */
    private final ArrayValue m156567a(List list, ModuleDescriptor moduleDescriptor, final PrimitiveType primitiveType) {
        List listO1 = CollectionsKt.m151137o1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listO1.iterator();
        while (it.hasNext()) {
            ConstantValue constantValueM156568d = m156568d(this, it.next(), null, 2, null);
            if (constantValueM156568d != null) {
                arrayList.add(constantValueM156568d);
            }
        }
        if (moduleDescriptor == null) {
            return new ArrayValue(arrayList, new Function1<ModuleDescriptor, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory$createArrayValue$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke(ModuleDescriptor it2) {
                    Intrinsics.m151744j(it2, "it");
                    SimpleType simpleTypeM152431O = it2.mo152775o().m152431O(primitiveType);
                    Intrinsics.m151743i(simpleTypeM152431O, "it.builtIns.getPrimitive…KotlinType(componentType)");
                    return simpleTypeM152431O;
                }
            });
        }
        SimpleType simpleTypeM152431O = moduleDescriptor.mo152775o().m152431O(primitiveType);
        Intrinsics.m151743i(simpleTypeM152431O, "module.builtIns.getPrimi…KotlinType(componentType)");
        return new TypedArrayValue(arrayList, simpleTypeM152431O);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ConstantValue m156568d(ConstantValueFactory constantValueFactory, Object obj, ModuleDescriptor moduleDescriptor, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            moduleDescriptor = null;
        }
        return constantValueFactory.m156570c(obj, moduleDescriptor);
    }

    /* JADX INFO: renamed from: b */
    public final ArrayValue m156569b(List value, KotlinType type) {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(type, "type");
        return new TypedArrayValue(value, type);
    }

    /* JADX INFO: renamed from: c */
    public final ConstantValue m156570c(Object obj, ModuleDescriptor moduleDescriptor) {
        if (obj instanceof Byte) {
            return new ByteValue(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new ShortValue(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new IntValue(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new LongValue(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new CharValue(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new FloatValue(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new DoubleValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new BooleanValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new StringValue((String) obj);
        }
        if (obj instanceof byte[]) {
            return m156567a(ArraysKt.m151001s1((byte[]) obj), moduleDescriptor, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            return m156567a(ArraysKt.m151015z1((short[]) obj), moduleDescriptor, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return m156567a(ArraysKt.m151009w1((int[]) obj), moduleDescriptor, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            return m156567a(ArraysKt.m151011x1((long[]) obj), moduleDescriptor, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            return m156567a(ArraysKt.m151003t1((char[]) obj), moduleDescriptor, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            return m156567a(ArraysKt.m151007v1((float[]) obj), moduleDescriptor, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            return m156567a(ArraysKt.m151005u1((double[]) obj), moduleDescriptor, PrimitiveType.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return m156567a(ArraysKt.m150923A1((boolean[]) obj), moduleDescriptor, PrimitiveType.BOOLEAN);
        }
        if (obj == null) {
            return new NullValue();
        }
        return null;
    }
}
