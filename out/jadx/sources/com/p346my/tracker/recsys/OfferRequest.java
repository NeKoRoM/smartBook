package com.p346my.tracker.recsys;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.obfuscated.AbstractC18275z;
import com.p346my.tracker.obfuscated.C18181g;
import com.p346my.tracker.obfuscated.C18276z0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferRequest {

    /* JADX INFO: renamed from: a */
    final OnCompleteListener f130386a;

    /* JADX INFO: renamed from: b */
    final Handler f130387b;
    public final String data;
    public final List<String> placementIds;
    public final Boolean reset;
    public final String userId;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f130389d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    final String f130388c = "https://recsys.tracker.my.com/api/public/v3/rec/item";

    public interface OnCompleteListener {
        void onComplete(OfferRequest offerRequest, List<Offer> list, String str);
    }

    /* JADX INFO: renamed from: com.my.tracker.recsys.OfferRequest$a */
    /* JADX INFO: loaded from: classes13.dex */
    class C18286a implements AbstractC18275z.a {
        C18286a() {
        }

        @Override // com.p346my.tracker.obfuscated.AbstractC18275z.a
        /* JADX INFO: renamed from: a */
        public String mo118924a() {
            return C13832nb.f102270L;
        }

        @Override // com.p346my.tracker.obfuscated.AbstractC18275z.a
        /* JADX INFO: renamed from: a */
        public void mo118931a(OutputStream outputStream) throws IOException {
            if (TextUtils.isEmpty(OfferRequest.this.data)) {
                return;
            }
            outputStream.write(OfferRequest.this.data.getBytes(C16907C.UTF8_NAME));
        }
    }

    OfferRequest(String str, List<String> list, String str2, Boolean bool, OnCompleteListener onCompleteListener, Handler handler) {
        this.userId = str;
        this.placementIds = list;
        this.data = str2;
        this.reset = bool;
        this.f130386a = onCompleteListener;
        this.f130387b = handler;
    }

    /* JADX INFO: renamed from: a */
    static List<Offer> m119143a(String str) {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    String strOptString = jSONObject.optString("placement_id");
                    int iOptInt = jSONObject.optInt("test_id");
                    int iOptInt2 = jSONObject.optInt("split_id");
                    JSONObject jSONObject2 = jSONObject.getJSONObject("offer");
                    arrayList.add(new Offer(strOptString, jSONObject2.optString("item_id"), jSONObject2.optDouble("price"), jSONObject2.optDouble("discount_price"), jSONObject2.optInt("value"), jSONObject2.optInt("discount_value"), iOptInt, iOptInt2));
                } catch (Throwable unused) {
                    C18276z0.m119114a("OfferRequest: json response has invalid item");
                }
            }
            return arrayList;
        } catch (Throwable unused2) {
            C18276z0.m119114a("OfferRequest: error occurred while parsing values from json response");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119144a() {
        String id = MyTracker.getTrackerConfig().getId();
        if (TextUtils.isEmpty(id)) {
            C18276z0.m119118b("OfferRequest: MyTracker hasn't been initialized yet, MyTracker.initTracker() should be called first");
            m119146a(this, this.f130387b, this.f130386a, (AbstractC18275z.b<String>) null);
        } else {
            m119146a(this, this.f130387b, this.f130386a, AbstractC18275z.m119109a(new C18286a(), null, false).mo118725a(m119149a(this.f130388c, id)));
        }
    }

    /* JADX INFO: renamed from: a */
    static void m119146a(final OfferRequest offerRequest, Handler handler, final OnCompleteListener onCompleteListener, AbstractC18275z.b<String> bVar) {
        final String str;
        final List<Offer> list = null;
        if (bVar == null) {
            str = "MyTracker hasn't been initialized yet";
        } else if (bVar.m119113b()) {
            String strM119112a = bVar.m119112a();
            if (TextUtils.isEmpty(strM119112a)) {
                C18276z0.m119114a("OfferRequest: http response is empty ");
                str = "Empty response";
            } else {
                List<Offer> listM119143a = m119143a(strM119112a);
                if (listM119143a == null) {
                    C18276z0.m119114a("OfferRequest: error while parsing offers from response");
                    str = "Offers parsing error";
                } else {
                    list = listM119143a;
                    str = null;
                }
            }
        } else {
            C18276z0.m119114a("OfferRequest: http response is unsuccessful");
            str = "Unsuccessful response";
        }
        handler.post(new Runnable() { // from class: com.my.tracker.recsys.b
            @Override // java.lang.Runnable
            public final void run() {
                onCompleteListener.onComplete(offerRequest, list, str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    String m119149a(String str, String str2) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("custom_user_id", this.userId);
        builderBuildUpon.appendQueryParameter(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, str2);
        Boolean bool = this.reset;
        if (bool != null) {
            builderBuildUpon.appendQueryParameter("reset", String.valueOf(bool));
        }
        if (!this.placementIds.isEmpty()) {
            int size = this.placementIds.size();
            for (int i3 = 0; i3 < size; i3++) {
                builderBuildUpon.appendQueryParameter("placement_id", this.placementIds.get(i3));
            }
        }
        return builderBuildUpon.toString();
    }

    public void send() {
        if (this.f130386a == null) {
            C18276z0.m119114a("OfferRequest: listener is null, offers from response can not be returned");
        } else if (this.f130389d.compareAndSet(false, true)) {
            C18181g.m118570b(new Runnable() { // from class: com.my.tracker.recsys.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130397b.m119144a();
                }
            });
        } else {
            C18276z0.m119114a("OfferRequest: send has already been called");
        }
    }
}
