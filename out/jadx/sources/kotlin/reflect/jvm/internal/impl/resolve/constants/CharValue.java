package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public final class CharValue extends IntegerValueConstant<Character> {
    public CharValue(char c3) {
        super(Character.valueOf(c3));
    }

    /* JADX INFO: renamed from: c */
    private final String m156559c(char c3) {
        if (c3 == '\b') {
            return "\\b";
        }
        if (c3 == '\t') {
            return "\\t";
        }
        if (c3 == '\n') {
            return "\\n";
        }
        if (c3 == '\f') {
            return "\\f";
        }
        if (c3 == '\r') {
            return "\\r";
        }
        return m156560e(c3) ? String.valueOf(c3) : "?";
    }

    /* JADX INFO: renamed from: e */
    private final boolean m156560e(char c3) {
        byte type = (byte) Character.getType(c3);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152453u = module.mo152775o().m152453u();
        Intrinsics.m151743i(simpleTypeM152453u, "module.builtIns.charType");
        return simpleTypeM152453u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(((Character) mo156566b()).charValue()), m156559c(((Character) mo156566b()).charValue())}, 2));
        Intrinsics.m151743i(str, "format(this, *args)");
        return str;
    }
}
