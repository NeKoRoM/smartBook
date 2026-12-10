package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdjy {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzffo zzc;
    private final zzdjd zzd;
    private final zzdiy zze;

    @Nullable
    private final zzdkk zzf;

    @Nullable
    private final zzdks zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbfn zzj;
    private final zzdiv zzk;

    public zzdjy(com.google.android.gms.ads.internal.util.zzg zzgVar, zzffo zzffoVar, zzdjd zzdjdVar, zzdiy zzdiyVar, @Nullable zzdkk zzdkkVar, @Nullable zzdks zzdksVar, Executor executor, Executor executor2, zzdiv zzdivVar) {
        this.zzb = zzgVar;
        this.zzc = zzffoVar;
        this.zzj = zzffoVar.zzi;
        this.zzd = zzdjdVar;
        this.zze = zzdiyVar;
        this.zzf = zzdkkVar;
        this.zzg = zzdksVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdivVar;
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i3) {
        if (i3 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i3 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i3 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z2) {
        View viewZzf = z2 ? this.zze.zzf() : this.zze.zzg();
        if (viewZzf == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewZzf.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZzf.getParent()).removeView(viewZzf);
        }
        viewGroup.addView(viewZzf, ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdU)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    final /* synthetic */ void zza(ViewGroup viewGroup) {
        zzdiy zzdiyVar = this.zze;
        if (zzdiyVar.zzf() != null) {
            boolean z2 = viewGroup != null;
            if (zzdiyVar.zzc() == 2 || zzdiyVar.zzc() == 1) {
                this.zzb.zzF(this.zzc.zzf, String.valueOf(zzdiyVar.zzc()), z2);
            } else if (zzdiyVar.zzc() == 6) {
                this.zzb.zzF(this.zzc.zzf, "2", z2);
                this.zzb.zzF(this.zzc.zzf, "1", z2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0197  */
    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zzb(zzdku zzdkuVar) {
        ViewGroup viewGroup;
        View viewZze;
        final ViewGroup viewGroup2;
        zzbfv zzbfvVarZza;
        Drawable drawable;
        if (!this.zzd.zzf() && !this.zzd.zze()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
        int i3 = 0;
        while (true) {
            if (i3 >= 2) {
                viewGroup = null;
                break;
            }
            View viewZzg = zzdkuVar.zzg(strArr[i3]);
            if (viewZzg != null && (viewZzg instanceof ViewGroup)) {
                viewGroup = (ViewGroup) viewZzg;
                break;
            }
            i3++;
        }
        Context context = zzdkuVar.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdiy zzdiyVar = this.zze;
        if (zzdiyVar.zze() != null) {
            zzbfn zzbfnVar = this.zzj;
            viewZze = zzdiyVar.zze();
            if (zzbfnVar != null && viewGroup == null) {
                zzh(layoutParams, zzbfnVar.zze);
                viewZze.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (zzdiyVar.zzl() instanceof zzbfi) {
            zzbfi zzbfiVar = (zzbfi) zzdiyVar.zzl();
            if (viewGroup == null) {
                zzh(layoutParams, zzbfiVar.zzc());
                viewGroup = null;
            }
            View zzbfjVar = new zzbfj(context, zzbfiVar, layoutParams);
            zzbfjVar.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdS));
            viewZze = zzbfjVar;
        } else {
            viewZze = null;
        }
        if (viewZze != null) {
            if (viewZze.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewZze.getParent()).removeView(viewZze);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewZze);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdkuVar.zzf().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(viewZze);
                FrameLayout frameLayoutZzh = zzdkuVar.zzh();
                if (frameLayoutZzh != null) {
                    frameLayoutZzh.addView(zzaVar);
                }
            }
            zzdkuVar.zzq(zzdkuVar.zzk(), viewZze, true);
        }
        zzfzo zzfzoVar = zzdju.zza;
        int size = zzfzoVar.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewZzg2 = zzdkuVar.zzg((String) zzfzoVar.get(i4));
            i4++;
            if (viewZzg2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewZzg2;
                break;
            }
        }
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdjv
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (zzi(viewGroup2, true)) {
            zzdiy zzdiyVar2 = this.zze;
            if (zzdiyVar2.zzs() != null) {
                zzdiyVar2.zzs().zzar(new zzdjx(zzdkuVar, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjH)).booleanValue() && zzi(viewGroup2, false)) {
            zzdiy zzdiyVar3 = this.zze;
            if (zzdiyVar3.zzq() != null) {
                zzdiyVar3.zzq().zzar(new zzdjx(zzdkuVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewZzf = zzdkuVar.zzf();
        Context context2 = viewZzf != null ? viewZzf.getContext() : null;
        if (context2 == null || (zzbfvVarZza = this.zzk.zza()) == null) {
            return;
        }
        try {
            IObjectWrapper iObjectWrapperZzi = zzbfvVarZza.zzi();
            if (iObjectWrapperZzi == null || (drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapperZzi)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            IObjectWrapper iObjectWrapperZzj = zzdkuVar.zzj();
            if (iObjectWrapperZzj == null) {
                imageView.setScaleType(zza);
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgb)).booleanValue()) {
                imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(iObjectWrapperZzj));
            } else {
                imageView.setScaleType(zza);
            }
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get main image drawable");
        }
    }

    public final void zzc(@Nullable zzdku zzdkuVar) {
        if (zzdkuVar == null || this.zzf == null || zzdkuVar.zzh() == null || !this.zzd.zzg()) {
            return;
        }
        try {
            zzdkuVar.zzh().addView(this.zzf.zza());
        } catch (zzcfw e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e3);
        }
    }

    public final void zzd(@Nullable zzdku zzdkuVar) {
        if (zzdkuVar == null) {
            return;
        }
        Context context = zzdkuVar.zzf().getContext();
        if (com.google.android.gms.ads.internal.util.zzbu.zzh(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                com.google.android.gms.ads.internal.util.client.zzm.zze("Activity context is needed for policy validator.");
                return;
            }
            if (this.zzg == null || zzdkuVar.zzh() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(this.zzg.zza(zzdkuVar.zzh(), windowManager), com.google.android.gms.ads.internal.util.zzbu.zzb());
            } catch (zzcfw e3) {
                com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e3);
            }
        }
    }

    public final void zze(final zzdku zzdkuVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdjw
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(zzdkuVar);
            }
        });
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final boolean zzg(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }
}
