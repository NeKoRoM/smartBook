package com.google.firebase.database.core.view;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes3.dex */
public class DataEvent implements Event {

    /* JADX INFO: renamed from: a */
    private final Event.EventType f90686a;

    /* JADX INFO: renamed from: b */
    private final EventRegistration f90687b;

    /* JADX INFO: renamed from: c */
    private final DataSnapshot f90688c;

    /* JADX INFO: renamed from: d */
    private final String f90689d;

    public DataEvent(Event.EventType eventType, EventRegistration eventRegistration, DataSnapshot dataSnapshot, String str) {
        this.f90686a = eventType;
        this.f90687b = eventRegistration;
        this.f90688c = dataSnapshot;
        this.f90689d = str;
    }

    @Override // com.google.firebase.database.core.view.Event
    /* JADX INFO: renamed from: a */
    public void mo84642a() {
        this.f90687b.mo84110d(this);
    }

    /* JADX INFO: renamed from: b */
    public Event.EventType m84658b() {
        return this.f90686a;
    }

    /* JADX INFO: renamed from: c */
    public Path m84659c() {
        Path pathM83735e = this.f90688c.m83679d().m83735e();
        return this.f90686a == Event.EventType.VALUE ? pathM83735e : pathM83735e.m84193p();
    }

    /* JADX INFO: renamed from: d */
    public String m84660d() {
        return this.f90689d;
    }

    /* JADX INFO: renamed from: e */
    public DataSnapshot m84661e() {
        return this.f90688c;
    }

    @Override // com.google.firebase.database.core.view.Event
    public String toString() {
        if (this.f90686a == Event.EventType.VALUE) {
            return m84659c() + ": " + this.f90686a + ": " + this.f90688c.m83681f(true);
        }
        return m84659c() + ": " + this.f90686a + ": { " + this.f90688c.m83678c() + ": " + this.f90688c.m83681f(true) + " }";
    }
}
