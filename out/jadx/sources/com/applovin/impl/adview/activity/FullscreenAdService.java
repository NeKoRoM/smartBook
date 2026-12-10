package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4944sb;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: loaded from: classes.dex */
public class FullscreenAdService extends Service {
    public static final String DATA_KEY_RAW_FULL_AD_RESPONSE = "raw_full_ad_response";
    private static final String TAG = "FullscreenAdService";

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.FullscreenAdService$b */
    /* JADX INFO: loaded from: classes4.dex */
    private static class HandlerC4136b extends Handler {
        private HandlerC4136b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                C4944sb c4944sb = AppLovinFullscreenActivity.parentInterstitialWrapper;
                if (c4944sb == null) {
                    if (!AbstractC5325yp.m54233a(1.0d)) {
                        super.handleMessage(message);
                        return;
                    }
                    throw new RuntimeException("parentWrapper is null for " + message.what);
                }
                AbstractC4963b abstractC4963bM51490f = c4944sb.m51490f();
                int i3 = message.what;
                EnumC4137c enumC4137c = EnumC4137c.AD;
                if (i3 == enumC4137c.m45958b()) {
                    Bundle bundle = new Bundle();
                    bundle.putString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE, abstractC4963bM51490f.getRawFullResponse());
                    Message messageObtain = Message.obtain((Handler) null, enumC4137c.m45958b());
                    messageObtain.setData(bundle);
                    try {
                        message.replyTo.send(messageObtain);
                        return;
                    } catch (RemoteException e3) {
                        C5030n.m52220c(FullscreenAdService.TAG, "Failed to respond to Fullscreen Activity in another process with ad", e3);
                        return;
                    }
                }
                if (message.what == EnumC4137c.AD_DISPLAYED.m45958b()) {
                    AbstractC4358fc.m47857a(c4944sb.m51488c(), abstractC4963bM51490f);
                    return;
                }
                if (message.what == EnumC4137c.AD_CLICKED.m45958b()) {
                    AbstractC4358fc.m47856a(c4944sb.m51487b(), abstractC4963bM51490f);
                    return;
                }
                if (message.what == EnumC4137c.AD_VIDEO_STARTED.m45958b()) {
                    AbstractC4358fc.m47861a(c4944sb.m51489d(), abstractC4963bM51490f);
                    return;
                }
                if (message.what == EnumC4137c.AD_VIDEO_ENDED.m45958b()) {
                    Bundle data = message.getData();
                    AbstractC4358fc.m47862a(c4944sb.m51489d(), abstractC4963bM51490f, data.getDouble("percent_viewed"), data.getBoolean("fully_watched"));
                    return;
                }
                if (message.what == EnumC4137c.AD_HIDDEN.m45958b()) {
                    AbstractC4358fc.m47888b(c4944sb.m51488c(), abstractC4963bM51490f);
                } else {
                    super.handleMessage(message);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.FullscreenAdService$c */
    /* JADX INFO: loaded from: classes12.dex */
    public enum EnumC4137c {
        AD(0),
        AD_DISPLAYED(1),
        AD_CLICKED(2),
        AD_VIDEO_STARTED(3),
        AD_VIDEO_ENDED(4),
        AD_HIDDEN(5);


        /* JADX INFO: renamed from: a */
        private final int f52973a;

        EnumC4137c(int i3) {
            this.f52973a = i3;
        }

        /* JADX INFO: renamed from: b */
        public int m45958b() {
            return this.f52973a;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new Messenger(new HandlerC4136b()).getBinder();
    }
}
