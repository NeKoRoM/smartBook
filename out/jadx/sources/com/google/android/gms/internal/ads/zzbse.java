package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.json.C14170v8;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbse extends zzbsk {
    private String zza;
    private boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final Object zzi;
    private final zzcfk zzj;
    private final Activity zzk;
    private zzche zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbsl zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    static {
        CollectionUtils.setOf(C14170v8.e.f104058c, C14170v8.e.f104057b, "top-center", TtmlNode.CENTER, C14170v8.e.f104060e, C14170v8.e.f104059d, "bottom-center");
    }

    public zzbse(zzcfk zzcfkVar, zzbsl zzbslVar) {
        super(zzcfkVar, "resize");
        this.zza = C14170v8.e.f104057b;
        this.zzb = true;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = -1;
        this.zzi = new Object();
        this.zzj = zzcfkVar;
        this.zzk = zzcfkVar.zzi();
        this.zzo = zzbslVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public final void zzc(boolean z2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkx)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzky)).booleanValue()) {
            ViewParent parent = ((View) this.zzj).getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView((View) this.zzj);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkz)).booleanValue()) {
                try {
                    this.zzr.addView((View) this.zzj);
                    this.zzj.zzaj(this.zzl);
                } catch (IllegalStateException e3) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to add webview back to view hierarchy.", e3);
                }
            } else {
                this.zzr.addView((View) this.zzj);
                this.zzj.zzaj(this.zzl);
            }
        }
        if (z2) {
            zzl("default");
            zzbsl zzbslVar = this.zzo;
            if (zzbslVar != null) {
                zzbslVar.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    public final void zza(final boolean z2) {
        synchronized (this.zzi) {
            try {
                if (this.zzp != null) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkw)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        zzc(z2);
                    } else {
                        zzcaj.zze.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbsc
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.zza.zzc(z2);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:129:0x0260 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:4:0x0007, B:6:0x000b, B:7:0x0010, B:11:0x0015, B:13:0x001d, B:14:0x0022, B:16:0x0024, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003f, B:24:0x0044, B:26:0x0046, B:28:0x0054, B:29:0x0065, B:31:0x0073, B:32:0x0084, B:34:0x0092, B:35:0x00a3, B:37:0x00b1, B:38:0x00c2, B:40:0x00d0, B:41:0x00de, B:43:0x00ec, B:44:0x00ee, B:46:0x00f2, B:48:0x00f6, B:50:0x00fe, B:53:0x0106, B:57:0x012c, B:63:0x0138, B:129:0x0260, B:130:0x0265, B:132:0x0267, B:134:0x0287, B:136:0x028b, B:138:0x0298, B:140:0x02d4, B:172:0x038d, B:179:0x03bc, B:180:0x03d4, B:181:0x03f5, B:183:0x03fd, B:184:0x0404, B:185:0x042a, B:188:0x042d, B:190:0x0452, B:191:0x0467, B:173:0x0394, B:174:0x039b, B:175:0x03a2, B:176:0x03a9, B:177:0x03af, B:178:0x03b6, B:139:0x02d1, B:193:0x0469, B:194:0x046e, B:65:0x0140, B:67:0x0144, B:95:0x0197, B:96:0x01a1, B:105:0x01f4, B:107:0x01f7, B:109:0x01fb, B:112:0x0202, B:97:0x01a5, B:98:0x01af, B:99:0x01b6, B:100:0x01c2, B:101:0x01ca, B:102:0x01de, B:103:0x01ea, B:113:0x0211, B:119:0x023b, B:125:0x024b, B:122:0x0241, B:124:0x0249, B:116:0x0233, B:118:0x0239, B:126:0x0250, B:127:0x0257, B:196:0x0470, B:197:0x0475, B:199:0x0477, B:200:0x047c), top: B:204:0x0007, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0267 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:4:0x0007, B:6:0x000b, B:7:0x0010, B:11:0x0015, B:13:0x001d, B:14:0x0022, B:16:0x0024, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003f, B:24:0x0044, B:26:0x0046, B:28:0x0054, B:29:0x0065, B:31:0x0073, B:32:0x0084, B:34:0x0092, B:35:0x00a3, B:37:0x00b1, B:38:0x00c2, B:40:0x00d0, B:41:0x00de, B:43:0x00ec, B:44:0x00ee, B:46:0x00f2, B:48:0x00f6, B:50:0x00fe, B:53:0x0106, B:57:0x012c, B:63:0x0138, B:129:0x0260, B:130:0x0265, B:132:0x0267, B:134:0x0287, B:136:0x028b, B:138:0x0298, B:140:0x02d4, B:172:0x038d, B:179:0x03bc, B:180:0x03d4, B:181:0x03f5, B:183:0x03fd, B:184:0x0404, B:185:0x042a, B:188:0x042d, B:190:0x0452, B:191:0x0467, B:173:0x0394, B:174:0x039b, B:175:0x03a2, B:176:0x03a9, B:177:0x03af, B:178:0x03b6, B:139:0x02d1, B:193:0x0469, B:194:0x046e, B:65:0x0140, B:67:0x0144, B:95:0x0197, B:96:0x01a1, B:105:0x01f4, B:107:0x01f7, B:109:0x01fb, B:112:0x0202, B:97:0x01a5, B:98:0x01af, B:99:0x01b6, B:100:0x01c2, B:101:0x01ca, B:102:0x01de, B:103:0x01ea, B:113:0x0211, B:119:0x023b, B:125:0x024b, B:122:0x0241, B:124:0x0249, B:116:0x0233, B:118:0x0239, B:126:0x0250, B:127:0x0257, B:196:0x0470, B:197:0x0475, B:199:0x0477, B:200:0x047c), top: B:204:0x0007, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0376  */
    /* JADX WARN: Code duplicated, block: B:88:0x018a  */
    public final void zzb(Map map) {
        int[] iArr;
        ViewParent parent;
        byte b3;
        byte b4;
        int i3;
        int i4;
        int i5;
        int i6;
        synchronized (this.zzi) {
            try {
                if (this.zzk == null) {
                    zzh("Not an activity context. Cannot resize.");
                    return;
                }
                if (this.zzj.zzO() == null) {
                    zzh("Webview is not yet available, size is not set.");
                    return;
                }
                if (this.zzj.zzO().zzi()) {
                    zzh("Is interstitial. Cannot resize an interstitial.");
                    return;
                }
                if (this.zzj.zzaF()) {
                    zzh("Cannot resize an expanded banner.");
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    this.zzh = com.google.android.gms.ads.internal.util.zzs.zzO((String) map.get("width"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    this.zze = com.google.android.gms.ads.internal.util.zzs.zzO((String) map.get("height"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    this.zzf = com.google.android.gms.ads.internal.util.zzs.zzO((String) map.get("offsetX"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    this.zzg = com.google.android.gms.ads.internal.util.zzs.zzO((String) map.get("offsetY"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                    this.zzb = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                }
                String str = (String) map.get("customClosePosition");
                if (!TextUtils.isEmpty(str)) {
                    this.zza = str;
                }
                if (this.zzh < 0 || this.zze < 0) {
                    zzh("Invalid width and height options. Cannot resize.");
                    return;
                }
                Window window = this.zzk.getWindow();
                if (window != null && window.getDecorView() != null) {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    int[] iArrZzV = com.google.android.gms.ads.internal.util.zzs.zzV(this.zzk);
                    com.google.android.gms.ads.internal.zzv.zzq();
                    int[] iArrZzR = com.google.android.gms.ads.internal.util.zzs.zzR(this.zzk);
                    int i7 = iArrZzV[0];
                    int i8 = iArrZzV[1];
                    int i9 = this.zzh;
                    if (i9 < 50 || i9 > i7) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzj("Width is too small or too large.");
                    } else {
                        int i10 = this.zze;
                        if (i10 < 50 || i10 > i8) {
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Height is too small or too large.");
                        } else {
                            if (i10 != i8 || i9 != i7) {
                                if (this.zzb) {
                                    switch (this.zza) {
                                        case "center":
                                            b4 = 2;
                                            break;
                                        case "top-left":
                                            b4 = 0;
                                            break;
                                        case "bottom-left":
                                            b4 = 3;
                                            break;
                                        case "bottom-right":
                                            b4 = 5;
                                            break;
                                        case "bottom-center":
                                            b4 = 4;
                                            break;
                                        case "top-center":
                                            b4 = 1;
                                            break;
                                        default:
                                            b4 = -1;
                                            break;
                                    }
                                    if (b4 == 0) {
                                        i3 = this.zzc + this.zzf;
                                        i4 = this.zzd;
                                    } else if (b4 != 1) {
                                        if (b4 != 2) {
                                            if (b4 == 3) {
                                                i3 = this.zzc + this.zzf;
                                                i6 = this.zzd;
                                            } else if (b4 == 4) {
                                                i3 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                                                i6 = this.zzd;
                                            } else if (b4 != 5) {
                                                i3 = ((this.zzc + this.zzf) + i9) - 50;
                                                i4 = this.zzd;
                                            } else {
                                                i3 = ((this.zzc + this.zzf) + i9) - 50;
                                                i6 = this.zzd;
                                            }
                                            i5 = ((i6 + this.zzg) + i10) - 50;
                                        } else {
                                            i3 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                                            i5 = ((this.zzd + this.zzg) + (i10 >> 1)) - 25;
                                        }
                                        if (i3 < 0 && i3 + 50 <= i7 && i5 >= iArrZzR[0] && i5 + 50 <= iArrZzR[1]) {
                                            iArr = new int[]{this.zzc + this.zzf, this.zzd + this.zzg};
                                        }
                                    } else {
                                        i3 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                                        i4 = this.zzd;
                                    }
                                    i5 = i4 + this.zzg;
                                    if (i3 < 0) {
                                    }
                                } else {
                                    com.google.android.gms.ads.internal.zzv.zzq();
                                    int[] iArrZzV2 = com.google.android.gms.ads.internal.util.zzs.zzV(this.zzk);
                                    com.google.android.gms.ads.internal.zzv.zzq();
                                    int[] iArrZzR2 = com.google.android.gms.ads.internal.util.zzs.zzR(this.zzk);
                                    int i11 = iArrZzV2[0];
                                    int i12 = this.zzc + this.zzf;
                                    int i13 = this.zzd + this.zzg;
                                    if (i12 < 0) {
                                        i12 = 0;
                                    } else {
                                        int i14 = this.zzh;
                                        if (i12 + i14 > i11) {
                                            i12 = i11 - i14;
                                        }
                                    }
                                    int i15 = iArrZzR2[0];
                                    if (i13 < i15) {
                                        i13 = i15;
                                    } else {
                                        int i16 = this.zze;
                                        int i17 = i13 + i16;
                                        int i18 = iArrZzR2[1];
                                        if (i17 > i18) {
                                            i13 = i18 - i16;
                                        }
                                    }
                                    iArr = new int[]{i12, i13};
                                }
                                if (iArr == null) {
                                    zzh("Resize location out of screen or close button is not visible.");
                                    return;
                                }
                                com.google.android.gms.ads.internal.client.zzbc.zzb();
                                int iZzy = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, this.zzh);
                                com.google.android.gms.ads.internal.client.zzbc.zzb();
                                int iZzy2 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, this.zze);
                                parent = ((View) this.zzj).getParent();
                                if (parent != null || !(parent instanceof ViewGroup)) {
                                    zzh("Webview is detached, probably in the middle of a resize or expand.");
                                    return;
                                }
                                ViewGroup viewGroup = (ViewGroup) parent;
                                viewGroup.removeView((View) this.zzj);
                                PopupWindow popupWindow = this.zzp;
                                if (popupWindow == null) {
                                    this.zzr = viewGroup;
                                    com.google.android.gms.ads.internal.zzv.zzq();
                                    Object obj = this.zzj;
                                    ((View) obj).setDrawingCacheEnabled(true);
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) obj).getDrawingCache());
                                    ((View) obj).setDrawingCacheEnabled(false);
                                    ImageView imageView = new ImageView(this.zzk);
                                    this.zzm = imageView;
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                    this.zzl = this.zzj.zzO();
                                    this.zzr.addView(this.zzm);
                                } else {
                                    popupWindow.dismiss();
                                }
                                RelativeLayout relativeLayout = new RelativeLayout(this.zzk);
                                this.zzq = relativeLayout;
                                relativeLayout.setBackgroundColor(0);
                                this.zzq.setLayoutParams(new ViewGroup.LayoutParams(iZzy, iZzy2));
                                com.google.android.gms.ads.internal.zzv.zzq();
                                PopupWindow popupWindow2 = new PopupWindow((View) this.zzq, iZzy, iZzy2, false);
                                this.zzp = popupWindow2;
                                popupWindow2.setOutsideTouchable(false);
                                this.zzp.setTouchable(true);
                                this.zzp.setClippingEnabled(!this.zzb);
                                this.zzq.addView((View) this.zzj, -1, -1);
                                this.zzn = new LinearLayout(this.zzk);
                                com.google.android.gms.ads.internal.client.zzbc.zzb();
                                int iZzy3 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, 50);
                                com.google.android.gms.ads.internal.client.zzbc.zzb();
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iZzy3, com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, 50));
                                switch (this.zza) {
                                    case "center":
                                        b3 = 2;
                                        break;
                                    case "top-left":
                                        b3 = 0;
                                        break;
                                    case "bottom-left":
                                        b3 = 3;
                                        break;
                                    case "bottom-right":
                                        b3 = 5;
                                        break;
                                    case "bottom-center":
                                        b3 = 4;
                                        break;
                                    case "top-center":
                                        b3 = 1;
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                if (b3 == 0) {
                                    layoutParams.addRule(10);
                                    layoutParams.addRule(9);
                                } else if (b3 == 1) {
                                    layoutParams.addRule(10);
                                    layoutParams.addRule(14);
                                } else if (b3 == 2) {
                                    layoutParams.addRule(13);
                                } else if (b3 == 3) {
                                    layoutParams.addRule(12);
                                    layoutParams.addRule(9);
                                } else if (b3 == 4) {
                                    layoutParams.addRule(12);
                                    layoutParams.addRule(14);
                                } else if (b3 != 5) {
                                    layoutParams.addRule(10);
                                    layoutParams.addRule(11);
                                } else {
                                    layoutParams.addRule(12);
                                    layoutParams.addRule(11);
                                }
                                this.zzn.setOnClickListener(new zzbsd(this));
                                this.zzn.setContentDescription("Close button");
                                this.zzq.addView(this.zzn, layoutParams);
                                try {
                                    PopupWindow popupWindow3 = this.zzp;
                                    View decorView = window.getDecorView();
                                    com.google.android.gms.ads.internal.client.zzbc.zzb();
                                    int iZzy4 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, iArr[0]);
                                    com.google.android.gms.ads.internal.client.zzbc.zzb();
                                    popupWindow3.showAtLocation(decorView, 0, iZzy4, com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, iArr[1]));
                                    int i19 = iArr[0];
                                    int i20 = iArr[1];
                                    zzbsl zzbslVar = this.zzo;
                                    if (zzbslVar != null) {
                                        zzbslVar.zza(i19, i20, this.zzh, this.zze);
                                    }
                                    this.zzj.zzaj(zzche.zzb(iZzy, iZzy2));
                                    int i21 = iArr[0];
                                    int i22 = iArr[1];
                                    com.google.android.gms.ads.internal.zzv.zzq();
                                    zzk(i21, i22 - com.google.android.gms.ads.internal.util.zzs.zzR(this.zzk)[0], this.zzh, this.zze);
                                    zzl(MRAIDCommunicatorUtil.STATES_RESIZED);
                                    return;
                                } catch (RuntimeException e3) {
                                    zzh("Cannot show popup window: " + e3.getMessage());
                                    this.zzq.removeView((View) this.zzj);
                                    ViewGroup viewGroup2 = this.zzr;
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(this.zzm);
                                        this.zzr.addView((View) this.zzj);
                                        this.zzj.zzaj(this.zzl);
                                    }
                                    return;
                                }
                            }
                            com.google.android.gms.ads.internal.util.client.zzm.zzj("Cannot resize to a full-screen ad.");
                        }
                    }
                    iArr = null;
                    if (iArr == null) {
                        zzh("Resize location out of screen or close button is not visible.");
                        return;
                    }
                    com.google.android.gms.ads.internal.client.zzbc.zzb();
                    int iZzy5 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, this.zzh);
                    com.google.android.gms.ads.internal.client.zzbc.zzb();
                    int iZzy6 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzk, this.zze);
                    parent = ((View) this.zzj).getParent();
                    if (parent != null) {
                    }
                    zzh("Webview is detached, probably in the middle of a resize or expand.");
                    return;
                }
                zzh("Activity context is not ready, cannot get window or decor view.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzd(int i3, int i4, boolean z2) {
        synchronized (this.zzi) {
            this.zzc = i3;
            this.zzd = i4;
        }
    }

    public final void zze(int i3, int i4) {
        this.zzc = i3;
        this.zzd = i4;
    }

    public final boolean zzf() {
        boolean z2;
        synchronized (this.zzi) {
            z2 = this.zzp != null;
        }
        return z2;
    }
}
