package org.jsoup.select;

import java.util.IdentityHashMap;
import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
public class Selector {

    /* JADX INFO: loaded from: classes4.dex */
    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String str) {
            super(str);
        }

        public SelectorParseException(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Elements m164791a(String str, Iterable iterable) {
        Validate.m164099g(str);
        Validate.m164101i(iterable);
        Evaluator evaluatorM164788t = QueryParser.m164788t(str);
        Elements elements = new Elements();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            for (Element element : m164793c(evaluatorM164788t, (Element) it.next())) {
                if (identityHashMap.put(element, Boolean.TRUE) == null) {
                    elements.add(element);
                }
            }
        }
        return elements;
    }

    /* JADX INFO: renamed from: b */
    public static Elements m164792b(String str, Element element) {
        Validate.m164099g(str);
        return m164793c(QueryParser.m164788t(str), element);
    }

    /* JADX INFO: renamed from: c */
    public static Elements m164793c(Evaluator evaluator, Element element) {
        Validate.m164101i(evaluator);
        Validate.m164101i(element);
        return Collector.m164744a(evaluator, element);
    }
}
