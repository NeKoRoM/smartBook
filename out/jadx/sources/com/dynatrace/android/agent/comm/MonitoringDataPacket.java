package com.dynatrace.android.agent.comm;

import com.json.C14170v8;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MonitoringDataPacket {

    /* JADX INFO: renamed from: a */
    public String f68562a;

    /* JADX INFO: renamed from: b */
    public List f68563b;

    public MonitoringDataPacket(String str, List list) {
        this.f68562a = str;
        this.f68563b = list;
    }

    /* JADX INFO: renamed from: a */
    public String m61074a() {
        StringBuilder sb = new StringBuilder(this.f68562a);
        for (String str : this.f68563b) {
            sb.append(C14170v8.i.f104244c);
            sb.append(str);
        }
        return sb.toString();
    }
}
