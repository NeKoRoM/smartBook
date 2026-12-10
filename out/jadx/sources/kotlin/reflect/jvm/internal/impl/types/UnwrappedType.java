package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UnwrappedType extends KotlinType {
    private UnwrappedType() {
        super(null);
    }

    public /* synthetic */ UnwrappedType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: M0 */
    public final UnwrappedType mo157219M0() {
        return this;
    }

    /* JADX INFO: renamed from: N0 */
    public abstract UnwrappedType mo153881N0(boolean z2);

    /* JADX INFO: renamed from: O0 */
    public abstract UnwrappedType mo153882O0(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: P0 */
    public abstract UnwrappedType mo153883P0(TypeAttributes typeAttributes);
}
