package com.dynatrace.android.agent.events.eventsapi;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes5.dex */
public class EventWriter {
    /* JADX INFO: renamed from: a */
    public StringBuilder m61380a(EventSegment eventSegment) {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(eventSegment.m60976i().m61049b());
        sb.append(C14170v8.i.f104244c);
        sb.append("pl");
        sb.append(C14170v8.i.f104242b);
        sb.append(eventSegment.m61379C());
        return sb;
    }
}
