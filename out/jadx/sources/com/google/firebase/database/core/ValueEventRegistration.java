package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes10.dex */
public class ValueEventRegistration extends EventRegistration {

    /* JADX INFO: renamed from: d */
    private final Repo f90546d;

    /* JADX INFO: renamed from: e */
    private final ValueEventListener f90547e;

    /* JADX INFO: renamed from: f */
    private final QuerySpec f90548f;

    public ValueEventRegistration(Repo repo, ValueEventListener valueEventListener, QuerySpec querySpec) {
        this.f90546d = repo;
        this.f90547e = valueEventListener;
        this.f90548f = querySpec;
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: a */
    public EventRegistration mo84107a(QuerySpec querySpec) {
        return new ValueEventRegistration(this.f90546d, this.f90547e, querySpec);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: b */
    public DataEvent mo84108b(Change change, QuerySpec querySpec) {
        return new DataEvent(Event.EventType.VALUE, this, InternalHelpers.m83718a(InternalHelpers.m83720c(this.f90546d, querySpec.m84693e()), change.m84655k()), null);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: c */
    public void mo84109c(DatabaseError databaseError) {
        this.f90547e.mo83700a(databaseError);
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: d */
    public void mo84110d(DataEvent dataEvent) {
        if (m84176h()) {
            return;
        }
        this.f90547e.mo83701b(dataEvent.m84661e());
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: e */
    public QuerySpec mo84111e() {
        return this.f90548f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ValueEventRegistration) {
            ValueEventRegistration valueEventRegistration = (ValueEventRegistration) obj;
            if (valueEventRegistration.f90547e.equals(this.f90547e) && valueEventRegistration.f90546d.equals(this.f90546d) && valueEventRegistration.f90548f.equals(this.f90548f)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: f */
    public boolean mo84112f(EventRegistration eventRegistration) {
        return (eventRegistration instanceof ValueEventRegistration) && ((ValueEventRegistration) eventRegistration).f90547e.equals(this.f90547e);
    }

    public int hashCode() {
        return (((this.f90547e.hashCode() * 31) + this.f90546d.hashCode()) * 31) + this.f90548f.hashCode();
    }

    @Override // com.google.firebase.database.core.EventRegistration
    /* JADX INFO: renamed from: i */
    public boolean mo84113i(Event.EventType eventType) {
        return eventType == Event.EventType.VALUE;
    }

    public String toString() {
        return "ValueEventRegistration";
    }
}
