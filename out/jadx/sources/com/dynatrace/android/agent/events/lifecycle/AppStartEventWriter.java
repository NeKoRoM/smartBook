package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: loaded from: classes9.dex */
public class AppStartEventWriter {
    /* JADX INFO: renamed from: a */
    public StringBuilder m61382a(AppStartSegment appStartSegment) {
        MeasurementPoint measurementPointM61385E = appStartSegment.m61385E();
        MeasurementPoint measurementPointM61384D = appStartSegment.m61384D();
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(appStartSegment.m60976i().m61049b());
        if (appStartSegment.m61383C() != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("na");
            sb.append(C14170v8.i.f104242b);
            sb.append(Utility.m61508q(appStartSegment.m60978k()));
        }
        sb.append(C14170v8.i.f104244c);
        sb.append("it");
        sb.append(C14170v8.i.f104242b);
        sb.append(Thread.currentThread().getId());
        sb.append(C14170v8.i.f104244c);
        sb.append(DownloadCommon.DOWNLOAD_REPORT_CANCEL);
        sb.append(C14170v8.i.f104242b);
        sb.append(appStartSegment.m60985r());
        sb.append(C14170v8.i.f104244c);
        sb.append("pa");
        sb.append(C14170v8.i.f104242b);
        sb.append(appStartSegment.m60980m());
        sb.append(C14170v8.i.f104244c);
        sb.append("s0");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61385E.m61456a());
        sb.append(C14170v8.i.f104244c);
        sb.append("t0");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61385E.m61457b());
        sb.append(C14170v8.i.f104244c);
        sb.append("s1");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61384D.m61456a());
        sb.append(C14170v8.i.f104244c);
        sb.append("t1");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61384D.m61457b());
        return sb;
    }
}
