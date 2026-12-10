package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes4.dex */
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f177627q = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* JADX INFO: renamed from: i */
    private final JavaPackage f177628i;

    /* JADX INFO: renamed from: j */
    private final LazyJavaResolverContext f177629j;

    /* JADX INFO: renamed from: k */
    private final JvmMetadataVersion f177630k;

    /* JADX INFO: renamed from: l */
    private final NotNullLazyValue f177631l;

    /* JADX INFO: renamed from: m */
    private final JvmPackageScope f177632m;

    /* JADX INFO: renamed from: n */
    private final NotNullLazyValue f177633n;

    /* JADX INFO: renamed from: o */
    private final Annotations f177634o;

    /* JADX INFO: renamed from: p */
    private final NotNullLazyValue f177635p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(LazyJavaResolverContext outerContext, JavaPackage jPackage) {
        super(outerContext.m153625d(), jPackage.mo153298d());
        Intrinsics.m151744j(outerContext, "outerContext");
        Intrinsics.m151744j(jPackage, "jPackage");
        this.f177628i = jPackage;
        LazyJavaResolverContext lazyJavaResolverContextM153578d = ContextKt.m153578d(outerContext, this, null, 0, 6, null);
        this.f177629j = lazyJavaResolverContextM153578d;
        this.f177630k = DeserializationHelpersKt.m157712a(outerContext.m153622a().m153587b().m154134d().m156790g());
        this.f177631l = lazyJavaResolverContextM153578d.m153626e().mo157058e(new Function0<Map<String, ? extends KotlinJvmBinaryClass>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$binaryClasses$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                PackagePartProvider packagePartProviderM153600o = this.f177636g.f177629j.m153622a().m153600o();
                String strM155631b = this.f177636g.mo152790d().m155631b();
                Intrinsics.m151743i(strM155631b, "fqName.asString()");
                List<String> listMo154205a = packagePartProviderM153600o.mo154205a(strM155631b);
                LazyJavaPackageFragment lazyJavaPackageFragment = this.f177636g;
                ArrayList arrayList = new ArrayList();
                for (String str : listMo154205a) {
                    ClassId classIdM155619m = ClassId.m155619m(JvmClassName.m156658d(str).m156659e());
                    Intrinsics.m151743i(classIdM155619m, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    KotlinJvmBinaryClass kotlinJvmBinaryClassM154189b = KotlinClassFinderKt.m154189b(lazyJavaPackageFragment.f177629j.m153622a().m153595j(), classIdM155619m, lazyJavaPackageFragment.f177630k);
                    Pair pairM150704a = kotlinJvmBinaryClassM154189b != null ? TuplesKt.m150704a(str, kotlinJvmBinaryClassM154189b) : null;
                    if (pairM150704a != null) {
                        arrayList.add(pairM150704a);
                    }
                }
                return MapsKt.m151221z(arrayList);
            }
        });
        this.f177632m = new JvmPackageScope(lazyJavaResolverContextM153578d, jPackage, this);
        this.f177633n = lazyJavaResolverContextM153578d.m153626e().mo157054a(new Function0<List<? extends FqName>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$subPackages$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                Collection collectionMo153299q = this.f177639g.f177628i.mo153299q();
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo153299q, 10));
                Iterator it = collectionMo153299q.iterator();
                while (it.hasNext()) {
                    arrayList.add(((JavaPackage) it.next()).mo153298d());
                }
                return arrayList;
            }
        }, CollectionsKt.m151042n());
        this.f177634o = lazyJavaResolverContextM153578d.m153622a().m153594i().m153427b() ? Annotations.f176841A8.m152862b() : LazyJavaAnnotationsKt.m153617a(lazyJavaResolverContextM153578d, jPackage);
        this.f177635p = lazyJavaResolverContextM153578d.m153626e().mo157058e(new Function0<HashMap<JvmClassName, JvmClassName>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment$partToFacade$2

            /* JADX INFO: loaded from: classes5.dex */
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f177638a;

                static {
                    int[] iArr = new int[KotlinClassHeader.Kind.values().length];
                    try {
                        iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f177638a = iArr;
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HashMap invoke() {
                HashMap map = new HashMap();
                for (Map.Entry entry : this.f177637g.m153762J0().entrySet()) {
                    String str = (String) entry.getKey();
                    KotlinJvmBinaryClass kotlinJvmBinaryClass = (KotlinJvmBinaryClass) entry.getValue();
                    JvmClassName jvmClassNameM156658d = JvmClassName.m156658d(str);
                    Intrinsics.m151743i(jvmClassNameM156658d, "byInternalName(partInternalName)");
                    KotlinClassHeader kotlinClassHeaderMo153170b = kotlinJvmBinaryClass.mo153170b();
                    int i3 = WhenMappings.f177638a[kotlinClassHeaderMo153170b.m154237c().ordinal()];
                    if (i3 == 1) {
                        String strM154239e = kotlinClassHeaderMo153170b.m154239e();
                        if (strM154239e != null) {
                            JvmClassName jvmClassNameM156658d2 = JvmClassName.m156658d(strM154239e);
                            Intrinsics.m151743i(jvmClassNameM156658d2, "byInternalName(header.mu…: continue@kotlinClasses)");
                            map.put(jvmClassNameM156658d, jvmClassNameM156658d2);
                        }
                    } else if (i3 == 2) {
                        map.put(jvmClassNameM156658d, jvmClassNameM156658d);
                    }
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: I0 */
    public final ClassDescriptor m153761I0(JavaClass jClass) {
        Intrinsics.m151744j(jClass, "jClass");
        return this.f177632m.m153652j().m153772P(jClass);
    }

    /* JADX INFO: renamed from: J0 */
    public final Map m153762J0() {
        return (Map) StorageKt.m157096a(this.f177631l, this, f177627q[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope mo152642q() {
        return this.f177632m;
    }

    /* JADX INFO: renamed from: L0 */
    public final List m153764L0() {
        return (List) this.f177633n.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f177634o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        return "Lazy Java package fragment: " + mo152790d() + " of module " + this.f177629j.m153622a().m153598m();
    }
}
