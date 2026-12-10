package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class ChildChangeAccumulator {

    /* JADX INFO: renamed from: a */
    private final Map f90735a = new HashMap();

    /* JADX INFO: renamed from: a */
    public List m84726a() {
        return new ArrayList(this.f90735a.values());
    }

    /* JADX INFO: renamed from: b */
    public void m84727b(Change change) {
        Event.EventType eventTypeM84654j = change.m84654j();
        ChildKey childKeyM84653i = change.m84653i();
        Event.EventType eventType = Event.EventType.CHILD_ADDED;
        Utilities.m84588g(eventTypeM84654j == eventType || eventTypeM84654j == Event.EventType.CHILD_CHANGED || eventTypeM84654j == Event.EventType.CHILD_REMOVED, "Only child changes supported for tracking");
        Utilities.m84587f(true ^ change.m84653i().m84783k());
        if (!this.f90735a.containsKey(childKeyM84653i)) {
            this.f90735a.put(change.m84653i(), change);
            return;
        }
        Change change2 = (Change) this.f90735a.get(childKeyM84653i);
        Event.EventType eventTypeM84654j2 = change2.m84654j();
        if (eventTypeM84654j == eventType && eventTypeM84654j2 == Event.EventType.CHILD_REMOVED) {
            this.f90735a.put(change.m84653i(), Change.m84646d(childKeyM84653i, change.m84655k(), change2.m84655k()));
            return;
        }
        Event.EventType eventType2 = Event.EventType.CHILD_REMOVED;
        if (eventTypeM84654j == eventType2 && eventTypeM84654j2 == eventType) {
            this.f90735a.remove(childKeyM84653i);
            return;
        }
        if (eventTypeM84654j == eventType2 && eventTypeM84654j2 == Event.EventType.CHILD_CHANGED) {
            this.f90735a.put(childKeyM84653i, Change.m84649g(childKeyM84653i, change2.m84656l()));
            return;
        }
        Event.EventType eventType3 = Event.EventType.CHILD_CHANGED;
        if (eventTypeM84654j == eventType3 && eventTypeM84654j2 == eventType) {
            this.f90735a.put(childKeyM84653i, Change.m84644b(childKeyM84653i, change.m84655k()));
            return;
        }
        if (eventTypeM84654j == eventType3 && eventTypeM84654j2 == eventType3) {
            this.f90735a.put(childKeyM84653i, Change.m84646d(childKeyM84653i, change.m84655k(), change2.m84656l()));
            return;
        }
        throw new IllegalStateException("Illegal combination of changes: " + change + " occurred after " + change2);
    }
}
