package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;

/* JADX INFO: loaded from: classes9.dex */
public class DisplayEventWriter {
    /* JADX INFO: renamed from: a */
    public StringBuilder m61403a(DisplaySegment displaySegment) {
        MeasurementPoint measurementPointM61404C = displaySegment.m61404C();
        MeasurementPoint measurementPointM61405D = displaySegment.m61405D();
        MeasurementPoint measurementPointM61408G = displaySegment.m61408G();
        MeasurementPoint measurementPointM61407F = displaySegment.m61407F();
        MeasurementPoint measurementPointM61406E = displaySegment.m61406E();
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(displaySegment.m60976i().m61049b());
        sb.append(C14170v8.i.f104244c);
        sb.append("na");
        sb.append(C14170v8.i.f104242b);
        sb.append(Utility.m61508q(displaySegment.m60978k()));
        sb.append(C14170v8.i.f104244c);
        sb.append("it");
        sb.append(C14170v8.i.f104242b);
        sb.append(Thread.currentThread().getId());
        sb.append(C14170v8.i.f104244c);
        sb.append(DownloadCommon.DOWNLOAD_REPORT_CANCEL);
        sb.append(C14170v8.i.f104242b);
        sb.append(displaySegment.m60985r());
        sb.append(C14170v8.i.f104244c);
        sb.append("pa");
        sb.append(C14170v8.i.f104242b);
        sb.append(displaySegment.m60980m());
        sb.append(C14170v8.i.f104244c);
        sb.append("s0");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61404C.m61456a());
        sb.append(C14170v8.i.f104244c);
        sb.append("t0");
        sb.append(C14170v8.i.f104242b);
        sb.append(measurementPointM61404C.m61457b());
        if (measurementPointM61405D != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("s1");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61405D.m61456a());
            sb.append(C14170v8.i.f104244c);
            sb.append("t1");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61405D.m61457b());
        }
        if (measurementPointM61408G != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("s2");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61408G.m61456a());
            sb.append(C14170v8.i.f104244c);
            sb.append("t2");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61408G.m61457b());
        }
        if (measurementPointM61407F != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("s3");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61407F.m61456a());
            sb.append(C14170v8.i.f104244c);
            sb.append("t3");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61407F.m61457b());
        }
        if (measurementPointM61406E != null) {
            sb.append(C14170v8.i.f104244c);
            sb.append("s4");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61406E.m61456a());
            sb.append(C14170v8.i.f104244c);
            sb.append("t4");
            sb.append(C14170v8.i.f104242b);
            sb.append(measurementPointM61406E.m61457b());
        }
        return sb;
    }
}
