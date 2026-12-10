package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyWrappedType extends WrappedType {

    /* JADX INFO: renamed from: c */
    private final StorageManager f179814c;

    /* JADX INFO: renamed from: d */
    private final Function0 f179815d;

    /* JADX INFO: renamed from: f */
    private final NotNullLazyValue f179816f;

    public LazyWrappedType(StorageManager storageManager, Function0 computation) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(computation, "computation");
        this.f179814c = storageManager;
        this.f179815d = computation;
        this.f179816f = storageManager.mo157058e(computation);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    /* JADX INFO: renamed from: N0 */
    protected KotlinType mo157240N0() {
        return (KotlinType) this.f179816f.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    /* JADX INFO: renamed from: O0 */
    public boolean mo157241O0() {
        return this.f179816f.m157092j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public LazyWrappedType mo157098T0(final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new LazyWrappedType(this.f179814c, new Function0<KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.types.LazyWrappedType$refine$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke() {
                return kotlinTypeRefiner.mo157160a((KotlinTypeMarker) this.f179815d.invoke());
            }
        });
    }
}
