package com.google.firebase.database.core.view;

import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EventGenerator {

    /* JADX INFO: renamed from: a */
    private final QuerySpec f90696a;

    /* JADX INFO: renamed from: b */
    private final Index f90697b;

    public EventGenerator(QuerySpec querySpec) {
        this.f90696a = querySpec;
        this.f90697b = querySpec.m84691c();
    }

    /* JADX INFO: renamed from: b */
    private Comparator m84664b() {
        return new Comparator<Change>() { // from class: com.google.firebase.database.core.view.EventGenerator.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Change change, Change change2) {
                Utilities.m84587f((change.m84653i() == null || change2.m84653i() == null) ? false : true);
                return EventGenerator.this.f90697b.compare(new NamedNode(change.m84653i(), change.m84655k().m84850h()), new NamedNode(change2.m84653i(), change2.m84655k().m84850h()));
            }
        };
    }

    /* JADX INFO: renamed from: c */
    private DataEvent m84665c(Change change, EventRegistration eventRegistration, IndexedNode indexedNode) {
        if (!change.m84654j().equals(Event.EventType.VALUE) && !change.m84654j().equals(Event.EventType.CHILD_REMOVED)) {
            change = change.m84652a(indexedNode.m84851j(change.m84653i(), change.m84655k().m84850h(), this.f90697b));
        }
        return eventRegistration.mo84108b(change, this.f90696a);
    }

    /* JADX INFO: renamed from: e */
    private void m84666e(List list, Event.EventType eventType, List list2, List list3, IndexedNode indexedNode) {
        ArrayList<Change> arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Change change = (Change) it.next();
            if (change.m84654j().equals(eventType)) {
                arrayList.add(change);
            }
        }
        Collections.sort(arrayList, m84664b());
        for (Change change2 : arrayList) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                EventRegistration eventRegistration = (EventRegistration) it2.next();
                if (eventRegistration.mo84113i(eventType)) {
                    list.add(m84665c(change2, eventRegistration, indexedNode));
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public List m84667d(List list, IndexedNode indexedNode, List list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Change change = (Change) it.next();
            if (change.m84654j().equals(Event.EventType.CHILD_CHANGED) && this.f90697b.m84839d(change.m84656l().m84850h(), change.m84655k().m84850h())) {
                arrayList2.add(Change.m84648f(change.m84653i(), change.m84655k()));
            }
        }
        m84666e(arrayList, Event.EventType.CHILD_REMOVED, list, list2, indexedNode);
        m84666e(arrayList, Event.EventType.CHILD_ADDED, list, list2, indexedNode);
        m84666e(arrayList, Event.EventType.CHILD_MOVED, arrayList2, list2, indexedNode);
        m84666e(arrayList, Event.EventType.CHILD_CHANGED, list, list2, indexedNode);
        m84666e(arrayList, Event.EventType.VALUE, list, list2, indexedNode);
        return arrayList;
    }
}
