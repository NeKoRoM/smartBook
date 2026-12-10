package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.ConfigOverride;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes9.dex */
public class POJOPropertyBuilder extends BeanPropertyDefinition implements Comparable<POJOPropertyBuilder> {

    /* JADX INFO: renamed from: o */
    private static final AnnotationIntrospector.ReferenceProperty f70950o = AnnotationIntrospector.ReferenceProperty.m62934e("");

    /* JADX INFO: renamed from: c */
    protected final boolean f70951c;

    /* JADX INFO: renamed from: d */
    protected final MapperConfig f70952d;

    /* JADX INFO: renamed from: f */
    protected final AnnotationIntrospector f70953f;

    /* JADX INFO: renamed from: g */
    protected final PropertyName f70954g;

    /* JADX INFO: renamed from: h */
    protected final PropertyName f70955h;

    /* JADX INFO: renamed from: i */
    protected Linked f70956i;

    /* JADX INFO: renamed from: j */
    protected Linked f70957j;

    /* JADX INFO: renamed from: k */
    protected Linked f70958k;

    /* JADX INFO: renamed from: l */
    protected Linked f70959l;

    /* JADX INFO: renamed from: m */
    protected transient PropertyMetadata f70960m;

    /* JADX INFO: renamed from: n */
    protected transient AnnotationIntrospector.ReferenceProperty f70961n;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$6 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C95046 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70967a;

        static {
            int[] iArr = new int[JsonProperty.Access.values().length];
            f70967a = iArr;
            try {
                iArr[JsonProperty.Access.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70967a[JsonProperty.Access.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70967a[JsonProperty.Access.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70967a[JsonProperty.Access.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static final class Linked<T> {

        /* JADX INFO: renamed from: a */
        public final Object f70968a;

        /* JADX INFO: renamed from: b */
        public final Linked f70969b;

        /* JADX INFO: renamed from: c */
        public final PropertyName f70970c;

        /* JADX INFO: renamed from: d */
        public final boolean f70971d;

        /* JADX INFO: renamed from: e */
        public final boolean f70972e;

        /* JADX INFO: renamed from: f */
        public final boolean f70973f;

        public Linked(Object obj, Linked linked, PropertyName propertyName, boolean z2, boolean z3, boolean z4) {
            this.f70968a = obj;
            this.f70969b = linked;
            PropertyName propertyName2 = (propertyName == null || propertyName.m63336i()) ? null : propertyName;
            this.f70970c = propertyName2;
            if (z2) {
                if (propertyName2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (!propertyName.m63333e()) {
                    z2 = false;
                }
            }
            this.f70971d = z2;
            this.f70972e = z3;
            this.f70973f = z4;
        }

        /* JADX INFO: renamed from: a */
        protected Linked m64712a(Linked linked) {
            Linked linked2 = this.f70969b;
            return linked2 == null ? m64714c(linked) : m64714c(linked2.m64712a(linked));
        }

        /* JADX INFO: renamed from: b */
        public Linked m64713b() {
            Linked linked = this.f70969b;
            if (linked == null) {
                return this;
            }
            Linked linkedM64713b = linked.m64713b();
            if (this.f70970c != null) {
                return linkedM64713b.f70970c == null ? m64714c(null) : m64714c(linkedM64713b);
            }
            if (linkedM64713b.f70970c != null) {
                return linkedM64713b;
            }
            boolean z2 = this.f70972e;
            if (z2 == linkedM64713b.f70972e) {
                return m64714c(linkedM64713b);
            }
            return z2 ? m64714c(null) : linkedM64713b;
        }

        /* JADX INFO: renamed from: c */
        public Linked m64714c(Linked linked) {
            return linked == this.f70969b ? this : new Linked(this.f70968a, linked, this.f70970c, this.f70971d, this.f70972e, this.f70973f);
        }

        /* JADX INFO: renamed from: d */
        public Linked m64715d(Object obj) {
            return obj == this.f70968a ? this : new Linked(obj, this.f70969b, this.f70970c, this.f70971d, this.f70972e, this.f70973f);
        }

        /* JADX INFO: renamed from: e */
        public Linked m64716e() {
            Linked linkedM64716e;
            if (!this.f70973f) {
                Linked linked = this.f70969b;
                return (linked == null || (linkedM64716e = linked.m64716e()) == this.f70969b) ? this : m64714c(linkedM64716e);
            }
            Linked linked2 = this.f70969b;
            if (linked2 == null) {
                return null;
            }
            return linked2.m64716e();
        }

        /* JADX INFO: renamed from: f */
        public Linked m64717f() {
            return this.f70969b == null ? this : new Linked(this.f70968a, null, this.f70970c, this.f70971d, this.f70972e, this.f70973f);
        }

        /* JADX INFO: renamed from: g */
        public Linked m64718g() {
            Linked linked = this.f70969b;
            Linked linkedM64718g = linked == null ? null : linked.m64718g();
            return this.f70972e ? m64714c(linkedM64718g) : linkedM64718g;
        }

        public String toString() {
            String str = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", this.f70968a.toString(), Boolean.valueOf(this.f70972e), Boolean.valueOf(this.f70973f), Boolean.valueOf(this.f70971d));
            if (this.f70969b == null) {
                return str;
            }
            return str + ", " + this.f70969b.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static class MemberIterator<T extends AnnotatedMember> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private Linked f70974b;

        public MemberIterator(Linked linked) {
            this.f70974b = linked;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnnotatedMember next() {
            Linked linked = this.f70974b;
            if (linked == null) {
                throw new NoSuchElementException();
            }
            AnnotatedMember annotatedMember = (AnnotatedMember) linked.f70968a;
            this.f70974b = linked.f70969b;
            return annotatedMember;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f70974b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private interface WithMember<T> {
        /* JADX INFO: renamed from: a */
        Object mo64706a(AnnotatedMember annotatedMember);
    }

    public POJOPropertyBuilder(MapperConfig mapperConfig, AnnotationIntrospector annotationIntrospector, boolean z2, PropertyName propertyName) {
        this(mapperConfig, annotationIntrospector, z2, propertyName, propertyName);
    }

    protected POJOPropertyBuilder(MapperConfig mapperConfig, AnnotationIntrospector annotationIntrospector, boolean z2, PropertyName propertyName, PropertyName propertyName2) {
        this.f70952d = mapperConfig;
        this.f70953f = annotationIntrospector;
        this.f70955h = propertyName;
        this.f70954g = propertyName2;
        this.f70951c = z2;
    }

    protected POJOPropertyBuilder(POJOPropertyBuilder pOJOPropertyBuilder, PropertyName propertyName) {
        this.f70952d = pOJOPropertyBuilder.f70952d;
        this.f70953f = pOJOPropertyBuilder.f70953f;
        this.f70955h = pOJOPropertyBuilder.f70955h;
        this.f70954g = propertyName;
        this.f70956i = pOJOPropertyBuilder.f70956i;
        this.f70957j = pOJOPropertyBuilder.f70957j;
        this.f70958k = pOJOPropertyBuilder.f70958k;
        this.f70959l = pOJOPropertyBuilder.f70959l;
        this.f70951c = pOJOPropertyBuilder.f70951c;
    }

    /* JADX INFO: renamed from: B0 */
    private static Linked m64661B0(Linked linked, Linked linked2) {
        if (linked == null) {
            return linked2;
        }
        return linked2 == null ? linked : linked.m64712a(linked2);
    }

    /* JADX INFO: renamed from: H */
    private boolean m64662H(Linked linked) {
        while (linked != null) {
            if (linked.f70970c != null && linked.f70971d) {
                return true;
            }
            linked = linked.f70969b;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    private boolean m64663I(Linked linked) {
        while (linked != null) {
            PropertyName propertyName = linked.f70970c;
            if (propertyName != null && propertyName.m63333e()) {
                return true;
            }
            linked = linked.f70969b;
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    private boolean m64664L(Linked linked) {
        while (linked != null) {
            if (linked.f70973f) {
                return true;
            }
            linked = linked.f70969b;
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    private boolean m64665M(Linked linked) {
        while (linked != null) {
            if (linked.f70972e) {
                return true;
            }
            linked = linked.f70969b;
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    private Linked m64666N(Linked linked, AnnotationMap annotationMap) {
        AnnotatedMember annotatedMember = (AnnotatedMember) ((AnnotatedMember) linked.f70968a).mo64454q(annotationMap);
        Linked linked2 = linked.f70969b;
        if (linked2 != null) {
            linked = linked.m64714c(m64666N(linked2, annotationMap));
        }
        return linked.m64715d(annotatedMember);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0023: INVOKE (r11v0 ?? I:java.util.Map), (r7v0 ?? I:java.lang.Object), (r8v0 ?? I:java.lang.Object) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* JADX INFO: renamed from: O */
    private void m64667O(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x0023: INVOKE (r11v0 ?? I:java.util.Map), (r7v0 ?? I:java.lang.Object), (r8v0 ?? I:java.lang.Object) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    /* JADX INFO: renamed from: P */
    private Set m64668P(Linked linked, Set set) {
        while (linked != null) {
            if (linked.f70971d && linked.f70970c != null) {
                if (set == null) {
                    set = new HashSet();
                }
                set.add(linked.f70970c);
            }
            linked = linked.f70969b;
        }
        return set;
    }

    /* JADX INFO: renamed from: R */
    private AnnotationMap m64669R(Linked linked) {
        AnnotationMap annotationMapM64484j = ((AnnotatedMember) linked.f70968a).m64484j();
        Linked linked2 = linked.f70969b;
        return linked2 != null ? AnnotationMap.m64517f(annotationMapM64484j, m64669R(linked2)) : annotationMapM64484j;
    }

    /* JADX INFO: renamed from: U */
    private AnnotationMap m64670U(int i3, Linked... linkedArr) {
        AnnotationMap annotationMapM64669R = m64669R(linkedArr[i3]);
        do {
            i3++;
            if (i3 >= linkedArr.length) {
                return annotationMapM64669R;
            }
        } while (linkedArr[i3] == null);
        return AnnotationMap.m64517f(annotationMapM64669R, m64670U(i3, linkedArr));
    }

    /* JADX INFO: renamed from: X */
    private Linked m64671X(Linked linked) {
        return linked == null ? linked : linked.m64716e();
    }

    /* JADX INFO: renamed from: Z */
    private Linked m64672Z(Linked linked) {
        return linked == null ? linked : linked.m64718g();
    }

    /* JADX INFO: renamed from: e0 */
    private Linked m64673e0(Linked linked) {
        return linked == null ? linked : linked.m64713b();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: A */
    public boolean mo64549A() {
        return this.f70957j != null;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m64674A0() {
        return this.f70958k != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: B */
    public boolean mo64550B() {
        return this.f70956i != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: C */
    public boolean mo64551C(PropertyName propertyName) {
        return this.f70954g.equals(propertyName);
    }

    /* JADX INFO: renamed from: C0 */
    public void m64675C0(boolean z2) {
        if (z2) {
            Linked linked = this.f70958k;
            if (linked != null) {
                this.f70958k = m64666N(this.f70958k, m64670U(0, linked, this.f70956i, this.f70957j, this.f70959l));
                return;
            }
            Linked linked2 = this.f70956i;
            if (linked2 != null) {
                this.f70956i = m64666N(this.f70956i, m64670U(0, linked2, this.f70957j, this.f70959l));
                return;
            }
            return;
        }
        Linked linked3 = this.f70957j;
        if (linked3 != null) {
            this.f70957j = m64666N(this.f70957j, m64670U(0, linked3, this.f70959l, this.f70956i, this.f70958k));
            return;
        }
        Linked linked4 = this.f70959l;
        if (linked4 != null) {
            this.f70959l = m64666N(this.f70959l, m64670U(0, linked4, this.f70956i, this.f70958k));
            return;
        }
        Linked linked5 = this.f70956i;
        if (linked5 != null) {
            this.f70956i = m64666N(this.f70956i, m64670U(0, linked5, this.f70958k));
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: D */
    public boolean mo64552D() {
        return this.f70959l != null;
    }

    /* JADX INFO: renamed from: D0 */
    public void m64676D0() {
        this.f70957j = null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: E */
    public boolean mo64553E() {
        return m64663I(this.f70956i) || m64663I(this.f70958k) || m64663I(this.f70959l) || m64662H(this.f70957j);
    }

    /* JADX INFO: renamed from: E0 */
    public void m64677E0() {
        this.f70956i = m64671X(this.f70956i);
        this.f70958k = m64671X(this.f70958k);
        this.f70959l = m64671X(this.f70959l);
        this.f70957j = m64671X(this.f70957j);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: F */
    public boolean mo64554F() {
        return m64662H(this.f70956i) || m64662H(this.f70958k) || m64662H(this.f70959l) || m64662H(this.f70957j);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: G */
    public boolean mo64555G() {
        Boolean bool = (Boolean) m64699t0(new WithMember<Boolean>() { // from class: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.3
            @Override // com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.WithMember
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean mo64706a(AnnotatedMember annotatedMember) {
                return POJOPropertyBuilder.this.f70953f.mo62925v0(annotatedMember);
            }
        });
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: G0 */
    public JsonProperty.Access m64678G0(boolean z2, POJOPropertiesCollector pOJOPropertiesCollector) {
        JsonProperty.Access accessM64697q0 = m64697q0();
        if (accessM64697q0 == null) {
            accessM64697q0 = JsonProperty.Access.AUTO;
        }
        int i3 = C95046.f70967a[accessM64697q0.ordinal()];
        if (i3 == 1) {
            if (pOJOPropertiesCollector != null) {
                pOJOPropertiesCollector.m64646j(getName());
                Iterator it = m64698r0().iterator();
                while (it.hasNext()) {
                    pOJOPropertiesCollector.m64646j(((PropertyName) it.next()).m63331c());
                }
            }
            this.f70959l = null;
            this.f70957j = null;
            if (!this.f70951c) {
                this.f70956i = null;
            }
        } else if (i3 != 2) {
            if (i3 != 3) {
                this.f70958k = m64672Z(this.f70958k);
                this.f70957j = m64672Z(this.f70957j);
                if (!z2 || this.f70958k == null) {
                    this.f70956i = m64672Z(this.f70956i);
                    this.f70959l = m64672Z(this.f70959l);
                }
            } else {
                this.f70958k = null;
                if (this.f70951c) {
                    this.f70956i = null;
                }
            }
        }
        return accessM64697q0;
    }

    /* JADX INFO: renamed from: H0 */
    public void m64679H0() {
        this.f70956i = m64673e0(this.f70956i);
        this.f70958k = m64673e0(this.f70958k);
        this.f70959l = m64673e0(this.f70959l);
        this.f70957j = m64673e0(this.f70957j);
    }

    /* JADX INFO: renamed from: I0 */
    public POJOPropertyBuilder m64680I0(PropertyName propertyName) {
        return new POJOPropertyBuilder(this, propertyName);
    }

    /* JADX INFO: renamed from: J0 */
    public POJOPropertyBuilder m64681J0(String str) {
        PropertyName propertyNameM63338k = this.f70954g.m63338k(str);
        return propertyNameM63338k == this.f70954g ? this : new POJOPropertyBuilder(this, propertyNameM63338k);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035 A[PHI: r1 r7
      0x0035: PHI (r1v3 boolean) = (r1v0 boolean), (r1v6 boolean) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r7v5 com.fasterxml.jackson.databind.PropertyMetadata) = (r7v0 com.fasterxml.jackson.databind.PropertyMetadata), (r7v9 com.fasterxml.jackson.databind.PropertyMetadata) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: S */
    protected PropertyMetadata m64682S(PropertyMetadata propertyMetadata, AnnotatedMember annotatedMember) {
        Nulls nullsM61819f;
        Boolean boolM63444g;
        Boolean boolMo62929y;
        AnnotatedMember annotatedMemberM64564m = m64564m();
        boolean z2 = true;
        Nulls nullsM61820g = null;
        if (annotatedMember != null) {
            AnnotationIntrospector annotationIntrospector = this.f70953f;
            if (annotationIntrospector == null) {
                nullsM61819f = null;
            } else {
                if (annotatedMemberM64564m != null && (boolMo62929y = annotationIntrospector.mo62929y(annotatedMember)) != null) {
                    if (boolMo62929y.booleanValue()) {
                        propertyMetadata = propertyMetadata.m63324j(PropertyMetadata.MergeInfo.m63327b(annotatedMemberM64564m));
                    }
                    z2 = false;
                }
                JsonSetter.Value valueMo62888b0 = this.f70953f.mo62888b0(annotatedMember);
                if (valueMo62888b0 != null) {
                    nullsM61820g = valueMo62888b0.m61820g();
                    nullsM61819f = valueMo62888b0.m61819f();
                } else {
                    nullsM61819f = null;
                }
            }
            if (z2 || nullsM61820g == null || nullsM61819f == null) {
                ConfigOverride configOverrideMo63511k = this.f70952d.mo63511k(m64684V(annotatedMember));
                JsonSetter.Value valueM63445i = configOverrideMo63511k.m63445i();
                if (valueM63445i != null) {
                    if (nullsM61820g == null) {
                        nullsM61820g = valueM63445i.m61820g();
                    }
                    if (nullsM61819f == null) {
                        nullsM61819f = valueM63445i.m61819f();
                    }
                }
                if (z2 && annotatedMemberM64564m != null && (boolM63444g = configOverrideMo63511k.m63444g()) != null) {
                    if (boolM63444g.booleanValue()) {
                        propertyMetadata = propertyMetadata.m63324j(PropertyMetadata.MergeInfo.m63328c(annotatedMemberM64564m));
                    }
                    z2 = false;
                }
            }
        } else {
            nullsM61819f = null;
        }
        if (z2 || nullsM61820g == null || nullsM61819f == null) {
            JsonSetter.Value valueMo63519t = this.f70952d.mo63519t();
            if (nullsM61820g == null) {
                nullsM61820g = valueMo63519t.m61820g();
            }
            if (nullsM61819f == null) {
                nullsM61819f = valueMo63519t.m61819f();
            }
            if (z2) {
                if (Boolean.TRUE.equals(this.f70952d.mo63515p()) && annotatedMemberM64564m != null) {
                    propertyMetadata = propertyMetadata.m63324j(PropertyMetadata.MergeInfo.m63326a(annotatedMemberM64564m));
                }
            }
        }
        return (nullsM61820g == null && nullsM61819f == null) ? propertyMetadata : propertyMetadata.m63325k(nullsM61820g, nullsM61819f);
    }

    /* JADX INFO: renamed from: T */
    protected int m64683T(AnnotatedMethod annotatedMethod) {
        String name = annotatedMethod.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith("is") || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: V */
    protected Class m64684V(AnnotatedMember annotatedMember) {
        if (annotatedMember instanceof AnnotatedMethod) {
            AnnotatedMethod annotatedMethod = (AnnotatedMethod) annotatedMember;
            if (annotatedMethod.mo64458w() > 0) {
                return annotatedMethod.mo64459x(0).m63133s();
            }
        }
        return annotatedMember.mo64415e().m63133s();
    }

    /* JADX INFO: renamed from: a0 */
    protected AnnotatedMethod m64685a0(AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        Class<?> clsMo64450k = annotatedMethod.mo64450k();
        Class<?> clsMo64450k2 = annotatedMethod2.mo64450k();
        if (clsMo64450k != clsMo64450k2) {
            if (clsMo64450k.isAssignableFrom(clsMo64450k2)) {
                return annotatedMethod2;
            }
            if (clsMo64450k2.isAssignableFrom(clsMo64450k)) {
                return annotatedMethod;
            }
        }
        int iM64687d0 = m64687d0(annotatedMethod2);
        int iM64687d1 = m64687d0(annotatedMethod);
        if (iM64687d0 != iM64687d1) {
            return iM64687d0 < iM64687d1 ? annotatedMethod2 : annotatedMethod;
        }
        AnnotationIntrospector annotationIntrospector = this.f70953f;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.mo62932z0(this.f70952d, annotatedMethod, annotatedMethod2);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: b */
    public PropertyName mo64556b() {
        return this.f70954g;
    }

    /* JADX INFO: renamed from: c0 */
    protected AnnotatedMethod m64686c0(Linked linked, Linked linked2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(linked.f70968a);
        arrayList.add(linked2.f70968a);
        for (Linked linked3 = linked2.f70969b; linked3 != null; linked3 = linked3.f70969b) {
            AnnotatedMethod annotatedMethodM64685a0 = m64685a0((AnnotatedMethod) linked.f70968a, (AnnotatedMethod) linked3.f70968a);
            if (annotatedMethodM64685a0 != linked.f70968a) {
                Object obj = linked3.f70968a;
                if (annotatedMethodM64685a0 == obj) {
                    arrayList.clear();
                    linked = linked3;
                } else {
                    arrayList.add(obj);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            throw new IllegalArgumentException(String.format("Conflicting setter definitions for property \"%s\": %s", getName(), (String) arrayList.stream().map(new Function() { // from class: com.fasterxml.jackson.databind.introspect.b
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return ((AnnotatedMethod) obj2).mo64485m();
                }
            }).collect(Collectors.joining(" vs "))));
        }
        this.f70959l = linked.m64717f();
        return (AnnotatedMethod) linked.f70968a;
    }

    /* JADX INFO: renamed from: d0 */
    protected int m64687d0(AnnotatedMethod annotatedMethod) {
        String name = annotatedMethod.getName();
        return (!name.startsWith("set") || name.length() <= 3) ? 2 : 1;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: e */
    public boolean mo64557e() {
        return (this.f70957j == null && this.f70959l == null && this.f70956i == null) ? false : true;
    }

    /* JADX INFO: renamed from: f0 */
    public void m64688f0(POJOPropertyBuilder pOJOPropertyBuilder) {
        this.f70956i = m64661B0(this.f70956i, pOJOPropertyBuilder.f70956i);
        this.f70957j = m64661B0(this.f70957j, pOJOPropertyBuilder.f70957j);
        this.f70958k = m64661B0(this.f70958k, pOJOPropertyBuilder.f70958k);
        this.f70959l = m64661B0(this.f70959l, pOJOPropertyBuilder.f70959l);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: g */
    public boolean mo64558g() {
        return (this.f70958k == null && this.f70956i == null) ? false : true;
    }

    /* JADX INFO: renamed from: g0 */
    public void m64689g0(AnnotatedParameter annotatedParameter, PropertyName propertyName, boolean z2, boolean z3, boolean z4) {
        this.f70957j = new Linked(annotatedParameter, this.f70957j, propertyName, z2, z3, z4);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    public PropertyMetadata getMetadata() {
        if (this.f70960m == null) {
            AnnotatedMember annotatedMemberM64704y0 = m64704y0();
            if (annotatedMemberM64704y0 == null) {
                this.f70960m = PropertyMetadata.f70161l;
            } else {
                Boolean boolMo62919s0 = this.f70953f.mo62919s0(annotatedMemberM64704y0);
                String strMo62870L = this.f70953f.mo62870L(annotatedMemberM64704y0);
                Integer numMo62875Q = this.f70953f.mo62875Q(annotatedMemberM64704y0);
                String strMo62869K = this.f70953f.mo62869K(annotatedMemberM64704y0);
                if (boolMo62919s0 == null && numMo62875Q == null && strMo62869K == null) {
                    PropertyMetadata propertyMetadataM63323i = PropertyMetadata.f70161l;
                    if (strMo62870L != null) {
                        propertyMetadataM63323i = propertyMetadataM63323i.m63323i(strMo62870L);
                    }
                    this.f70960m = propertyMetadataM63323i;
                } else {
                    this.f70960m = PropertyMetadata.m63316a(boolMo62919s0, strMo62870L, numMo62875Q, strMo62869K);
                }
                if (!this.f70951c) {
                    this.f70960m = m64682S(this.f70960m, annotatedMemberM64704y0);
                }
            }
        }
        return this.f70960m;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition, com.fasterxml.jackson.databind.util.Named
    public String getName() {
        PropertyName propertyName = this.f70954g;
        if (propertyName == null) {
            return null;
        }
        return propertyName.m63331c();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: h */
    public JsonInclude.Value mo64559h() {
        AnnotatedMember annotatedMemberM64564m = m64564m();
        AnnotationIntrospector annotationIntrospector = this.f70953f;
        JsonInclude.Value valueMo62873O = annotationIntrospector == null ? null : annotationIntrospector.mo62873O(annotatedMemberM64564m);
        return valueMo62873O == null ? JsonInclude.Value.m61796c() : valueMo62873O;
    }

    /* JADX INFO: renamed from: h0 */
    public void m64690h0(AnnotatedField annotatedField, PropertyName propertyName, boolean z2, boolean z3, boolean z4) {
        this.f70956i = new Linked(annotatedField, this.f70956i, propertyName, z2, z3, z4);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: i */
    public ObjectIdInfo mo64560i() {
        return (ObjectIdInfo) m64699t0(new WithMember<ObjectIdInfo>() { // from class: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.4
            @Override // com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.WithMember
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ObjectIdInfo mo64706a(AnnotatedMember annotatedMember) {
                ObjectIdInfo objectIdInfoMo62862D = POJOPropertyBuilder.this.f70953f.mo62862D(annotatedMember);
                return objectIdInfoMo62862D != null ? POJOPropertyBuilder.this.f70953f.mo62863E(annotatedMember, objectIdInfoMo62862D) : objectIdInfoMo62862D;
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    public void m64691i0(AnnotatedMethod annotatedMethod, PropertyName propertyName, boolean z2, boolean z3, boolean z4) {
        this.f70958k = new Linked(annotatedMethod, this.f70958k, propertyName, z2, z3, z4);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: k */
    public AnnotationIntrospector.ReferenceProperty mo64562k() {
        AnnotationIntrospector.ReferenceProperty referenceProperty = this.f70961n;
        if (referenceProperty != null) {
            if (referenceProperty == f70950o) {
                return null;
            }
            return referenceProperty;
        }
        AnnotationIntrospector.ReferenceProperty referenceProperty2 = (AnnotationIntrospector.ReferenceProperty) m64699t0(new WithMember<AnnotationIntrospector.ReferenceProperty>() { // from class: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.2
            @Override // com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.WithMember
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public AnnotationIntrospector.ReferenceProperty mo64706a(AnnotatedMember annotatedMember) {
                return POJOPropertyBuilder.this.f70953f.mo62877S(annotatedMember);
            }
        });
        this.f70961n = referenceProperty2 == null ? f70950o : referenceProperty2;
        return referenceProperty2;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: l */
    public Class[] mo64563l() {
        return (Class[]) m64699t0(new WithMember<Class<?>[]>() { // from class: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.1
            @Override // com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.WithMember
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Class[] mo64706a(AnnotatedMember annotatedMember) {
                return POJOPropertyBuilder.this.f70953f.mo62900i0(annotatedMember);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public void m64692l0(AnnotatedMethod annotatedMethod, PropertyName propertyName, boolean z2, boolean z3, boolean z4) {
        this.f70959l = new Linked(annotatedMethod, this.f70959l, propertyName, z2, z3, z4);
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m64693m0() {
        return m64664L(this.f70956i) || m64664L(this.f70958k) || m64664L(this.f70959l) || m64664L(this.f70957j);
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: n */
    public AnnotatedParameter mo64565n() {
        Linked linked = this.f70957j;
        if (linked == null) {
            return null;
        }
        while (!(((AnnotatedParameter) linked.f70968a).m64500s() instanceof AnnotatedConstructor)) {
            linked = linked.f70969b;
            if (linked == null) {
                return (AnnotatedParameter) this.f70957j.f70968a;
            }
        }
        return (AnnotatedParameter) linked.f70968a;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m64694n0() {
        return m64665M(this.f70956i) || m64665M(this.f70958k) || m64665M(this.f70959l) || m64665M(this.f70957j);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int compareTo(POJOPropertyBuilder pOJOPropertyBuilder) {
        if (this.f70957j != null) {
            if (pOJOPropertyBuilder.f70957j == null) {
                return -1;
            }
        } else if (pOJOPropertyBuilder.f70957j != null) {
            return 1;
        }
        return getName().compareTo(pOJOPropertyBuilder.getName());
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: p */
    public Iterator mo64566p() {
        Linked linked = this.f70957j;
        return linked == null ? ClassUtil.m65534n() : new MemberIterator(linked);
    }

    /* JADX INFO: renamed from: p0 */
    public Collection m64696p0(Collection collection) {
        HashMap map = new HashMap();
        m64667O(collection, map, this.f70956i);
        m64667O(collection, map, this.f70958k);
        m64667O(collection, map, this.f70959l);
        m64667O(collection, map, this.f70957j);
        return map.values();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: q */
    public AnnotatedField mo64567q() {
        Linked linked = this.f70956i;
        if (linked == null) {
            return null;
        }
        AnnotatedField annotatedField = (AnnotatedField) linked.f70968a;
        for (Linked linked2 = linked.f70969b; linked2 != null; linked2 = linked2.f70969b) {
            AnnotatedField annotatedField2 = (AnnotatedField) linked2.f70968a;
            Class<?> clsMo64450k = annotatedField.mo64450k();
            Class clsMo64450k2 = annotatedField2.mo64450k();
            if (clsMo64450k != clsMo64450k2) {
                if (clsMo64450k.isAssignableFrom(clsMo64450k2)) {
                    annotatedField = annotatedField2;
                } else if (clsMo64450k2.isAssignableFrom(clsMo64450k)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + annotatedField.mo64485m() + " vs " + annotatedField2.mo64485m());
        }
        return annotatedField;
    }

    /* JADX INFO: renamed from: q0 */
    public JsonProperty.Access m64697q0() {
        return (JsonProperty.Access) m64700u0(new WithMember<JsonProperty.Access>() { // from class: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.5
            @Override // com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.WithMember
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public JsonProperty.Access mo64706a(AnnotatedMember annotatedMember) {
                return POJOPropertyBuilder.this.f70953f.mo62866H(annotatedMember);
            }
        }, JsonProperty.Access.AUTO);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0046 A[SYNTHETIC] */
    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: r */
    public AnnotatedMethod mo64568r() {
        int iM64683T;
        int iM64683T2;
        Linked linked = this.f70958k;
        if (linked == null) {
            return null;
        }
        Linked linked2 = linked.f70969b;
        if (linked2 == null) {
            return (AnnotatedMethod) linked.f70968a;
        }
        while (linked2 != null) {
            Class<?> clsMo64450k = ((AnnotatedMethod) linked.f70968a).mo64450k();
            Class clsMo64450k2 = ((AnnotatedMethod) linked2.f70968a).mo64450k();
            if (clsMo64450k == clsMo64450k2) {
                iM64683T = m64683T((AnnotatedMethod) linked2.f70968a);
                iM64683T2 = m64683T((AnnotatedMethod) linked.f70968a);
                if (iM64683T != iM64683T2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + getName() + "\": " + ((AnnotatedMethod) linked.f70968a).mo64485m() + " vs " + ((AnnotatedMethod) linked2.f70968a).mo64485m());
                }
                if (iM64683T < iM64683T2) {
                    linked = linked2;
                }
            } else if (clsMo64450k.isAssignableFrom(clsMo64450k2)) {
                linked = linked2;
            } else if (clsMo64450k2.isAssignableFrom(clsMo64450k)) {
                continue;
            } else {
                iM64683T = m64683T((AnnotatedMethod) linked2.f70968a);
                iM64683T2 = m64683T((AnnotatedMethod) linked.f70968a);
                if (iM64683T != iM64683T2) {
                    throw new IllegalArgumentException("Conflicting getter definitions for property \"" + getName() + "\": " + ((AnnotatedMethod) linked.f70968a).mo64485m() + " vs " + ((AnnotatedMethod) linked2.f70968a).mo64485m());
                }
                if (iM64683T < iM64683T2) {
                    linked = linked2;
                }
            }
            linked2 = linked2.f70969b;
        }
        this.f70958k = linked.m64717f();
        return (AnnotatedMethod) linked.f70968a;
    }

    /* JADX INFO: renamed from: r0 */
    public Set m64698r0() {
        Set setM64668P = m64668P(this.f70957j, m64668P(this.f70959l, m64668P(this.f70958k, m64668P(this.f70956i, null))));
        return setM64668P == null ? Collections.emptySet() : setM64668P;
    }

    /* JADX INFO: renamed from: t0 */
    protected Object m64699t0(WithMember withMember) {
        Linked linked;
        Linked linked2;
        Object objMo64706a = null;
        if (this.f70953f == null) {
            return null;
        }
        if (this.f70951c) {
            Linked linked3 = this.f70958k;
            if (linked3 != null) {
                objMo64706a = withMember.mo64706a((AnnotatedMember) linked3.f70968a);
            }
        } else {
            Linked linked4 = this.f70957j;
            objMo64706a = linked4 != null ? withMember.mo64706a((AnnotatedMember) linked4.f70968a) : null;
            if (objMo64706a == null && (linked = this.f70959l) != null) {
                objMo64706a = withMember.mo64706a((AnnotatedMember) linked.f70968a);
            }
        }
        return (objMo64706a != null || (linked2 = this.f70956i) == null) ? objMo64706a : withMember.mo64706a((AnnotatedMember) linked2.f70968a);
    }

    public String toString() {
        return "[Property '" + this.f70954g + "'; ctors: " + this.f70957j + ", field(s): " + this.f70956i + ", getter(s): " + this.f70958k + ", setter(s): " + this.f70959l + C14170v8.i.f104248e;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: u */
    public AnnotatedMember mo64571u() {
        AnnotatedMember annotatedMemberM64569s;
        return (this.f70951c || (annotatedMemberM64569s = m64569s()) == null) ? m64564m() : annotatedMemberM64569s;
    }

    /* JADX INFO: renamed from: u0 */
    protected Object m64700u0(WithMember withMember, Object obj) {
        Object objMo64706a;
        Object objMo64706a2;
        Object objMo64706a3;
        Object objMo64706a4;
        Object objMo64706a5;
        Object objMo64706a6;
        Object objMo64706a7;
        Object objMo64706a8;
        if (this.f70953f == null) {
            return null;
        }
        if (this.f70951c) {
            Linked linked = this.f70958k;
            if (linked != null && (objMo64706a8 = withMember.mo64706a((AnnotatedMember) linked.f70968a)) != null && objMo64706a8 != obj) {
                return objMo64706a8;
            }
            Linked linked2 = this.f70956i;
            if (linked2 != null && (objMo64706a7 = withMember.mo64706a((AnnotatedMember) linked2.f70968a)) != null && objMo64706a7 != obj) {
                return objMo64706a7;
            }
            Linked linked3 = this.f70957j;
            if (linked3 != null && (objMo64706a6 = withMember.mo64706a((AnnotatedMember) linked3.f70968a)) != null && objMo64706a6 != obj) {
                return objMo64706a6;
            }
            Linked linked4 = this.f70959l;
            if (linked4 == null || (objMo64706a5 = withMember.mo64706a((AnnotatedMember) linked4.f70968a)) == null || objMo64706a5 == obj) {
                return null;
            }
            return objMo64706a5;
        }
        Linked linked5 = this.f70957j;
        if (linked5 != null && (objMo64706a4 = withMember.mo64706a((AnnotatedMember) linked5.f70968a)) != null && objMo64706a4 != obj) {
            return objMo64706a4;
        }
        Linked linked6 = this.f70959l;
        if (linked6 != null && (objMo64706a3 = withMember.mo64706a((AnnotatedMember) linked6.f70968a)) != null && objMo64706a3 != obj) {
            return objMo64706a3;
        }
        Linked linked7 = this.f70956i;
        if (linked7 != null && (objMo64706a2 = withMember.mo64706a((AnnotatedMember) linked7.f70968a)) != null && objMo64706a2 != obj) {
            return objMo64706a2;
        }
        Linked linked8 = this.f70958k;
        if (linked8 == null || (objMo64706a = withMember.mo64706a((AnnotatedMember) linked8.f70968a)) == null || objMo64706a == obj) {
            return null;
        }
        return objMo64706a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: v */
    public JavaType mo64572v() {
        if (this.f70951c) {
            Annotated annotatedMo64568r = mo64568r();
            return (annotatedMo64568r == null && (annotatedMo64568r = mo64567q()) == null) ? TypeFactory.m65410R() : annotatedMo64568r.mo64415e();
        }
        Annotated annotatedMo64565n = mo64565n();
        if (annotatedMo64565n == null) {
            AnnotatedMethod annotatedMethodMo64574x = mo64574x();
            if (annotatedMethodMo64574x != null) {
                return annotatedMethodMo64574x.mo64459x(0);
            }
            annotatedMo64565n = mo64567q();
        }
        return (annotatedMo64565n == null && (annotatedMo64565n = mo64568r()) == null) ? TypeFactory.m65410R() : annotatedMo64565n.mo64415e();
    }

    /* JADX INFO: renamed from: v0 */
    protected AnnotatedField m64701v0() {
        Linked linked = this.f70956i;
        if (linked == null) {
            return null;
        }
        return (AnnotatedField) linked.f70968a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: w */
    public Class mo64573w() {
        return mo64572v().m63133s();
    }

    /* JADX INFO: renamed from: w0 */
    protected AnnotatedMethod m64702w0() {
        Linked linked = this.f70958k;
        if (linked == null) {
            return null;
        }
        return (AnnotatedMethod) linked.f70968a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: x */
    public AnnotatedMethod mo64574x() {
        Linked linked = this.f70959l;
        if (linked == null) {
            return null;
        }
        Linked linked2 = linked.f70969b;
        if (linked2 == null) {
            return (AnnotatedMethod) linked.f70968a;
        }
        while (linked2 != null) {
            AnnotatedMethod annotatedMethodM64685a0 = m64685a0((AnnotatedMethod) linked.f70968a, (AnnotatedMethod) linked2.f70968a);
            if (annotatedMethodM64685a0 != linked.f70968a) {
                if (annotatedMethodM64685a0 != linked2.f70968a) {
                    return m64686c0(linked, linked2);
                }
                linked = linked2;
            }
            linked2 = linked2.f70969b;
        }
        this.f70959l = linked.m64717f();
        return (AnnotatedMethod) linked.f70968a;
    }

    /* JADX INFO: renamed from: x0 */
    public String m64703x0() {
        return this.f70955h.m63331c();
    }

    @Override // com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition
    /* JADX INFO: renamed from: y */
    public PropertyName mo64575y() {
        AnnotationIntrospector annotationIntrospector;
        AnnotatedMember annotatedMemberMo64571u = mo64571u();
        if (annotatedMemberMo64571u == null || (annotationIntrospector = this.f70953f) == null) {
            return null;
        }
        return annotationIntrospector.mo62902j0(annotatedMemberMo64571u);
    }

    /* JADX INFO: renamed from: y0 */
    protected AnnotatedMember m64704y0() {
        if (this.f70951c) {
            Linked linked = this.f70958k;
            if (linked != null) {
                return (AnnotatedMember) linked.f70968a;
            }
            Linked linked2 = this.f70956i;
            if (linked2 != null) {
                return (AnnotatedMember) linked2.f70968a;
            }
            return null;
        }
        Linked linked3 = this.f70957j;
        if (linked3 != null) {
            return (AnnotatedMember) linked3.f70968a;
        }
        Linked linked4 = this.f70959l;
        if (linked4 != null) {
            return (AnnotatedMember) linked4.f70968a;
        }
        Linked linked5 = this.f70956i;
        if (linked5 != null) {
            return (AnnotatedMember) linked5.f70968a;
        }
        Linked linked6 = this.f70958k;
        if (linked6 != null) {
            return (AnnotatedMember) linked6.f70968a;
        }
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    protected AnnotatedMethod m64705z0() {
        Linked linked = this.f70959l;
        if (linked == null) {
            return null;
        }
        return (AnnotatedMethod) linked.f70968a;
    }
}
