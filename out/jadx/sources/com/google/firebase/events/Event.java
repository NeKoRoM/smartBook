package com.google.firebase.events;

/* JADX INFO: loaded from: classes6.dex */
public class Event<T> {

    /* JADX INFO: renamed from: a */
    private final Class f90969a;

    /* JADX INFO: renamed from: b */
    private final Object f90970b;

    /* JADX INFO: renamed from: a */
    public Object m85028a() {
        return this.f90970b;
    }

    /* JADX INFO: renamed from: b */
    public Class m85029b() {
        return this.f90969a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f90969a, this.f90970b);
    }
}
