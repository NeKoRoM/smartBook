package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.util.Utility;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes.dex */
public class RageTapEventWriter {
    /* JADX INFO: renamed from: a */
    public StringBuilder m61434a(RageTapSegment rageTapSegment) {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(rageTapSegment.m60976i().m61049b());
        if (rageTapSegment.m61436C() != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("na");
            sb.append(C14170v8.i.f104242b);
            sb.append(Utility.m61508q(rageTapSegment.m60978k()));
        }
        sb.append(C14170v8.i.f104244c);
        sb.append("s0");
        sb.append(C14170v8.i.f104242b);
        sb.append(rageTapSegment.m60977j());
        sb.append(C14170v8.i.f104244c);
        sb.append("t0");
        sb.append(C14170v8.i.f104242b);
        sb.append(rageTapSegment.m61437D());
        sb.append(C14170v8.i.f104244c);
        sb.append("t1");
        sb.append(C14170v8.i.f104242b);
        sb.append(rageTapSegment.m61438E());
        sb.append(C14170v8.i.f104244c);
        sb.append("nt");
        sb.append(C14170v8.i.f104242b);
        sb.append(rageTapSegment.m61439F());
        return sb;
    }
}
