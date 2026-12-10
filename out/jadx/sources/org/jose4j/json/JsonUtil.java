package org.jose4j.json;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jose4j.json.internal.json_simple.JSONValue;
import org.jose4j.json.internal.json_simple.parser.ContainerFactory;
import org.jose4j.json.internal.json_simple.parser.JSONParser;
import org.jose4j.json.internal.json_simple.parser.ParseException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes12.dex */
public class JsonUtil {

    /* JADX INFO: renamed from: a */
    private static final ContainerFactory f186297a = new ContainerFactory() { // from class: org.jose4j.json.JsonUtil.1
        @Override // org.jose4j.json.internal.json_simple.parser.ContainerFactory
        /* JADX INFO: renamed from: a */
        public Map mo163845a() {
            return new DupeKeyDisallowingLinkedHashMap();
        }

        @Override // org.jose4j.json.internal.json_simple.parser.ContainerFactory
        /* JADX INFO: renamed from: b */
        public List mo163846b() {
            return new ArrayList();
        }
    };

    /* JADX INFO: loaded from: classes5.dex */
    static class DupeKeyDisallowingLinkedHashMap extends LinkedHashMap<String, Object> {
        DupeKeyDisallowingLinkedHashMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object put(String str, Object obj) {
            if (!containsKey(str)) {
                return super.put(str, obj);
            }
            throw new IllegalArgumentException("An entry for '" + str + "' already exists. Names must be unique.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map m163843a(String str) throws JoseException {
        try {
            Object objM163875f = new JSONParser().m163875f(str, f186297a);
            if (objM163875f != null) {
                return (Map) objM163875f;
            }
            throw new JoseException("Parsing returned null");
        } catch (ClassCastException e3) {
            throw new JoseException("Expecting a JSON object at the root but " + e3, e3);
        } catch (IllegalArgumentException e4) {
            e = e4;
            throw new JoseException("Parsing error: " + e, e);
        } catch (ParseException e5) {
            e = e5;
            throw new JoseException("Parsing error: " + e, e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m163844b(Map map) {
        return JSONValue.m163867c(map);
    }
}
