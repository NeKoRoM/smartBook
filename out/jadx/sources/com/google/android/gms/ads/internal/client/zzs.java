package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes12.dex */
@SafeParcelable.Class(creator = "AdSizeParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new zzt();

    @SafeParcelable.Field(m74627id = 2)
    public final String zza;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzb;

    @SafeParcelable.Field(m74627id = 4)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(m74627id = 6)
    public final int zze;

    @SafeParcelable.Field(m74627id = 7)
    public final int zzf;

    @SafeParcelable.Field(m74627id = 8)
    public final zzs[] zzg;

    @SafeParcelable.Field(m74627id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(m74627id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(m74627id = 11)
    public boolean zzj;

    @SafeParcelable.Field(m74627id = 12)
    public boolean zzk;

    @SafeParcelable.Field(m74627id = 13)
    public boolean zzl;

    @SafeParcelable.Field(m74627id = 14)
    public boolean zzm;

    @SafeParcelable.Field(m74627id = 15)
    public boolean zzn;

    @SafeParcelable.Field(m74627id = 16)
    public boolean zzo;

    public zzs() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public zzs(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
    public zzs(Context context, AdSize[] adSizeArr) {
        int height;
        int i3;
        String str;
        int dimensionPixelSize;
        AdSize adSize = adSizeArr[0];
        this.zzd = false;
        boolean zIsFluid = adSize.isFluid();
        this.zzi = zIsFluid;
        this.zzm = com.google.android.gms.ads.zzb.zzf(adSize);
        this.zzn = com.google.android.gms.ads.zzb.zzg(adSize);
        boolean zZzh = com.google.android.gms.ads.zzb.zzh(adSize);
        this.zzo = zZzh;
        if (zIsFluid) {
            AdSize adSize2 = AdSize.BANNER;
            this.zze = adSize2.getWidth();
            height = adSize2.getHeight();
            this.zzb = height;
        } else if (this.zzn) {
            this.zze = adSize.getWidth();
            height = com.google.android.gms.ads.zzb.zza(adSize);
            this.zzb = height;
        } else if (zZzh) {
            this.zze = adSize.getWidth();
            height = com.google.android.gms.ads.zzb.zzb(adSize);
            this.zzb = height;
        } else {
            this.zze = adSize.getWidth();
            height = adSize.getHeight();
            this.zzb = height;
        }
        boolean z2 = this.zze == -1;
        boolean z3 = height == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z2) {
            zzbc.zzb();
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.zzf = dimensionPixelSize;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    zzbc.zzb();
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i4 = displayMetrics3.heightPixels;
                        int i5 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i6 = displayMetrics3.heightPixels;
                        int i7 = displayMetrics3.widthPixels;
                        if (i6 == i4 && i7 == i5) {
                            int i8 = displayMetrics.widthPixels;
                            zzbc.zzb();
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i8 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.zzf = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.zzf = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.zzf = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.zzf = dimensionPixelSize;
                }
            }
            double d3 = dimensionPixelSize / displayMetrics.density;
            i3 = (int) d3;
            if (d3 - ((double) i3) >= 0.01d) {
                i3++;
            }
        } else {
            i3 = this.zze;
            zzbc.zzb();
            this.zzf = com.google.android.gms.ads.internal.util.client.zzf.zzq(displayMetrics, this.zze);
        }
        int iZze = z3 ? zze(displayMetrics) : this.zzb;
        zzbc.zzb();
        this.zzc = com.google.android.gms.ads.internal.util.client.zzf.zzq(displayMetrics, iZze);
        if (z2 || z3) {
            this.zza = i3 + "x" + iZze + "_as";
        } else {
            if (this.zzn || this.zzo) {
                str = this.zze + "x" + this.zzb + "_as";
            } else if (zIsFluid) {
                str = "320x50_mb";
            } else {
                this.zza = adSize.toString();
            }
            this.zza = str;
        }
        int length = adSizeArr.length;
        if (length > 1) {
            this.zzg = new zzs[length];
            for (int i9 = 0; i9 < adSizeArr.length; i9++) {
                this.zzg[i9] = new zzs(context, adSizeArr[i9]);
            }
        } else {
            this.zzg = null;
        }
        this.zzh = false;
        this.zzj = false;
    }

    @SafeParcelable.Constructor
    zzs(@SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) int i3, @SafeParcelable.Param(m74628id = 4) int i4, @SafeParcelable.Param(m74628id = 5) boolean z2, @SafeParcelable.Param(m74628id = 6) int i5, @SafeParcelable.Param(m74628id = 7) int i6, @SafeParcelable.Param(m74628id = 8) zzs[] zzsVarArr, @SafeParcelable.Param(m74628id = 9) boolean z3, @SafeParcelable.Param(m74628id = 10) boolean z4, @SafeParcelable.Param(m74628id = 11) boolean z5, @SafeParcelable.Param(m74628id = 12) boolean z6, @SafeParcelable.Param(m74628id = 13) boolean z7, @SafeParcelable.Param(m74628id = 14) boolean z8, @SafeParcelable.Param(m74628id = 15) boolean z9, @SafeParcelable.Param(m74628id = 16) boolean z10) {
        this.zza = str;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = z2;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = zzsVarArr;
        this.zzh = z3;
        this.zzi = z4;
        this.zzj = z5;
        this.zzk = z6;
        this.zzl = z7;
        this.zzm = z8;
        this.zzn = z9;
        this.zzo = z10;
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return (int) (zze(displayMetrics) * displayMetrics.density);
    }

    public static zzs zzb() {
        return new zzs("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
    }

    public static zzs zzc() {
        return new zzs("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    public static zzs zzd() {
        return new zzs("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    private static int zze(DisplayMetrics displayMetrics) {
        int i3 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i3 <= 400) {
            return 32;
        }
        return i3 <= 720 ? 50 : 90;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, str, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzb);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.writeInt(parcel, 6, this.zze);
        SafeParcelWriter.writeInt(parcel, 7, this.zzf);
        SafeParcelWriter.writeTypedArray(parcel, 8, this.zzg, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzh);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 12, this.zzk);
        SafeParcelWriter.writeBoolean(parcel, 13, this.zzl);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 15, this.zzn);
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzo);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
