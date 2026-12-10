package com.dynatrace.android.ragetap.detection;

import com.dynatrace.android.agent.conf.RageTapConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class RageTapRules {

    /* JADX INFO: renamed from: a */
    private final RageTapConfiguration f69109a;

    public RageTapRules(RageTapConfiguration rageTapConfiguration) {
        this.f69109a = rageTapConfiguration;
    }

    /* JADX INFO: renamed from: a */
    public boolean m61632a(TapData tapData, TapData tapData2) {
        float fM61640b = tapData2.m61637a().m61640b() - tapData.m61637a().m61640b();
        float fM61641c = tapData2.m61637a().m61641c() - tapData.m61637a().m61641c();
        return (fM61640b * fM61640b) + (fM61641c * fM61641c) > ((float) (this.f69109a.m61147b() * this.f69109a.m61147b()));
    }

    /* JADX INFO: renamed from: b */
    public boolean m61633b(TapData tapData) {
        return tapData.m61638b().m61639a() - tapData.m61637a().m61639a() > ((long) this.f69109a.m61149d());
    }

    /* JADX INFO: renamed from: c */
    public boolean m61634c(TapData tapData, long j3) {
        return j3 - tapData.m61638b().m61639a() > ((long) this.f69109a.m61150e());
    }

    /* JADX INFO: renamed from: d */
    public boolean m61635d(TapData tapData, TapData tapData2) {
        return m61634c(tapData, tapData2.m61637a().m61639a());
    }

    /* JADX INFO: renamed from: e */
    public boolean m61636e(int i3) {
        return i3 >= this.f69109a.m61148c();
    }
}
