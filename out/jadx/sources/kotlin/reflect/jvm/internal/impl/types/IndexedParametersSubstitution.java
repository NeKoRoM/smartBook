package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class IndexedParametersSubstitution extends TypeSubstitution {

    /* JADX INFO: renamed from: c */
    private final TypeParameterDescriptor[] f179789c;

    /* JADX INFO: renamed from: d */
    private final TypeProjection[] f179790d;

    /* JADX INFO: renamed from: e */
    private final boolean f179791e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IndexedParametersSubstitution(List parameters, List argumentsList) {
        this((TypeParameterDescriptor[]) parameters.toArray(new TypeParameterDescriptor[0]), (TypeProjection[]) argumentsList.toArray(new TypeProjection[0]), false, 4, null);
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(argumentsList, "argumentsList");
    }

    public IndexedParametersSubstitution(TypeParameterDescriptor[] parameters, TypeProjection[] arguments, boolean z2) {
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(arguments, "arguments");
        this.f179789c = parameters;
        this.f179790d = arguments;
        this.f179791e = z2;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    public /* synthetic */ IndexedParametersSubstitution(TypeParameterDescriptor[] typeParameterDescriptorArr, TypeProjection[] typeProjectionArr, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeParameterDescriptorArr, typeProjectionArr, (i3 & 4) != 0 ? false : z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: b */
    public boolean mo156555b() {
        return this.f179791e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: e */
    public TypeProjection mo153873e(KotlinType key) {
        Intrinsics.m151744j(key, "key");
        ClassifierDescriptor classifierDescriptorMo152538d = key.mo156539J0().mo152538d();
        TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo152538d instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo152538d : null;
        if (typeParameterDescriptor == null) {
            return null;
        }
        int index = typeParameterDescriptor.getIndex();
        TypeParameterDescriptor[] typeParameterDescriptorArr = this.f179789c;
        if (index >= typeParameterDescriptorArr.length || !Intrinsics.m151739e(typeParameterDescriptorArr[index].mo152527m(), typeParameterDescriptor.mo152527m())) {
            return null;
        }
        return this.f179790d[index];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* JADX INFO: renamed from: f */
    public boolean mo153874f() {
        return this.f179790d.length == 0;
    }

    /* JADX INFO: renamed from: i */
    public final TypeProjection[] m157206i() {
        return this.f179790d;
    }

    /* JADX INFO: renamed from: j */
    public final TypeParameterDescriptor[] m157207j() {
        return this.f179789c;
    }
}
