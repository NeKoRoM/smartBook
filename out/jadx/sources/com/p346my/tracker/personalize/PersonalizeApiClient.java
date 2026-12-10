package com.p346my.tracker.personalize;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.MyTrackerConfig;
import com.p346my.tracker.obfuscated.AbstractC18275z;
import com.p346my.tracker.obfuscated.C18181g;
import com.p346my.tracker.obfuscated.C18276z0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class PersonalizeApiClient {

    /* JADX INFO: renamed from: a */
    private final C18279a f130357a;

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private List<String> f130358a;

        /* JADX INFO: renamed from: b */
        private Context f130359b;

        public PersonalizeApiClient build() {
            String id = MyTracker.getTrackerConfig().getId();
            if (TextUtils.isEmpty(id)) {
                C18276z0.m119114a("Builder: MyTracker hasn't been initialized. Initialize it before using Personalize API");
                return null;
            }
            Context context = this.f130359b;
            return new PersonalizeApiClient(new C18279a(id, context != null ? MyTracker.getInstanceId(context) : null, this.f130358a));
        }

        public Builder withTestDevices(Context context, List<String> list) {
            this.f130358a = list;
            this.f130359b = context;
            return this;
        }
    }

    public interface OnCompleteListener<T> {
        void onRequestComplete(PersonalizeApiClient personalizeApiClient, PersonalizeRequest<T> personalizeRequest, PersonalizeResponse<T> personalizeResponse);
    }

    PersonalizeApiClient(C18279a c18279a) {
        this.f130357a = c18279a;
    }

    /* JADX INFO: renamed from: a */
    private String m119122a(PersonalizeRequest<?> personalizeRequest, C18279a c18279a) {
        String str = c18279a.f130368b + "/api/v1/recommendation" + personalizeRequest.mo119131a();
        Map<String, List<String>> mapMo119133b = personalizeRequest.mo119133b();
        mapMo119133b.remove(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY);
        if (mapMo119133b.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, List<String>> entry : mapMo119133b.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                builderBuildUpon.appendQueryParameter(key, it.next());
            }
        }
        builderBuildUpon.appendQueryParameter(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, c18279a.f130367a);
        return builderBuildUpon.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119123a(OnCompleteListener onCompleteListener, PersonalizeRequest personalizeRequest, PersonalizeResponse personalizeResponse) {
        onCompleteListener.onRequestComplete(this, personalizeRequest, personalizeResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119124a(OnCompleteListener onCompleteListener, PersonalizeRequest personalizeRequest, String str) {
        onCompleteListener.onRequestComplete(this, personalizeRequest, new PersonalizeResponse(null, str, null));
    }

    /* JADX INFO: renamed from: a */
    private <T> void m119126a(PersonalizeRequest<T> personalizeRequest, AbstractC18275z.b<String> bVar, Handler handler, OnCompleteListener<T> onCompleteListener) {
        String str;
        String str2;
        if (bVar == null) {
            C18276z0.m119114a("PersonalizeApiClient: MyTracker hasn't been initialized yet");
            str = null;
            str2 = "MyTracker hasn't been initialized yet";
        } else {
            String strM119112a = bVar.m119112a();
            if (!TextUtils.isEmpty(strM119112a)) {
                try {
                    C18281c<T> c18281cMo119135a = personalizeRequest.mo119134c().mo119135a(new JSONObject(strM119112a));
                    String strM119136a = c18281cMo119135a.m119136a();
                    if (strM119136a != null) {
                        m119127a(personalizeRequest, null, null, handler, strM119136a, onCompleteListener);
                    } else {
                        m119127a(personalizeRequest, c18281cMo119135a.m119137b(), strM119112a, handler, null, onCompleteListener);
                    }
                    return;
                } catch (Throwable th) {
                    String str3 = "Can't parse JSON with error: " + th.getMessage();
                    C18276z0.m119114a("PersonalizeApiClient: " + str3);
                    m119127a(personalizeRequest, null, null, handler, str3, onCompleteListener);
                    return;
                }
            }
            C18276z0.m119114a("PersonalizeApiClient: HTTP response is empty");
            str = null;
            str2 = "HTTP response is empty";
        }
        m119127a(personalizeRequest, null, str, handler, str2, onCompleteListener);
    }

    /* JADX INFO: renamed from: a */
    private <T> void m119127a(final PersonalizeRequest<T> personalizeRequest, T t2, String str, Handler handler, final String str2, final OnCompleteListener<T> onCompleteListener) {
        Runnable runnable;
        if (handler == null) {
            handler = C18181g.f129834a;
        }
        if (TextUtils.isEmpty(str2)) {
            final PersonalizeResponse personalizeResponse = new PersonalizeResponse(t2, null, str);
            runnable = new Runnable() { // from class: com.my.tracker.personalize.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130380b.m119123a(onCompleteListener, personalizeRequest, personalizeResponse);
                }
            };
        } else {
            C18276z0.m119118b("PersonalizeApiClient: " + str2);
            runnable = new Runnable() { // from class: com.my.tracker.personalize.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f130376b.m119124a(onCompleteListener, personalizeRequest, str2);
                }
            };
        }
        handler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m119128a(String str, PersonalizeRequest personalizeRequest, Handler handler, OnCompleteListener onCompleteListener) {
        m119126a(personalizeRequest, AbstractC18275z.m119108a((MyTrackerConfig.OkHttpClientProvider) null).mo118725a(str), handler, onCompleteListener);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public <T> void sendRequest(final PersonalizeRequest<T> personalizeRequest, final Handler handler, final OnCompleteListener<T> onCompleteListener) {
        final String strM119122a = m119122a(personalizeRequest, this.f130357a);
        C18181g.m118570b(new Runnable() { // from class: com.my.tracker.personalize.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f130371b.m119128a(strM119122a, personalizeRequest, handler, onCompleteListener);
            }
        });
    }
}
