package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcox extends zzcrq {

    @Nullable
    private final zzcfk zzc;
    private final int zzd;
    private final Context zze;
    private final zzcol zzf;
    private final zzdgv zzg;
    private final zzddp zzh;
    private final zzcwz zzi;
    private final boolean zzj;
    private final zzcad zzk;
    private boolean zzl;

    zzcox(zzcrp zzcrpVar, Context context, @Nullable zzcfk zzcfkVar, int i3, zzcol zzcolVar, zzdgv zzdgvVar, zzddp zzddpVar, zzcwz zzcwzVar, zzcad zzcadVar) {
        super(zzcrpVar);
        this.zzl = false;
        this.zzc = zzcfkVar;
        this.zze = context;
        this.zzd = i3;
        this.zzf = zzcolVar;
        this.zzg = zzdgvVar;
        this.zzh = zzddpVar;
        this.zzi = zzcwzVar;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfp)).booleanValue();
        this.zzk = zzcadVar;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcrq
    public final void zzb() {
        super.zzb();
        zzcfk zzcfkVar = this.zzc;
        if (zzcfkVar != null) {
            zzcfkVar.destroy();
        }
    }

    public final void zzc(zzazz zzazzVar) {
        zzcfk zzcfkVar = this.zzc;
        if (zzcfkVar != null) {
            zzcfkVar.zzak(zzazzVar);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzd(Activity activity, zzbam zzbamVar, boolean z2) throws RemoteException {
        zzcfk zzcfkVar;
        zzfet zzfetVarZzD;
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        if (this.zzj) {
            this.zzh.zzb();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaJ)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzq();
            if (com.google.android.gms.ads.internal.util.zzs.zzG(context)) {
                com.google.android.gms.ads.internal.util.client.zzm.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
                this.zzi.zzb();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaK)).booleanValue()) {
                    new zzfqa(context.getApplicationContext(), com.google.android.gms.ads.internal.zzv.zzu().zzb()).zza(this.zza.zzb.zzb.zzb);
                    return;
                }
                return;
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlC)).booleanValue() && (zzcfkVar = this.zzc) != null && (zzfetVarZzD = zzcfkVar.zzD()) != null && zzfetVarZzD.zzar && zzfetVarZzD.zzas != this.zzk.zzb()) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("The app open consent form has been shown.");
            this.zzi.zza(zzfgq.zzd(12, "The consent form has already been shown.", null));
            return;
        }
        if (this.zzl) {
            com.google.android.gms.ads.internal.util.client.zzm.zzj("App open interstitial ad is already visible.");
            this.zzi.zza(zzfgq.zzd(10, null, null));
        }
        if (this.zzl) {
            return;
        }
        try {
            this.zzg.zza(z2, context, this.zzi);
            if (this.zzj) {
                this.zzh.zza();
            }
            this.zzl = true;
        } catch (zzdgu e3) {
            this.zzi.zzc(e3);
        }
    }

    public final void zze(long j3, int i3) {
        this.zzf.zza(j3, i3);
    }
}
