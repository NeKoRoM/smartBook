package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@JacksonStdImpl
public class MapDeserializer extends ContainerDeserializerBase<Map<Object, Object>> implements ContextualDeserializer, ResolvableDeserializer {

    /* JADX INFO: renamed from: k */
    protected final KeyDeserializer f70651k;

    /* JADX INFO: renamed from: l */
    protected boolean f70652l;

    /* JADX INFO: renamed from: m */
    protected final JsonDeserializer f70653m;

    /* JADX INFO: renamed from: n */
    protected final TypeDeserializer f70654n;

    /* JADX INFO: renamed from: o */
    protected final ValueInstantiator f70655o;

    /* JADX INFO: renamed from: p */
    protected JsonDeserializer f70656p;

    /* JADX INFO: renamed from: q */
    protected PropertyBasedCreator f70657q;

    /* JADX INFO: renamed from: r */
    protected final boolean f70658r;

    /* JADX INFO: renamed from: s */
    protected Set f70659s;

    /* JADX INFO: renamed from: t */
    protected Set f70660t;

    /* JADX INFO: renamed from: u */
    protected IgnorePropertiesUtil.Checker f70661u;

    static class MapReferring extends ReadableObjectId.Referring {

        /* JADX INFO: renamed from: c */
        private final MapReferringAccumulator f70662c;

        /* JADX INFO: renamed from: d */
        public final Map f70663d;

        /* JADX INFO: renamed from: e */
        public final Object f70664e;

        MapReferring(MapReferringAccumulator mapReferringAccumulator, UnresolvedForwardReference unresolvedForwardReference, Class cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f70663d = new LinkedHashMap();
            this.f70662c = mapReferringAccumulator;
            this.f70664e = obj;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.Referring
        /* JADX INFO: renamed from: c */
        public void mo63655c(Object obj, Object obj2) {
            this.f70662c.m64152c(obj, obj2);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class MapReferringAccumulator {

        /* JADX INFO: renamed from: a */
        private final Class f70665a;

        /* JADX INFO: renamed from: b */
        private Map f70666b;

        /* JADX INFO: renamed from: c */
        private List f70667c = new ArrayList();

        public MapReferringAccumulator(Class cls, Map map) {
            this.f70665a = cls;
            this.f70666b = map;
        }

        /* JADX INFO: renamed from: a */
        public ReadableObjectId.Referring m64150a(UnresolvedForwardReference unresolvedForwardReference, Object obj) {
            MapReferring mapReferring = new MapReferring(this, unresolvedForwardReference, this.f70665a, obj);
            this.f70667c.add(mapReferring);
            return mapReferring;
        }

        /* JADX INFO: renamed from: b */
        public void m64151b(Object obj, Object obj2) {
            if (this.f70667c.isEmpty()) {
                this.f70666b.put(obj, obj2);
            } else {
                List list = this.f70667c;
                ((MapReferring) list.get(list.size() - 1)).f70663d.put(obj, obj2);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m64152c(Object obj, Object obj2) {
            Iterator it = this.f70667c.iterator();
            Map map = this.f70666b;
            while (it.hasNext()) {
                MapReferring mapReferring = (MapReferring) it.next();
                if (mapReferring.m64030d(obj)) {
                    it.remove();
                    map.put(mapReferring.f70664e, obj2);
                    map.putAll(mapReferring.f70663d);
                    return;
                }
                map = mapReferring.f70663d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public MapDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer) {
        super(javaType, (NullValueProvider) null, (Boolean) null);
        this.f70651k = keyDeserializer;
        this.f70653m = jsonDeserializer;
        this.f70654n = typeDeserializer;
        this.f70655o = valueInstantiator;
        this.f70658r = valueInstantiator.mo63880k();
        this.f70656p = null;
        this.f70657q = null;
        this.f70652l = m64139B0(javaType, keyDeserializer);
        this.f70661u = null;
    }

    protected MapDeserializer(MapDeserializer mapDeserializer, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider, Set set, Set set2) {
        super(mapDeserializer, nullValueProvider, mapDeserializer.f70612j);
        this.f70651k = keyDeserializer;
        this.f70653m = jsonDeserializer;
        this.f70654n = typeDeserializer;
        this.f70655o = mapDeserializer.f70655o;
        this.f70657q = mapDeserializer.f70657q;
        this.f70656p = mapDeserializer.f70656p;
        this.f70658r = mapDeserializer.f70658r;
        this.f70659s = set;
        this.f70660t = set2;
        this.f70661u = IgnorePropertiesUtil.m65593a(set, set2);
        this.f70652l = m64139B0(this.f70609g, keyDeserializer);
    }

    /* JADX INFO: renamed from: J0 */
    private void m64137J0(DeserializationContext deserializationContext, MapReferringAccumulator mapReferringAccumulator, Object obj, UnresolvedForwardReference unresolvedForwardReference) throws MismatchedInputException {
        if (mapReferringAccumulator == null) {
            deserializationContext.m63028I0(this, "Unresolved forward reference but no identity info: " + unresolvedForwardReference, new Object[0]);
        }
        unresolvedForwardReference.m63860x().m64020a(mapReferringAccumulator.m64150a(unresolvedForwardReference, obj));
    }

    /* JADX INFO: renamed from: A0 */
    public Map m64138A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        PropertyBasedCreator propertyBasedCreator = this.f70657q;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, null);
        JsonDeserializer jsonDeserializer = this.f70653m;
        TypeDeserializer typeDeserializer = this.f70654n;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            strMo62011h = jsonParser.mo61993L0(JsonToken.FIELD_NAME) ? jsonParser.mo62011h() : null;
        }
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            IgnorePropertiesUtil.Checker checker = this.f70661u;
            if (checker == null || !checker.m65597b(strMo62011h)) {
                SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
                if (settableBeanPropertyM64003d == null) {
                    Object objMo63183a = this.f70651k.mo63183a(strMo62011h, deserializationContext);
                    try {
                        if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                            objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                        } else if (!this.f70611i) {
                            objDeserialize = this.f70610h.getNullValue(deserializationContext);
                        }
                        propertyValueBufferM64004e.m64012d(objMo63183a, objDeserialize);
                    } catch (Exception e3) {
                        m64076z0(deserializationContext, e3, this.f70609g.m63133s(), strMo62011h);
                        return null;
                    }
                } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                    jsonParser.mo62019j1();
                    try {
                        Map map = (Map) propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                        m64140C0(jsonParser, deserializationContext, map);
                        return map;
                    } catch (Exception e4) {
                        return (Map) m64076z0(deserializationContext, e4, this.f70609g.m63133s(), strMo62011h);
                    }
                }
            } else {
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        try {
            return (Map) propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
        } catch (Exception e5) {
            m64076z0(deserializationContext, e5, this.f70609g.m63133s(), strMo62011h);
            return null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    protected final boolean m64139B0(JavaType javaType, KeyDeserializer keyDeserializer) {
        JavaType javaTypeMo63132r;
        if (keyDeserializer == null || (javaTypeMo63132r = javaType.mo63132r()) == null) {
            return true;
        }
        Class clsM63133s = javaTypeMo63132r.m63133s();
        return (clsM63133s == String.class || clsM63133s == Object.class) && m64287x0(keyDeserializer);
    }

    /* JADX INFO: renamed from: C0 */
    protected final void m64140C0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        KeyDeserializer keyDeserializer = this.f70651k;
        JsonDeserializer jsonDeserializer = this.f70653m;
        TypeDeserializer typeDeserializer = this.f70654n;
        boolean z2 = jsonDeserializer.getObjectIdReader() != null;
        MapReferringAccumulator mapReferringAccumulator = z2 ? new MapReferringAccumulator(this.f70609g.mo63127m().m63133s(), map) : null;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            JsonToken jsonToken = JsonToken.FIELD_NAME;
            if (jsonTokenMo62014i != jsonToken) {
                if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
                    return;
                } else {
                    deserializationContext.m63042P0(this, jsonToken, null, new Object[0]);
                }
            }
            strMo62011h = jsonParser.mo62011h();
        }
        while (strMo62011h != null) {
            Object objMo63183a = keyDeserializer.mo63183a(strMo62011h, deserializationContext);
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            IgnorePropertiesUtil.Checker checker = this.f70661u;
            if (checker == null || !checker.m65597b(strMo62011h)) {
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                    } else if (!this.f70611i) {
                        objDeserialize = this.f70610h.getNullValue(deserializationContext);
                    }
                    if (z2) {
                        mapReferringAccumulator.m64151b(objMo63183a, objDeserialize);
                    } else {
                        map.put(objMo63183a, objDeserialize);
                    }
                } catch (UnresolvedForwardReference e3) {
                    m64137J0(deserializationContext, mapReferringAccumulator, objMo63183a, e3);
                } catch (Exception e4) {
                    m64076z0(deserializationContext, e4, map, strMo62011h);
                }
            } else {
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
    }

    /* JADX INFO: renamed from: D0 */
    protected final void m64141D0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        JsonDeserializer jsonDeserializer = this.f70653m;
        TypeDeserializer typeDeserializer = this.f70654n;
        boolean z2 = jsonDeserializer.getObjectIdReader() != null;
        MapReferringAccumulator mapReferringAccumulator = z2 ? new MapReferringAccumulator(this.f70609g.mo63127m().m63133s(), map) : null;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
                return;
            }
            JsonToken jsonToken = JsonToken.FIELD_NAME;
            if (jsonTokenMo62014i != jsonToken) {
                deserializationContext.m63042P0(this, jsonToken, null, new Object[0]);
            }
            strMo62011h = jsonParser.mo62011h();
        }
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            IgnorePropertiesUtil.Checker checker = this.f70661u;
            if (checker == null || !checker.m65597b(strMo62011h)) {
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                    } else if (!this.f70611i) {
                        objDeserialize = this.f70610h.getNullValue(deserializationContext);
                    }
                    if (z2) {
                        mapReferringAccumulator.m64151b(strMo62011h, objDeserialize);
                    } else {
                        map.put(strMo62011h, objDeserialize);
                    }
                } catch (UnresolvedForwardReference e3) {
                    m64137J0(deserializationContext, mapReferringAccumulator, strMo62011h, e3);
                } catch (Exception e4) {
                    m64076z0(deserializationContext, e4, map, strMo62011h);
                }
            } else {
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
    }

    /* JADX INFO: renamed from: E0 */
    protected final void m64142E0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        KeyDeserializer keyDeserializer = this.f70651k;
        JsonDeserializer jsonDeserializer = this.f70653m;
        TypeDeserializer typeDeserializer = this.f70654n;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
                return;
            }
            JsonToken jsonToken = JsonToken.FIELD_NAME;
            if (jsonTokenMo62014i != jsonToken) {
                deserializationContext.m63042P0(this, jsonToken, null, new Object[0]);
            }
            strMo62011h = jsonParser.mo62011h();
        }
        while (strMo62011h != null) {
            Object objMo63183a = keyDeserializer.mo63183a(strMo62011h, deserializationContext);
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            IgnorePropertiesUtil.Checker checker = this.f70661u;
            if (checker == null || !checker.m65597b(strMo62011h)) {
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        Object obj = map.get(objMo63183a);
                        if (obj != null) {
                            objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext, obj) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer, obj);
                        } else {
                            objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                        }
                        if (objDeserialize != obj) {
                            map.put(objMo63183a, objDeserialize);
                        }
                    } else if (!this.f70611i) {
                        map.put(objMo63183a, this.f70610h.getNullValue(deserializationContext));
                    }
                } catch (Exception e3) {
                    m64076z0(deserializationContext, e3, map, strMo62011h);
                }
            } else {
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
    }

    /* JADX INFO: renamed from: F0 */
    protected final void m64143F0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) throws IOException {
        String strMo62011h;
        Object objDeserialize;
        JsonDeserializer jsonDeserializer = this.f70653m;
        TypeDeserializer typeDeserializer = this.f70654n;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
            if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
                return;
            }
            JsonToken jsonToken = JsonToken.FIELD_NAME;
            if (jsonTokenMo62014i != jsonToken) {
                deserializationContext.m63042P0(this, jsonToken, null, new Object[0]);
            }
            strMo62011h = jsonParser.mo62011h();
        }
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            IgnorePropertiesUtil.Checker checker = this.f70661u;
            if (checker == null || !checker.m65597b(strMo62011h)) {
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        Object obj = map.get(strMo62011h);
                        if (obj != null) {
                            objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext, obj) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer, obj);
                        } else {
                            objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                        }
                        if (objDeserialize != obj) {
                            map.put(strMo62011h, objDeserialize);
                        }
                    } else if (!this.f70611i) {
                        map.put(strMo62011h, this.f70610h.getNullValue(deserializationContext));
                    }
                } catch (Exception e3) {
                    m64076z0(deserializationContext, e3, map, strMo62011h);
                }
            } else {
                jsonParser.mo61985B1();
            }
            strMo62011h = jsonParser.mo62013h1();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public Map deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f70657q != null) {
            return m64138A0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializer = this.f70656p;
        if (jsonDeserializer != null) {
            return (Map) this.f70655o.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (!this.f70658r) {
            return (Map) deserializationContext.m63063c0(m64146I0(), mo63687q0(), jsonParser, "no default constructor found", new Object[0]);
        }
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1 && iMo62017j != 2) {
            if (iMo62017j == 3) {
                return (Map) mo63645p(jsonParser, deserializationContext);
            }
            if (iMo62017j != 5) {
                return iMo62017j != 6 ? (Map) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser) : (Map) m64276r(jsonParser, deserializationContext);
            }
        }
        Map map = (Map) this.f70655o.mo63894z(deserializationContext);
        if (this.f70652l) {
            m64141D0(jsonParser, deserializationContext, map);
            return map;
        }
        m64140C0(jsonParser, deserializationContext, map);
        return map;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public Map deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) throws IOException {
        jsonParser.mo62044x1(map);
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i != JsonToken.START_OBJECT && jsonTokenMo62014i != JsonToken.FIELD_NAME) {
            return (Map) deserializationContext.m63069j0(m64146I0(), jsonParser);
        }
        if (this.f70652l) {
            m64143F0(jsonParser, deserializationContext, map);
            return map;
        }
        m64142E0(jsonParser, deserializationContext, map);
        return map;
    }

    /* JADX INFO: renamed from: I0 */
    public final Class m64146I0() {
        return this.f70609g.m63133s();
    }

    /* JADX INFO: renamed from: K0 */
    public void m64147K0(Set set) {
        if (set == null || set.size() == 0) {
            set = null;
        }
        this.f70659s = set;
        this.f70661u = IgnorePropertiesUtil.m65593a(set, this.f70660t);
    }

    /* JADX INFO: renamed from: L0 */
    public void m64148L0(Set set) {
        this.f70660t = set;
        this.f70661u = IgnorePropertiesUtil.m65593a(this.f70659s, set);
    }

    /* JADX INFO: renamed from: M0 */
    protected MapDeserializer m64149M0(KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider, Set set, Set set2) {
        return (this.f70651k == keyDeserializer && this.f70653m == jsonDeserializer && this.f70654n == typeDeserializer && this.f70610h == nullValueProvider && this.f70659s == set && this.f70660t == set2) ? this : new MapDeserializer(this, keyDeserializer, jsonDeserializer, typeDeserializer, nullValueProvider, set, set2);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bf A[PHI: r0
      0x00bf: PHI (r0v11 java.util.Set) = (r0v10 java.util.Set), (r0v10 java.util.Set), (r0v12 java.util.Set), (r0v12 java.util.Set) binds: [B:21:0x004b, B:23:0x0051, B:36:0x008d, B:38:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.std.MapDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.fasterxml.jackson.databind.KeyDeserializer] */
    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) throws InvalidDefinitionException {
        Set set;
        Set set2;
        AnnotatedMember annotatedMemberMo62967a;
        Set<String> setM61812e;
        Object objM63762a = this.f70651k;
        if (objM63762a == null) {
            objM63762a = deserializationContext.m63033L(this.f70609g.mo63132r(), beanProperty);
        } else if (objM63762a instanceof ContextualKeyDeserializer) {
            objM63762a = ((ContextualKeyDeserializer) objM63762a).m63762a(deserializationContext, beanProperty);
        }
        ?? r2 = objM63762a;
        JsonDeserializer jsonDeserializerM64267l0 = this.f70653m;
        if (beanProperty != null) {
            jsonDeserializerM64267l0 = m64267l0(deserializationContext, beanProperty, jsonDeserializerM64267l0);
        }
        JavaType javaTypeMo63127m = this.f70609g.mo63127m();
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializerM64267l0 == null ? deserializationContext.m63029J(javaTypeMo63127m, beanProperty) : deserializationContext.m63066f0(jsonDeserializerM64267l0, beanProperty, javaTypeMo63127m);
        TypeDeserializer typeDeserializerMo64786g = this.f70654n;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        TypeDeserializer typeDeserializer = typeDeserializerMo64786g;
        Set hashSet = this.f70659s;
        Set set3 = this.f70660t;
        AnnotationIntrospector annotationIntrospectorM63043Q = deserializationContext.m63043Q();
        if (!StdDeserializer.m64223G(annotationIntrospectorM63043Q, beanProperty) || (annotatedMemberMo62967a = beanProperty.mo62967a()) == null) {
            set = hashSet;
            set2 = set3;
        } else {
            DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
            JsonIgnoreProperties.Value valueMo62871M = annotationIntrospectorM63043Q.mo62871M(deserializationConfigMo62982m, annotatedMemberMo62967a);
            if (valueMo62871M != null) {
                Set setM61790g = valueMo62871M.m61790g();
                if (!setM61790g.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet() : new HashSet(hashSet);
                    Iterator it = setM61790g.iterator();
                    while (it.hasNext()) {
                        hashSet.add((String) it.next());
                    }
                }
            }
            JsonIncludeProperties.Value valueMo62874P = annotationIntrospectorM63043Q.mo62874P(deserializationConfigMo62982m, annotatedMemberMo62967a);
            if (valueMo62874P == null || (setM61812e = valueMo62874P.m61812e()) == null) {
                set = hashSet;
                set2 = set3;
            } else {
                HashSet hashSet2 = new HashSet();
                if (set3 == null) {
                    hashSet2 = new HashSet(setM61812e);
                } else {
                    for (String str : setM61812e) {
                        if (set3.contains(str)) {
                            hashSet2.add(str);
                        }
                    }
                }
                set2 = hashSet2;
                set = hashSet;
            }
        }
        return m64149M0(r2, typeDeserializer, jsonDeserializerM63029J, m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J), set, set2);
    }

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) throws InvalidDefinitionException {
        if (this.f70655o.mo63881m()) {
            JavaType javaTypeMo63868F = this.f70655o.mo63868F(deserializationContext.mo62982m());
            if (javaTypeMo63868F == null) {
                JavaType javaType = this.f70609g;
                deserializationContext.mo62987r(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", javaType, this.f70655o.getClass().getName()));
            }
            this.f70656p = m64269m0(deserializationContext, javaTypeMo63868F, null);
        } else if (this.f70655o.mo63879j()) {
            JavaType javaTypeMo63865C = this.f70655o.mo63865C(deserializationContext.mo62982m());
            if (javaTypeMo63865C == null) {
                JavaType javaType2 = this.f70609g;
                deserializationContext.mo62987r(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", javaType2, this.f70655o.getClass().getName()));
            }
            this.f70656p = m64269m0(deserializationContext, javaTypeMo63865C, null);
        }
        if (this.f70655o.mo63877g()) {
            this.f70657q = PropertyBasedCreator.m64001c(deserializationContext, this.f70655o, this.f70655o.mo63869G(deserializationContext.mo62982m()), deserializationContext.m63083v0(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this.f70652l = m64139B0(this.f70609g, this.f70651k);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64784e(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70653m == null && this.f70651k == null && this.f70654n == null && this.f70659s == null && this.f70660t == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Map;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70655o;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: r0 */
    public JavaType mo63688r0() {
        return this.f70609g;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70653m;
    }
}
