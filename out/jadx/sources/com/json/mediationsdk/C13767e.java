package com.json.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.json.C13371cr;
import com.json.C13467f5;
import com.json.C13541h5;
import com.json.C13582i9;
import com.json.C14246xa;
import com.json.InterfaceC13687l4;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceAES;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.e */
/* JADX INFO: loaded from: classes12.dex */
public class C13767e {

    /* JADX INFO: renamed from: a */
    private final String f101660a = "1";

    /* JADX INFO: renamed from: b */
    private final String f101661b = MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE;

    /* JADX INFO: renamed from: c */
    private final String f101662c = MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE;

    /* JADX INFO: renamed from: d */
    private final String f101663d = "GenericNotifications";

    /* JADX INFO: renamed from: e */
    private C13768f f101664e;

    /* JADX INFO: renamed from: f */
    private IronSource.AD_UNIT f101665f;

    /* JADX INFO: renamed from: g */
    private C13541h5 f101666g;

    /* JADX INFO: renamed from: h */
    private InterfaceC13687l4 f101667h;

    /* JADX INFO: renamed from: i */
    private ISBannerSize f101668i;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.e$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        protected WeakReference<InterfaceC13687l4> f101669a;

        /* JADX INFO: renamed from: b */
        protected C13748d.a f101670b;

        /* JADX INFO: renamed from: c */
        protected int f101671c;

        /* JADX INFO: renamed from: d */
        protected String f101672d;

        /* JADX INFO: renamed from: e */
        protected long f101673e;

        /* JADX INFO: renamed from: f */
        protected int f101674f;

        /* JADX INFO: renamed from: h */
        private int f101676h;

        /* JADX INFO: renamed from: k */
        private final URL f101679k;

        /* JADX INFO: renamed from: l */
        private final JSONObject f101680l;

        /* JADX INFO: renamed from: m */
        private final boolean f101681m;

        /* JADX INFO: renamed from: n */
        private final int f101682n;

        /* JADX INFO: renamed from: o */
        private final long f101683o;

        /* JADX INFO: renamed from: p */
        private final boolean f101684p;

        /* JADX INFO: renamed from: q */
        private final boolean f101685q;

        /* JADX INFO: renamed from: g */
        protected String f101675g = "other";

        /* JADX INFO: renamed from: i */
        protected String f101677i = "";

        /* JADX INFO: renamed from: j */
        protected int f101678j = 0;

        public a(InterfaceC13687l4 interfaceC13687l4, URL url, JSONObject jSONObject, boolean z2, int i3, long j3, boolean z3, boolean z4, int i4) {
            this.f101669a = new WeakReference<>(interfaceC13687l4);
            this.f101679k = url;
            this.f101680l = jSONObject;
            this.f101681m = z2;
            this.f101682n = i3;
            this.f101683o = j3;
            this.f101684p = z3;
            this.f101685q = z4;
            this.f101676h = i4;
        }

        /* JADX INFO: renamed from: a */
        private String m96390a() {
            return this.f101676h == 2 ? C14246xa.m98926b().m98929d() : C14246xa.m98926b().m98928c();
        }

        /* JADX INFO: renamed from: a */
        private String m96391a(HttpURLConnection httpURLConnection) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        }

        /* JADX INFO: renamed from: a */
        private HttpURLConnection m96392a(URL url, long j3) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            httpURLConnection.setRequestMethod(C13293am.f99295b);
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j3);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        /* JADX INFO: renamed from: a */
        private JSONObject m96393a(String str, String str2) throws JSONException {
            String strDecode = IronSourceAES.decode(str, str2);
            if (TextUtils.isEmpty(strDecode)) {
                throw new JSONException("decryption error");
            }
            return new JSONObject(strDecode);
        }

        /* JADX INFO: renamed from: a */
        private void m96394a(long j3, long j4) {
            long time = j3 - (new Date().getTime() - j4);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m96395a(HttpURLConnection httpURLConnection, JSONObject jSONObject, boolean z2) throws Exception {
            String strM98927a;
            String strEncode;
            OutputStream outputStream = httpURLConnection.getOutputStream();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, C16907C.UTF8_NAME);
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            if (this.f101676h == 2) {
                try {
                    strM98927a = C14246xa.m98926b().m98927a();
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    this.f101677i = e3.getLocalizedMessage();
                    this.f101678j = 1015;
                    this.f101676h = 1;
                    IronLog.INTERNAL.error("get encrypted session key exception " + e3.getMessage());
                    strM98927a = "";
                }
            } else {
                strM98927a = "";
            }
            String string = jSONObject.toString();
            String strM96390a = m96390a();
            if (z2) {
                IronLog.INTERNAL.verbose("compressing and encrypting auction request");
                strEncode = IronSourceAES.compressAndEncrypt(strM96390a, string);
            } else {
                strEncode = IronSourceAES.encode(strM96390a, string);
            }
            bufferedWriter.write(this.f101676h == 2 ? String.format("{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}", strM98927a, strEncode) : String.format("{\"request\" : \"%1$s\"}", strEncode));
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStreamWriter.close();
            outputStream.close();
        }

        /* JADX INFO: renamed from: b */
        private JSONObject m96396b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String strDecryptAndDecompress = IronSourceAES.decryptAndDecompress(str, str2);
            if (strDecryptAndDecompress != null) {
                return new JSONObject(strDecryptAndDecompress);
            }
            throw new JSONException("decompression error");
        }

        /* JADX INFO: renamed from: a */
        protected JSONObject m96397a(JSONObject jSONObject, boolean z2) throws JSONException {
            String strM96390a = m96390a();
            String string = jSONObject.getString(this.f101676h == 2 ? "ct" : C13371cr.f99728n);
            return z2 ? m96396b(strM96390a, string) : m96393a(strM96390a, string);
        }

        /* JADX INFO: renamed from: a */
        protected void m96398a(String str, boolean z2, boolean z3) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                throw new JSONException("empty response");
            }
            JSONObject jSONObject = new JSONObject(str);
            if (z2) {
                jSONObject = m96397a(jSONObject, z3);
            }
            C13748d.a aVarM96247a = C13748d.m96246b().m96247a(jSONObject);
            this.f101670b = aVarM96247a;
            this.f101671c = aVarM96247a.m96267c();
            this.f101672d = this.f101670b.m96268d();
        }

        /* JADX INFO: renamed from: a */
        protected void mo90678a(boolean z2, InterfaceC13687l4 interfaceC13687l4, long j3) {
            if (z2) {
                interfaceC13687l4.mo95058a(this.f101670b.m96272h(), this.f101670b.m96265a(), this.f101670b.m96269e(), this.f101670b.m96270f(), this.f101670b.m96266b(), this.f101674f + 1, j3, this.f101678j, this.f101677i);
            } else {
                interfaceC13687l4.mo95044a(this.f101671c, this.f101672d, this.f101674f + 1, this.f101675g, j3);
            }
        }

        /* JADX INFO: renamed from: b */
        protected boolean m96399b() {
            String str;
            this.f101673e = new Date().getTime();
            try {
                this.f101676h = this.f101678j == 1015 ? 1 : this.f101676h;
                this.f101674f = 0;
                HttpURLConnection httpURLConnectionM96392a = null;
                while (true) {
                    int i3 = this.f101674f;
                    int i4 = this.f101682n;
                    if (i3 >= i4) {
                        this.f101674f = i4 - 1;
                        this.f101675g = "trials_fail";
                        return false;
                    }
                    try {
                        long time = new Date().getTime();
                        String str2 = "Auction Handler: auction trial " + (this.f101674f + 1) + " out of " + this.f101682n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str2, 0);
                        IronSourceUtils.sendAutomationLog(str2);
                        httpURLConnectionM96392a = m96392a(this.f101679k, this.f101683o);
                        m96395a(httpURLConnectionM96392a, this.f101680l, this.f101684p);
                        int responseCode = httpURLConnectionM96392a.getResponseCode();
                        if (responseCode == 200 || responseCode == 204) {
                            try {
                                m96398a(m96391a(httpURLConnectionM96392a), this.f101681m, this.f101685q);
                                httpURLConnectionM96392a.disconnect();
                                return true;
                            } catch (JSONException e3) {
                                C13582i9.m95343d().m95345a(e3);
                                if (e3.getMessage() != null && e3.getMessage().equalsIgnoreCase("decryption error")) {
                                    this.f101671c = 1003;
                                    str = "Auction decryption error";
                                } else if (e3.getMessage() == null || !e3.getMessage().equalsIgnoreCase("decompression error")) {
                                    this.f101671c = 1002;
                                    str = "Auction parsing error";
                                } else {
                                    this.f101671c = 1008;
                                    str = "Auction decompression error";
                                }
                                this.f101672d = str;
                                this.f101675g = "parsing";
                                IronLog.INTERNAL.error("Auction handle response exception " + e3.getMessage());
                                httpURLConnectionM96392a.disconnect();
                                return false;
                            }
                        }
                        this.f101671c = 1001;
                        String str3 = "Auction response code not valid, error code response from server - " + responseCode;
                        this.f101672d = str3;
                        IronLog.INTERNAL.error(str3);
                        httpURLConnectionM96392a.disconnect();
                        if (this.f101674f < this.f101682n - 1) {
                            m96394a(this.f101683o, time);
                        }
                        this.f101674f++;
                    } catch (SocketTimeoutException e4) {
                        C13582i9.m95343d().m95345a(e4);
                        if (httpURLConnectionM96392a != null) {
                            httpURLConnectionM96392a.disconnect();
                        }
                        this.f101671c = 1006;
                        this.f101672d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e4.getMessage());
                    } catch (Throwable th) {
                        C13582i9.m95343d().m95345a(th);
                        IronLog.INTERNAL.error("getting exception " + th);
                        if (httpURLConnectionM96392a != null) {
                            httpURLConnectionM96392a.disconnect();
                        }
                        this.f101671c = 1000;
                        this.f101672d = th.getMessage();
                        this.f101675g = "other";
                        return false;
                    }
                }
            } catch (Exception e5) {
                C13582i9.m95343d().m95345a(e5);
                this.f101671c = 1007;
                this.f101672d = e5.getMessage();
                this.f101674f = 0;
                this.f101675g = "other";
                IronLog.INTERNAL.error("Auction request exception " + e5.getMessage());
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zM96399b = m96399b();
            InterfaceC13687l4 interfaceC13687l4 = this.f101669a.get();
            if (interfaceC13687l4 == null) {
                return;
            }
            mo90678a(zM96399b, interfaceC13687l4, new Date().getTime() - this.f101673e);
        }
    }

    @Deprecated
    public C13767e(IronSource.AD_UNIT ad_unit, C13541h5 c13541h5, InterfaceC13687l4 interfaceC13687l4) {
        this.f101665f = ad_unit;
        this.f101666g = c13541h5;
        this.f101667h = interfaceC13687l4;
    }

    public C13767e(C13768f c13768f) {
        this.f101664e = c13768f;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m96381a(Map<String, Object> map, List<String> list, C13770h c13770h, int i3, boolean z2, IronSourceSegment ironSourceSegment) throws JSONException {
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(this.f101665f);
        auctionRequestParams.m96417a(map);
        auctionRequestParams.m96416a(list);
        auctionRequestParams.m96412a(c13770h);
        auctionRequestParams.m96409a(i3);
        auctionRequestParams.m96410a(this.f101668i);
        auctionRequestParams.m96411a(ironSourceSegment);
        auctionRequestParams.m96421b(z2);
        return C13748d.m96246b().m96251a(auctionRequestParams);
    }

    /* JADX INFO: renamed from: a */
    public void m96382a(Context context, AuctionRequestParams auctionRequestParams, InterfaceC13687l4 interfaceC13687l4) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f101664e.mo96401a(context, auctionRequestParams, interfaceC13687l4));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("execute auction exception " + e3.getMessage());
            if (interfaceC13687l4 != null) {
                interfaceC13687l4.mo95044a(1000, e3.getMessage(), 0, "other", 0L);
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public void m96383a(Context context, Map<String, Object> map, List<String> list, C13770h c13770h, int i3, IronSourceSegment ironSourceSegment) {
        try {
            boolean zIsEncryptedResponse = IronSourceUtils.isEncryptedResponse();
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(this.f101667h, new URL(this.f101666g.m94979a(false)), m96381a(map, list, c13770h, i3, zIsEncryptedResponse, ironSourceSegment), zIsEncryptedResponse, this.f101666g.m94986g(), this.f101666g.m94992m(), this.f101666g.m94993n(), this.f101666g.m94994o(), this.f101666g.m94983d()));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("execute auction exception " + e3.getMessage());
            this.f101667h.mo95044a(1000, e3.getMessage(), 0, "other", 0L);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public void m96384a(Context context, Map<String, Object> map, List<String> list, C13770h c13770h, int i3, IronSourceSegment ironSourceSegment, ISBannerSize iSBannerSize) {
        this.f101668i = iSBannerSize;
        m96383a(context, map, list, c13770h, i3, ironSourceSegment);
    }

    /* JADX INFO: renamed from: a */
    public void m96385a(C13467f5 c13467f5, int i3, C13467f5 c13467f6) {
        Iterator<String> it = c13467f5.m94609g().iterator();
        while (it.hasNext()) {
            C13748d.m96246b().m96252a("reportLoadSuccess", c13467f5.m94605c(), C13748d.m96246b().m96249a(it.next(), i3, c13467f5, "", "", ""));
        }
        if (c13467f6 != null) {
            Iterator<String> it2 = c13467f6.m94609g().iterator();
            while (it2.hasNext()) {
                C13748d.m96246b().m96252a("reportLoadSuccess", "GenericNotifications", C13748d.m96246b().m96249a(it2.next(), i3, c13467f5, "", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE, ""));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96386a(C13467f5 c13467f5, int i3, C13467f5 c13467f6, String str) {
        Iterator<String> it = c13467f5.m94604b().iterator();
        while (it.hasNext()) {
            C13748d.m96246b().m96252a("reportImpression", c13467f5.m94605c(), C13748d.m96246b().m96249a(it.next(), i3, c13467f5, "", "", str));
        }
        if (c13467f6 != null) {
            Iterator<String> it2 = c13467f6.m94604b().iterator();
            while (it2.hasNext()) {
                C13748d.m96246b().m96252a("reportImpression", "GenericNotifications", C13748d.m96246b().m96249a(it2.next(), i3, c13467f5, "", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE, str));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96387a(ArrayList<String> arrayList, ConcurrentHashMap<String, C13467f5> concurrentHashMap, int i3, C13467f5 c13467f5, C13467f5 c13467f6) {
        int iM94611i = c13467f6.m94611i();
        for (String str : arrayList) {
            if (!str.equals(c13467f6.m94605c())) {
                C13467f5 c13467f7 = concurrentHashMap.get(str);
                int iM94611i2 = c13467f7.m94611i();
                String strM94610h = c13467f7.m94610h();
                String str2 = iM94611i2 < iM94611i ? "1" : MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE;
                IronLog.INTERNAL.verbose("instance=" + c13467f7.m94605c() + ", instancePriceOrder= " + iM94611i2 + ", loseReasonCode=" + str2 + ", winnerInstance=" + c13467f6.m94605c() + ", winnerInstancePriceOrder=" + iM94611i);
                Iterator<String> it = c13467f7.m94608f().iterator();
                while (it.hasNext()) {
                    C13748d.m96246b().m96252a("reportAuctionLose", c13467f7.m94605c(), C13748d.m96246b().m96249a(it.next(), i3, c13467f6, strM94610h, str2, ""));
                }
            }
        }
        if (c13467f5 != null) {
            Iterator<String> it2 = c13467f5.m94608f().iterator();
            while (it2.hasNext()) {
                C13748d.m96246b().m96252a("reportAuctionLose", "GenericNotifications", C13748d.m96246b().m96249a(it2.next(), i3, c13467f6, "", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE, ""));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96388a(CopyOnWriteArrayList<AbstractC13797y> copyOnWriteArrayList, ConcurrentHashMap<String, C13467f5> concurrentHashMap, int i3, C13467f5 c13467f5, C13467f5 c13467f6) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<AbstractC13797y> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo94947c());
        }
        m96387a(arrayList, concurrentHashMap, i3, c13467f5, c13467f6);
    }

    /* JADX INFO: renamed from: a */
    public boolean m96389a() {
        return this.f101664e.mo96402a();
    }
}
