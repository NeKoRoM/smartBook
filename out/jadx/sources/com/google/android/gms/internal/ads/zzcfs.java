package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.services.core.network.model.HttpRequest;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.ParametersAreNonnullByDefault;
import okhttp3.internal.p420ws.WebSocketProtocol;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes8.dex */
@ParametersAreNonnullByDefault
@VisibleForTesting
public class zzcfs extends WebViewClient implements zzchc {
    public static final /* synthetic */ int zzb = 0;
    private boolean zzA;
    private boolean zzB;
    private int zzC;
    private boolean zzD;

    @Nullable
    private final zzeea zzF;
    private View.OnAttachStateChangeListener zzG;

    @Nullable
    protected zzbyh zza;
    private final zzcfk zzc;

    @Nullable
    private final zzbbl zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzr zzh;
    private zzcha zzi;
    private zzchb zzj;
    private zzbih zzk;
    private zzbij zzl;
    private zzdel zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzac zzw;

    @Nullable
    private zzbsj zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbse zzz = null;
    private final HashSet zzE = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfD)).split(StringUtils.COMMA)));

    @VisibleForTesting
    public zzcfs(zzcfk zzcfkVar, @Nullable zzbbl zzbblVar, boolean z2, zzbsj zzbsjVar, @Nullable zzbse zzbseVar, @Nullable zzeea zzeeaVar) {
        this.zzd = zzbblVar;
        this.zzc = zzcfkVar;
        this.zzs = z2;
        this.zzx = zzbsjVar;
        this.zzF = zzeeaVar;
    }

    @Nullable
    private static WebResourceResponse zzV() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaR)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    @Nullable
    private final WebResourceResponse zzW(String str, Map map) throws IOException {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i3 = 0;
            while (true) {
                i3++;
                if (i3 > 20) {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                com.google.android.gms.ads.internal.zzv.zzq().zzf(this.zzc.getContext(), this.zzc.zzn().afmaVersion, false, httpURLConnection, false, MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
                WebResourceResponse webResourceResponseZzb = null;
                com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                zzlVar.zzc(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                zzlVar.zze(httpURLConnection, responseCode);
                if (responseCode < 300 || responseCode >= 400) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    com.google.android.gms.ads.internal.zzv.zzq();
                    String contentType = httpURLConnection.getContentType();
                    String strTrim = "";
                    String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(Word.TAGS_SPLITTER)[0].trim();
                    com.google.android.gms.ads.internal.zzv.zzq();
                    String contentType2 = httpURLConnection.getContentType();
                    if (!TextUtils.isEmpty(contentType2)) {
                        String[] strArrSplit = contentType2.split(Word.TAGS_SPLITTER);
                        if (strArrSplit.length != 1) {
                            for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                                if (strArrSplit[i4].trim().startsWith(C13832nb.f102271M)) {
                                    String[] strArrSplit2 = strArrSplit[i4].trim().split(C14170v8.i.f104242b);
                                    if (strArrSplit2.length > 1) {
                                        strTrim = strArrSplit2[1].trim();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    String str2 = strTrim;
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    HashMap map2 = new HashMap(headerFields.size());
                    for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                        if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                            map2.put(entry2.getKey(), entry2.getValue().get(0));
                        }
                    }
                    webResourceResponseZzb = com.google.android.gms.ads.internal.zzv.zzr().zzb(strTrim2, str2, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map2, httpURLConnection.getInputStream());
                } else {
                    String headerField = httpURLConnection.getHeaderField(HttpHeaders.LOCATION);
                    if (headerField == null) {
                        throw new IOException("Missing Location header in redirect");
                    }
                    if (!headerField.startsWith("tel:")) {
                        URL url2 = new URL(url, headerField);
                        String protocol = url2.getProtocol();
                        if (protocol == null) {
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Protocol is null");
                            webResourceResponseZzb = zzV();
                        } else if (protocol.equals("http") || protocol.equals(HttpRequest.DEFAULT_SCHEME)) {
                            com.google.android.gms.ads.internal.util.client.zzm.zze("Redirecting to " + headerField);
                            httpURLConnection.disconnect();
                            url = url2;
                        } else {
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Unsupported scheme: " + protocol);
                            webResourceResponseZzb = zzV();
                        }
                    }
                }
                TrafficStats.clearThreadStatsTag();
                return webResourceResponseZzb;
            }
        } catch (Throwable th) {
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzX(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                com.google.android.gms.ads.internal.util.zze.zza("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbjr) it.next()).zza(this.zzc, map);
        }
    }

    private final void zzY() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzG;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzZ(final View view, final zzbyh zzbyhVar, final int i3) {
        if (!zzbyhVar.zzi() || i3 <= 0) {
            return;
        }
        zzbyhVar.zzg(view);
        if (zzbyhVar.zzi()) {
            com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfl
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzp(view, zzbyhVar, i3);
                }
            }, 100L);
        }
    }

    private static final boolean zzaa(zzcfk zzcfkVar) {
        if (zzcfkVar.zzD() != null) {
            return zzcfkVar.zzD().zzai;
        }
        return false;
    }

    private static final boolean zzab(boolean z2, zzcfk zzcfkVar) {
        return (!z2 || zzcfkVar.zzO().zzi() || zzcfkVar.zzU().equals("interstitial_mb")) ? false : true;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzj(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            try {
                if (this.zzc.zzaE()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                    this.zzc.zzX();
                    return;
                }
                this.zzA = true;
                zzchb zzchbVar = this.zzj;
                if (zzchbVar != null) {
                    zzchbVar.zza();
                    this.zzj = null;
                }
                zzg();
                if (this.zzc.zzL() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlD)).booleanValue()) {
                        this.zzc.zzL().zzG(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i3, String str, String str2) {
        this.zzo = true;
        this.zzp = i3;
        this.zzq = str;
        this.zzr = str2;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzaD(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzc(str, Collections.emptyMap());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                    case 127:
                    case 128:
                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriZza = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriZza.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZza.getHost())) {
            zzj(uriZza);
        } else {
            if (this.zzn && webView == this.zzc.zzG()) {
                String scheme = uriZza.getScheme();
                if ("http".equalsIgnoreCase(scheme) || HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzbyh zzbyhVar = this.zza;
                        if (zzbyhVar != null) {
                            zzbyhVar.zzh(str);
                        }
                        this.zzg = null;
                    }
                    zzdel zzdelVar = this.zzm;
                    if (zzdelVar != null) {
                        zzdelVar.zzdG();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            if (this.zzc.zzG().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzavc zzavcVarZzI = this.zzc.zzI();
                    zzffs zzffsVarZzS = this.zzc.zzS();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlI)).booleanValue() || zzffsVarZzS == null) {
                        if (zzavcVarZzI != null && zzavcVarZzI.zzf(uriZza)) {
                            Context context = this.zzc.getContext();
                            zzcfk zzcfkVar = this.zzc;
                            uriZza = zzavcVarZzI.zza(uriZza, context, (View) zzcfkVar, zzcfkVar.zzi());
                        }
                    } else if (zzavcVarZzI != null && zzavcVarZzI.zzf(uriZza)) {
                        Context context2 = this.zzc.getContext();
                        zzcfk zzcfkVar2 = this.zzc;
                        uriZza = zzffsVarZzS.zza(uriZza, context2, (View) zzcfkVar2, zzcfkVar2.zzi());
                    }
                } catch (zzavd unused) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar == null || zzbVar.zzc()) {
                    zzu(new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriZza.toString(), null, null, null, null, null, null), true, false);
                } else {
                    zzbVar.zzb(str);
                }
            }
        }
        return true;
    }

    public final void zzA(String str, zzbjr zzbjrVar) {
        synchronized (this.zzf) {
            try {
                List copyOnWriteArrayList = (List) this.zze.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    this.zze.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(zzbjrVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzB(zzcha zzchaVar) {
        this.zzi = zzchaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzC(int i3, int i4) {
        zzbse zzbseVar = this.zzz;
        if (zzbseVar != null) {
            zzbseVar.zze(i3, i4);
        }
    }

    public final void zzD(boolean z2) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzE(boolean z2) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzF(boolean z2) {
        synchronized (this.zzf) {
            this.zzv = z2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzG() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcaj.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfm
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzn();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzH(boolean z2) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzI(zzchb zzchbVar) {
        this.zzj = zzchbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzJ(zzcnb zzcnbVar, @Nullable zzedp zzedpVar, @Nullable zzflr zzflrVar) {
        zzN("/click");
        if (zzedpVar == null || zzflrVar == null) {
            zzA("/click", new zzbip(this.zzm, zzcnbVar));
        } else {
            zzA("/click", new zzffw(this.zzm, zzcnbVar, zzflrVar, zzedpVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzK(zzcnb zzcnbVar) {
        zzN("/click");
        zzA("/click", new zzbip(this.zzm, zzcnbVar));
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzL(zzcnb zzcnbVar, @Nullable zzedp zzedpVar, @Nullable zzdsm zzdsmVar) {
        zzN("/open");
        zzA("/open", new zzbkd(this.zzy, this.zzz, zzedpVar, zzdsmVar, zzcnbVar));
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzM(zzfet zzfetVar) {
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(this.zzc.getContext())) {
            zzN("/logScionEvent");
            new HashMap();
            zzA("/logScionEvent", new zzbjx(this.zzc.getContext(), zzfetVar.zzaw));
        }
    }

    public final void zzN(String str) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzO(String str, zzbjr zzbjrVar) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbjrVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzP(String str, Predicate predicate) {
        synchronized (this.zzf) {
            try {
                List<zzbjr> list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbjr zzbjrVar : list) {
                    if (predicate.apply(zzbjrVar)) {
                        arrayList.add(zzbjrVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzQ() {
        boolean z2;
        synchronized (this.zzf) {
            z2 = this.zzu;
        }
        return z2;
    }

    public final boolean zzR() {
        boolean z2;
        synchronized (this.zzf) {
            z2 = this.zzv;
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final boolean zzS() {
        boolean z2;
        synchronized (this.zzf) {
            z2 = this.zzs;
        }
        return z2;
    }

    public final boolean zzT() {
        boolean z2;
        synchronized (this.zzf) {
            z2 = this.zzt;
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzU(@Nullable com.google.android.gms.ads.internal.client.zza zzaVar, @Nullable zzbih zzbihVar, @Nullable com.google.android.gms.ads.internal.overlay.zzr zzrVar, @Nullable zzbij zzbijVar, @Nullable com.google.android.gms.ads.internal.overlay.zzac zzacVar, boolean z2, @Nullable zzbju zzbjuVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbsl zzbslVar, @Nullable zzbyh zzbyhVar, @Nullable final zzedp zzedpVar, @Nullable final zzflr zzflrVar, @Nullable zzdsm zzdsmVar, @Nullable zzbkl zzbklVar, @Nullable zzdel zzdelVar, @Nullable zzbkk zzbkkVar, @Nullable zzbke zzbkeVar, @Nullable zzbjs zzbjsVar, @Nullable zzcnb zzcnbVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zzc.getContext(), zzbyhVar, null) : zzbVar;
        this.zzz = new zzbse(this.zzc, zzbslVar);
        this.zza = zzbyhVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaY)).booleanValue()) {
            zzA("/adMetadata", new zzbig(zzbihVar));
        }
        if (zzbijVar != null) {
            zzA("/appEvent", new zzbii(zzbijVar));
        }
        zzA("/backButton", zzbjq.zzj);
        zzA("/refresh", zzbjq.zzk);
        zzA("/canOpenApp", zzbjq.zzb);
        zzA("/canOpenURLs", zzbjq.zza);
        zzA("/canOpenIntents", zzbjq.zzc);
        zzA("/close", zzbjq.zzd);
        zzA("/customClose", zzbjq.zze);
        zzA("/instrument", zzbjq.zzn);
        zzA("/delayPageLoaded", zzbjq.zzp);
        zzA("/delayPageClosed", zzbjq.zzq);
        zzA("/getLocationInfo", zzbjq.zzr);
        zzA("/log", zzbjq.zzg);
        zzA("/mraid", new zzbjy(zzbVar2, this.zzz, zzbslVar));
        zzbsj zzbsjVar = this.zzx;
        if (zzbsjVar != null) {
            zzA("/mraidLoaded", zzbsjVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzA("/open", new zzbkd(zzbVar2, this.zzz, zzedpVar, zzdsmVar, zzcnbVar));
        zzA("/precache", new zzcds());
        zzA("/touch", zzbjq.zzi);
        zzA("/video", zzbjq.zzl);
        zzA("/videoMeta", zzbjq.zzm);
        if (zzedpVar == null || zzflrVar == null) {
            zzA("/click", new zzbip(zzdelVar, zzcnbVar));
            zzA("/httpTrack", zzbjq.zzf);
        } else {
            zzA("/click", new zzffw(zzdelVar, zzcnbVar, zzflrVar, zzedpVar));
            zzA("/httpTrack", new zzbjr() { // from class: com.google.android.gms.internal.ads.zzffx
                @Override // com.google.android.gms.internal.ads.zzbjr
                public final void zza(Object obj, Map map) {
                    zzcfb zzcfbVar = (zzcfb) obj;
                    String str = (String) map.get("u");
                    if (str == null) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("URL missing from httpTrack GMSG.");
                    } else if (zzcfbVar.zzD().zzai) {
                        zzedpVar.zzd(new zzedr(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis(), ((zzcgn) zzcfbVar).zzR().zzb, str, 2));
                    } else {
                        zzflrVar.zzc(str, null);
                    }
                }
            });
        }
        if (com.google.android.gms.ads.internal.zzv.zzo().zzp(this.zzc.getContext())) {
            Map map = new HashMap();
            if (this.zzc.zzD() != null) {
                map = this.zzc.zzD().zzaw;
            }
            zzA("/logScionEvent", new zzbjx(this.zzc.getContext(), map));
        }
        if (zzbjuVar != null) {
            zzA("/setInterstitialProperties", new zzbjt(zzbjuVar));
        }
        if (zzbklVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziz)).booleanValue()) {
                zzA("/inspectorNetworkExtras", zzbklVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziS)).booleanValue() && zzbkkVar != null) {
            zzA("/shareSheet", zzbkkVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziX)).booleanValue() && zzbkeVar != null) {
            zzA("/inspectorOutOfContextTest", zzbkeVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjb)).booleanValue() && zzbjsVar != null) {
            zzA("/inspectorStorage", zzbjsVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlg)).booleanValue()) {
            zzA("/bindPlayStoreOverlay", zzbjq.zzu);
            zzA("/presentPlayStoreOverlay", zzbjq.zzv);
            zzA("/expandPlayStoreOverlay", zzbjq.zzw);
            zzA("/collapsePlayStoreOverlay", zzbjq.zzx);
            zzA("/closePlayStoreOverlay", zzbjq.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdq)).booleanValue()) {
            zzA("/setPAIDPersonalizationEnabled", zzbjq.zzA);
            zzA("/resetPAID", zzbjq.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlC)).booleanValue()) {
            zzcfk zzcfkVar = this.zzc;
            if (zzcfkVar.zzD() != null && zzcfkVar.zzD().zzar) {
                zzA("/writeToLocalStorage", zzbjq.zzB);
                zzA("/clearLocalStorageKeys", zzbjq.zzC);
            }
        }
        this.zzg = zzaVar;
        this.zzh = zzrVar;
        this.zzk = zzbihVar;
        this.zzl = zzbijVar;
        this.zzw = zzacVar;
        this.zzy = zzbVar3;
        this.zzm = zzdelVar;
        this.zzn = z2;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b9 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #13 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0028, B:12:0x003a, B:14:0x0041, B:16:0x004d, B:18:0x0069, B:20:0x0082, B:22:0x0099, B:23:0x009c, B:25:0x009f, B:28:0x00b9, B:30:0x00d1, B:32:0x00ea, B:77:0x01bd, B:49:0x0176, B:97:0x02a4, B:85:0x022b, B:86:0x0254, B:84:0x0203, B:48:0x014f, B:31:0x00de, B:87:0x0255, B:89:0x025f, B:91:0x0265, B:93:0x0298, B:99:0x02b3, B:101:0x02b9, B:103:0x02c7), top: B:112:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02cc A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f8 A[Catch: all -> 0x01b1, TryCatch #8 {all -> 0x01b1, blocks: (B:70:0x0196, B:72:0x01a8, B:76:0x01b3, B:80:0x01e6, B:82:0x01f8, B:83:0x01ff), top: B:111:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02a4 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #13 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000c, B:5:0x0019, B:10:0x0028, B:12:0x003a, B:14:0x0041, B:16:0x004d, B:18:0x0069, B:20:0x0082, B:22:0x0099, B:23:0x009c, B:25:0x009f, B:28:0x00b9, B:30:0x00d1, B:32:0x00ea, B:77:0x01bd, B:49:0x0176, B:97:0x02a4, B:85:0x022b, B:86:0x0254, B:84:0x0203, B:48:0x014f, B:31:0x00de, B:87:0x0255, B:89:0x025f, B:91:0x0265, B:93:0x0298, B:99:0x02b3, B:101:0x02b9, B:103:0x02c7), top: B:112:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected final WebResourceResponse zzc(String str, Map map) throws Throwable {
        int i3;
        InputStream inputStreamZza;
        Long l2;
        final boolean z2;
        InputStream inputStreamZzc;
        final boolean z3;
        final boolean z4;
        String str2;
        try {
            Map map2 = new HashMap();
            if (this.zzc.zzD() != null) {
                map2 = this.zzc.zzD().zzaw;
            }
            String strZzc = zzbyx.zzc(str, this.zzc.getContext(), this.zzD, map2);
            if (!strZzc.equals(str)) {
                return zzW(strZzc, map);
            }
            zzbax zzbaxVarZza = zzbax.zza(Uri.parse(str));
            if (zzbaxVarZza != null) {
                HashMap map3 = new HashMap();
                map3.put("Access-Control-Allow-Origin", "*");
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listZze = zzfxd.zzb(zzfwf.zzc('-')).zze(uri.getQueryParameter("range"));
                    if (listZze.size() == 2) {
                        int i4 = Integer.parseInt((String) listZze.get(0));
                        int i5 = Integer.parseInt((String) listZze.get(1)) + 1;
                        if (i4 > 0) {
                            zzbaxVarZza.zzh = i4;
                        }
                        i3 = i5 - i4;
                    } else {
                        i3 = -1;
                    }
                } else {
                    i3 = -1;
                }
                String str3 = "X-Afma-Gcache-CachedBytes";
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzep)).booleanValue()) {
                    zzbaxVarZza.zzi = zzfxf.zzc(this.zzc.zzr());
                    zzbaxVarZza.zzj = this.zzc.zzf();
                    if (zzbaxVarZza.zzg) {
                        l2 = (Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzer);
                    } else {
                        l2 = (Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeq);
                    }
                    try {
                        long jLongValue = l2.longValue();
                        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
                        com.google.android.gms.ads.internal.zzv.zzd();
                        Future futureZza = zzbbi.zza(this.zzc.getContext(), zzbaxVarZza);
                        try {
                            zzbbj zzbbjVar = (zzbbj) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                try {
                                    map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbbjVar.zzd()));
                                    map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbbjVar.zzf()));
                                    map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbbjVar.zze()));
                                    map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbbjVar.zza()));
                                    inputStreamZzc = zzbbjVar.zzc();
                                    if (i3 != -1) {
                                        try {
                                            inputStreamZzc = zzgce.zza(inputStreamZzc, i3);
                                        } catch (InterruptedException e3) {
                                            e = e3;
                                            z4 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            Thread.currentThread().interrupt();
                                            final long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzo(z4, jElapsedRealtime2);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime2 + "ms";
                                        } catch (ExecutionException e4) {
                                            e = e4;
                                            z3 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime3 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzo(z3, jElapsedRealtime3);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime3 + "ms";
                                        } catch (TimeoutException e5) {
                                            e = e5;
                                            z3 = true;
                                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureZza.cancel(true);
                                            final long jElapsedRealtime4 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.zza.zzo(z3, jElapsedRealtime4);
                                                }
                                            });
                                            str2 = "Cache connection took " + jElapsedRealtime4 + "ms";
                                        }
                                    }
                                    final long jElapsedRealtime5 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                    final boolean z5 = true;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.zza.zzo(z5, jElapsedRealtime5);
                                        }
                                    });
                                    str2 = "Cache connection took " + jElapsedRealtime5 + "ms";
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = 1;
                                    final long jElapsedRealtime6 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                    com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.zza.zzo(z2, jElapsedRealtime6);
                                        }
                                    });
                                    com.google.android.gms.ads.internal.util.zze.zza("Cache connection took " + jElapsedRealtime6 + "ms");
                                    throw th;
                                }
                            } catch (InterruptedException e6) {
                                e = e6;
                                inputStreamZzc = null;
                            } catch (ExecutionException e7) {
                                e = e7;
                                inputStreamZzc = null;
                                z3 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime7 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.zza.zzo(z3, jElapsedRealtime7);
                                    }
                                });
                                str2 = "Cache connection took " + jElapsedRealtime7 + "ms";
                                com.google.android.gms.ads.internal.util.zze.zza(str2);
                                inputStreamZza = inputStreamZzc;
                                if (inputStreamZza != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                    return null;
                                }
                                return null;
                            } catch (TimeoutException e8) {
                                e = e8;
                                inputStreamZzc = null;
                                z3 = true;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureZza.cancel(true);
                                final long jElapsedRealtime8 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.zza.zzo(z3, jElapsedRealtime8);
                                    }
                                });
                                str2 = "Cache connection took " + jElapsedRealtime8 + "ms";
                                com.google.android.gms.ads.internal.util.zze.zza(str2);
                                inputStreamZza = inputStreamZzc;
                                if (inputStreamZza != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                                }
                                if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                    return null;
                                }
                                return null;
                            }
                        } catch (InterruptedException e9) {
                            e = e9;
                            inputStreamZzc = null;
                            z4 = false;
                        } catch (ExecutionException e10) {
                            e = e10;
                            inputStreamZzc = null;
                            z3 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime9 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzo(z3, jElapsedRealtime9);
                                }
                            });
                            str2 = "Cache connection took " + jElapsedRealtime9 + "ms";
                            com.google.android.gms.ads.internal.util.zze.zza(str2);
                            inputStreamZza = inputStreamZzc;
                            if (inputStreamZza != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                return null;
                            }
                            return null;
                        } catch (TimeoutException e11) {
                            e = e11;
                            inputStreamZzc = null;
                            z3 = false;
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeu)).booleanValue()) {
                                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureZza.cancel(true);
                            final long jElapsedRealtime10 = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime;
                            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfo
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzo(z3, jElapsedRealtime10);
                                }
                            });
                            str2 = "Cache connection took " + jElapsedRealtime10 + "ms";
                            com.google.android.gms.ads.internal.util.zze.zza(str2);
                            inputStreamZza = inputStreamZzc;
                            if (inputStreamZza != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                            }
                            if (com.google.android.gms.ads.internal.util.client.zzl.zzk()) {
                                return null;
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = 0;
                        }
                        com.google.android.gms.ads.internal.util.zze.zza(str2);
                        inputStreamZza = inputStreamZzc;
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = str3;
                    }
                } else {
                    zzbau zzbauVarZzb = com.google.android.gms.ads.internal.zzv.zzc().zzb(zzbaxVarZza);
                    if (zzbauVarZzb == null || !zzbauVarZzb.zze()) {
                        inputStreamZza = null;
                    } else {
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbauVarZzb.zzd()));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbauVarZzb.zzg()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbauVarZzb.zzf()));
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbauVarZzb.zza()));
                        InputStream inputStreamZzc2 = zzbauVarZzb.zzc();
                        inputStreamZza = i3 != -1 ? zzgce.zza(inputStreamZzc2, i3) : inputStreamZzc2;
                    }
                }
                if (inputStreamZza != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZza);
                }
            }
            if (com.google.android.gms.ads.internal.util.client.zzl.zzk() || !((Boolean) zzbej.zzb.zze()).booleanValue()) {
                return null;
            }
            return zzW(str, map);
        } catch (Exception e12) {
            e = e12;
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest");
            return zzV();
        } catch (NoClassDefFoundError e13) {
            e = e13;
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "AdWebViewClient.interceptRequest");
            return zzV();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final com.google.android.gms.ads.internal.zzb zzd() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdG() {
        zzdel zzdelVar = this.zzm;
        if (zzdelVar != null) {
            zzdelVar.zzdG();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdf() {
        zzdel zzdelVar = this.zzm;
        if (zzdelVar != null) {
            zzdelVar.zzdf();
        }
    }

    public final void zzg() {
        if (this.zzi != null && ((this.zzA && this.zzC <= 0) || this.zzB || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbW)).booleanValue() && this.zzc.zzm() != null) {
                zzbcu.zza(this.zzc.zzm().zza(), this.zzc.zzk(), "awfllc");
            }
            zzcha zzchaVar = this.zzi;
            boolean z2 = false;
            if (!this.zzB && !this.zzo) {
                z2 = true;
            }
            zzchaVar.zza(z2, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zzc.zzaf();
    }

    public final void zzh() {
        zzbyh zzbyhVar = this.zza;
        if (zzbyhVar != null) {
            zzbyhVar.zze();
            this.zza = null;
        }
        zzY();
        synchronized (this.zzf) {
            try {
                this.zze.clear();
                this.zzg = null;
                this.zzh = null;
                this.zzi = null;
                this.zzj = null;
                this.zzk = null;
                this.zzl = null;
                this.zzn = false;
                this.zzs = false;
                this.zzt = false;
                this.zzu = false;
                this.zzw = null;
                this.zzy = null;
                this.zzx = null;
                zzbse zzbseVar = this.zzz;
                if (zzbseVar != null) {
                    zzbseVar.zza(true);
                    this.zzz = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzi(boolean z2) {
        this.zzD = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzj(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.zze;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgC)).booleanValue() || com.google.android.gms.ads.internal.zzv.zzp().zzg() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            zzcaj.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfn
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    int i3 = zzcfs.zzb;
                    com.google.android.gms.ads.internal.zzv.zzp().zzg().zze(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfC)).booleanValue() && this.zzE.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfE)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzgei.zzr(com.google.android.gms.ads.internal.zzv.zzq().zzb(uri), new zzcfq(this, list, path, uri), zzcaj.zze);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzv.zzq();
        zzX(com.google.android.gms.ads.internal.util.zzs.zzP(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzk() {
        zzbbl zzbblVar = this.zzd;
        if (zzbblVar != null) {
            zzbblVar.zzc(10005);
        }
        this.zzB = true;
        this.zzp = GamesActivityResultCodes.RESULT_APP_MISCONFIGURED;
        this.zzq = "Page loaded delay cancel.";
        zzg();
        this.zzc.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzl() {
        synchronized (this.zzf) {
        }
        this.zzC++;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzm() {
        this.zzC--;
        zzg();
    }

    final /* synthetic */ void zzn() {
        this.zzc.zzad();
        com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL = this.zzc.zzL();
        if (zzmVarZzL != null) {
            zzmVarZzL.zzz();
        }
    }

    final /* synthetic */ void zzo(boolean z2, long j3) {
        this.zzc.zzv(z2, j3);
    }

    final /* synthetic */ void zzp(View view, zzbyh zzbyhVar, int i3) {
        zzZ(view, zzbyhVar, i3 - 1);
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzq(int i3, int i4, boolean z2) {
        zzbsj zzbsjVar = this.zzx;
        if (zzbsjVar != null) {
            zzbsjVar.zzb(i3, i4);
        }
        zzbse zzbseVar = this.zzz;
        if (zzbseVar != null) {
            zzbseVar.zzd(i3, i4, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchc
    public final void zzr() {
        zzbyh zzbyhVar = this.zza;
        if (zzbyhVar != null) {
            WebView webViewZzG = this.zzc.zzG();
            if (ViewCompat.m27908Y(webViewZzG)) {
                zzZ(webViewZzG, zzbyhVar, 10);
                return;
            }
            zzY();
            zzcfp zzcfpVar = new zzcfp(this, zzbyhVar);
            this.zzG = zzcfpVar;
            ((View) this.zzc).addOnAttachStateChangeListener(zzcfpVar);
        }
    }

    public final void zzu(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z2, boolean z3) {
        zzcfk zzcfkVar = this.zzc;
        boolean zZzaF = zzcfkVar.zzaF();
        boolean z4 = zzab(zZzaF, zzcfkVar) || z3;
        boolean z5 = z4 || !z2;
        com.google.android.gms.ads.internal.client.zza zzaVar = z4 ? null : this.zzg;
        com.google.android.gms.ads.internal.overlay.zzr zzrVar = zZzaF ? null : this.zzh;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        zzcfk zzcfkVar2 = this.zzc;
        zzx(new AdOverlayInfoParcel(zzcVar, zzaVar, zzrVar, zzacVar, zzcfkVar2.zzn(), zzcfkVar2, z5 ? null : this.zzm));
    }

    public final void zzv(String str, String str2, int i3) {
        zzeea zzeeaVar = this.zzF;
        zzcfk zzcfkVar = this.zzc;
        zzx(new AdOverlayInfoParcel(zzcfkVar, zzcfkVar.zzn(), str, str2, 14, zzeeaVar));
    }

    public final void zzw(boolean z2, int i3, boolean z3) {
        zzcfk zzcfkVar = this.zzc;
        boolean zZzab = zzab(zzcfkVar.zzaF(), zzcfkVar);
        boolean z4 = true;
        if (!zZzab && z3) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzab ? null : this.zzg;
        com.google.android.gms.ads.internal.overlay.zzr zzrVar = this.zzh;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        zzcfk zzcfkVar2 = this.zzc;
        zzx(new AdOverlayInfoParcel(zzaVar, zzrVar, zzacVar, zzcfkVar2, z2, i3, zzcfkVar2.zzn(), z4 ? null : this.zzm, zzaa(this.zzc) ? this.zzF : null));
    }

    public final void zzx(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbse zzbseVar = this.zzz;
        boolean zZzf = zzbseVar != null ? zzbseVar.zzf() : false;
        com.google.android.gms.ads.internal.zzv.zzj();
        com.google.android.gms.ads.internal.overlay.zzn.zza(this.zzc.getContext(), adOverlayInfoParcel, !zZzf);
        zzbyh zzbyhVar = this.zza;
        if (zzbyhVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzbyhVar.zzh(str);
        }
    }

    public final void zzy(boolean z2, int i3, String str, String str2, boolean z3) {
        zzcfk zzcfkVar = this.zzc;
        boolean zZzaF = zzcfkVar.zzaF();
        boolean zZzab = zzab(zZzaF, zzcfkVar);
        boolean z4 = true;
        if (!zZzab && z3) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzab ? null : this.zzg;
        zzcfr zzcfrVar = zZzaF ? null : new zzcfr(this.zzc, this.zzh);
        zzbih zzbihVar = this.zzk;
        zzbij zzbijVar = this.zzl;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        zzcfk zzcfkVar2 = this.zzc;
        zzx(new AdOverlayInfoParcel(zzaVar, zzcfrVar, zzbihVar, zzbijVar, zzacVar, zzcfkVar2, z2, i3, str, str2, zzcfkVar2.zzn(), z4 ? null : this.zzm, zzaa(this.zzc) ? this.zzF : null));
    }

    public final void zzz(boolean z2, int i3, String str, boolean z3, boolean z4) {
        zzcfk zzcfkVar = this.zzc;
        boolean zZzaF = zzcfkVar.zzaF();
        boolean zZzab = zzab(zZzaF, zzcfkVar);
        boolean z5 = true;
        if (!zZzab && z3) {
            z5 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzab ? null : this.zzg;
        zzcfr zzcfrVar = zZzaF ? null : new zzcfr(this.zzc, this.zzh);
        zzbih zzbihVar = this.zzk;
        zzbij zzbijVar = this.zzl;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        zzcfk zzcfkVar2 = this.zzc;
        zzx(new AdOverlayInfoParcel(zzaVar, zzcfrVar, zzbihVar, zzbijVar, zzacVar, zzcfkVar2, z2, i3, str, zzcfkVar2.zzn(), z5 ? null : this.zzm, zzaa(this.zzc) ? this.zzF : null, z4));
    }
}
