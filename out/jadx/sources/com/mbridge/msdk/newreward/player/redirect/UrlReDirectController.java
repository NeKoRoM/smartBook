package com.mbridge.msdk.newreward.player.redirect;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.same.p258e.C16413b;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.newreward.function.command.C16727c;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes8.dex */
public class UrlReDirectController {
    private C16727c commandManager;
    private C16413b mLoader;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.player.redirect.UrlReDirectController$2 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C168282 {

        /* JADX INFO: renamed from: $SwitchMap$com$mbridge$msdk$newreward$player$redirect$RedirectType */
        static final /* synthetic */ int[] f124967x8ababb36;

        static {
            int[] iArr = new int[RedirectType.values().length];
            f124967x8ababb36 = iArr;
            try {
                iArr[RedirectType.CLICK_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124967x8ababb36[RedirectType.NOTICE_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public UrlReDirectController() {
        this.mLoader = null;
        this.mLoader = new C16413b(C16315c.m112030m().m111984c());
    }

    private void reDirect(final String str) {
        this.mLoader.m112547a(new AbstractRunnableC16412a() { // from class: com.mbridge.msdk.newreward.player.redirect.UrlReDirectController.1
            @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
            public void cancelTask() {
            }

            @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
            public void pauseTask(boolean z2) {
            }

            @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
            public void runTask() throws Throwable {
                UrlReDirectController.this.realDoDirectUrl(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realDoDirectUrl(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestProperty("User-Agent", C16485ab.m112902g());
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 302 || responseCode == 301) {
                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                    if (headerField.startsWith("market:")) {
                        C16191c.m111604a(C16315c.m112030m().m111984c(), headerField);
                    } else {
                        httpURLConnection.disconnect();
                        realDoDirectUrl(headerField);
                    }
                }
                httpURLConnection.disconnect();
            } catch (Exception unused) {
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th2) {
                th = th2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    public void doReDirect(RedirectModel redirectModel) {
        int i3 = C168282.f124967x8ababb36[redirectModel.getRedirectType().ordinal()];
        if (i3 == 1) {
            reDirect(null);
        } else {
            if (i3 != 2) {
                return;
            }
            reDirect(null);
        }
    }

    public C16727c getCommandManager() {
        return this.commandManager;
    }

    public void setCommandManager(C16727c c16727c) {
        this.commandManager = c16727c;
    }
}
