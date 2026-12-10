package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.ads.AdService;
import com.google.android.gms.ads.NotificationHandlerActivity;
import com.google.android.gms.ads.impl.C10276R;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

/* JADX INFO: loaded from: classes4.dex */
public final class zzeea extends zzbsy {

    @VisibleForTesting
    final Map zza = new HashMap();
    private final Context zzb;
    private final zzdsm zzc;
    private final com.google.android.gms.ads.internal.util.client.zzr zzd;
    private final zzedp zze;
    private String zzf;
    private String zzg;

    @VisibleForTesting
    public zzeea(Context context, zzedp zzedpVar, com.google.android.gms.ads.internal.util.client.zzr zzrVar, zzdsm zzdsmVar) {
        this.zzb = context;
        this.zzc = zzdsmVar;
        this.zzd = zzrVar;
        this.zze = zzedpVar;
    }

    public static void zzc(Context context, zzdsm zzdsmVar, zzedp zzedpVar, String str, String str2) {
        zzd(context, zzdsmVar, zzedpVar, str, str2, new HashMap());
    }

    public static void zzd(Context context, zzdsm zzdsmVar, zzedp zzedpVar, String str, String str2, Map map) {
        String strZze;
        String str3 = true != com.google.android.gms.ads.internal.zzv.zzp().zzA(context) ? "offline" : CustomTabsCallback.ONLINE_EXTRAS_KEY;
        if (zzdsmVar != null) {
            zzdsl zzdslVarZza = zzdsmVar.zza();
            zzdslVarZza.zzb("gqi", str);
            zzdslVarZza.zzb("action", str2);
            zzdslVarZza.zzb("device_connectivity", str3);
            zzdslVarZza.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                zzdslVarZza.zzb((String) entry.getKey(), (String) entry.getValue());
            }
            strZze = zzdslVarZza.zze();
        } else {
            strZze = "";
        }
        zzedpVar.zzd(new zzedr(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis(), str, strZze, 2));
    }

    @VisibleForTesting
    public static final PendingIntent zzr(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, AdService.CLASS_NAME);
            return zzftr.zzb(context, 0, intent, zzftr.zza | 1073741824, 0);
        }
        intent.setClassName(context, NotificationHandlerActivity.CLASS_NAME);
        return zzftr.zza(context, 0, intent, 201326592);
    }

    @Nullable
    private static XmlResourceParser zzs(int i3) {
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        if (resourcesZze == null) {
            return null;
        }
        try {
            return resourcesZze.getLayout(i3);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    private final String zzt() {
        zzedh zzedhVar = (zzedh) this.zza.get(this.zzf);
        return zzedhVar == null ? "" : zzedhVar.zzb();
    }

    private static String zzu(int i3, String str) {
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        if (resourcesZze == null) {
            return str;
        }
        try {
            return resourcesZze.getString(i3);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    private final void zzv(String str, String str2, Map map) {
        zzd(this.zzb, this.zzc, this.zze, str, str2, map);
    }

    private final void zzw() {
        boolean zZzg;
        try {
            com.google.android.gms.ads.internal.zzv.zzq();
            com.google.android.gms.ads.internal.util.zzbq zzbqVarZzz = com.google.android.gms.ads.internal.util.zzs.zzz(this.zzb);
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(this.zzb);
            String str = this.zzg;
            String str2 = this.zzf;
            zzedh zzedhVar = (zzedh) this.zza.get(str2);
            zZzg = zzbqVarZzz.zzg(iObjectWrapperWrap, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, zzedhVar == null ? "" : zzedhVar.zzc()));
            if (!zZzg) {
                try {
                    zZzg = zzbqVarZzz.zzf(ObjectWrapper.wrap(this.zzb), this.zzg, this.zzf);
                } catch (RemoteException e3) {
                    e = e3;
                    com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to schedule offline notification poster.", e);
                }
            }
        } catch (RemoteException e4) {
            e = e4;
            zZzg = false;
        }
        if (zZzg) {
            return;
        }
        this.zze.zzc(this.zzf);
        zzv(this.zzf, "offline_notification_worker_not_scheduled", zzfzr.zzd());
    }

    private final void zzx(final Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzv.zzq();
        if (NotificationManagerCompat.m26771d(activity).m26773a()) {
            zzw();
            zzy(activity, zzmVar);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
                zzv(this.zzf, "asnpdi", zzfzr.zzd());
                return;
            }
            com.google.android.gms.ads.internal.zzv.zzq();
            AlertDialog.Builder builderZzK = com.google.android.gms.ads.internal.util.zzs.zzK(activity);
            builderZzK.setTitle(zzu(C10276R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(zzu(C10276R.string.notifications_permission_confirm, "Allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzedt
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    this.zza.zzk(activity, zzmVar, dialogInterface, i3);
                }
            }).setNegativeButton(zzu(C10276R.string.notifications_permission_decline, "Don't allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzedu
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    this.zza.zzl(zzmVar, dialogInterface, i3);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzedv
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.zza.zzm(zzmVar, dialogInterface);
                }
            });
            builderZzK.create().show();
            zzv(this.zzf, "rtsdi", zzfzr.zzd());
        }
    }

    private final void zzy(Activity activity, @Nullable final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        AlertDialog alertDialogCreate;
        com.google.android.gms.ads.internal.zzv.zzq();
        AlertDialog.Builder onCancelListener = com.google.android.gms.ads.internal.util.zzs.zzK(activity).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzeds
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                com.google.android.gms.ads.internal.overlay.zzm zzmVar2 = zzmVar;
                if (zzmVar2 != null) {
                    zzmVar2.zzb();
                }
            }
        });
        XmlResourceParser xmlResourceParserZzs = zzs(C10276R.layout.offline_ads_dialog);
        if (xmlResourceParserZzs == null) {
            onCancelListener.setMessage(zzu(C10276R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            alertDialogCreate = onCancelListener.create();
        } else {
            View viewInflate = activity.getLayoutInflater().inflate(xmlResourceParserZzs, (ViewGroup) null);
            onCancelListener.setView(viewInflate);
            String strZzt = zzt();
            if (!strZzt.isEmpty()) {
                TextView textView = (TextView) viewInflate.findViewById(C10276R.id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(strZzt);
            }
            zzedh zzedhVar = (zzedh) this.zza.get(this.zzf);
            Drawable drawableZza = zzedhVar != null ? zzedhVar.zza() : null;
            if (drawableZza != null) {
                ((ImageView) viewInflate.findViewById(C10276R.id.offline_dialog_image)).setImageDrawable(drawableZza);
            }
            alertDialogCreate = onCancelListener.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        alertDialogCreate.show();
        Timer timer = new Timer();
        timer.schedule(new zzedz(this, alertDialogCreate, timer, zzmVar), 3000L);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zze(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            boolean zZzA = com.google.android.gms.ads.internal.zzv.zzp().zzA(this.zzb);
            HashMap map = new HashMap();
            char c3 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                map.put("offline_notification_action", "offline_notification_clicked");
                c3 = true == zZzA ? (char) 1 : (char) 2;
                map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Intent launchIntentForPackage = this.zzb.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(DriveFile.MODE_READ_ONLY);
                    this.zzb.startActivity(launchIntentForPackage);
                    map.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    map.put("olaa", "olaf");
                }
            } else {
                map.put("offline_notification_action", "offline_notification_dismissed");
            }
            zzv(stringExtra2, "offline_notification_action", map);
            try {
                SQLiteDatabase writableDatabase = this.zze.getWritableDatabase();
                if (c3 == 1) {
                    this.zze.zzg(writableDatabase, this.zzd, stringExtra2);
                } else {
                    zzedp.zzi(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get writable offline buffering database: ".concat(e3.toString()));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzf(String[] strArr, int[] iArr, IObjectWrapper iObjectWrapper) {
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3].equals("android.permission.POST_NOTIFICATIONS")) {
                zzeec zzeecVar = (zzeec) ObjectWrapper.unwrap(iObjectWrapper);
                Activity activityZza = zzeecVar.zza();
                com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzeecVar.zzb();
                HashMap map = new HashMap();
                if (iArr[i3] == 0) {
                    map.put("dialog_action", "confirm");
                    zzw();
                    zzy(activityZza, zzmVarZzb);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (zzmVarZzb != null) {
                        zzmVarZzb.zzb();
                    }
                }
                zzv(this.zzf, "asnpdc", map);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzg(IObjectWrapper iObjectWrapper) {
        zzeec zzeecVar = (zzeec) ObjectWrapper.unwrap(iObjectWrapper);
        final Activity activityZza = zzeecVar.zza();
        final com.google.android.gms.ads.internal.overlay.zzm zzmVarZzb = zzeecVar.zzb();
        this.zzf = zzeecVar.zzc();
        this.zzg = zzeecVar.zzd();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzie)).booleanValue()) {
            zzx(activityZza, zzmVarZzb);
            return;
        }
        zzv(this.zzf, "dialog_impression", zzfzr.zzd());
        com.google.android.gms.ads.internal.zzv.zzq();
        AlertDialog.Builder builderZzK = com.google.android.gms.ads.internal.util.zzs.zzK(activityZza);
        builderZzK.setTitle(zzu(C10276R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(zzu(C10276R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(zzu(C10276R.string.offline_opt_in_confirm, "OK"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzedw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.zza.zzn(activityZza, zzmVarZzb, dialogInterface, i3);
            }
        }).setNegativeButton(zzu(C10276R.string.offline_opt_in_decline, "No thanks"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzedx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                this.zza.zzo(zzmVarZzb, dialogInterface, i3);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzedy
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.zza.zzp(zzmVarZzb, dialogInterface);
            }
        });
        builderZzK.create().show();
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzh() {
        final com.google.android.gms.ads.internal.util.client.zzr zzrVar = this.zzd;
        this.zze.zze(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzedi
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final Object zza(Object obj) throws Exception {
                zzedp.zzb(zzrVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzi(IObjectWrapper iObjectWrapper, String str, String str2) {
        zzj(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzj(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        String str2 = zzaVar.zza;
        String str3 = zzaVar.zzb;
        String str4 = zzaVar.zzc;
        String strZzt = zzt();
        com.google.android.gms.ads.internal.zzv.zzr().zzh(context, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent pendingIntentZzr = zzr(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentZzr2 = zzr(context, "offline_notification_dismissed", str3, str2);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "offline_notification_channel");
        if (strZzt.isEmpty()) {
            builder.m26602p(zzu(C10276R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            builder.m26602p(String.format(zzu(C10276R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), strZzt));
        }
        builder.m26597k(true).m26604r(pendingIntentZzr2).m26600n(pendingIntentZzr).m26580C(context.getApplicationInfo().icon).m26611z(((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzif)).intValue());
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzih)).booleanValue() || str4.isEmpty()) {
            bitmapDecodeStream = null;
        } else {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                builder.m26606u(bitmapDecodeStream).m26582E(new NotificationCompat.BigPictureStyle().m26547r(bitmapDecodeStream).m26546q(null));
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, builder.m26589b());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e3) {
            map.put("notification_not_shown_reason", e3.getMessage());
            str = "offline_notification_failed";
        }
        zzv(str3, str, map);
    }

    final /* synthetic */ void zzk(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i3) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        zzv(this.zzf, "rtsdc", map);
        activity.startActivity(com.google.android.gms.ads.internal.zzv.zzr().zzf(activity));
        zzw();
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    final /* synthetic */ void zzl(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i3) {
        this.zze.zzc(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    final /* synthetic */ void zzm(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.zze.zzc(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    final /* synthetic */ void zzn(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i3) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        zzv(this.zzf, "dialog_click", map);
        zzx(activity, zzmVar);
    }

    final /* synthetic */ void zzo(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i3) {
        this.zze.zzc(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    final /* synthetic */ void zzp(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.zze.zzc(this.zzf);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        zzv(this.zzf, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }

    public final void zzq(String str, zzdiy zzdiyVar) {
        String strZzB;
        String string = "";
        if (TextUtils.isEmpty(zzdiyVar.zzx())) {
            strZzB = zzdiyVar.zzB() != null ? zzdiyVar.zzB() : "";
        } else {
            strZzB = zzdiyVar.zzx();
        }
        zzbfy zzbfyVarZzm = zzdiyVar.zzm();
        if (zzbfyVarZzm != null) {
            try {
                string = zzbfyVarZzm.zze().toString();
            } catch (RemoteException unused) {
            }
        }
        zzbfy zzbfyVarZzn = zzdiyVar.zzn();
        Drawable drawable = null;
        if (zzbfyVarZzn != null) {
            try {
                IObjectWrapper iObjectWrapperZzf = zzbfyVarZzn.zzf();
                if (iObjectWrapperZzf != null) {
                    drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapperZzf);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.zza.put(str, new zzedd(strZzB, string, drawable));
    }
}
