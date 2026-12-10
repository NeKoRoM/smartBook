package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes5.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    public Elements(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: a */
    public String m164755a(String str) {
        for (Element element : this) {
            if (element.m164358u(str)) {
                return element.mo164329c(str);
            }
        }
        return "";
    }

    @Override // java.util.ArrayList
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Elements clone() {
        Elements elements = new Elements(size());
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            elements.add(it.next().mo164202r0());
        }
        return elements;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m164759f();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public String m164757d() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        for (Element element : this) {
            if (sbM164116b.length() != 0) {
                sbM164116b.append("\n");
            }
            sbM164116b.append(element.mo164197G());
        }
        return StringUtil.m164128n(sbM164116b);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Element remove(int i3) {
        Element element = (Element) super.remove(i3);
        element.m164342Q();
        return element;
    }

    /* JADX INFO: renamed from: f */
    public Elements m164759f() {
        Iterator<Element> it = iterator();
        while (it.hasNext()) {
            it.next().m164342Q();
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public Elements m164760m(String str) {
        return Selector.m164791a(str, this);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Element set(int i3, Element element) {
        Validate.m164101i(element);
        Element element2 = (Element) super.set(i3, element);
        element2.m164345U(element);
        return element2;
    }

    /* JADX INFO: renamed from: o */
    public String m164762o() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        for (Element element : this) {
            if (sbM164116b.length() != 0) {
                sbM164116b.append(" ");
            }
            sbM164116b.append(element.m164280j1());
        }
        return StringUtil.m164128n(sbM164116b);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = super.indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate predicate) {
        Iterator<Element> it = iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (predicate.test(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.ArrayList, java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        for (int i3 = 0; i3 < size(); i3++) {
            set(i3, (Element) unaryOperator.apply(get(i3)));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        Iterator<Element> it = iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return m164757d();
    }
}
