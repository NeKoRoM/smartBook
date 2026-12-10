package com.mbridge.msdk.video.signal;

import android.app.Activity;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC17386a extends InterfaceC17500e {

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface a extends NativeListener.NativeTrackingListener {
        /* JADX INFO: renamed from: a */
        void mo115025a();

        /* JADX INFO: renamed from: a */
        void mo115026a(int i3, String str);

        /* JADX INFO: renamed from: a */
        void mo115027a(boolean z2);

        /* JADX INFO: renamed from: b */
        void mo115028b();
    }

    /* JADX INFO: renamed from: a */
    int mo115514a();

    /* JADX INFO: renamed from: a */
    void mo115515a(int i3);

    /* JADX INFO: renamed from: a */
    void mo115516a(int i3, String str);

    /* JADX INFO: renamed from: a */
    void mo115517a(Activity activity);

    /* JADX INFO: renamed from: a */
    void mo115518a(AdEvents adEvents);

    /* JADX INFO: renamed from: a */
    void mo115519a(AdSession adSession);

    /* JADX INFO: renamed from: a */
    void mo115520a(MediaEvents mediaEvents);

    /* JADX INFO: renamed from: a */
    void mo115521a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo115522a(C17519c c17519c);

    /* JADX INFO: renamed from: a */
    void mo115523a(String str);

    /* JADX INFO: renamed from: a */
    void mo115524a(boolean z2);

    /* JADX INFO: renamed from: b */
    void mo115525b(int i3);

    /* JADX INFO: renamed from: b */
    void mo115526b(String str);

    /* JADX INFO: renamed from: b */
    void mo115527b(boolean z2);

    /* JADX INFO: renamed from: b */
    boolean mo115528b();

    /* JADX INFO: renamed from: c */
    String mo115529c();

    /* JADX INFO: renamed from: c */
    void mo115530c(int i3);

    /* JADX INFO: renamed from: d */
    void mo115531d();

    /* JADX INFO: renamed from: d */
    void mo115532d(int i3);

    /* JADX INFO: renamed from: e */
    void mo115533e();

    /* JADX INFO: renamed from: e */
    void mo115534e(int i3);

    /* JADX INFO: renamed from: f */
    void mo115535f();

    /* JADX INFO: renamed from: f */
    void mo115536f(int i3);

    /* JADX INFO: renamed from: g */
    int mo115537g();

    /* JADX INFO: renamed from: g */
    String mo115538g(int i3);

    /* JADX INFO: renamed from: h */
    int mo115539h();

    /* JADX INFO: renamed from: h */
    void mo115540h(int i3);

    /* JADX INFO: renamed from: i */
    String mo115541i();
}
