package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>> {

    /* JADX INFO: renamed from: b */
    private final ClassId f179240b;

    /* JADX INFO: renamed from: c */
    private final Name f179241c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumValue(ClassId enumClassId, Name enumEntryName) {
        super(TuplesKt.m150704a(enumClassId, enumEntryName));
        Intrinsics.m151744j(enumClassId, "enumClassId");
        Intrinsics.m151744j(enumEntryName, "enumEntryName");
        this.f179240b = enumClassId;
        this.f179241c = enumEntryName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: a */
    public KotlinType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(module, this.f179240b);
        SimpleType simpleTypeMo152678r = null;
        if (classDescriptorM152733a != null) {
            if (!DescriptorUtils.m156340A(classDescriptorM152733a)) {
                classDescriptorM152733a = null;
            }
            if (classDescriptorM152733a != null) {
                simpleTypeMo152678r = classDescriptorM152733a.mo152678r();
            }
        }
        if (simpleTypeMo152678r != null) {
            return simpleTypeMo152678r;
        }
        ErrorTypeKind errorTypeKind = ErrorTypeKind.f179992A0;
        String string = this.f179240b.toString();
        Intrinsics.m151743i(string, "enumClassId.toString()");
        String string2 = this.f179241c.toString();
        Intrinsics.m151743i(string2, "enumEntryName.toString()");
        return ErrorUtils.m157577d(errorTypeKind, string, string2);
    }

    /* JADX INFO: renamed from: c */
    public final Name m156573c() {
        return this.f179241c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f179240b.m155626j());
        sb.append('.');
        sb.append(this.f179241c);
        return sb.toString();
    }
}
