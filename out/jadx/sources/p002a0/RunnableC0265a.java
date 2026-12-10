package p002a0;

import com.json.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.json.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: a0.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0265a implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IronSourceNativeAdAdapter f1360b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ JSONObject f1361c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ NativeAdSmashListener f1362d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f1363f;

    public /* synthetic */ RunnableC0265a(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String str) {
        this.f1360b = ironSourceNativeAdAdapter;
        this.f1361c = jSONObject;
        this.f1362d = nativeAdSmashListener;
        this.f1363f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IronSourceNativeAdAdapter.loadNativeAdForBidding$lambda$0(this.f1360b, this.f1361c, this.f1362d, this.f1363f);
    }
}
