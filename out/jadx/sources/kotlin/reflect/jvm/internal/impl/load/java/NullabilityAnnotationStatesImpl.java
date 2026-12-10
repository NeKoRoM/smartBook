package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: b */
    private final Map f177405b;

    /* JADX INFO: renamed from: c */
    private final LockBasedStorageManager f177406c;

    /* JADX INFO: renamed from: d */
    private final MemoizedFunctionToNullable f177407d;

    public NullabilityAnnotationStatesImpl(Map states) {
        Intrinsics.m151744j(states, "states");
        this.f177405b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f177406c = lockBasedStorageManager;
        MemoizedFunctionToNullable memoizedFunctionToNullableMo157056c = lockBasedStorageManager.mo157056c(new Function1<FqName, T>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStatesImpl$cache$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(FqName it) {
                Intrinsics.m151743i(it, "it");
                return FqNamesUtilKt.m155654a(it, this.f177408g.m153463b());
            }
        });
        Intrinsics.m151743i(memoizedFunctionToNullableMo157056c, "storageManager.createMem…cificFqname(states)\n    }");
        this.f177407d = memoizedFunctionToNullableMo157056c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStates
    /* JADX INFO: renamed from: a */
    public Object mo153461a(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return this.f177407d.invoke(fqName);
    }

    /* JADX INFO: renamed from: b */
    public final Map m153463b() {
        return this.f177405b;
    }
}
