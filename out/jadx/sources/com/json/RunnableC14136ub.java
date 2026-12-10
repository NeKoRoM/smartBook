package com.json;

import android.util.Pair;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.ub */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableC14136ub implements Runnable {

    /* JADX INFO: renamed from: e */
    private static final String f103887e = "Content-Type";

    /* JADX INFO: renamed from: f */
    private static final String f103888f = "application/json";

    /* JADX INFO: renamed from: a */
    private InterfaceC13550he f103889a;

    /* JADX INFO: renamed from: b */
    String f103890b;

    /* JADX INFO: renamed from: c */
    String f103891c;

    /* JADX INFO: renamed from: d */
    ArrayList<C13657kb> f103892d;

    public RunnableC14136ub(InterfaceC13550he interfaceC13550he, String str, String str2, ArrayList<C13657kb> arrayList) {
        this.f103889a = interfaceC13550he;
        this.f103890b = str;
        this.f103891c = str2;
        this.f103892d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC13550he.a aVarM95155a;
        InterfaceC13550he.a aVar = new InterfaceC13550he.a(this.f103892d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            C14186vo c14186voM94668b = C13477ff.m94668b(this.f103891c, this.f103890b, arrayList);
            aVarM95155a = aVar.m95156a(c14186voM94668b.m98728a()).m95154a(c14186voM94668b.f104340a);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("EventsSender failed to send events - " + e3.getLocalizedMessage());
            aVarM95155a = aVar.m95156a(e3 instanceof C14295ym).m95155a(e3);
        }
        InterfaceC13550he interfaceC13550he = this.f103889a;
        if (interfaceC13550he != null) {
            interfaceC13550he.mo95153a(aVarM95155a);
        }
    }
}
