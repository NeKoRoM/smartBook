package org.jsoup.safety;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
public class Safelist {

    /* JADX INFO: renamed from: a */
    private final Set f186928a;

    /* JADX INFO: renamed from: b */
    private final Map f186929b;

    /* JADX INFO: renamed from: c */
    private final Map f186930c;

    /* JADX INFO: renamed from: d */
    private final Map f186931d;

    /* JADX INFO: renamed from: e */
    private boolean f186932e;

    /* JADX INFO: loaded from: classes7.dex */
    static class AttributeKey extends TypedValue {
        AttributeKey(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: a */
        static AttributeKey m164742a(String str) {
            return new AttributeKey(Normalizer.m164112a(str));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class AttributeValue extends TypedValue {
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class Protocol extends TypedValue {
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class TagName extends TypedValue {
        TagName(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: a */
        static TagName m164743a(String str) {
            return new TagName(Normalizer.m164112a(str));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class TypedValue {

        /* JADX INFO: renamed from: a */
        private final String f186933a;

        TypedValue(String str) {
            Validate.m164101i(str);
            this.f186933a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TypedValue typedValue = (TypedValue) obj;
            String str = this.f186933a;
            if (str == null) {
                return typedValue.f186933a == null;
            }
            return str.equals(typedValue.f186933a);
        }

        public int hashCode() {
            String str = this.f186933a;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return this.f186933a;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m164737d(String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    /* JADX INFO: renamed from: e */
    private boolean m164738e(Element element, Attribute attribute, Set set) {
        String strMo164328a = element.mo164328a(attribute.getKey());
        if (strMo164328a.length() == 0) {
            strMo164328a = attribute.getValue();
        }
        if (!this.f186932e) {
            attribute.setValue(strMo164328a);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String string = ((Protocol) it.next()).toString();
            if (!string.equals("#")) {
                if (Normalizer.m164112a(strMo164328a).startsWith(string + StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                    return true;
                }
            } else if (m164737d(strMo164328a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public Attributes m164739a(String str) {
        Attributes attributes = new Attributes();
        TagName tagNameM164743a = TagName.m164743a(str);
        if (this.f186930c.containsKey(tagNameM164743a)) {
            for (Map.Entry entry : ((Map) this.f186930c.get(tagNameM164743a)).entrySet()) {
                attributes.m164160F(((AttributeKey) entry.getKey()).toString(), ((AttributeValue) entry.getValue()).toString());
            }
        }
        return attributes;
    }

    /* JADX INFO: renamed from: b */
    public boolean m164740b(String str, Element element, Attribute attribute) {
        TagName tagNameM164743a = TagName.m164743a(str);
        AttributeKey attributeKeyM164742a = AttributeKey.m164742a(attribute.getKey());
        Set set = (Set) this.f186929b.get(tagNameM164743a);
        if (set != null && set.contains(attributeKeyM164742a)) {
            if (!this.f186931d.containsKey(tagNameM164743a)) {
                return true;
            }
            Map map = (Map) this.f186931d.get(tagNameM164743a);
            return !map.containsKey(attributeKeyM164742a) || m164738e(element, attribute, (Set) map.get(attributeKeyM164742a));
        }
        if (((Map) this.f186930c.get(tagNameM164743a)) != null) {
            Attributes attributesM164739a = m164739a(str);
            String key = attribute.getKey();
            if (attributesM164739a.m164175x(key)) {
                return attributesM164739a.m164173v(key).equals(attribute.getValue());
            }
        }
        return !str.equals(":all") && m164740b(":all", element, attribute);
    }

    /* JADX INFO: renamed from: c */
    public boolean m164741c(String str) {
        return this.f186928a.contains(TagName.m164743a(str));
    }
}
