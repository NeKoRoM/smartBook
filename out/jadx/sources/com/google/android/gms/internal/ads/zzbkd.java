package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbkd implements zzbjr {

    @Nullable
    private final com.google.android.gms.ads.internal.zzb zza;

    @Nullable
    private final zzdsm zzb;

    @Nullable
    private final zzbse zzd;

    @Nullable
    private final zzedp zze;

    @Nullable
    private final zzcnb zzf;
    private com.google.android.gms.ads.internal.overlay.zzaa zzg = null;
    private final zzges zzh = zzcaj.zzf;
    private final com.google.android.gms.ads.internal.util.client.zzr zzc = new com.google.android.gms.ads.internal.util.client.zzr(null);

    public zzbkd(com.google.android.gms.ads.internal.zzb zzbVar, zzbse zzbseVar, zzedp zzedpVar, zzdsm zzdsmVar, zzcnb zzcnbVar) {
        this.zza = zzbVar;
        this.zzd = zzbseVar;
        this.zze = zzedpVar;
        this.zzb = zzdsmVar;
        this.zzf = zzcnbVar;
    }

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    @VisibleForTesting
    static Uri zzc(Context context, zzavc zzavcVar, Uri uri, View view, @Nullable Activity activity, @Nullable zzffs zzffsVar) {
        if (zzavcVar == null) {
            return uri;
        }
        try {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlI)).booleanValue() || zzffsVar == null) {
                if (zzavcVar.zze(uri)) {
                    uri = zzavcVar.zza(uri, context, view, activity);
                }
            } else if (zzavcVar.zze(uri)) {
                uri = zzffsVar.zza(uri, context, view, activity);
            }
        } catch (zzavd unused) {
        } catch (Exception e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "OpenGmsgHandler.maybeAddClickSignalsToUri");
        }
        return uri;
    }

    @VisibleForTesting
    static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error adding click uptime parameter to url: ".concat(String.valueOf(uri.toString())), e3);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:116:0x02ed  */
    public final void zzh(String str, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, String str2) {
        String str3;
        boolean z2;
        HashMap map2;
        boolean z3;
        String string;
        zzcfk zzcfkVar = (zzcfk) zzaVar;
        zzfet zzfetVarZzD = zzcfkVar.zzD();
        zzfew zzfewVarZzR = zzcfkVar.zzR();
        boolean zZzg = false;
        if (zzfetVarZzD == null || zzfewVarZzR == null) {
            str3 = "";
            z2 = false;
        } else {
            String str4 = zzfewVarZzR.zzb;
            z2 = zzfetVarZzD.zzai;
            str3 = str4;
        }
        boolean z4 = (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkr)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) ? false : true;
        boolean z5 = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmt)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals(C13781a.f101796g);
        if ("expand".equalsIgnoreCase(str2)) {
            if (zzcfkVar.zzaF()) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot expand WebView that is already expanded.");
                return;
            } else {
                zzk(false);
                ((zzcgu) zzaVar).zzaL(zzf(map), zzb(map), z4);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            zzk(false);
            boolean z6 = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlD)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((zzcgu) zzaVar).zzaN(zzf(map), zzb(map), str, z4, z6);
                return;
            } else {
                ((zzcgu) zzaVar).zzaM(zzf(map), zzb(map), (String) map.get("html"), (String) map.get("baseurl"), z4);
                return;
            }
        }
        Intent uri = null;
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = zzcfkVar.getContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeH)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("User opt out chrome custom tab.");
                zzm(10);
            } else {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeF)).booleanValue()) {
                    zZzg = zzbdo.zzg(context);
                } else if (CustomTabsClient.m1998c(context, null) != null) {
                    zZzg = true;
                }
                if (zZzg) {
                    zzk(true);
                    if (TextUtils.isEmpty(str)) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot open browser with null or empty url");
                        zzm(7);
                        return;
                    }
                    Uri uriZzd = zzd(zzc(zzcfkVar.getContext(), zzcfkVar.zzI(), Uri.parse(str), zzcfkVar.zzF(), zzcfkVar.zzi(), zzcfkVar.zzS()));
                    if (z2 && this.zze != null && zzl(zzaVar, zzcfkVar.getContext(), uriZzd.toString(), str3)) {
                        return;
                    }
                    this.zzg = new zzbka(this);
                    ((zzcgu) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(null, uriZzd.toString(), null, null, null, null, null, null, ObjectWrapper.wrap(this.zzg).asBinder(), true), z4, z5);
                    return;
                }
                zzm(4);
            }
            map.put("use_first_package", C13781a.f101796g);
            map.put("use_running_process", C13781a.f101796g);
            zzj(zzaVar, map, z2, str3, z4, z5);
            return;
        }
        if (MBridgeConstans.DYNAMIC_VIEW_WX_APP.equalsIgnoreCase(str2) && C13781a.f101796g.equalsIgnoreCase((String) map.get("system_browser"))) {
            zzj(zzaVar, map, z2, str3, z4, z5);
            return;
        }
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhS)).booleanValue()) {
                zzk(true);
                String str5 = (String) map.get(TtmlNode.TAG_P);
                if (str5 == null) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Package name missing from open app action.");
                    return;
                }
                if (z2 && this.zze != null && zzl(zzaVar, zzcfkVar.getContext(), str5, str3)) {
                    return;
                }
                PackageManager packageManager = zzcfkVar.getContext().getPackageManager();
                if (packageManager == null) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot get package manager from open app action.");
                    return;
                }
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                if (launchIntentForPackage != null) {
                    ((zzcgu) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.zzg), z4, z5);
                    return;
                }
                return;
            }
            return;
        }
        zzk(true);
        String str6 = (String) map.get("intent_url");
        if (!TextUtils.isEmpty(str6)) {
            try {
                uri = Intent.parseUri(str6, 0);
            } catch (URISyntaxException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Error parsing the url: ".concat(String.valueOf(str6)), e3);
            }
        }
        Intent intent = uri;
        if (intent != null && intent.getData() != null) {
            Uri data = intent.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriZzd2 = zzd(zzc(zzcfkVar.getContext(), zzcfkVar.zzI(), data, zzcfkVar.zzF(), zzcfkVar.zzi(), zzcfkVar.zzS()));
                if (TextUtils.isEmpty(intent.getType())) {
                    intent.setData(uriZzd2);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhT)).booleanValue()) {
                        intent.setDataAndType(uriZzd2, intent.getType());
                    } else {
                        intent.setData(uriZzd2);
                    }
                }
            }
        }
        boolean z7 = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzil)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map.containsKey("event_id");
        HashMap map3 = new HashMap();
        if (z7) {
            map2 = map3;
            this.zzg = new zzbkb(this, z4, zzaVar, map3, map);
            z3 = false;
        } else {
            map2 = map3;
            z3 = z4;
        }
        if (intent != null) {
            if (!z2 || this.zze == null || !zzl(zzaVar, zzcfkVar.getContext(), intent.getData().toString(), str3)) {
                ((zzcgu) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(intent, this.zzg), z3, z5);
                return;
            } else {
                if (z7) {
                    map2.put((String) map.get("event_id"), Boolean.TRUE);
                    ((zzbmm) zzaVar).zzd("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        boolean z8 = z5;
        if (TextUtils.isEmpty(str)) {
            string = str;
        } else {
            string = zzd(zzc(zzcfkVar.getContext(), zzcfkVar.zzI(), Uri.parse(str), zzcfkVar.zzF(), zzcfkVar.zzi(), zzcfkVar.zzS())).toString();
        }
        if (!z2 || this.zze == null || !zzl(zzaVar, zzcfkVar.getContext(), string, str3)) {
            ((zzcgu) zzaVar).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc((String) map.get("i"), string, (String) map.get("m"), (String) map.get(TtmlNode.TAG_P), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), this.zzg), z3, z8);
        } else if (z7) {
            map2.put((String) map.get(r5), Boolean.TRUE);
            ((zzbmm) zzaVar).zzd("openIntentAsync", map2);
        }
    }

    private final void zzi(Context context, String str, String str2) {
        this.zze.zzc(str);
        zzdsm zzdsmVar = this.zzb;
        if (zzdsmVar != null) {
            zzeea.zzd(context, zzdsmVar, this.zze, str, "dialog_not_shown", zzfzr.zze("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0107  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0156 A[PHI: r21
      0x0156: PHI (r21v2 java.util.ArrayList) = (r21v1 java.util.ArrayList), (r21v1 java.util.ArrayList), (r21v1 java.util.ArrayList), (r21v3 java.util.ArrayList) binds: [B:32:0x010f, B:33:0x0111, B:35:0x0117, B:65:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    private final void zzj(com.google.android.gms.ads.internal.client.zza zzaVar, Map map, boolean z2, String str, boolean z3, boolean z4) {
        ?? r2;
        ArrayList arrayList;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoZzc;
        com.google.android.gms.ads.internal.client.zza zzaVar2;
        boolean z5 = true;
        zzk(true);
        zzcfk zzcfkVar = (zzcfk) zzaVar;
        Context context = zzcfkVar.getContext();
        zzavc zzavcVarZzI = zzcfkVar.zzI();
        View viewZzF = zzcfkVar.zzF();
        zzffs zzffsVarZzS = zzcfkVar.zzS();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        Object objBuild = null;
        if (TextUtils.isEmpty(str2)) {
            r2 = objBuild;
        } else {
            Uri uriZzd = zzd(zzc(context, zzavcVarZzI, Uri.parse(str2), viewZzF, null, zzffsVarZzS));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z7 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeB)).booleanValue()) {
                    z5 = false;
                }
            }
            if ("http".equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme(HttpRequest.DEFAULT_SCHEME).build();
            } else if (HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(uriZzd.getScheme())) {
                objBuild = uriZzd.buildUpon().scheme("http").build();
            }
            ?? r3 = objBuild;
            ArrayList arrayList2 = new ArrayList();
            Intent intentZza = zzbkc.zza(uriZzd, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
            Intent intentZza2 = zzbkc.zza(r3, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
            if (z5) {
                com.google.android.gms.ads.internal.zzv.zzq();
                com.google.android.gms.ads.internal.util.zzs.zzo(context, intentZza);
                com.google.android.gms.ads.internal.zzv.zzq();
                com.google.android.gms.ads.internal.util.zzs.zzo(context, intentZza2);
            }
            ArrayList arrayList3 = arrayList2;
            ResolveInfo resolveInfoZzd = zzbkc.zzd(intentZza, arrayList2, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
            if (resolveInfoZzd != null) {
                objBuild = zzbkc.zzb(intentZza, resolveInfoZzd, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
            } else if (intentZza2 == null || (resolveInfoZzc = zzbkc.zzc(intentZza2, context, zzavcVarZzI, viewZzF, zzffsVarZzS)) == null) {
                if (!arrayList3.isEmpty()) {
                    if (z7 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                        arrayList = arrayList3;
                        if (z6) {
                            objBuild = zzbkc.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                        }
                    } else {
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                ArrayList arrayList4 = arrayList3;
                                ResolveInfo resolveInfo = (ResolveInfo) arrayList4.get(i3);
                                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                while (true) {
                                    int i4 = i3 + 1;
                                    if (!it.hasNext()) {
                                        arrayList3 = arrayList4;
                                        i3 = i4;
                                    } else if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        objBuild = zzbkc.zzb(intentZza, resolveInfo, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                                    }
                                }
                            } else {
                                arrayList = arrayList3;
                                if (z6) {
                                    objBuild = zzbkc.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                                }
                            }
                        }
                    }
                }
                r2 = intentZza;
            } else {
                Intent intentZzb = zzbkc.zzb(intentZza, resolveInfoZzc, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                ResolveInfo resolveInfoZzc2 = zzbkc.zzc(intentZzb, context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                r2 = intentZzb;
                if (resolveInfoZzc2 == null) {
                    if (!arrayList3.isEmpty()) {
                        if (z7) {
                            arrayList = arrayList3;
                            if (z6) {
                                objBuild = zzbkc.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                            }
                        } else {
                            arrayList = arrayList3;
                            if (z6) {
                                objBuild = zzbkc.zzb(intentZza, (ResolveInfo) arrayList.get(0), context, zzavcVarZzI, viewZzF, zzffsVarZzS);
                            }
                        }
                    }
                    r2 = intentZza;
                }
            }
            r2 = objBuild;
        }
        if (!z2 || this.zze == null || r2 == 0) {
            zzaVar2 = zzaVar;
        } else {
            zzaVar2 = zzaVar;
            if (zzl(zzaVar2, zzcfkVar.getContext(), r2.getData().toString(), str)) {
                return;
            }
        }
        try {
            ((zzcgu) zzaVar2).zzaJ(new com.google.android.gms.ads.internal.overlay.zzc(r2, this.zzg), z3, z4);
        } catch (ActivityNotFoundException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj(e3.getMessage());
        }
    }

    private final void zzk(boolean z2) {
        zzbse zzbseVar = this.zzd;
        if (zzbseVar != null) {
            zzbseVar.zza(z2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(com.google.android.gms.internal.ads.zzbcn.zzid)).booleanValue() : ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(com.google.android.gms.internal.ads.zzbcn.zzic)).booleanValue()) != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzl(com.google.android.gms.ads.internal.client.zza zzaVar, Context context, String str, String str2) {
        zzbtm zzbtmVar;
        zzdsm zzdsmVar = this.zzb;
        if (zzdsmVar != null) {
            zzeea.zzc(context, zzdsmVar, this.zze, str2, "offline_open");
        }
        if (com.google.android.gms.ads.internal.zzv.zzp().zzA(context)) {
            this.zze.zzh(this.zzc, str2);
            return false;
        }
        zzcfk zzcfkVar = (zzcfk) zzaVar;
        zzfet zzfetVarZzD = zzcfkVar.zzD();
        boolean z2 = (zzfetVarZzD == null || (zzbtmVar = zzfetVarZzD.zzad) == null || !zzbtmVar.zza || zzbtmVar.zzb == null || !zzbtmVar.zzc) ? false : true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzii)).booleanValue() && z2) {
            zzdsm zzdsmVar2 = this.zzb;
            if (zzdsmVar2 != null) {
                zzeea.zzc(context, zzdsmVar2, this.zze, str2, "onfs");
            }
            return false;
        }
        com.google.android.gms.ads.internal.zzv.zzq();
        com.google.android.gms.ads.internal.util.zzbq zzbqVarZzz = com.google.android.gms.ads.internal.util.zzs.zzz(context);
        com.google.android.gms.ads.internal.zzv.zzq();
        boolean zM26773a = NotificationManagerCompat.m26771d(context).m26773a();
        boolean zZzi = com.google.android.gms.ads.internal.zzv.zzr().zzi(context, "offline_notification_channel");
        boolean z3 = zzcfkVar.zzO().zzi() && zzcfkVar.zzi() == null;
        if (!zM26773a) {
            com.google.android.gms.ads.internal.zzv.zzq();
            if (!NotificationManagerCompat.m26771d(context).m26773a()) {
            }
            zzi(context, str2, "notifications_disabled");
            return false;
        }
        if (zZzi) {
            zzi(context, str2, "notification_channel_disabled");
            return false;
        }
        if (zzbqVarZzz == null) {
            zzi(context, str2, "work_manager_unavailable");
            return false;
        }
        if (z3) {
            zzi(context, str2, "ad_no_activity");
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzia)).booleanValue()) {
            zzi(context, str2, "notification_flow_disabled");
            return false;
        }
        if (zzcfkVar.zzL() == null || zzcfkVar.zzi() == null) {
            ((zzcgu) zzaVar).zzaK(str2, str, 14);
        } else {
            zzeeb zzeebVarZze = zzeec.zze();
            zzeebVarZze.zza(zzcfkVar.zzi());
            zzeebVarZze.zzb(null);
            zzeebVarZze.zzc(str2);
            zzeebVarZze.zzd(str);
            try {
                zzcfkVar.zzL().zzf(zzeebVarZze.zze());
            } catch (Exception e3) {
                zzi(context, str2, e3.getMessage());
                return false;
            }
        }
        zzaVar.onAdClicked();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzm(int i3) {
        zzdsm zzdsmVar;
        String str;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeE)).booleanValue() || (zzdsmVar = this.zzb) == null) {
            return;
        }
        zzdsl zzdslVarZza = zzdsmVar.zza();
        zzdslVarZza.zzb("action", "cct_action");
        switch (i3) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        zzdslVarZza.zzb("cct_open_status", str);
        zzdslVarZza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.client.zza zzaVar = (com.google.android.gms.ads.internal.client.zza) obj;
        String str = (String) map.get("u");
        Map map2 = new HashMap();
        zzcfk zzcfkVar = (zzcfk) zzaVar;
        if (zzcfkVar.zzD() != null) {
            map2 = zzcfkVar.zzD().zzaw;
        }
        String strZzc = zzbyx.zzc(str, zzcfkVar.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.zza;
        if (zzbVar == null || zzbVar.zzc()) {
            zzgei.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjI)).booleanValue() && this.zzf != null && zzcnb.zzj(strZzc)) ? this.zzf.zzb(strZzc, com.google.android.gms.ads.internal.client.zzbc.zze()) : zzgei.zzh(strZzc), new zzbjz(this, map, zzaVar, str2), this.zzh);
        } else {
            zzbVar.zzb(strZzc);
        }
    }
}
