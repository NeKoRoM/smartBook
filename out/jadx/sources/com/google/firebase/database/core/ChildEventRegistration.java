package com.google.firebase.database.core;

import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes10.dex */
public class ChildEventRegistration extends EventRegistration {

    /* JADX INFO: renamed from: d */
    private final Repo f90289d;

    /* JADX INFO: renamed from: e */
    private final ChildEventListener f90290e;

    /* JADX INFO: renamed from: f */
    private final QuerySpec f90291f;

    /* JADX INFO: renamed from: com.google.firebase.database.core.ChildEventRegistration$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C119311 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90292a;

        static {
            int[] iArr = new int[Event.EventType.values().length];
            f90292a = iArr;
            try {
                iArr[Event.EventType.CHILD_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90292a[Event.EventType.CHILD_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90292a[Event.EventType.CHILD_MOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90292a[Event.EventType.CHILD_REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ChildEventRegistration(Repo repo, ChildEventListener childEventListener, QuerySpec querySpec) {
        this.f90289d = repo;
        this.f90290e = childEventListener;
        this.f90291f = querySpec;
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: a */
    public EventRegistration mo84107a(QuerySpec querySpec) {
        return new ChildEventRegistration(this.f90289d, this.f90290e, querySpec);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: b */
    public DataEvent mo84108b(Change change, QuerySpec querySpec) {
        return new DataEvent(change.m84654j(), this, InternalHelpers.m83718a(InternalHelpers.m83720c(this.f90289d, querySpec.m84693e().m84188h(change.m84653i())), change.m84655k()), change.m84657m() != null ? change.m84657m().m84779b() : null);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: c */
    public void mo84109c(DatabaseError databaseError) {
        this.f90290e.mo83671a(databaseError);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: d */
    public void mo84110d(DataEvent dataEvent) {
        if (m84176h()) {
            return;
        }
        int i3 = C119311.f90292a[dataEvent.m84658b().ordinal()];
        if (i3 == 1) {
            this.f90290e.mo83673c(dataEvent.m84661e(), dataEvent.m84660d());
            return;
        }
        if (i3 == 2) {
            this.f90290e.mo83672b(dataEvent.m84661e(), dataEvent.m84660d());
        } else if (i3 == 3) {
            this.f90290e.mo83674d(dataEvent.m84661e(), dataEvent.m84660d());
        } else {
            if (i3 != 4) {
                return;
            }
            this.f90290e.mo83675e(dataEvent.m84661e());
        }
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: e */
    public QuerySpec mo84111e() {
        return this.f90291f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ChildEventRegistration) {
            ChildEventRegistration childEventRegistration = (ChildEventRegistration) obj;
            if (childEventRegistration.f90290e.equals(this.f90290e) && childEventRegistration.f90289d.equals(this.f90289d) && childEventRegistration.f90291f.equals(this.f90291f)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: f */
    public boolean mo84112f(EventRegistration eventRegistration) {
        return (eventRegistration instanceof ChildEventRegistration) && ((ChildEventRegistration) eventRegistration).f90290e.equals(this.f90290e);
    }

    public int hashCode() {
        return (((this.f90290e.hashCode() * 31) + this.f90289d.hashCode()) * 31) + this.f90291f.hashCode();
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: i */
    public boolean mo84113i(Event.EventType eventType) {
        return eventType != Event.EventType.VALUE;
    }

    public String toString() {
        return "ChildEventRegistration";
    }
}
