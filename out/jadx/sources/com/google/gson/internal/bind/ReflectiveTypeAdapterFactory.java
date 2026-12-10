package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {

    /* JADX INFO: renamed from: b */
    private final ConstructorConstructor f92814b;

    /* JADX INFO: renamed from: c */
    private final FieldNamingStrategy f92815c;

    /* JADX INFO: renamed from: d */
    private final Excluder f92816d;

    /* JADX INFO: renamed from: f */
    private final JsonAdapterAnnotationTypeAdapterFactory f92817f;

    /* JADX INFO: renamed from: g */
    private final List f92818g;

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class Adapter<T, A> extends TypeAdapter<T> {

        /* JADX INFO: renamed from: a */
        private final FieldsData f92827a;

        Adapter(FieldsData fieldsData) {
            this.f92827a = fieldsData;
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: b */
        public Object mo87095b(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo87267Y() == JsonToken.NULL) {
                jsonReader.mo87264J();
                return null;
            }
            Object objMo87317e = mo87317e();
            Map map = this.f92827a.f92833a;
            try {
                jsonReader.mo87269c();
                while (jsonReader.mo87273n()) {
                    BoundField boundField = (BoundField) map.get(jsonReader.mo87278w());
                    if (boundField == null) {
                        jsonReader.mo87279w0();
                    } else {
                        mo87319g(objMo87317e, jsonReader, boundField);
                    }
                }
                jsonReader.mo87271i();
                return mo87318f(objMo87317e);
            } catch (IllegalAccessException e3) {
                throw ReflectionHelper.m87402e(e3);
            } catch (IllegalStateException e4) {
                throw new JsonSyntaxException(e4);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: d */
        public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
            if (obj == null) {
                jsonWriter.mo87294q();
                return;
            }
            jsonWriter.mo87288d();
            try {
                Iterator it = this.f92827a.f92834b.iterator();
                while (it.hasNext()) {
                    ((BoundField) it.next()).mo87316c(jsonWriter, obj);
                }
                jsonWriter.mo87290h();
            } catch (IllegalAccessException e3) {
                throw ReflectionHelper.m87402e(e3);
            }
        }

        /* JADX INFO: renamed from: e */
        abstract Object mo87317e();

        /* JADX INFO: renamed from: f */
        abstract Object mo87318f(Object obj);

        /* JADX INFO: renamed from: g */
        abstract void mo87319g(Object obj, JsonReader jsonReader, BoundField boundField);
    }

    /* JADX INFO: loaded from: classes4.dex */
    static abstract class BoundField {

        /* JADX INFO: renamed from: a */
        final String f92828a;

        /* JADX INFO: renamed from: b */
        final Field f92829b;

        /* JADX INFO: renamed from: c */
        final String f92830c;

        protected BoundField(String str, Field field) {
            this.f92828a = str;
            this.f92829b = field;
            this.f92830c = field.getName();
        }

        /* JADX INFO: renamed from: a */
        abstract void mo87314a(JsonReader jsonReader, int i3, Object[] objArr);

        /* JADX INFO: renamed from: b */
        abstract void mo87315b(JsonReader jsonReader, Object obj);

        /* JADX INFO: renamed from: c */
        abstract void mo87316c(JsonWriter jsonWriter, Object obj);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* JADX INFO: renamed from: b */
        private final ObjectConstructor f92831b;

        FieldReflectionAdapter(ObjectConstructor objectConstructor, FieldsData fieldsData) {
            super(fieldsData);
            this.f92831b = objectConstructor;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: e */
        Object mo87317e() {
            return this.f92831b.mo87184a();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: f */
        Object mo87318f(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: g */
        void mo87319g(Object obj, JsonReader jsonReader, BoundField boundField) {
            boundField.mo87315b(jsonReader, obj);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class FieldsData {

        /* JADX INFO: renamed from: c */
        public static final FieldsData f92832c = new FieldsData(Collections.emptyMap(), Collections.emptyList());

        /* JADX INFO: renamed from: a */
        public final Map f92833a;

        /* JADX INFO: renamed from: b */
        public final List f92834b;

        public FieldsData(Map map, List list) {
            this.f92833a = map;
            this.f92834b = list;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* JADX INFO: renamed from: e */
        static final Map f92835e = m87320j();

        /* JADX INFO: renamed from: b */
        private final Constructor f92836b;

        /* JADX INFO: renamed from: c */
        private final Object[] f92837c;

        /* JADX INFO: renamed from: d */
        private final Map f92838d;

        RecordAdapter(Class cls, FieldsData fieldsData, boolean z2) {
            super(fieldsData);
            this.f92838d = new HashMap();
            Constructor constructorM87406i = ReflectionHelper.m87406i(cls);
            this.f92836b = constructorM87406i;
            if (z2) {
                ReflectiveTypeAdapterFactory.m87308c(null, constructorM87406i);
            } else {
                ReflectionHelper.m87412o(constructorM87406i);
            }
            String[] strArrM87408k = ReflectionHelper.m87408k(cls);
            for (int i3 = 0; i3 < strArrM87408k.length; i3++) {
                this.f92838d.put(strArrM87408k[i3], Integer.valueOf(i3));
            }
            Class<?>[] parameterTypes = this.f92836b.getParameterTypes();
            this.f92837c = new Object[parameterTypes.length];
            for (int i4 = 0; i4 < parameterTypes.length; i4++) {
                this.f92837c[i4] = f92835e.get(parameterTypes[i4]);
            }
        }

        /* JADX INFO: renamed from: j */
        private static Map m87320j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] mo87317e() {
            return (Object[]) this.f92837c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object mo87318f(Object[] objArr) {
            try {
                return this.f92836b.newInstance(objArr);
            } catch (IllegalAccessException e3) {
                throw ReflectionHelper.m87402e(e3);
            } catch (IllegalArgumentException e4) {
                e = e4;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.m87400c(this.f92836b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e5) {
                e = e5;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.m87400c(this.f92836b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e6) {
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.m87400c(this.f92836b) + "' with args " + Arrays.toString(objArr), e6.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo87319g(Object[] objArr, JsonReader jsonReader, BoundField boundField) {
            Integer num = (Integer) this.f92838d.get(boundField.f92830c);
            if (num != null) {
                boundField.mo87314a(jsonReader, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + ReflectionHelper.m87400c(this.f92836b) + "' for field with name '" + boundField.f92830c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f92814b = constructorConstructor;
        this.f92815c = fieldNamingStrategy;
        this.f92816d = excluder;
        this.f92817f = jsonAdapterAnnotationTypeAdapterFactory;
        this.f92818g = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m87308c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (ReflectionAccessFilterHelper.m87224a(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(ReflectionHelper.m87404g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    /* JADX INFO: renamed from: d */
    private BoundField m87309d(Gson gson, Field field, final Method method, String str, TypeToken typeToken, boolean z2, final boolean z3) {
        final TypeAdapter typeAdapterRuntimeTypeWrapper;
        final boolean zM87222a = Primitives.m87222a(typeToken.m87431c());
        int modifiers = field.getModifiers();
        boolean z4 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter typeAdapterM87253d = jsonAdapter != null ? this.f92817f.m87253d(this.f92814b, gson, typeToken, jsonAdapter, false) : null;
        boolean z5 = typeAdapterM87253d != null;
        if (typeAdapterM87253d == null) {
            typeAdapterM87253d = gson.m87084o(typeToken);
        }
        final TypeAdapter typeAdapter = typeAdapterM87253d;
        if (z2) {
            typeAdapterRuntimeTypeWrapper = z5 ? typeAdapter : new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, typeToken.m87432d());
        } else {
            typeAdapterRuntimeTypeWrapper = typeAdapter;
        }
        final boolean z6 = z4;
        return new BoundField(str, field) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.2
            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* JADX INFO: renamed from: a */
            void mo87314a(JsonReader jsonReader, int i3, Object[] objArr) {
                Object objMo87095b = typeAdapter.mo87095b(jsonReader);
                if (objMo87095b != null || !zM87222a) {
                    objArr[i3] = objMo87095b;
                    return;
                }
                throw new JsonParseException("null is not allowed as value for record component '" + this.f92830c + "' of primitive type; at path " + jsonReader.mo87263F());
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* JADX INFO: renamed from: b */
            void mo87315b(JsonReader jsonReader, Object obj) throws IllegalAccessException {
                Object objMo87095b = typeAdapter.mo87095b(jsonReader);
                if (objMo87095b == null && zM87222a) {
                    return;
                }
                if (z3) {
                    ReflectiveTypeAdapterFactory.m87308c(obj, this.f92829b);
                } else if (z6) {
                    throw new JsonIOException("Cannot set value of 'static final' " + ReflectionHelper.m87404g(this.f92829b, false));
                }
                this.f92829b.set(obj, objMo87095b);
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* JADX INFO: renamed from: c */
            void mo87316c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException {
                Object objInvoke;
                if (z3) {
                    Method method2 = method;
                    if (method2 == null) {
                        ReflectiveTypeAdapterFactory.m87308c(obj, this.f92829b);
                    } else {
                        ReflectiveTypeAdapterFactory.m87308c(obj, method2);
                    }
                }
                Method method3 = method;
                if (method3 != null) {
                    try {
                        objInvoke = method3.invoke(obj, null);
                    } catch (InvocationTargetException e3) {
                        throw new JsonIOException("Accessor " + ReflectionHelper.m87404g(method, false) + " threw exception", e3.getCause());
                    }
                } else {
                    objInvoke = this.f92829b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                jsonWriter.mo87293n(this.f92828a);
                typeAdapterRuntimeTypeWrapper.mo87096d(jsonWriter, objInvoke);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    private static IllegalArgumentException m87310e(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + ReflectionHelper.m87403f(field) + " and " + ReflectionHelper.m87403f(field2) + "\nSee " + TroubleshootingGuide.m87236a("duplicate-fields"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX INFO: renamed from: f */
    private FieldsData m87311f(Gson gson, TypeToken typeToken, Class cls, boolean z2, boolean z3) {
        boolean z4;
        Method method;
        int i3;
        int i4;
        BoundField boundField;
        if (cls.isInterface()) {
            return FieldsData.f92832c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        TypeToken typeTokenM87427b = typeToken;
        boolean z5 = z2;
        Class clsM87431c = cls;
        while (clsM87431c != Object.class) {
            Field[] declaredFields = clsM87431c.getDeclaredFields();
            boolean z6 = true;
            ?? r7 = 0;
            if (clsM87431c != cls && declaredFields.length > 0) {
                ReflectionAccessFilter.FilterResult filterResultM87225b = ReflectionAccessFilterHelper.m87225b(this.f92818g, clsM87431c);
                if (filterResultM87225b == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM87431c + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z5 = filterResultM87225b == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            }
            boolean z7 = z5;
            int length = declaredFields.length;
            int i5 = 0;
            while (i5 < length) {
                Field field = declaredFields[i5];
                boolean zM87313h = m87313h(field, z6);
                boolean zM87313h2 = m87313h(field, r7);
                if (zM87313h || zM87313h2) {
                    Method methodM87405h = null;
                    if (!z3) {
                        z4 = zM87313h2;
                        method = methodM87405h;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        method = null;
                        z4 = false;
                    } else {
                        methodM87405h = ReflectionHelper.m87405h(clsM87431c, field);
                        if (!z7) {
                            ReflectionHelper.m87412o(methodM87405h);
                        }
                        if (methodM87405h.getAnnotation(SerializedName.class) != null && field.getAnnotation(SerializedName.class) == null) {
                            throw new JsonIOException("@SerializedName on " + ReflectionHelper.m87404g(methodM87405h, r7) + " is not supported");
                        }
                        z4 = zM87313h2;
                        method = methodM87405h;
                    }
                    if (!z7 && method == null) {
                        ReflectionHelper.m87412o(field);
                    }
                    Type typeM87171p = C$Gson$Types.m87171p(typeTokenM87427b.m87432d(), clsM87431c, field.getGenericType());
                    List<String> listM87312g = m87312g(field);
                    String str = (String) listM87312g.get(r7);
                    i3 = i5;
                    i4 = length;
                    BoundField boundFieldM87309d = m87309d(gson, field, method, str, TypeToken.m87427b(typeM87171p), zM87313h, z7);
                    if (z4) {
                        for (String str2 : listM87312g) {
                            BoundField boundField2 = (BoundField) linkedHashMap.put(str2, boundFieldM87309d);
                            if (boundField2 != null) {
                                throw m87310e(cls, str2, boundField2.f92829b, field);
                            }
                        }
                    }
                    if (zM87313h && (boundField = (BoundField) linkedHashMap2.put(str, boundFieldM87309d)) != null) {
                        throw m87310e(cls, str, boundField.f92829b, field);
                    }
                } else {
                    i3 = i5;
                    i4 = length;
                }
                i5 = i3 + 1;
                length = i4;
                r7 = 0;
                z6 = true;
            }
            typeTokenM87427b = TypeToken.m87427b(C$Gson$Types.m87171p(typeTokenM87427b.m87432d(), clsM87431c, clsM87431c.getGenericSuperclass()));
            clsM87431c = typeTokenM87427b.m87431c();
            z5 = z7;
        }
        return new FieldsData(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    /* JADX INFO: renamed from: g */
    private List m87312g(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f92815c.mo87062a(field));
        }
        String strValue = serializedName.value();
        String[] strArrAlternate = serializedName.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private boolean m87313h(Field field, boolean z2) {
        return !this.f92816d.m87191d(field, z2);
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* JADX INFO: renamed from: a */
    public TypeAdapter mo87154a(Gson gson, TypeToken typeToken) {
        Class clsM87431c = typeToken.m87431c();
        if (!Object.class.isAssignableFrom(clsM87431c)) {
            return null;
        }
        if (ReflectionHelper.m87409l(clsM87431c)) {
            return new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                @Override // com.google.gson.TypeAdapter
                /* JADX INFO: renamed from: b */
                public Object mo87095b(JsonReader jsonReader) throws IOException {
                    jsonReader.mo87279w0();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                /* JADX INFO: renamed from: d */
                public void mo87096d(JsonWriter jsonWriter, Object obj) throws IOException {
                    jsonWriter.mo87294q();
                }

                public String toString() {
                    return "AnonymousOrNonStaticLocalClassAdapter";
                }
            };
        }
        ReflectionAccessFilter.FilterResult filterResultM87225b = ReflectionAccessFilterHelper.m87225b(this.f92818g, clsM87431c);
        if (filterResultM87225b != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            boolean z2 = filterResultM87225b == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            return ReflectionHelper.m87410m(clsM87431c) ? new RecordAdapter(clsM87431c, m87311f(gson, typeToken, clsM87431c, z2, true), z2) : new FieldReflectionAdapter(this.f92814b.m87183b(typeToken), m87311f(gson, typeToken, clsM87431c, z2, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsM87431c + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
