package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {

    /* JADX INFO: renamed from: b */
    private final NotNullLazyValue f179746b;

    /* JADX INFO: renamed from: c */
    private final boolean f179747c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    final class ModuleViewTypeConstructor implements TypeConstructor {

        /* JADX INFO: renamed from: a */
        private final KotlinTypeRefiner f179748a;

        /* JADX INFO: renamed from: b */
        private final Lazy f179749b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractTypeConstructor f179750c;

        public ModuleViewTypeConstructor(final AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f179750c = abstractTypeConstructor;
            this.f179748a = kotlinTypeRefiner;
            this.f179749b = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0<List<? extends KotlinType>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return KotlinTypeRefinerKt.m157506b(this.f179751g.f179748a, abstractTypeConstructor.mo152897i());
                }
            });
        }

        /* JADX INFO: renamed from: g */
        private final List m157147g() {
            return (List) this.f179749b.getValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: a */
        public TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f179750c.mo152895a(kotlinTypeRefiner);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: d */
        public ClassifierDescriptor mo152538d() {
            return this.f179750c.mo152538d();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo152539e() {
            return this.f179750c.mo152539e();
        }

        public boolean equals(Object obj) {
            return this.f179750c.equals(obj);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            List parameters = this.f179750c.getParameters();
            Intrinsics.m151743i(parameters, "this@AbstractTypeConstructor.parameters");
            return parameters;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List mo152897i() {
            return m157147g();
        }

        public int hashCode() {
            return this.f179750c.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: o */
        public KotlinBuiltIns mo152898o() {
            KotlinBuiltIns kotlinBuiltInsMo152898o = this.f179750c.mo152898o();
            Intrinsics.m151743i(kotlinBuiltInsMo152898o, "this@AbstractTypeConstructor.builtIns");
            return kotlinBuiltInsMo152898o;
        }

        public String toString() {
            return this.f179750c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    static final class Supertypes {

        /* JADX INFO: renamed from: a */
        private final Collection f179753a;

        /* JADX INFO: renamed from: b */
        private List f179754b;

        public Supertypes(Collection allSupertypes) {
            Intrinsics.m151744j(allSupertypes, "allSupertypes");
            this.f179753a = allSupertypes;
            this.f179754b = CollectionsKt.m151033e(ErrorUtils.f180078a.m157589l());
        }

        /* JADX INFO: renamed from: a */
        public final Collection m157149a() {
            return this.f179753a;
        }

        /* JADX INFO: renamed from: b */
        public final List m157150b() {
            return this.f179754b;
        }

        /* JADX INFO: renamed from: c */
        public final void m157151c(List list) {
            Intrinsics.m151744j(list, "<set-?>");
            this.f179754b = list;
        }
    }

    public AbstractTypeConstructor(StorageManager storageManager) {
        Intrinsics.m151744j(storageManager, "storageManager");
        this.f179746b = storageManager.mo157055b(new Function0<Supertypes>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbstractTypeConstructor.Supertypes invoke() {
                return new AbstractTypeConstructor.Supertypes(this.f179755g.mo152540l());
            }
        }, new Function1<Boolean, Supertypes>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$2
            /* JADX INFO: renamed from: b */
            public final AbstractTypeConstructor.Supertypes m157153b(boolean z2) {
                return new AbstractTypeConstructor.Supertypes(CollectionsKt.m151033e(ErrorUtils.f180078a.m157589l()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m157153b(((Boolean) obj).booleanValue());
            }
        }, new Function1<Supertypes, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m157154b(AbstractTypeConstructor.Supertypes supertypes) {
                Intrinsics.m151744j(supertypes, "supertypes");
                SupertypeLoopChecker supertypeLoopCheckerMo152541q = this.f179757g.mo152541q();
                AbstractTypeConstructor abstractTypeConstructor = this.f179757g;
                Collection collectionM157149a = supertypes.m157149a();
                final AbstractTypeConstructor abstractTypeConstructor2 = this.f179757g;
                Function1<TypeConstructor, Iterable<? extends KotlinType>> function1 = new Function1<TypeConstructor, Iterable<? extends KotlinType>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Iterable invoke(TypeConstructor it) {
                        Intrinsics.m151744j(it, "it");
                        return abstractTypeConstructor2.m157142k(it, false);
                    }
                };
                final AbstractTypeConstructor abstractTypeConstructor3 = this.f179757g;
                List listMo152821a = supertypeLoopCheckerMo152541q.mo152821a(abstractTypeConstructor, collectionM157149a, function1, new Function1<KotlinType, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m157158b(KotlinType it) {
                        Intrinsics.m151744j(it, "it");
                        abstractTypeConstructor3.mo152910u(it);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m157158b((KotlinType) obj);
                        return Unit.f175455a;
                    }
                });
                if (listMo152821a.isEmpty()) {
                    KotlinType kotlinTypeMo152908m = this.f179757g.mo152908m();
                    List listE = kotlinTypeMo152908m != null ? CollectionsKt.m151033e(kotlinTypeMo152908m) : null;
                    if (listE == null) {
                        listE = CollectionsKt.m151042n();
                    }
                    listMo152821a = listE;
                }
                if (this.f179757g.m157143p()) {
                    SupertypeLoopChecker supertypeLoopCheckerMo152541q2 = this.f179757g.mo152541q();
                    final AbstractTypeConstructor abstractTypeConstructor4 = this.f179757g;
                    Function1<TypeConstructor, Iterable<? extends KotlinType>> function2 = new Function1<TypeConstructor, Iterable<? extends KotlinType>>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Iterable invoke(TypeConstructor it) {
                            Intrinsics.m151744j(it, "it");
                            return abstractTypeConstructor4.m157142k(it, true);
                        }
                    };
                    final AbstractTypeConstructor abstractTypeConstructor5 = this.f179757g;
                    supertypeLoopCheckerMo152541q2.mo152821a(abstractTypeConstructor4, listMo152821a, function2, new Function1<KotlinType, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.3
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m157156b(KotlinType it) {
                            Intrinsics.m151744j(it, "it");
                            abstractTypeConstructor5.m157145t(it);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m157156b((KotlinType) obj);
                            return Unit.f175455a;
                        }
                    });
                }
                AbstractTypeConstructor abstractTypeConstructor6 = this.f179757g;
                List listO1 = listMo152821a instanceof List ? (List) listMo152821a : null;
                if (listO1 == null) {
                    listO1 = CollectionsKt.m151137o1(listMo152821a);
                }
                supertypes.m157151c(abstractTypeConstructor6.mo152909s(listO1));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m157154b((AbstractTypeConstructor.Supertypes) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final Collection m157142k(TypeConstructor typeConstructor, boolean z2) {
        List listT0;
        AbstractTypeConstructor abstractTypeConstructor = typeConstructor instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) typeConstructor : null;
        if (abstractTypeConstructor != null && (listT0 = CollectionsKt.m151106T0(((Supertypes) abstractTypeConstructor.f179746b.invoke()).m157149a(), abstractTypeConstructor.mo157105n(z2))) != null) {
            return listT0;
        }
        Collection supertypes = typeConstructor.mo152897i();
        Intrinsics.m151743i(supertypes, "supertypes");
        return supertypes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: a */
    public TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new ModuleViewTypeConstructor(this, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: l */
    protected abstract Collection mo152540l();

    /* JADX INFO: renamed from: m */
    protected KotlinType mo152908m() {
        return null;
    }

    /* JADX INFO: renamed from: n */
    protected Collection mo157105n(boolean z2) {
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: p */
    protected boolean m157143p() {
        return this.f179747c;
    }

    /* JADX INFO: renamed from: q */
    protected abstract SupertypeLoopChecker mo152541q();

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List mo152897i() {
        return ((Supertypes) this.f179746b.invoke()).m157150b();
    }

    /* JADX INFO: renamed from: s */
    protected List mo152909s(List supertypes) {
        Intrinsics.m151744j(supertypes, "supertypes");
        return supertypes;
    }

    /* JADX INFO: renamed from: t */
    protected void m157145t(KotlinType type) {
        Intrinsics.m151744j(type, "type");
    }

    /* JADX INFO: renamed from: u */
    protected void mo152910u(KotlinType type) {
        Intrinsics.m151744j(type, "type");
    }
}
