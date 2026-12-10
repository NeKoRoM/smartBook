package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzauy implements zzaux {
    protected static volatile zzawf zza;
    protected MotionEvent zzb;
    protected double zzk;
    protected float zzl;
    protected float zzm;
    protected float zzn;
    protected float zzo;
    protected DisplayMetrics zzq;

    @Nullable
    protected zzavx zzr;
    private double zzs;
    private double zzt;
    protected final LinkedList zzc = new LinkedList();
    protected long zzd = 0;
    protected long zze = 0;
    protected long zzf = 0;
    protected long zzg = 0;
    protected long zzh = 0;
    protected long zzi = 0;
    protected long zzj = 0;
    private boolean zzu = false;
    protected boolean zzp = false;

    protected zzauy(Context context) {
        try {
            zzaua.zze();
            this.zzq = context.getResources().getDisplayMetrics();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcS)).booleanValue()) {
                this.zzr = new zzavx();
            }
        } catch (Throwable unused) {
        }
    }

    private final void zzm() {
        this.zzh = 0L;
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzg = 0L;
        this.zzi = 0L;
        this.zzj = 0L;
        if (this.zzc.isEmpty()) {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            this.zzc.clear();
        }
        this.zzb = null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb A[Catch: Exception -> 0x00f3, TryCatch #2 {Exception -> 0x00f3, blocks: (B:44:0x00ae, B:47:0x00bb, B:55:0x00e3, B:58:0x00f7), top: B:75:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7 A[Catch: Exception -> 0x00f3, TRY_LEAVE, TryCatch #2 {Exception -> 0x00f3, blocks: (B:44:0x00ae, B:47:0x00bb, B:55:0x00e3, B:58:0x00f7), top: B:75:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final String zzp(Context context, String str, int i3, View view, Activity activity, byte[] bArr) {
        zzauw zzauwVarZzd;
        String str2;
        int i4;
        Exception exc;
        int i5;
        int i6;
        long jCurrentTimeMillis;
        String strZzb;
        int i7;
        int i8;
        int i9;
        int i10 = i3;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcF)).booleanValue();
        zzasf zzasfVarZzc = null;
        if (zBooleanValue) {
            zzauwVarZzd = zza != null ? zza.zzd() : null;
            str2 = "be";
        } else {
            zzauwVarZzd = null;
            str2 = null;
        }
        try {
            if (i10 == 3) {
                zzasfVarZzc = zzb(context, view, activity);
                try {
                    this.zzu = true;
                    i9 = 1002;
                } catch (Exception e3) {
                    exc = e3;
                    i4 = 3;
                    if (!zBooleanValue) {
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzasfVarZzc != null) {
                        try {
                            if (((zzata) zzasfVarZzc.zzbr()).zzaY() == 0) {
                                strZzb = Integer.toString(5);
                            } else {
                                zzata zzataVar = (zzata) zzasfVarZzc.zzbr();
                                int i11 = zzaua.zzc;
                                strZzb = zzaua.zzb(zzataVar.zzaV(), str);
                                if (zBooleanValue) {
                                    if (i10 == i4) {
                                        i7 = 1006;
                                    } else if (i10 == i5) {
                                        i7 = 1010;
                                    } else {
                                        i7 = 1004;
                                    }
                                    zzauwVarZzd.zzc(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                                }
                            }
                        } catch (Exception e4) {
                            strZzb = Integer.toString(7);
                            if (zBooleanValue && zzauwVarZzd != null) {
                                if (i10 == i4) {
                                    i8 = 1007;
                                } else {
                                    i8 = i10 == i5 ? 1011 : 1005;
                                }
                                zzauwVarZzd.zzc(i8, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, e4);
                            }
                        }
                    } else {
                        strZzb = Integer.toString(5);
                    }
                    return strZzb;
                }
            } else if (i10 == 2) {
                zzasfVarZzc = zzi(context, view, activity);
                i9 = 1008;
            } else {
                zzasfVarZzc = zzc(context, null);
                i9 = 1000;
            }
            if (!zBooleanValue || zzauwVarZzd == null) {
                i4 = 3;
            } else {
                i4 = 3;
                try {
                    zzauwVarZzd.zzc(i9, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                } catch (Exception e5) {
                    e = e5;
                    exc = e;
                    if (!zBooleanValue && zzauwVarZzd != null) {
                        if (i10 == i4) {
                            i5 = 2;
                            i6 = 1003;
                        } else {
                            i5 = 2;
                            if (i10 == 2) {
                                i6 = 1009;
                            } else {
                                i10 = 1;
                                i6 = 1001;
                            }
                        }
                        zzauwVarZzd.zzc(i6, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, exc);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzasfVarZzc != null) {
                        strZzb = Integer.toString(5);
                    } else if (((zzata) zzasfVarZzc.zzbr()).zzaY() == 0) {
                        strZzb = Integer.toString(5);
                    } else {
                        zzata zzataVar2 = (zzata) zzasfVarZzc.zzbr();
                        int i12 = zzaua.zzc;
                        strZzb = zzaua.zzb(zzataVar2.zzaV(), str);
                        if (zBooleanValue) {
                            if (i10 == i4) {
                                i7 = 1006;
                            } else if (i10 == i5) {
                                i7 = 1010;
                            } else {
                                i7 = 1004;
                            }
                            zzauwVarZzd.zzc(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                        }
                    }
                    return strZzb;
                }
            }
        } catch (Exception e6) {
            e = e6;
            i4 = 3;
        }
        i5 = 2;
        jCurrentTimeMillis = System.currentTimeMillis();
        if (zzasfVarZzc != null) {
            strZzb = Integer.toString(5);
        } else if (((zzata) zzasfVarZzc.zzbr()).zzaY() == 0) {
            strZzb = Integer.toString(5);
        } else {
            zzata zzataVar3 = (zzata) zzasfVarZzc.zzbr();
            int i13 = zzaua.zzc;
            strZzb = zzaua.zzb(zzataVar3.zzaV(), str);
            if (zBooleanValue && zzauwVarZzd != null) {
                if (i10 == i4) {
                    i7 = 1006;
                } else if (i10 == i5) {
                    i7 = 1010;
                } else {
                    i7 = 1004;
                }
                zzauwVarZzd.zzc(i7, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
            }
        }
        return strZzb;
    }

    protected abstract long zza(StackTraceElement[] stackTraceElementArr) throws zzavv;

    protected abstract zzasf zzb(Context context, View view, Activity activity);

    protected abstract zzasf zzc(Context context, zzars zzarsVar);

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zzp(context, str, 3, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zze(Context context, @Nullable String str, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, str, 3, view, activity, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzf(Context context) {
        if (zzawi.zzc()) {
            throw new IllegalStateException("The caller must not be called from the UI thread.");
        }
        return zzp(context, null, 1, null, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzg(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, null, 2, view, activity, null);
    }

    protected abstract zzasf zzi(Context context, View view, Activity activity);

    protected abstract zzawh zzj(MotionEvent motionEvent) throws zzavv;

    @Override // com.google.android.gms.internal.ads.zzaux
    public final synchronized void zzk(@Nullable MotionEvent motionEvent) {
        Long l2;
        try {
            if (this.zzu) {
                zzm();
                this.zzu = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.zzk = 0.0d;
                this.zzs = motionEvent.getRawX();
                this.zzt = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d3 = rawX - this.zzs;
                double d4 = rawY - this.zzt;
                this.zzk += Math.sqrt((d3 * d3) + (d4 * d4));
                this.zzs = rawX;
                this.zzt = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        this.zzb = motionEventObtain;
                        this.zzc.add(motionEventObtain);
                        if (this.zzc.size() > 6) {
                            ((MotionEvent) this.zzc.remove()).recycle();
                        }
                        this.zzf++;
                        this.zzh = zza(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.zze += (long) (motionEvent.getHistorySize() + 1);
                        zzawh zzawhVarZzj = zzj(motionEvent);
                        Long l3 = zzawhVarZzj.zzd;
                        if (l3 != null && zzawhVarZzj.zzg != null) {
                            this.zzi += l3.longValue() + zzawhVarZzj.zzg.longValue();
                        }
                        if (this.zzq != null && (l2 = zzawhVarZzj.zze) != null && zzawhVarZzj.zzh != null) {
                            this.zzj += l2.longValue() + zzawhVarZzj.zzh.longValue();
                        }
                    } else if (action2 == 3) {
                        this.zzg++;
                    }
                } catch (zzavv unused) {
                }
            } else {
                this.zzl = motionEvent.getX();
                this.zzm = motionEvent.getY();
                this.zzn = motionEvent.getRawX();
                this.zzo = motionEvent.getRawY();
                this.zzd++;
            }
            this.zzp = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final synchronized void zzl(int i3, int i4, int i5) {
        try {
            if (this.zzb != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcD)).booleanValue()) {
                    zzm();
                } else {
                    this.zzb.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.zzq;
            if (displayMetrics != null) {
                float f3 = displayMetrics.density;
                this.zzb = MotionEvent.obtain(0L, i5, 1, i3 * f3, i4 * f3, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            } else {
                this.zzb = null;
            }
            this.zzp = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzavx zzavxVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcS)).booleanValue() || (zzavxVar = this.zzr) == null) {
            return;
        }
        zzavxVar.zzb(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public void zzo(View view) {
    }
}
