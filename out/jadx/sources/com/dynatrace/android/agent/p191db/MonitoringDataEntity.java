package com.dynatrace.android.agent.p191db;

import com.dynatrace.android.agent.comm.MonitoringDataPacket;

/* JADX INFO: loaded from: classes.dex */
public class MonitoringDataEntity {

    /* JADX INFO: renamed from: a */
    public final long f68801a;

    /* JADX INFO: renamed from: b */
    public final long f68802b;

    /* JADX INFO: renamed from: c */
    public final int f68803c;

    /* JADX INFO: renamed from: d */
    public final int f68804d;

    /* JADX INFO: renamed from: e */
    public final long f68805e;

    /* JADX INFO: renamed from: f */
    public final MonitoringDataPacket f68806f;

    /* JADX INFO: renamed from: g */
    public final boolean f68807g;

    public MonitoringDataEntity(long j3, long j4, int i3, int i4, long j5, MonitoringDataPacket monitoringDataPacket, boolean z2) {
        this.f68801a = j3;
        this.f68802b = j4;
        this.f68803c = i3;
        this.f68804d = i4;
        this.f68805e = j5;
        this.f68806f = monitoringDataPacket;
        this.f68807g = z2;
    }
}
