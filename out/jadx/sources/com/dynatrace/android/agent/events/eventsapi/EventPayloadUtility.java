package com.dynatrace.android.agent.events.eventsapi;

import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public final class EventPayloadUtility {

    /* JADX INFO: renamed from: a */
    private static final String f68834a = Utility.m61508q("\"dt.send_timestamp\":");

    /* JADX INFO: renamed from: a */
    public static String m61378a(String str, long j3) {
        StringBuilder sb = new StringBuilder();
        String str2 = f68834a;
        sb.append(str2);
        sb.append("%%SEND_NOW%%");
        return str.replaceAll(sb.toString(), str2 + j3);
    }
}
