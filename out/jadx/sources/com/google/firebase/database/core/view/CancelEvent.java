package com.google.firebase.database.core.view;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes3.dex */
public class CancelEvent implements Event {

    /* JADX INFO: renamed from: a */
    private final Path f90678a;

    /* JADX INFO: renamed from: b */
    private final EventRegistration f90679b;

    /* JADX INFO: renamed from: c */
    private final DatabaseError f90680c;

    public CancelEvent(EventRegistration eventRegistration, DatabaseError databaseError, Path path) {
        this.f90679b = eventRegistration;
        this.f90678a = path;
        this.f90680c = databaseError;
    }

    @Override // com.google.firebase.database.core.view.Event
    /* JADX INFO: renamed from: a */
    public void mo84642a() {
        this.f90679b.mo84109c(this.f90680c);
    }

    /* JADX INFO: renamed from: b */
    public Path m84643b() {
        return this.f90678a;
    }

    @Override // com.google.firebase.database.core.view.Event
    public String toString() {
        return m84643b() + ":CANCEL";
    }
}
