package com.mbridge.msdk.video.signal.p338a;

import android.app.Activity;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.j */
/* JADX INFO: loaded from: classes11.dex */
public final class C17396j extends C17389c {

    /* JADX INFO: renamed from: a */
    private Activity f126707a;

    /* JADX INFO: renamed from: b */
    private MBridgeBTContainer f126708b;

    public C17396j(Activity activity, MBridgeBTContainer mBridgeBTContainer) {
        this.f126707a = activity;
        this.f126708b = mBridgeBTContainer;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17389c, com.mbridge.msdk.video.signal.InterfaceC17500e
    public final void click(int i3, String str) {
        super.click(i3, str);
        MBridgeBTContainer mBridgeBTContainer = this.f126708b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.click(i3, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17389c, com.mbridge.msdk.video.signal.InterfaceC17500e
    public final void handlerH5Exception(int i3, String str) {
        super.handlerH5Exception(i3, str);
        MBridgeBTContainer mBridgeBTContainer = this.f126708b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.handlerH5Exception(i3, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17389c, com.mbridge.msdk.video.signal.InterfaceC17406c
    public final void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f126708b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reactDeveloper(obj, str);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17389c, com.mbridge.msdk.video.signal.InterfaceC17406c
    public final void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.f126708b;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reportUrls(obj, str);
        } else {
            C17200d.m114947c().m114910b(obj, str);
        }
    }
}
