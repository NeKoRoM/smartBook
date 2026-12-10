package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Context;
import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.logging.LogWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class EventRaiser {

    /* JADX INFO: renamed from: a */
    private final EventTarget f90699a;

    /* JADX INFO: renamed from: b */
    private final LogWrapper f90700b;

    public EventRaiser(Context context) {
        this.f90699a = context.m84158o();
        this.f90700b = context.m84159q("EventRaiser");
    }

    /* JADX INFO: renamed from: b */
    public void m84670b(List list) {
        if (this.f90700b.m84764f()) {
            this.f90700b.m84761b("Raising " + list.size() + " event(s)", new Object[0]);
        }
        final ArrayList arrayList = new ArrayList(list);
        this.f90699a.mo83771b(new Runnable() { // from class: com.google.firebase.database.core.view.EventRaiser.1
            @Override // java.lang.Runnable
            public void run() {
                for (Event event : arrayList) {
                    if (EventRaiser.this.f90700b.m84764f()) {
                        EventRaiser.this.f90700b.m84761b("Raising " + event.toString(), new Object[0]);
                    }
                    event.mo84642a();
                }
            }
        });
    }
}
