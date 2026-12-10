package com.json;

import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.bidding.BiddingDataCallback;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.q7 */
/* JADX INFO: loaded from: classes12.dex */
public class CallableC13939q7 implements Callable<C14132u7> {

    /* JADX INFO: renamed from: a */
    private final int f102611a;

    /* JADX INFO: renamed from: b */
    private final String f102612b;

    /* JADX INFO: renamed from: c */
    private final AdData f102613c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC14013s7 f102614d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC13976r7 f102615e;

    /* JADX INFO: renamed from: f */
    private final NetworkSettings f102616f;

    /* JADX INFO: renamed from: com.ironsource.q7$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements BiddingDataCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C14098ta f102617a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BlockingQueue f102618b;

        a(C14098ta c14098ta, BlockingQueue blockingQueue) {
            this.f102617a = c14098ta;
            this.f102618b = blockingQueue;
        }

        @Override // com.json.mediationsdk.bidding.BiddingDataCallback
        public void onFailure(@NotNull String str) {
            this.f102618b.add(new C14132u7(CallableC13939q7.this.m97590d(), CallableC13939q7.this.m97589c(), null, C14098ta.m98377a(this.f102617a), str));
        }

        @Override // com.json.mediationsdk.bidding.BiddingDataCallback
        public void onSuccess(@NotNull Map<String, Object> map) {
            this.f102618b.add(new C14132u7(CallableC13939q7.this.m97590d(), CallableC13939q7.this.m97589c(), map, C14098ta.m98377a(this.f102617a), null));
        }
    }

    public CallableC13939q7(int i3, String str, AdData adData, InterfaceC14013s7 interfaceC14013s7, InterfaceC13976r7 interfaceC13976r7, NetworkSettings networkSettings) {
        this.f102611a = i3;
        this.f102612b = str;
        this.f102613c = adData;
        this.f102614d = interfaceC14013s7;
        this.f102615e = interfaceC13976r7;
        this.f102616f = networkSettings;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0083 A[PHI: r0 r2
      0x0083: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v7 java.lang.String) binds: [B:10:0x005b, B:13:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r2v8 com.ironsource.r7) = (r2v7 com.ironsource.r7), (r2v12 com.ironsource.r7) binds: [B:10:0x005b, B:13:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C14132u7 call() throws Exception {
        String str;
        InterfaceC13976r7 interfaceC13976r7;
        C14098ta c14098ta = new C14098ta();
        IronLog.INTERNAL.verbose(m97589c() + " fetching bidding data");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        try {
            m97588b().mo96740a(this.f102613c, new a(c14098ta, arrayBlockingQueue));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            str = "Exception while calling collectBiddingData - " + e3.getMessage();
            IronLog.INTERNAL.error(str);
            interfaceC13976r7 = this.f102615e;
            if (interfaceC13976r7 != null) {
                interfaceC13976r7.mo95057a(str);
            }
        } catch (NoClassDefFoundError e4) {
            C13582i9.m95343d().m95345a(e4);
            str = "Error while calling collectBiddingData - " + e4.getMessage();
            IronLog.INTERNAL.error(str);
            interfaceC13976r7 = this.f102615e;
            if (interfaceC13976r7 != null) {
                interfaceC13976r7.mo95057a(str);
            }
        }
        InterfaceC13976r7 interfaceC13976r8 = this.f102615e;
        if (interfaceC13976r8 != null) {
            interfaceC13976r8.mo95054a(this.f102616f);
        }
        return (C14132u7) arrayBlockingQueue.take();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC14013s7 m97588b() {
        return this.f102614d;
    }

    /* JADX INFO: renamed from: c */
    public String m97589c() {
        return this.f102612b;
    }

    /* JADX INFO: renamed from: d */
    public int m97590d() {
        return this.f102611a;
    }
}
