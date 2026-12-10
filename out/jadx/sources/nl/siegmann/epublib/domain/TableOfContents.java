package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes13.dex */
public class TableOfContents implements Serializable {

    /* JADX INFO: renamed from: b */
    private List f184260b;

    public TableOfContents() {
        this(new ArrayList());
    }

    public TableOfContents(List list) {
        this.f184260b = list;
    }

    /* JADX INFO: renamed from: a */
    public List m161834a(int i3) {
        return CollectionsKt.m151096J0(m161835b(i3, this.f184260b), new Function1() { // from class: nl.siegmann.epublib.domain.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((TOCReference) obj).m161804b();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public List m161835b(int i3, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TOCReference tOCReference = (TOCReference) it.next();
            if (tOCReference.m161831e(i3).isEmpty()) {
                arrayList.add(tOCReference);
            } else {
                arrayList.addAll(tOCReference.m161831e(i3));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public List m161836c() {
        return this.f184260b;
    }
}
