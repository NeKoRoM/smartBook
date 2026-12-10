package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes9.dex */
public class SelfMonitoringSegment extends CustomSegment {
    public SelfMonitoringSegment(String str, String str2, Session session, int i3) {
        super(str, 13, EventType.f68513u, 0L, session, i3);
        this.f68440a = Utility.m61506o(str2, 1000);
    }
}
