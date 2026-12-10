package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbc;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbtg;

/* JADX INFO: loaded from: classes9.dex */
@KeepForSdk
public final class AdActivity extends Activity {

    @NonNull
    @KeepForSdk
    public static final String CLASS_NAME = "com.google.android.gms.ads.AdActivity";

    @Nullable
    private zzbtg zza;

    private final void zza() {
        zzbtg zzbtgVar = this.zza;
        if (zzbtgVar != null) {
            try {
                zzbtgVar.zzx();
            } catch (RemoteException e3) {
                zzm.zzl("#007 Could not call remote method.", e3);
            }
        }
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i3, int i4, @NonNull Intent intent) {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzh(i3, i4, intent);
            }
        } catch (Exception e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null && !zzbtgVar.zzH()) {
                return;
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
        super.onBackPressed();
        try {
            zzbtg zzbtgVar2 = this.zza;
            if (zzbtgVar2 != null) {
                zzbtgVar2.zzi();
            }
        } catch (RemoteException e4) {
            zzm.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzk(ObjectWrapper.wrap(configuration));
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
    }

    @Override // android.app.Activity
    protected final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        zzbtg zzbtgVarZzq = zzbc.zza().zzq(this);
        this.zza = zzbtgVarZzq;
        if (zzbtgVarZzq == null) {
            zzm.zzl("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            zzbtgVarZzq.zzl(bundle);
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
    }

    @Override // android.app.Activity
    protected final void onDestroy() {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzm();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected final void onPause() {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzo();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzp(i3, strArr, iArr);
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
    }

    @Override // android.app.Activity
    protected final void onRestart() {
        super.onRestart();
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzq();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
    }

    @Override // android.app.Activity
    protected final void onResume() {
        super.onResume();
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzr();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(@NonNull Bundle bundle) {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzs(bundle);
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected final void onStart() {
        super.onStart();
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzt();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
    }

    @Override // android.app.Activity
    protected final void onStop() {
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzu();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    protected final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            zzbtg zzbtgVar = this.zza;
            if (zzbtgVar != null) {
                zzbtgVar.zzv();
            }
        } catch (RemoteException e3) {
            zzm.zzl("#007 Could not call remote method.", e3);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i3) {
        super.setContentView(i3);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View view) {
        super.setContentView(view);
        zza();
    }

    @Override // android.app.Activity
    public final void setContentView(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        zza();
    }
}
