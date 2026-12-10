package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class JvmBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: k */
    static final /* synthetic */ KProperty[] f176674k = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: h */
    private final Kind f176675h;

    /* JADX INFO: renamed from: i */
    private Function0 f176676i;

    /* JADX INFO: renamed from: j */
    private final NotNullLazyValue f176677j;

    /* JADX INFO: loaded from: classes2.dex */
    public enum Kind {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Settings {

        /* JADX INFO: renamed from: a */
        private final ModuleDescriptor f176682a;

        /* JADX INFO: renamed from: b */
        private final boolean f176683b;

        public Settings(ModuleDescriptor ownerModuleDescriptor, boolean z2) {
            Intrinsics.m151744j(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f176682a = ownerModuleDescriptor;
            this.f176683b = z2;
        }

        /* JADX INFO: renamed from: a */
        public final ModuleDescriptor m152610a() {
            return this.f176682a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m152611b() {
            return this.f176683b;
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176684a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f176684a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(final StorageManager storageManager, Kind kind) {
        super(storageManager);
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(kind, "kind");
        this.f176675h = kind;
        this.f176677j = storageManager.mo157058e(new Function0<JvmBuiltInsCustomizer>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$customizer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JvmBuiltInsCustomizer invoke() {
                ModuleDescriptorImpl builtInsModule = this.f176685g.m152450r();
                Intrinsics.m151743i(builtInsModule, "builtInsModule");
                StorageManager storageManager2 = storageManager;
                final JvmBuiltIns jvmBuiltIns = this.f176685g;
                return new JvmBuiltInsCustomizer(builtInsModule, storageManager2, new Function0<JvmBuiltIns.Settings>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$customizer$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final JvmBuiltIns.Settings invoke() {
                        Function0 function0 = jvmBuiltIns.f176676i;
                        if (function0 == null) {
                            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                        }
                        JvmBuiltIns.Settings settings = (JvmBuiltIns.Settings) function0.invoke();
                        jvmBuiltIns.f176676i = null;
                        return settings;
                    }
                });
            }
        });
        int i3 = WhenMappings.f176684a[kind.ordinal()];
        if (i3 == 2) {
            m152440f(false);
        } else {
            if (i3 != 3) {
                return;
            }
            m152440f(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public List mo152454v() {
        Iterable iterableMo152454v = super.mo152454v();
        Intrinsics.m151743i(iterableMo152454v, "super.getClassDescriptorFactories()");
        StorageManager storageManager = m152434U();
        Intrinsics.m151743i(storageManager, "storageManager");
        ModuleDescriptorImpl builtInsModule = m152450r();
        Intrinsics.m151743i(builtInsModule, "builtInsModule");
        return CollectionsKt.m151105S0(iterableMo152454v, new JvmBuiltInClassDescriptorFactory(storageManager, builtInsModule, null, 4, null));
    }

    /* JADX INFO: renamed from: I0 */
    public final JvmBuiltInsCustomizer m152606I0() {
        return (JvmBuiltInsCustomizer) StorageKt.m157096a(this.f176677j, this, f176674k[0]);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m152607J0(final ModuleDescriptor moduleDescriptor, final boolean z2) {
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        m152608K0(new Function0<Settings>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$initialize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JvmBuiltIns.Settings invoke() {
                return new JvmBuiltIns.Settings(moduleDescriptor, z2);
            }
        });
    }

    /* JADX INFO: renamed from: K0 */
    public final void m152608K0(Function0 computation) {
        Intrinsics.m151744j(computation, "computation");
        this.f176676i = computation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: M */
    protected PlatformDependentDeclarationFilter mo152430M() {
        return m152606I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    /* JADX INFO: renamed from: g */
    protected AdditionalClassPartsProvider mo152441g() {
        return m152606I0();
    }
}
