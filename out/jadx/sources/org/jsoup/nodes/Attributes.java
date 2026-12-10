package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.ParseSettings;

/* JADX INFO: loaded from: classes10.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {

    /* JADX INFO: renamed from: b */
    private int f186549b = 0;

    /* JADX INFO: renamed from: c */
    String[] f186550c = new String[3];

    /* JADX INFO: renamed from: d */
    Object[] f186551d = new Object[3];

    /* JADX INFO: loaded from: classes.dex */
    private static class Dataset extends AbstractMap<String, String> {

        /* JADX INFO: renamed from: b */
        private final Attributes f186555b;

        /* JADX INFO: loaded from: classes3.dex */
        private class DatasetIterator implements Iterator<Map.Entry<String, String>> {

            /* JADX INFO: renamed from: b */
            private Iterator f186556b;

            /* JADX INFO: renamed from: c */
            private Attribute f186557c;

            private DatasetIterator() {
                this.f186556b = Dataset.this.f186555b.iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return new Attribute(this.f186557c.getKey().substring(5), this.f186557c.getValue());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.f186556b.hasNext()) {
                    Attribute attribute = (Attribute) this.f186556b.next();
                    this.f186557c = attribute;
                    if (attribute.m164145m()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                Dataset.this.f186555b.m164163L(this.f186557c.getKey());
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        private class EntrySet extends AbstractSet<Map.Entry<String, String>> {
            private EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new DatasetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i3 = 0;
                while (new DatasetIterator().hasNext()) {
                    i3++;
                }
                return i3;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String put(String str, String str2) {
            String strM164157p = Attributes.m164157p(str);
            String strM164172u = this.f186555b.m164174w(strM164157p) ? this.f186555b.m164172u(strM164157p) : null;
            this.f186555b.m164160F(strM164157p, str2);
            return strM164172u;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new EntrySet();
        }
    }

    /* JADX INFO: renamed from: B */
    private int m164147B(String str) {
        Validate.m164101i(str);
        for (int i3 = 0; i3 < this.f186549b; i3++) {
            if (str.equalsIgnoreCase(this.f186550c[i3])) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    static String m164148C(String str) {
        return '/' + str;
    }

    /* JADX INFO: renamed from: D */
    static boolean m164149D(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m164150I(int i3) {
        Validate.m164094b(i3 >= this.f186549b);
        int i4 = (this.f186549b - i3) - 1;
        if (i4 > 0) {
            String[] strArr = this.f186550c;
            int i5 = i3 + 1;
            System.arraycopy(strArr, i5, strArr, i3, i4);
            Object[] objArr = this.f186551d;
            System.arraycopy(objArr, i5, objArr, i3, i4);
        }
        int i6 = this.f186549b - 1;
        this.f186549b = i6;
        this.f186550c[i6] = null;
        this.f186551d[i6] = null;
    }

    /* JADX INFO: renamed from: h */
    private void m164154h(String str, Object obj) {
        m164155m(this.f186549b + 1);
        String[] strArr = this.f186550c;
        int i3 = this.f186549b;
        strArr[i3] = str;
        this.f186551d[i3] = obj;
        this.f186549b = i3 + 1;
    }

    /* JADX INFO: renamed from: m */
    private void m164155m(int i3) {
        Validate.m164095c(i3 >= this.f186549b);
        String[] strArr = this.f186550c;
        int length = strArr.length;
        if (length >= i3) {
            return;
        }
        int i4 = length >= 3 ? this.f186549b * 2 : 3;
        if (i3 <= i4) {
            i3 = i4;
        }
        this.f186550c = (String[]) Arrays.copyOf(strArr, i3);
        this.f186551d = Arrays.copyOf(this.f186551d, i3);
    }

    /* JADX INFO: renamed from: n */
    static String m164156n(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static String m164157p(String str) {
        return "data-" + str;
    }

    /* JADX INFO: renamed from: A */
    int m164158A(String str) {
        Validate.m164101i(str);
        for (int i3 = 0; i3 < this.f186549b; i3++) {
            if (str.equals(this.f186550c[i3])) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: E */
    public void m164159E() {
        for (int i3 = 0; i3 < this.f186549b; i3++) {
            if (!m164149D(this.f186550c[i3])) {
                String[] strArr = this.f186550c;
                strArr[i3] = Normalizer.m164112a(strArr[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public Attributes m164160F(String str, String str2) {
        Validate.m164101i(str);
        int iM164158A = m164158A(str);
        if (iM164158A != -1) {
            this.f186551d[iM164158A] = str2;
        } else {
            m164167e(str, str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: G */
    public Attributes m164161G(Attribute attribute) {
        Validate.m164101i(attribute);
        m164160F(attribute.getKey(), attribute.getValue());
        attribute.f186548d = this;
        return this;
    }

    /* JADX INFO: renamed from: H */
    void m164162H(String str, String str2) {
        int iM164147B = m164147B(str);
        if (iM164147B == -1) {
            m164167e(str, str2);
            return;
        }
        this.f186551d[iM164147B] = str2;
        if (this.f186550c[iM164147B].equals(str)) {
            return;
        }
        this.f186550c[iM164147B] = str;
    }

    /* JADX INFO: renamed from: L */
    public void m164163L(String str) {
        int iM164158A = m164158A(str);
        if (iM164158A != -1) {
            m164150I(iM164158A);
        }
    }

    /* JADX INFO: renamed from: M */
    public Object m164164M(String str) {
        Validate.m164101i(str);
        if (m164174w("/jsoup.userdata")) {
            return m164165N().get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    Map m164165N() {
        int iM164158A = m164158A("/jsoup.userdata");
        if (iM164158A != -1) {
            return (Map) this.f186551d[iM164158A];
        }
        HashMap map = new HashMap();
        m164154h("/jsoup.userdata", map);
        return map;
    }

    /* JADX INFO: renamed from: O */
    public Attributes m164166O(String str, Object obj) {
        Validate.m164101i(str);
        m164165N().put(str, obj);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public Attributes m164167e(String str, String str2) {
        m164154h(str, str2);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attributes attributes = (Attributes) obj;
        if (this.f186549b != attributes.f186549b) {
            return false;
        }
        for (int i3 = 0; i3 < this.f186549b; i3++) {
            int iM164158A = attributes.m164158A(this.f186550c[i3]);
            if (iM164158A == -1) {
                return false;
            }
            Object obj2 = this.f186551d[i3];
            Object obj3 = attributes.f186551d[iM164158A];
            if (obj2 == null) {
                if (obj3 != null) {
                    return false;
                }
            } else if (!obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public void m164168f(Attributes attributes) {
        if (attributes.size() == 0) {
            return;
        }
        m164155m(this.f186549b + attributes.f186549b);
        boolean z2 = this.f186549b != 0;
        for (Attribute attribute : attributes) {
            if (z2) {
                m164161G(attribute);
            } else {
                m164167e(attribute.getKey(), attribute.getValue());
            }
        }
    }

    public int hashCode() {
        return (((this.f186549b * 31) + Arrays.hashCode(this.f186550c)) * 31) + Arrays.hashCode(this.f186551d);
    }

    public boolean isEmpty() {
        return this.f186549b == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new Iterator<Attribute>() { // from class: org.jsoup.nodes.Attributes.1

            /* JADX INFO: renamed from: b */
            int f186552b;

            /* JADX INFO: renamed from: c */
            int f186553c = 0;

            {
                this.f186552b = Attributes.this.f186549b;
            }

            /* JADX INFO: renamed from: a */
            private void m164178a() {
                if (Attributes.this.f186549b != this.f186552b) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Attribute next() {
                m164178a();
                if (this.f186553c >= Attributes.this.f186549b) {
                    throw new NoSuchElementException();
                }
                Attributes attributes = Attributes.this;
                String[] strArr = attributes.f186550c;
                int i3 = this.f186553c;
                Attribute attribute = new Attribute(strArr[i3], (String) attributes.f186551d[i3], attributes);
                this.f186553c++;
                return attribute;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m164178a();
                while (this.f186553c < Attributes.this.f186549b && Attributes.m164149D(Attributes.this.f186550c[this.f186553c])) {
                    this.f186553c++;
                }
                return this.f186553c < Attributes.this.f186549b;
            }

            @Override // java.util.Iterator
            public void remove() {
                Attributes attributes = Attributes.this;
                int i3 = this.f186553c - 1;
                this.f186553c = i3;
                attributes.m164150I(i3);
                this.f186552b--;
            }
        };
    }

    /* JADX INFO: renamed from: l */
    public List m164169l() {
        ArrayList arrayList = new ArrayList(this.f186549b);
        for (int i3 = 0; i3 < this.f186549b; i3++) {
            if (!m164149D(this.f186550c[i3])) {
                arrayList.add(new Attribute(this.f186550c[i3], (String) this.f186551d[i3], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.f186549b = this.f186549b;
            attributes.f186550c = (String[]) Arrays.copyOf(this.f186550c, this.f186549b);
            attributes.f186551d = Arrays.copyOf(this.f186551d, this.f186549b);
            return attributes;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX INFO: renamed from: s */
    public int m164171s(ParseSettings parseSettings) {
        String str;
        int i3 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zM164555e = parseSettings.m164555e();
        int i4 = 0;
        while (i3 < this.f186550c.length) {
            int i5 = i3 + 1;
            int i6 = i5;
            while (true) {
                String[] strArr = this.f186550c;
                if (i6 >= strArr.length || (str = strArr[i6]) == null) {
                    break;
                }
                if (zM164555e && strArr[i3].equals(str)) {
                    i4++;
                    m164150I(i6);
                    i6--;
                } else if (!zM164555e) {
                    String[] strArr2 = this.f186550c;
                    if (strArr2[i3].equalsIgnoreCase(strArr2[i6])) {
                        i4++;
                        m164150I(i6);
                        i6--;
                    }
                }
                i6++;
            }
            i3 = i5;
        }
        return i4;
    }

    public int size() {
        return this.f186549b;
    }

    public String toString() {
        return m164176y();
    }

    /* JADX INFO: renamed from: u */
    public String m164172u(String str) {
        int iM164158A = m164158A(str);
        return iM164158A == -1 ? "" : m164156n(this.f186551d[iM164158A]);
    }

    /* JADX INFO: renamed from: v */
    public String m164173v(String str) {
        int iM164147B = m164147B(str);
        return iM164147B == -1 ? "" : m164156n(this.f186551d[iM164147B]);
    }

    /* JADX INFO: renamed from: w */
    public boolean m164174w(String str) {
        return m164158A(str) != -1;
    }

    /* JADX INFO: renamed from: x */
    public boolean m164175x(String str) {
        return m164147B(str) != -1;
    }

    /* JADX INFO: renamed from: y */
    public String m164176y() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        try {
            m164177z(sbM164116b, new Document("").m164203s1());
            return StringUtil.m164128n(sbM164116b);
        } catch (IOException e3) {
            throw new SerializationException(e3);
        }
    }

    /* JADX INFO: renamed from: z */
    final void m164177z(Appendable appendable, Document.OutputSettings outputSettings) {
        String strM164134c;
        int i3 = this.f186549b;
        for (int i4 = 0; i4 < i3; i4++) {
            if (!m164149D(this.f186550c[i4]) && (strM164134c = Attribute.m164134c(this.f186550c[i4], outputSettings.m164222p())) != null) {
                Attribute.m164136i(strM164134c, (String) this.f186551d[i4], appendable.append(' '), outputSettings);
            }
        }
    }
}
