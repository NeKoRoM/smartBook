package org.jsoup.select;

import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes3.dex */
public class Collector {
    /* JADX INFO: renamed from: a */
    public static Elements m164744a(Evaluator evaluator, Element element) {
        evaluator.mo164749f();
        return (Elements) element.m164274g1().filter(evaluator.m164765b(element)).collect(Collectors.toCollection(new Supplier() { // from class: org.jsoup.select.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return new Elements();
            }
        }));
    }

    /* JADX INFO: renamed from: b */
    public static Element m164745b(Evaluator evaluator, Element element) {
        evaluator.mo164749f();
        return (Element) element.m164274g1().filter(evaluator.m164765b(element)).findFirst().orElse(null);
    }
}
