package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.impl.FailingDeserializer;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.ViewMatcher;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class SettableBeanProperty extends ConcreteBeanPropertyBase implements Serializable {

    /* JADX INFO: renamed from: p */
    protected static final JsonDeserializer f70462p = new FailingDeserializer("No _valueDeserializer assigned");

    /* JADX INFO: renamed from: d */
    protected final PropertyName f70463d;

    /* JADX INFO: renamed from: f */
    protected final JavaType f70464f;

    /* JADX INFO: renamed from: g */
    protected final PropertyName f70465g;

    /* JADX INFO: renamed from: h */
    protected final transient Annotations f70466h;

    /* JADX INFO: renamed from: i */
    protected final JsonDeserializer f70467i;

    /* JADX INFO: renamed from: j */
    protected final TypeDeserializer f70468j;

    /* JADX INFO: renamed from: k */
    protected final NullValueProvider f70469k;

    /* JADX INFO: renamed from: l */
    protected String f70470l;

    /* JADX INFO: renamed from: m */
    protected ObjectIdInfo f70471m;

    /* JADX INFO: renamed from: n */
    protected ViewMatcher f70472n;

    /* JADX INFO: renamed from: o */
    protected int f70473o;

    public static abstract class Delegating extends SettableBeanProperty {

        /* JADX INFO: renamed from: q */
        protected final SettableBeanProperty f70474q;

        protected Delegating(SettableBeanProperty settableBeanProperty) {
            super(settableBeanProperty);
            this.f70474q = settableBeanProperty;
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: A */
        public boolean mo63836A() {
            return this.f70474q.mo63836A();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: B */
        public boolean mo63837B() {
            return this.f70474q.mo63837B();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: D */
        public boolean mo63767D() {
            return this.f70474q.mo63767D();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: F */
        public void mo63769F(Object obj, Object obj2) {
            this.f70474q.mo63769F(obj, obj2);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: G */
        public Object mo63770G(Object obj, Object obj2) {
            return this.f70474q.mo63770G(obj, obj2);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: K */
        public boolean mo63841K(Class cls) {
            return this.f70474q.mo63841K(cls);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: L */
        public SettableBeanProperty mo63771L(PropertyName propertyName) {
            return m63856P(this.f70474q.mo63771L(propertyName));
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: M */
        public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
            return m63856P(this.f70474q.mo63772M(nullValueProvider));
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: O */
        public SettableBeanProperty mo63773O(JsonDeserializer jsonDeserializer) {
            return m63856P(this.f70474q.mo63773O(jsonDeserializer));
        }

        /* JADX INFO: renamed from: P */
        protected SettableBeanProperty m63856P(SettableBeanProperty settableBeanProperty) {
            return settableBeanProperty == this.f70474q ? this : mo63857Q(settableBeanProperty);
        }

        /* JADX INFO: renamed from: Q */
        protected abstract SettableBeanProperty mo63857Q(SettableBeanProperty settableBeanProperty);

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
        /* JADX INFO: renamed from: a */
        public AnnotatedMember mo62967a() {
            return this.f70474q.mo62967a();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: k */
        public void mo63846k(int i3) {
            this.f70474q.mo63846k(i3);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: n */
        public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
            this.f70474q.mo63775n(jsonParser, deserializationContext, obj);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: o */
        public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
            return this.f70474q.mo63776o(jsonParser, deserializationContext, obj);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: q */
        public void mo63777q(DeserializationConfig deserializationConfig) {
            this.f70474q.mo63777q(deserializationConfig);
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: r */
        public int mo63778r() {
            return this.f70474q.mo63778r();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: s */
        protected Class mo63849s() {
            return this.f70474q.mo63849s();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: t */
        public Object mo63779t() {
            return this.f70474q.mo63779t();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: u */
        public String mo63850u() {
            return this.f70474q.mo63850u();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: w */
        public ObjectIdInfo mo63852w() {
            return this.f70474q.mo63852w();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: x */
        public JsonDeserializer mo63853x() {
            return this.f70474q.mo63853x();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: y */
        public TypeDeserializer mo63854y() {
            return this.f70474q.mo63854y();
        }

        @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
        /* JADX INFO: renamed from: z */
        public boolean mo63855z() {
            return this.f70474q.mo63855z();
        }
    }

    protected SettableBeanProperty(PropertyName propertyName, JavaType javaType, PropertyMetadata propertyMetadata, JsonDeserializer jsonDeserializer) {
        super(propertyMetadata);
        this.f70473o = -1;
        if (propertyName == null) {
            this.f70463d = PropertyName.f70172g;
        } else {
            this.f70463d = propertyName.m63335g();
        }
        this.f70464f = javaType;
        this.f70465g = null;
        this.f70466h = null;
        this.f70472n = null;
        this.f70468j = null;
        this.f70467i = jsonDeserializer;
        this.f70469k = jsonDeserializer;
    }

    protected SettableBeanProperty(PropertyName propertyName, JavaType javaType, PropertyName propertyName2, TypeDeserializer typeDeserializer, Annotations annotations, PropertyMetadata propertyMetadata) {
        super(propertyMetadata);
        this.f70473o = -1;
        if (propertyName == null) {
            this.f70463d = PropertyName.f70172g;
        } else {
            this.f70463d = propertyName.m63335g();
        }
        this.f70464f = javaType;
        this.f70465g = propertyName2;
        this.f70466h = annotations;
        this.f70472n = null;
        this.f70468j = typeDeserializer != null ? typeDeserializer.mo64786g(this) : typeDeserializer;
        JsonDeserializer jsonDeserializer = f70462p;
        this.f70467i = jsonDeserializer;
        this.f70469k = jsonDeserializer;
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty) {
        super(settableBeanProperty);
        this.f70473o = -1;
        this.f70463d = settableBeanProperty.f70463d;
        this.f70464f = settableBeanProperty.f70464f;
        this.f70465g = settableBeanProperty.f70465g;
        this.f70466h = settableBeanProperty.f70466h;
        this.f70467i = settableBeanProperty.f70467i;
        this.f70468j = settableBeanProperty.f70468j;
        this.f70470l = settableBeanProperty.f70470l;
        this.f70473o = settableBeanProperty.f70473o;
        this.f70472n = settableBeanProperty.f70472n;
        this.f70469k = settableBeanProperty.f70469k;
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(settableBeanProperty);
        this.f70473o = -1;
        this.f70463d = settableBeanProperty.f70463d;
        this.f70464f = settableBeanProperty.f70464f;
        this.f70465g = settableBeanProperty.f70465g;
        this.f70466h = settableBeanProperty.f70466h;
        this.f70468j = settableBeanProperty.f70468j;
        this.f70470l = settableBeanProperty.f70470l;
        this.f70473o = settableBeanProperty.f70473o;
        if (jsonDeserializer == null) {
            this.f70467i = f70462p;
        } else {
            this.f70467i = jsonDeserializer;
        }
        this.f70472n = settableBeanProperty.f70472n;
        this.f70469k = nullValueProvider == f70462p ? this.f70467i : nullValueProvider;
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty, PropertyName propertyName) {
        super(settableBeanProperty);
        this.f70473o = -1;
        this.f70463d = propertyName;
        this.f70464f = settableBeanProperty.f70464f;
        this.f70465g = settableBeanProperty.f70465g;
        this.f70466h = settableBeanProperty.f70466h;
        this.f70467i = settableBeanProperty.f70467i;
        this.f70468j = settableBeanProperty.f70468j;
        this.f70470l = settableBeanProperty.f70470l;
        this.f70473o = settableBeanProperty.f70473o;
        this.f70472n = settableBeanProperty.f70472n;
        this.f70469k = settableBeanProperty.f70469k;
    }

    protected SettableBeanProperty(BeanPropertyDefinition beanPropertyDefinition, JavaType javaType, TypeDeserializer typeDeserializer, Annotations annotations) {
        this(beanPropertyDefinition.mo64556b(), javaType, beanPropertyDefinition.mo64575y(), typeDeserializer, annotations, beanPropertyDefinition.getMetadata());
    }

    /* JADX INFO: renamed from: A */
    public boolean mo63836A() {
        return this.f70468j != null;
    }

    /* JADX INFO: renamed from: B */
    public boolean mo63837B() {
        return this.f70472n != null;
    }

    /* JADX INFO: renamed from: C */
    public boolean mo63766C() {
        return false;
    }

    /* JADX INFO: renamed from: D */
    public boolean mo63767D() {
        return false;
    }

    /* JADX INFO: renamed from: E */
    public void mo63768E() {
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo63769F(Object obj, Object obj2);

    /* JADX INFO: renamed from: G */
    public abstract Object mo63770G(Object obj, Object obj2);

    /* JADX INFO: renamed from: H */
    public void m63838H(String str) {
        this.f70470l = str;
    }

    /* JADX INFO: renamed from: I */
    public void m63839I(ObjectIdInfo objectIdInfo) {
        this.f70471m = objectIdInfo;
    }

    /* JADX INFO: renamed from: J */
    public void m63840J(Class[] clsArr) {
        if (clsArr == null) {
            this.f70472n = null;
        } else {
            this.f70472n = ViewMatcher.m65711a(clsArr);
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean mo63841K(Class cls) {
        ViewMatcher viewMatcher = this.f70472n;
        return viewMatcher == null || viewMatcher.mo65712b(cls);
    }

    /* JADX INFO: renamed from: L */
    public abstract SettableBeanProperty mo63771L(PropertyName propertyName);

    /* JADX INFO: renamed from: M */
    public abstract SettableBeanProperty mo63772M(NullValueProvider nullValueProvider);

    /* JADX INFO: renamed from: N */
    public SettableBeanProperty m63842N(String str) {
        PropertyName propertyName = this.f70463d;
        PropertyName propertyName2 = propertyName == null ? new PropertyName(str) : propertyName.m63338k(str);
        return propertyName2 == this.f70463d ? this : mo63771L(propertyName2);
    }

    /* JADX INFO: renamed from: O */
    public abstract SettableBeanProperty mo63773O(JsonDeserializer jsonDeserializer);

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public abstract AnnotatedMember mo62967a();

    @Override // com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: b */
    public PropertyName mo62968b() {
        return this.f70463d;
    }

    /* JADX INFO: renamed from: g */
    protected IOException m63843g(JsonParser jsonParser, Exception exc) throws IOException {
        ClassUtil.m65525i0(exc);
        ClassUtil.m65527j0(exc);
        Throwable thM65487F = ClassUtil.m65487F(exc);
        throw JsonMappingException.m63144m(jsonParser, ClassUtil.m65536o(thM65487F), thM65487F);
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.Named
    public final String getName() {
        return this.f70463d.m63331c();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public JavaType getType() {
        return this.f70464f;
    }

    /* JADX INFO: renamed from: i */
    protected void m63844i(JsonParser jsonParser, Exception exc, Object obj) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            m63843g(jsonParser, exc);
            return;
        }
        String strM65522h = ClassUtil.m65522h(obj);
        StringBuilder sb = new StringBuilder("Problem deserializing property '");
        sb.append(getName());
        sb.append("' (expected type: ");
        sb.append(getType());
        sb.append("; actual type: ");
        sb.append(strM65522h);
        sb.append(")");
        String strM65536o = ClassUtil.m65536o(exc);
        if (strM65536o != null) {
            sb.append(", problem: ");
            sb.append(strM65536o);
        } else {
            sb.append(" (no error message provided)");
        }
        throw JsonMappingException.m63144m(jsonParser, sb.toString(), exc);
    }

    /* JADX INFO: renamed from: j */
    protected void m63845j(Exception exc, Object obj) throws IOException {
        m63844i(null, exc, obj);
    }

    /* JADX INFO: renamed from: k */
    public void mo63846k(int i3) {
        if (this.f70473o == -1) {
            this.f70473o = i3;
            return;
        }
        throw new IllegalStateException("Property '" + getName() + "' already had index (" + this.f70473o + "), trying to assign " + i3);
    }

    /* JADX INFO: renamed from: m */
    public final Object m63847m(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return this.f70469k.getNullValue(deserializationContext);
        }
        TypeDeserializer typeDeserializer = this.f70468j;
        if (typeDeserializer != null) {
            return this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
        }
        Object objDeserialize = this.f70467i.deserialize(jsonParser, deserializationContext);
        return objDeserialize == null ? this.f70469k.getNullValue(deserializationContext) : objDeserialize;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj);

    /* JADX INFO: renamed from: o */
    public abstract Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj);

    /* JADX INFO: renamed from: p */
    public final Object m63848p(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return NullsConstantProvider.m63988b(this.f70469k) ? obj : this.f70469k.getNullValue(deserializationContext);
        }
        if (this.f70468j != null) {
            deserializationContext.mo62987r(getType(), String.format("Cannot merge polymorphic property '%s'", getName()));
        }
        Object objDeserialize = this.f70467i.deserialize(jsonParser, deserializationContext, obj);
        if (objDeserialize == null) {
            return NullsConstantProvider.m63988b(this.f70469k) ? obj : this.f70469k.getNullValue(deserializationContext);
        }
        return objDeserialize;
    }

    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
    }

    /* JADX INFO: renamed from: r */
    public int mo63778r() {
        throw new IllegalStateException(String.format("Internal error: no creator index for property '%s' (of type %s)", getName(), getClass().getName()));
    }

    /* JADX INFO: renamed from: s */
    protected Class mo63849s() {
        return mo62967a().mo64450k();
    }

    /* JADX INFO: renamed from: t */
    public Object mo63779t() {
        return null;
    }

    public String toString() {
        return "[property '" + getName() + "']";
    }

    /* JADX INFO: renamed from: u */
    public String mo63850u() {
        return this.f70470l;
    }

    /* JADX INFO: renamed from: v */
    public NullValueProvider m63851v() {
        return this.f70469k;
    }

    /* JADX INFO: renamed from: w */
    public ObjectIdInfo mo63852w() {
        return this.f70471m;
    }

    /* JADX INFO: renamed from: x */
    public JsonDeserializer mo63853x() {
        JsonDeserializer jsonDeserializer = this.f70467i;
        if (jsonDeserializer == f70462p) {
            return null;
        }
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: y */
    public TypeDeserializer mo63854y() {
        return this.f70468j;
    }

    /* JADX INFO: renamed from: z */
    public boolean mo63855z() {
        JsonDeserializer jsonDeserializer = this.f70467i;
        return (jsonDeserializer == null || jsonDeserializer == f70462p) ? false : true;
    }
}
