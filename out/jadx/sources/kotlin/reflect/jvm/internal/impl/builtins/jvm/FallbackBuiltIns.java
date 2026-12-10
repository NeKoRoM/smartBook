package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: classes8.dex */
final class FallbackBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final Companion f176640h = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final KotlinBuiltIns f176641i = new FallbackBuiltIns();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KotlinBuiltIns m152566a() {
            return FallbackBuiltIns.f176641i;
        }
    }

    private FallbackBuiltIns() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        m152440f(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PlatformDependentDeclarationFilter.All mo152430M() {
        return PlatformDependentDeclarationFilter.All.f176924a;
    }
}
