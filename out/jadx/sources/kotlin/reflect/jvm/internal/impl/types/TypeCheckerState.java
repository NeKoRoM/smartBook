package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class TypeCheckerState {

    /* JADX INFO: renamed from: a */
    private final boolean f179846a;

    /* JADX INFO: renamed from: b */
    private final boolean f179847b;

    /* JADX INFO: renamed from: c */
    private final boolean f179848c;

    /* JADX INFO: renamed from: d */
    private final TypeSystemContext f179849d;

    /* JADX INFO: renamed from: e */
    private final AbstractTypePreparator f179850e;

    /* JADX INFO: renamed from: f */
    private final AbstractTypeRefiner f179851f;

    /* JADX INFO: renamed from: g */
    private int f179852g;

    /* JADX INFO: renamed from: h */
    private boolean f179853h;

    /* JADX INFO: renamed from: i */
    private ArrayDeque f179854i;

    /* JADX INFO: renamed from: j */
    private Set f179855j;

    /* JADX INFO: loaded from: classes.dex */
    public interface ForkPointContext {

        /* JADX INFO: loaded from: classes10.dex */
        public static final class Default implements ForkPointContext {

            /* JADX INFO: renamed from: a */
            private boolean f179856a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.ForkPointContext
            /* JADX INFO: renamed from: a */
            public void mo157327a(Function0 block) {
                Intrinsics.m151744j(block, "block");
                if (this.f179856a) {
                    return;
                }
                this.f179856a = ((Boolean) block.invoke()).booleanValue();
            }

            /* JADX INFO: renamed from: b */
            public final boolean m157328b() {
                return this.f179856a;
            }
        }

        /* JADX INFO: renamed from: a */
        void mo157327a(Function0 function0);
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class SupertypesPolicy {

        /* JADX INFO: loaded from: classes14.dex */
        public static abstract class DoCustomTransform extends SupertypesPolicy {
            public DoCustomTransform() {
                super(null);
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @SourceDebugExtension
        public static final class LowerIfFlexible extends SupertypesPolicy {

            /* JADX INFO: renamed from: a */
            public static final LowerIfFlexible f179861a = new LowerIfFlexible();

            private LowerIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            /* JADX INFO: renamed from: a */
            public SimpleTypeMarker mo157330a(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.m151744j(state, "state");
                Intrinsics.m151744j(type, "type");
                return state.m157319j().mo156466N(type);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        public static final class None extends SupertypesPolicy {

            /* JADX INFO: renamed from: a */
            public static final None f179862a = new None();

            private None() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ SimpleTypeMarker mo157330a(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker) {
                return (SimpleTypeMarker) m157331b(typeCheckerState, kotlinTypeMarker);
            }

            /* JADX INFO: renamed from: b */
            public Void m157331b(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.m151744j(state, "state");
                Intrinsics.m151744j(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        @SourceDebugExtension
        public static final class UpperIfFlexible extends SupertypesPolicy {

            /* JADX INFO: renamed from: a */
            public static final UpperIfFlexible f179863a = new UpperIfFlexible();

            private UpperIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            /* JADX INFO: renamed from: a */
            public SimpleTypeMarker mo157330a(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.m151744j(state, "state");
                Intrinsics.m151744j(type, "type");
                return state.m157319j().mo156507o(type);
            }
        }

        private SupertypesPolicy() {
        }

        public /* synthetic */ SupertypesPolicy(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract SimpleTypeMarker mo157330a(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker);
    }

    public TypeCheckerState(boolean z2, boolean z3, boolean z4, TypeSystemContext typeSystemContext, AbstractTypePreparator kotlinTypePreparator, AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(typeSystemContext, "typeSystemContext");
        Intrinsics.m151744j(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f179846a = z2;
        this.f179847b = z3;
        this.f179848c = z4;
        this.f179849d = typeSystemContext;
        this.f179850e = kotlinTypePreparator;
        this.f179851f = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Boolean m157313d(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return typeCheckerState.m157314c(kotlinTypeMarker, kotlinTypeMarker2, z2);
    }

    /* JADX INFO: renamed from: c */
    public Boolean m157314c(KotlinTypeMarker subType, KotlinTypeMarker superType, boolean z2) {
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m157315e() {
        ArrayDeque arrayDeque = this.f179854i;
        Intrinsics.m151741g(arrayDeque);
        arrayDeque.clear();
        Set set = this.f179855j;
        Intrinsics.m151741g(set);
        set.clear();
        this.f179853h = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo156531f(KotlinTypeMarker subType, KotlinTypeMarker superType) {
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public LowerCapturedTypePolicy m157316g(SimpleTypeMarker subType, CapturedTypeMarker superType) {
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }

    /* JADX INFO: renamed from: h */
    public final ArrayDeque m157317h() {
        return this.f179854i;
    }

    /* JADX INFO: renamed from: i */
    public final Set m157318i() {
        return this.f179855j;
    }

    /* JADX INFO: renamed from: j */
    public final TypeSystemContext m157319j() {
        return this.f179849d;
    }

    /* JADX INFO: renamed from: k */
    public final void m157320k() {
        this.f179853h = true;
        if (this.f179854i == null) {
            this.f179854i = new ArrayDeque(4);
        }
        if (this.f179855j == null) {
            this.f179855j = SmartSet.f180234d.m157734a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m157321l(KotlinTypeMarker type) {
        Intrinsics.m151744j(type, "type");
        return this.f179848c && this.f179849d.mo156496i0(type);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m157322m() {
        return this.f179846a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m157323n() {
        return this.f179847b;
    }

    /* JADX INFO: renamed from: o */
    public final KotlinTypeMarker m157324o(KotlinTypeMarker type) {
        Intrinsics.m151744j(type, "type");
        return this.f179850e.mo157159a(type);
    }

    /* JADX INFO: renamed from: p */
    public final KotlinTypeMarker m157325p(KotlinTypeMarker type) {
        Intrinsics.m151744j(type, "type");
        return this.f179851f.mo157160a(type);
    }

    /* JADX INFO: renamed from: q */
    public boolean m157326q(Function1 block) {
        Intrinsics.m151744j(block, "block");
        ForkPointContext.Default r2 = new ForkPointContext.Default();
        block.invoke(r2);
        return r2.m157328b();
    }
}
