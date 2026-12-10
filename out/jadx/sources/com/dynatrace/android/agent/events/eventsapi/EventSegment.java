package com.dynatrace.android.agent.events.eventsapi;

import com.dynatrace.android.agent.CustomSegment;

/* JADX INFO: loaded from: classes5.dex */
public class EventSegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    private final String f68835o;

    public static class Builder {
    }

    /* JADX INFO: renamed from: C */
    public String m61379C() {
        return this.f68835o;
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new EventWriter().m61380a(this);
    }
}
