package com.google.gson;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes2.dex */
public final class Gson {

    /* JADX INFO: renamed from: A */
    static final FormattingStyle f92608A = FormattingStyle.f92603d;

    /* JADX INFO: renamed from: B */
    static final String f92609B = null;

    /* JADX INFO: renamed from: C */
    static final FieldNamingStrategy f92610C = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: D */
    static final ToNumberStrategy f92611D = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: E */
    static final ToNumberStrategy f92612E = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: z */
    static final Strictness f92613z = null;

    /* JADX INFO: renamed from: a */
    private final ThreadLocal f92614a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f92615b;

    /* JADX INFO: renamed from: c */
    private final ConstructorConstructor f92616c;

    /* JADX INFO: renamed from: d */
    private final JsonAdapterAnnotationTypeAdapterFactory f92617d;

    /* JADX INFO: renamed from: e */
    final List f92618e;

    /* JADX INFO: renamed from: f */
    final Excluder f92619f;

    /* JADX INFO: renamed from: g */
    final FieldNamingStrategy f92620g;

    /* JADX INFO: renamed from: h */
    final Map f92621h;

    /* JADX INFO: renamed from: i */
    final boolean f92622i;

    /* JADX INFO: renamed from: j */
    final boolean f92623j;

    /* JADX INFO: renamed from: k */
    final boolean f92624k;

    /* JADX INFO: renamed from: l */
    final boolean f92625l;

    /* JADX INFO: renamed from: m */
    final FormattingStyle f92626m;

    /* JADX INFO: renamed from: n */
    final Strictness f92627n;

    /* JADX INFO: renamed from: o */
    final boolean f92628o;

    /* JADX INFO: renamed from: p */
    final boolean f92629p;

    /* JADX INFO: renamed from: q */
    final String f92630q;

    /* JADX INFO: renamed from: r */
    final int f92631r;

    /* JADX INFO: renamed from: s */
    final int f92632s;

    /* JADX INFO: renamed from: t */
    final LongSerializationPolicy f92633t;

    /* JADX INFO: renamed from: u */
    final List f92634u;

    /* JADX INFO: renamed from: v */
    final List f92635v;

    /* JADX INFO: renamed from: w */
    final ToNumberStrategy f92636w;

    /* JADX INFO: renamed from: x */
    final ToNumberStrategy f92637x;

    /* JADX INFO: renamed from: y */
    final List f92638y;

    /* JADX INFO: loaded from: classes.dex */
    static class FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

        /* JADX INFO: renamed from: a */
        private TypeAdapter f92643a = null;

        FutureTypeAdapter() {
        }

        /* JADX INFO: renamed from: f */
        private TypeAdapter m87107f() {
            TypeAdapter typeAdapter = this.f92643a;
            if (typeAdapter != null) {
                return typeAdapter;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: b */
        public Object mo87095b(JsonReader jsonReader) {
            return m87107f().mo87095b(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: d */
        public void mo87096d(JsonWriter jsonWriter, Object obj) {
            m87107f().mo87096d(jsonWriter, obj);
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        /* JADX INFO: renamed from: e */
        public TypeAdapter mo87108e() {
            return m87107f();
        }

        /* JADX INFO: renamed from: g */
        public void m87109g(TypeAdapter typeAdapter) {
            if (this.f92643a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f92643a = typeAdapter;
        }
    }

    public Gson() {
        this(Excluder.f92717i, f92610C, Collections.emptyMap(), false, false, false, true, f92608A, f92613z, false, true, LongSerializationPolicy.DEFAULT, f92609B, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f92611D, f92612E, Collections.emptyList());
    }

    Gson(Excluder excluder, FieldNamingStrategy fieldNamingStrategy, Map map, boolean z2, boolean z3, boolean z4, boolean z5, FormattingStyle formattingStyle, Strictness strictness, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i3, int i4, List list, List list2, List list3, ToNumberStrategy toNumberStrategy, ToNumberStrategy toNumberStrategy2, List list4) {
        this.f92614a = new ThreadLocal();
        this.f92615b = new ConcurrentHashMap();
        this.f92619f = excluder;
        this.f92620g = fieldNamingStrategy;
        this.f92621h = map;
        ConstructorConstructor constructorConstructor = new ConstructorConstructor(map, z7, list4);
        this.f92616c = constructorConstructor;
        this.f92622i = z2;
        this.f92623j = z3;
        this.f92624k = z4;
        this.f92625l = z5;
        this.f92626m = formattingStyle;
        this.f92627n = strictness;
        this.f92628o = z6;
        this.f92629p = z7;
        this.f92633t = longSerializationPolicy;
        this.f92630q = str;
        this.f92631r = i3;
        this.f92632s = i4;
        this.f92634u = list;
        this.f92635v = list2;
        this.f92636w = toNumberStrategy;
        this.f92637x = toNumberStrategy2;
        this.f92638y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f92878W);
        arrayList.add(ObjectTypeAdapter.m87303e(toNumberStrategy));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f92858C);
        arrayList.add(TypeAdapters.f92892m);
        arrayList.add(TypeAdapters.f92886g);
        arrayList.add(TypeAdapters.f92888i);
        arrayList.add(TypeAdapters.f92890k);
        TypeAdapter typeAdapterM87072r = m87072r(longSerializationPolicy);
        arrayList.add(TypeAdapters.m87330c(Long.TYPE, Long.class, typeAdapterM87072r));
        arrayList.add(TypeAdapters.m87330c(Double.TYPE, Double.class, m87070e(z6)));
        arrayList.add(TypeAdapters.m87330c(Float.TYPE, Float.class, m87071f(z6)));
        arrayList.add(NumberTypeAdapter.m87299e(toNumberStrategy2));
        arrayList.add(TypeAdapters.f92894o);
        arrayList.add(TypeAdapters.f92896q);
        arrayList.add(TypeAdapters.m87329b(AtomicLong.class, m87067b(typeAdapterM87072r)));
        arrayList.add(TypeAdapters.m87329b(AtomicLongArray.class, m87068c(typeAdapterM87072r)));
        arrayList.add(TypeAdapters.f92898s);
        arrayList.add(TypeAdapters.f92903x);
        arrayList.add(TypeAdapters.f92860E);
        arrayList.add(TypeAdapters.f92862G);
        arrayList.add(TypeAdapters.m87329b(BigDecimal.class, TypeAdapters.f92905z));
        arrayList.add(TypeAdapters.m87329b(BigInteger.class, TypeAdapters.f92856A));
        arrayList.add(TypeAdapters.m87329b(LazilyParsedNumber.class, TypeAdapters.f92857B));
        arrayList.add(TypeAdapters.f92864I);
        arrayList.add(TypeAdapters.f92866K);
        arrayList.add(TypeAdapters.f92870O);
        arrayList.add(TypeAdapters.f92872Q);
        arrayList.add(TypeAdapters.f92876U);
        arrayList.add(TypeAdapters.f92868M);
        arrayList.add(TypeAdapters.f92883d);
        arrayList.add(DefaultDateTypeAdapter.f92778c);
        arrayList.add(TypeAdapters.f92874S);
        if (SqlTypesSupport.f92938a) {
            arrayList.add(SqlTypesSupport.f92942e);
            arrayList.add(SqlTypesSupport.f92941d);
            arrayList.add(SqlTypesSupport.f92943f);
        }
        arrayList.add(ArrayTypeAdapter.f92772c);
        arrayList.add(TypeAdapters.f92881b);
        arrayList.add(new CollectionTypeAdapterFactory(constructorConstructor));
        arrayList.add(new MapTypeAdapterFactory(constructorConstructor, z3));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(constructorConstructor);
        this.f92617d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f92879X);
        arrayList.add(new ReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f92618e = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private static void m87066a(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.mo87267Y() == JsonToken.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e3) {
                throw new JsonSyntaxException(e3);
            } catch (IOException e4) {
                throw new JsonIOException(e4);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static TypeAdapter m87067b(final TypeAdapter typeAdapter) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public AtomicLong mo87095b(JsonReader jsonReader) {
                return new AtomicLong(((Number) typeAdapter.mo87095b(jsonReader)).longValue());
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, AtomicLong atomicLong) {
                typeAdapter.mo87096d(jsonWriter, Long.valueOf(atomicLong.get()));
            }
        }.m87152a();
    }

    /* JADX INFO: renamed from: c */
    private static TypeAdapter m87068c(final TypeAdapter typeAdapter) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray mo87095b(JsonReader jsonReader) throws IOException {
                ArrayList arrayList = new ArrayList();
                jsonReader.mo87268b();
                while (jsonReader.mo87273n()) {
                    arrayList.add(Long.valueOf(((Number) typeAdapter.mo87095b(jsonReader)).longValue()));
                }
                jsonReader.mo87270h();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i3 = 0; i3 < size; i3++) {
                    atomicLongArray.set(i3, ((Long) arrayList.get(i3)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) throws IOException {
                jsonWriter.mo87287c();
                int length = atomicLongArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    typeAdapter.mo87096d(jsonWriter, Long.valueOf(atomicLongArray.get(i3)));
                }
                jsonWriter.mo87289g();
            }
        }.m87152a();
    }

    /* JADX INFO: renamed from: d */
    static void m87069d(double d3) {
        if (Double.isNaN(d3) || Double.isInfinite(d3)) {
            throw new IllegalArgumentException(d3 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: e */
    private TypeAdapter m87070e(boolean z2) {
        return z2 ? TypeAdapters.f92901v : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Double mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Double.valueOf(jsonReader.mo87275t());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                Gson.m87069d(dDoubleValue);
                jsonWriter.mo87282Q(dDoubleValue);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    private TypeAdapter m87071f(boolean z2) {
        return z2 ? TypeAdapters.f92900u : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Float mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Float.valueOf((float) jsonReader.mo87275t());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                    return;
                }
                float fFloatValue = number.floatValue();
                Gson.m87069d(fFloatValue);
                if (!(number instanceof Float)) {
                    number = Float.valueOf(fFloatValue);
                }
                jsonWriter.mo87285Z(number);
            }
        };
    }

    /* JADX INFO: renamed from: r */
    private static TypeAdapter m87072r(LongSerializationPolicy longSerializationPolicy) {
        return longSerializationPolicy == LongSerializationPolicy.DEFAULT ? TypeAdapters.f92899t : new TypeAdapter<Number>() { // from class: com.google.gson.Gson.3
            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number mo87095b(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo87267Y() != JsonToken.NULL) {
                    return Long.valueOf(jsonReader.mo87277v());
                }
                jsonReader.mo87264J();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public void mo87096d(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo87294q();
                } else {
                    jsonWriter.mo87286b0(number.toString());
                }
            }
        };
    }

    /* JADX INFO: renamed from: A */
    public void m87073A(Object obj, Type type, Appendable appendable) {
        try {
            m87094z(obj, type, m87088t(Streams.m87234c(appendable)));
        } catch (IOException e3) {
            throw new JsonIOException(e3);
        }
    }

    /* JADX INFO: renamed from: B */
    public JsonElement m87074B(Object obj) {
        return obj == null ? JsonNull.f92665b : m87075C(obj, obj.getClass());
    }

    /* JADX INFO: renamed from: C */
    public JsonElement m87075C(Object obj, Type type) {
        JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
        m87094z(obj, type, jsonTreeWriter);
        return jsonTreeWriter.m87292j0();
    }

    /* JADX INFO: renamed from: g */
    public Object m87076g(JsonElement jsonElement, TypeToken typeToken) {
        if (jsonElement == null) {
            return null;
        }
        return m87078i(new JsonTreeReader(jsonElement), typeToken);
    }

    /* JADX INFO: renamed from: h */
    public Object m87077h(JsonElement jsonElement, Type type) {
        return m87076g(jsonElement, TypeToken.m87427b(type));
    }

    /* JADX INFO: renamed from: i */
    public Object m87078i(JsonReader jsonReader, TypeToken typeToken) {
        boolean z2;
        Strictness strictnessM87454m = jsonReader.m87454m();
        Strictness strictness = this.f92627n;
        if (strictness != null) {
            jsonReader.m87453j0(strictness);
        } else if (jsonReader.m87454m() == Strictness.LEGACY_STRICT) {
            jsonReader.m87453j0(Strictness.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        jsonReader.mo87267Y();
                        z2 = false;
                        try {
                            Object objMo87095b = m87084o(typeToken).mo87095b(jsonReader);
                            jsonReader.m87453j0(strictnessM87454m);
                            return objMo87095b;
                        } catch (EOFException e3) {
                            e = e3;
                            if (!z2) {
                                throw new JsonSyntaxException(e);
                            }
                            jsonReader.m87453j0(strictnessM87454m);
                            return null;
                        }
                    } catch (Throwable th) {
                        jsonReader.m87453j0(strictnessM87454m);
                        throw th;
                    }
                } catch (EOFException e4) {
                    e = e4;
                    z2 = true;
                }
            } catch (IOException e5) {
                throw new JsonSyntaxException(e5);
            }
        } catch (AssertionError e6) {
            throw new AssertionError("AssertionError (GSON 2.11.0): " + e6.getMessage(), e6);
        } catch (IllegalStateException e7) {
            throw new JsonSyntaxException(e7);
        }
    }

    /* JADX INFO: renamed from: j */
    public Object m87079j(Reader reader, TypeToken typeToken) {
        JsonReader jsonReaderM87087s = m87087s(reader);
        Object objM87078i = m87078i(jsonReaderM87087s, typeToken);
        m87066a(objM87078i, jsonReaderM87087s);
        return objM87078i;
    }

    /* JADX INFO: renamed from: k */
    public Object m87080k(Reader reader, Class cls) {
        return Primitives.m87223b(cls).cast(m87079j(reader, TypeToken.m87426a(cls)));
    }

    /* JADX INFO: renamed from: l */
    public Object m87081l(String str, TypeToken typeToken) {
        if (str == null) {
            return null;
        }
        return m87079j(new StringReader(str), typeToken);
    }

    /* JADX INFO: renamed from: m */
    public Object m87082m(String str, Class cls) {
        return Primitives.m87223b(cls).cast(m87081l(str, TypeToken.m87426a(cls)));
    }

    /* JADX INFO: renamed from: n */
    public Object m87083n(String str, Type type) {
        return m87081l(str, TypeToken.m87427b(type));
    }

    /* JADX INFO: renamed from: o */
    public TypeAdapter m87084o(TypeToken typeToken) {
        boolean z2;
        Objects.requireNonNull(typeToken, "type must not be null");
        TypeAdapter typeAdapter = (TypeAdapter) this.f92615b.get(typeToken);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        Map map = (Map) this.f92614a.get();
        if (map == null) {
            map = new HashMap();
            this.f92614a.set(map);
            z2 = true;
        } else {
            TypeAdapter typeAdapter2 = (TypeAdapter) map.get(typeToken);
            if (typeAdapter2 != null) {
                return typeAdapter2;
            }
            z2 = false;
        }
        try {
            FutureTypeAdapter futureTypeAdapter = new FutureTypeAdapter();
            map.put(typeToken, futureTypeAdapter);
            Iterator it = this.f92618e.iterator();
            TypeAdapter typeAdapterMo87154a = null;
            while (it.hasNext()) {
                typeAdapterMo87154a = ((TypeAdapterFactory) it.next()).mo87154a(this, typeToken);
                if (typeAdapterMo87154a != null) {
                    futureTypeAdapter.m87109g(typeAdapterMo87154a);
                    map.put(typeToken, typeAdapterMo87154a);
                    break;
                }
            }
            if (z2) {
                this.f92614a.remove();
            }
            if (typeAdapterMo87154a != null) {
                if (z2) {
                    this.f92615b.putAll(map);
                }
                return typeAdapterMo87154a;
            }
            throw new IllegalArgumentException("GSON (2.11.0) cannot handle " + typeToken);
        } catch (Throwable th) {
            if (z2) {
                this.f92614a.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public TypeAdapter m87085p(Class cls) {
        return m87084o(TypeToken.m87426a(cls));
    }

    /* JADX INFO: renamed from: q */
    public TypeAdapter m87086q(TypeAdapterFactory typeAdapterFactory, TypeToken typeToken) {
        Objects.requireNonNull(typeAdapterFactory, "skipPast must not be null");
        Objects.requireNonNull(typeToken, "type must not be null");
        if (this.f92617d.m87254e(typeToken, typeAdapterFactory)) {
            typeAdapterFactory = this.f92617d;
        }
        boolean z2 = false;
        for (TypeAdapterFactory typeAdapterFactory2 : this.f92618e) {
            if (z2) {
                TypeAdapter typeAdapterMo87154a = typeAdapterFactory2.mo87154a(this, typeToken);
                if (typeAdapterMo87154a != null) {
                    return typeAdapterMo87154a;
                }
            } else if (typeAdapterFactory2 == typeAdapterFactory) {
                z2 = true;
            }
        }
        if (!z2) {
            return m87084o(typeToken);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + typeToken);
    }

    /* JADX INFO: renamed from: s */
    public JsonReader m87087s(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        Strictness strictness = this.f92627n;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        jsonReader.m87453j0(strictness);
        return jsonReader;
    }

    /* JADX INFO: renamed from: t */
    public JsonWriter m87088t(Writer writer) throws IOException {
        if (this.f92624k) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        jsonWriter.m87473v(this.f92626m);
        jsonWriter.m87474w(this.f92625l);
        Strictness strictness = this.f92627n;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        jsonWriter.m87468J(strictness);
        jsonWriter.m87475x(this.f92622i);
        return jsonWriter;
    }

    public String toString() {
        return "{serializeNulls:" + this.f92622i + ",factories:" + this.f92618e + ",instanceCreators:" + this.f92616c + "}";
    }

    /* JADX INFO: renamed from: u */
    public String m87089u(JsonElement jsonElement) {
        StringWriter stringWriter = new StringWriter();
        m87093y(jsonElement, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: v */
    public String m87090v(Object obj) {
        return obj == null ? m87089u(JsonNull.f92665b) : m87091w(obj, obj.getClass());
    }

    /* JADX INFO: renamed from: w */
    public String m87091w(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m87073A(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: x */
    public void m87092x(JsonElement jsonElement, JsonWriter jsonWriter) {
        Strictness strictnessM87470j = jsonWriter.m87470j();
        boolean zM87471k = jsonWriter.m87471k();
        boolean zM87469i = jsonWriter.m87469i();
        jsonWriter.m87474w(this.f92625l);
        jsonWriter.m87475x(this.f92622i);
        Strictness strictness = this.f92627n;
        if (strictness != null) {
            jsonWriter.m87468J(strictness);
        } else if (jsonWriter.m87470j() == Strictness.LEGACY_STRICT) {
            jsonWriter.m87468J(Strictness.LENIENT);
        }
        try {
            try {
                Streams.m87233b(jsonElement, jsonWriter);
                jsonWriter.m87468J(strictnessM87470j);
                jsonWriter.m87474w(zM87471k);
                jsonWriter.m87475x(zM87469i);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            jsonWriter.m87468J(strictnessM87470j);
            jsonWriter.m87474w(zM87471k);
            jsonWriter.m87475x(zM87469i);
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m87093y(JsonElement jsonElement, Appendable appendable) {
        try {
            m87092x(jsonElement, m87088t(Streams.m87234c(appendable)));
        } catch (IOException e3) {
            throw new JsonIOException(e3);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m87094z(Object obj, Type type, JsonWriter jsonWriter) {
        TypeAdapter typeAdapterM87084o = m87084o(TypeToken.m87427b(type));
        Strictness strictnessM87470j = jsonWriter.m87470j();
        Strictness strictness = this.f92627n;
        if (strictness != null) {
            jsonWriter.m87468J(strictness);
        } else if (jsonWriter.m87470j() == Strictness.LEGACY_STRICT) {
            jsonWriter.m87468J(Strictness.LENIENT);
        }
        boolean zM87471k = jsonWriter.m87471k();
        boolean zM87469i = jsonWriter.m87469i();
        jsonWriter.m87474w(this.f92625l);
        jsonWriter.m87475x(this.f92622i);
        try {
            try {
                try {
                    typeAdapterM87084o.mo87096d(jsonWriter, obj);
                    jsonWriter.m87468J(strictnessM87470j);
                    jsonWriter.m87474w(zM87471k);
                    jsonWriter.m87475x(zM87469i);
                } catch (AssertionError e3) {
                    throw new AssertionError("AssertionError (GSON 2.11.0): " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new JsonIOException(e4);
            }
        } catch (Throwable th) {
            jsonWriter.m87468J(strictnessM87470j);
            jsonWriter.m87474w(zM87471k);
            jsonWriter.m87475x(zM87469i);
            throw th;
        }
    }
}
