package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
final class SimpleTypeWithAttributes extends DelegatingSimpleTypeImpl {

    /* JADX INFO: renamed from: d */
    private final TypeAttributes f179824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleTypeWithAttributes(SimpleType delegate, TypeAttributes attributes) {
        super(delegate);
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(attributes, "attributes");
        this.f179824d = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return this.f179824d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public SimpleTypeWithAttributes mo153956U0(SimpleType delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        return new SimpleTypeWithAttributes(delegate, mo156538I0());
    }
}
