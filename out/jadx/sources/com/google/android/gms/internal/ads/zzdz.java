package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes6.dex */
final class zzdz extends BroadcastReceiver {
    final /* synthetic */ zzeb zza;

    /* synthetic */ zzdz(zzeb zzebVar, zzea zzeaVar) {
        this.zza = zzebVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i3 = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    i3 = 1;
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i3 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i3 = 4;
                                break;
                            case 13:
                                i3 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i3 = 6;
                                break;
                            case 18:
                                i3 = 2;
                                break;
                            case 20:
                                if (zzen.zza >= 29) {
                                    i3 = 9;
                                }
                                break;
                        }
                    } else if (type == 1) {
                        i3 = 2;
                    } else if (type == 4 || type == 5) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i3 = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i3 = 4;
                                break;
                            case 13:
                                i3 = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i3 = 6;
                                break;
                            case 18:
                                i3 = 2;
                                break;
                            case 20:
                                if (zzen.zza >= 29) {
                                    i3 = 9;
                                }
                                break;
                        }
                    } else if (type != 6) {
                        i3 = type != 9 ? 8 : 7;
                    } else {
                        i3 = 5;
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        if (zzen.zza < 31 || i3 != 5) {
            zzeb.zzc(this.zza, i3);
            return;
        }
        zzeb zzebVar = this.zza;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                throw null;
            }
            zzdy zzdyVar = new zzdy(zzebVar);
            telephonyManager.registerTelephonyCallback(context.getMainExecutor(), zzdyVar);
            telephonyManager.unregisterTelephonyCallback(zzdyVar);
        } catch (RuntimeException unused2) {
            zzeb.zzc(zzebVar, 5);
        }
    }
}
