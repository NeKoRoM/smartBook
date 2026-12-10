package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ez */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7958Ez implements Runnable {
    public static String[] A04 = {"bNyLmb3N6qLOWMc0Y8eIUffpfGiHJ2zf", "EPgwLCljEC0D58KKCue", "fXIKNQs44rLrrkkFXjwsiUBU1KOOt89G", "UtbQBdNMig0VNAvWJF1nsrgE1cnUqwsi", "deqA2BXOlRLEW59yupdWjEkrFGO8uyd1", "qzrOrBeQvrbCa8NjLqM84SeNuzzKVDoR", "GKSMXFhsFIDYOTrN39XHpnz63BL68TvB", "GMEzTd15wNKeZYnzMwi0wLKdwJe5wVCU"};
    public final /* synthetic */ C7965F6 A00;
    public final /* synthetic */ C7966F7 A01;
    public final /* synthetic */ C7967F8 A02;
    public final /* synthetic */ InterfaceC7968F9 A03;

    public RunnableC7958Ez(C7965F6 c7965f6, InterfaceC7968F9 interfaceC7968F9, C7966F7 c7966f7, C7967F8 c7967f8) {
        this.A00 = c7965f6;
        this.A03 = interfaceC7968F9;
        this.A01 = c7966f7;
        this.A02 = c7967f8;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A03.ACR(this.A00.A00, this.A00.A01, this.A01, this.A02);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            if (A04[2].charAt(26) != 'O') {
                throw new RuntimeException();
            }
            A04[1] = "pd8797IwMiKx2FYhtxt";
        }
    }
}
