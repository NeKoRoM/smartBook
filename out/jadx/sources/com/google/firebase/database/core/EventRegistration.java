package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class EventRegistration {

    /* JADX INFO: renamed from: b */
    private EventRegistrationZombieListener f90324b;

    /* JADX INFO: renamed from: a */
    private AtomicBoolean f90323a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private boolean f90325c = false;

    /* JADX INFO: renamed from: a */
    public abstract EventRegistration mo84107a(QuerySpec querySpec);

    /* JADX INFO: renamed from: b */
    public abstract DataEvent mo84108b(Change change, QuerySpec querySpec);

    /* JADX INFO: renamed from: c */
    public abstract void mo84109c(DatabaseError databaseError);

    /* JADX INFO: renamed from: d */
    public abstract void mo84110d(DataEvent dataEvent);

    /* JADX INFO: renamed from: e */
    public abstract QuerySpec mo84111e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo84112f(EventRegistration eventRegistration);

    /* JADX INFO: renamed from: g */
    public boolean m84175g() {
        return this.f90325c;
    }

    /* JADX INFO: renamed from: h */
    public boolean m84176h() {
        return this.f90323a.get();
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo84113i(Event.EventType eventType);

    /* JADX INFO: renamed from: j */
    public void m84177j(boolean z2) {
        this.f90325c = z2;
    }

    /* JADX INFO: renamed from: k */
    public void m84178k(EventRegistrationZombieListener eventRegistrationZombieListener) {
        Utilities.m84587f(!m84176h());
        Utilities.m84587f(this.f90324b == null);
        this.f90324b = eventRegistrationZombieListener;
    }

    /* JADX INFO: renamed from: l */
    public void m84179l() {
        EventRegistrationZombieListener eventRegistrationZombieListener;
        if (!this.f90323a.compareAndSet(false, true) || (eventRegistrationZombieListener = this.f90324b) == null) {
            return;
        }
        eventRegistrationZombieListener.mo84180a(this);
        this.f90324b = null;
    }
}
