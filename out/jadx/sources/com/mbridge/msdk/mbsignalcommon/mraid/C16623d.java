package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C16623d {

    /* JADX INFO: renamed from: a */
    public static double f124110a = -1.0d;

    /* JADX INFO: renamed from: b */
    private Context f124111b;

    /* JADX INFO: renamed from: c */
    private AudioManager f124112c;

    /* JADX INFO: renamed from: d */
    private boolean f124113d = false;

    /* JADX INFO: renamed from: e */
    private b f124114e;

    /* JADX INFO: renamed from: f */
    private a f124115f;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private WeakReference<C16623d> f124116a;

        public a(C16623d c16623d) {
            this.f124116a = new WeakReference<>(c16623d);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C16623d c16623d;
            b bVarM113537b;
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (c16623d = this.f124116a.get()) == null || (bVarM113537b = c16623d.m113537b()) == null) {
                return;
            }
            double dM113535a = c16623d.m113535a();
            if (dM113535a >= 0.0d) {
                bVarM113537b.mo113540a(dM113535a);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo113540a(double d3);
    }

    public C16623d(Context context) {
        this.f124111b = context;
        this.f124112c = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    /* JADX INFO: renamed from: a */
    public final double m113535a() {
        AudioManager audioManager = this.f124112c;
        int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
        AudioManager audioManager2 = this.f124112c;
        double streamVolume = (((double) (audioManager2 != null ? audioManager2.getStreamVolume(3) : -1)) * 100.0d) / ((double) streamMaxVolume);
        f124110a = streamVolume;
        return streamVolume;
    }

    /* JADX INFO: renamed from: a */
    public final void m113536a(b bVar) {
        this.f124114e = bVar;
    }

    /* JADX INFO: renamed from: b */
    public final b m113537b() {
        return this.f124114e;
    }

    /* JADX INFO: renamed from: c */
    public final void m113538c() {
        if (this.f124111b != null) {
            this.f124115f = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.f124111b.registerReceiver(this.f124115f, intentFilter);
            this.f124113d = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m113539d() {
        Context context;
        if (!this.f124113d || (context = this.f124111b) == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.f124115f);
            this.f124114e = null;
            this.f124113d = false;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
