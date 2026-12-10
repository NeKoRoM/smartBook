package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes2.dex */
public final class ScopesHolderForClass<T extends MemberScope> {

    /* JADX INFO: renamed from: a */
    private final ClassDescriptor f176793a;

    /* JADX INFO: renamed from: b */
    private final Function1 f176794b;

    /* JADX INFO: renamed from: c */
    private final KotlinTypeRefiner f176795c;

    /* JADX INFO: renamed from: d */
    private final NotNullLazyValue f176796d;

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty[] f176792f = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: e */
    public static final Companion f176791e = new Companion(null);

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ScopesHolderForClass m152816a(ClassDescriptor classDescriptor, StorageManager storageManager, KotlinTypeRefiner kotlinTypeRefinerForOwnerModule, Function1 scopeFactory) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            Intrinsics.m151744j(storageManager, "storageManager");
            Intrinsics.m151744j(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            Intrinsics.m151744j(scopeFactory, "scopeFactory");
            return new ScopesHolderForClass(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }
    }

    private ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f176793a = classDescriptor;
        this.f176794b = function1;
        this.f176795c = kotlinTypeRefiner;
        this.f176796d = storageManager.mo157058e(new Function0<T>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$scopeForOwnerModule$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MemberScope invoke() {
                return (MemberScope) this.f176799g.f176794b.invoke(this.f176799g.f176795c);
            }
        });
    }

    public /* synthetic */ ScopesHolderForClass(ClassDescriptor classDescriptor, StorageManager storageManager, Function1 function1, KotlinTypeRefiner kotlinTypeRefiner, DefaultConstructorMarker defaultConstructorMarker) {
        this(classDescriptor, storageManager, function1, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: d */
    private final MemberScope m152814d() {
        return (MemberScope) StorageKt.m157096a(this.f176796d, this, f176792f[0]);
    }

    /* JADX INFO: renamed from: c */
    public final MemberScope m152815c(final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.mo157499d(DescriptorUtilsKt.m156627p(this.f176793a))) {
            return m152814d();
        }
        TypeConstructor typeConstructorMo152527m = this.f176793a.mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "classDescriptor.typeConstructor");
        return !kotlinTypeRefiner.mo157500e(typeConstructorMo152527m) ? m152814d() : kotlinTypeRefiner.mo157498c(this.f176793a, new Function0<T>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass$getScope$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MemberScope invoke() {
                return (MemberScope) this.f176797g.f176794b.invoke(kotlinTypeRefiner);
            }
        });
    }
}
