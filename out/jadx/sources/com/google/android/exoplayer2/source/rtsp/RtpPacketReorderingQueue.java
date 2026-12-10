package com.google.android.exoplayer2.source.rtsp;

import java.util.Comparator;
import java.util.TreeSet;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class RtpPacketReorderingQueue {

    /* JADX INFO: renamed from: a */
    private final TreeSet f78307a = new TreeSet(new Comparator() { // from class: com.google.android.exoplayer2.source.rtsp.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return RtpPacketReorderingQueue.m71863d((RtpPacketReorderingQueue.RtpPacketContainer) obj, (RtpPacketReorderingQueue.RtpPacketContainer) obj2);
        }
    });

    /* JADX INFO: renamed from: b */
    private int f78308b;

    /* JADX INFO: renamed from: c */
    private int f78309c;

    /* JADX INFO: renamed from: d */
    private boolean f78310d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class RtpPacketContainer {

        /* JADX INFO: renamed from: a */
        public final RtpPacket f78311a;

        /* JADX INFO: renamed from: b */
        public final long f78312b;

        public RtpPacketContainer(RtpPacket rtpPacket, long j3) {
            this.f78311a = rtpPacket;
            this.f78312b = j3;
        }
    }

    public RtpPacketReorderingQueue() {
        m71866g();
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m71861b(RtpPacketContainer rtpPacketContainer) {
        this.f78308b = rtpPacketContainer.f78311a.f78294g;
        this.f78307a.add(rtpPacketContainer);
    }

    /* JADX INFO: renamed from: c */
    private static int m71862c(int i3, int i4) {
        int iMin;
        int i5 = i3 - i4;
        if (Math.abs(i5) <= 1000 || (iMin = (Math.min(i3, i4) - Math.max(i3, i4)) + Settings.DEFAULT_INITIAL_WINDOW_SIZE) >= 1000) {
            return i5;
        }
        return i3 < i4 ? iMin : -iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m71863d(RtpPacketContainer rtpPacketContainer, RtpPacketContainer rtpPacketContainer2) {
        return m71862c(rtpPacketContainer.f78311a.f78294g, rtpPacketContainer2.f78311a.f78294g);
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m71864e(RtpPacket rtpPacket, long j3) {
        if (this.f78307a.size() >= 5000) {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
        int i3 = rtpPacket.f78294g;
        if (!this.f78310d) {
            m71866g();
            this.f78309c = RtpPacket.m71841c(i3);
            this.f78310d = true;
            m71861b(new RtpPacketContainer(rtpPacket, j3));
            return true;
        }
        if (Math.abs(m71862c(i3, RtpPacket.m71840b(this.f78308b))) < 1000) {
            if (m71862c(i3, this.f78309c) <= 0) {
                return false;
            }
            m71861b(new RtpPacketContainer(rtpPacket, j3));
            return true;
        }
        this.f78309c = RtpPacket.m71841c(i3);
        this.f78307a.clear();
        m71861b(new RtpPacketContainer(rtpPacket, j3));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public synchronized RtpPacket m71865f(long j3) {
        if (this.f78307a.isEmpty()) {
            return null;
        }
        RtpPacketContainer rtpPacketContainer = (RtpPacketContainer) this.f78307a.first();
        int i3 = rtpPacketContainer.f78311a.f78294g;
        if (i3 != RtpPacket.m71840b(this.f78309c) && j3 < rtpPacketContainer.f78312b) {
            return null;
        }
        this.f78307a.pollFirst();
        this.f78309c = i3;
        return rtpPacketContainer.f78311a;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m71866g() {
        this.f78307a.clear();
        this.f78310d = false;
        this.f78309c = -1;
        this.f78308b = -1;
    }
}
