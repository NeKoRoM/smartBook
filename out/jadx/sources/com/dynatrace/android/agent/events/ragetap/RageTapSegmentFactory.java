package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.ragetap.detection.RageTap;

/* JADX INFO: loaded from: classes12.dex */
public class RageTapSegmentFactory {
    /* JADX INFO: renamed from: a */
    public RageTapSegment m61455a(RageTap rageTap, String str, Session session, int i3) {
        long jM61328i = session.m61328i();
        long jM61639a = rageTap.m61621a().m61637a().m61639a() - jM61328i;
        return new RageTapSegment.Builder().m61448i(str).m61454o(session).m61453n(i3).m61452m(Utility.m61494c()).m61449j(jM61639a).m61450k((rageTap.m61622b().m61638b().m61639a() - jM61639a) - jM61328i).m61451l(rageTap.m61623c()).m61447h();
    }
}
