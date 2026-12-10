package com.mbridge.msdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: loaded from: classes13.dex */
public abstract class MBBaseActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private Display f121677a;

    /* JADX INFO: renamed from: b */
    private OrientationEventListener f121678b;

    /* JADX INFO: renamed from: c */
    private int f121679c = -1;

    /* JADX INFO: renamed from: a */
    private void m111239a() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(4098);
        } catch (Throwable th) {
            C16489af.m112967b("MBBaseActivity", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public int m111240b() {
        if (this.f121677a == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f121677a = getDisplay();
            } else {
                this.f121677a = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.f121677a;
        if (display != null) {
            return display.getRotation();
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ void m111244e(MBBaseActivity mBBaseActivity) {
        OrientationEventListener orientationEventListener = new OrientationEventListener(mBBaseActivity, 1) { // from class: com.mbridge.msdk.activity.MBBaseActivity.2
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i3) {
                int rotation = MBBaseActivity.this.f121677a != null ? MBBaseActivity.this.f121677a.getRotation() : 0;
                if (rotation == 1 && MBBaseActivity.this.f121679c != 1) {
                    MBBaseActivity.this.f121679c = 1;
                    MBBaseActivity.this.getNotchParams();
                    C16489af.m112967b("MBBaseActivity", "Orientation Left");
                    return;
                }
                if (rotation == 3 && MBBaseActivity.this.f121679c != 2) {
                    MBBaseActivity.this.f121679c = 2;
                    MBBaseActivity.this.getNotchParams();
                    C16489af.m112967b("MBBaseActivity", "Orientation Right");
                } else if (rotation == 0 && MBBaseActivity.this.f121679c != 3) {
                    MBBaseActivity.this.f121679c = 3;
                    MBBaseActivity.this.getNotchParams();
                    C16489af.m112967b("MBBaseActivity", "Orientation Top");
                } else {
                    if (rotation != 2 || MBBaseActivity.this.f121679c == 4) {
                        return;
                    }
                    MBBaseActivity.this.f121679c = 4;
                    MBBaseActivity.this.getNotchParams();
                    C16489af.m112967b("MBBaseActivity", "Orientation Bottom");
                }
            }
        };
        mBBaseActivity.f121678b = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            mBBaseActivity.f121678b.enable();
        } else {
            mBBaseActivity.f121678b.disable();
            mBBaseActivity.f121678b = null;
        }
    }

    public void getNotchParams() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.mbridge.msdk.activity.MBBaseActivity.1
            @Override // java.lang.Runnable
            public final void run() {
                int safeInsetRight;
                int safeInsetTop;
                int i3;
                DisplayCutout displayCutout;
                int i4;
                try {
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 23) {
                        WindowInsets rootWindowInsets = MBBaseActivity.this.getWindow().getDecorView().getRootWindowInsets();
                        int i6 = -1;
                        int i7 = 0;
                        if (rootWindowInsets == null || i5 < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                            safeInsetRight = 0;
                            safeInsetTop = 0;
                            i3 = 0;
                        } else {
                            int safeInsetLeft = displayCutout.getSafeInsetLeft();
                            safeInsetRight = displayCutout.getSafeInsetRight();
                            safeInsetTop = displayCutout.getSafeInsetTop();
                            int safeInsetBottom = displayCutout.getSafeInsetBottom();
                            C16489af.m112967b("MBBaseActivity", "NOTCH Left:" + safeInsetLeft + " Right:" + safeInsetRight + " Top:" + safeInsetTop + " Bottom:" + safeInsetBottom);
                            int rotation = MBBaseActivity.this.f121677a != null ? MBBaseActivity.this.f121677a.getRotation() : MBBaseActivity.this.m111240b();
                            if (MBBaseActivity.this.f121679c == -1) {
                                MBBaseActivity mBBaseActivity = MBBaseActivity.this;
                                if (rotation == 0) {
                                    i4 = 3;
                                } else if (rotation == 1) {
                                    i4 = 1;
                                } else if (rotation == 2) {
                                    i4 = 4;
                                } else {
                                    i4 = rotation == 3 ? 2 : -1;
                                }
                                mBBaseActivity.f121679c = i4;
                                C16489af.m112967b("MBBaseActivity", MBBaseActivity.this.f121679c + "");
                            }
                            if (rotation != 0) {
                                if (rotation == 1) {
                                    i6 = 90;
                                } else if (rotation == 2) {
                                    i6 = 180;
                                } else if (rotation == 3) {
                                    i6 = 270;
                                }
                                i3 = safeInsetBottom;
                                i7 = safeInsetLeft;
                            } else {
                                i3 = safeInsetBottom;
                                i7 = safeInsetLeft;
                                i6 = 0;
                            }
                        }
                        MBBaseActivity.this.setTopControllerPadding(i6, i7, safeInsetRight, safeInsetTop, i3);
                        if (MBBaseActivity.this.f121678b == null) {
                            MBBaseActivity.m111244e(MBBaseActivity.this);
                        }
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("MBBaseActivity", e3.getMessage());
                }
            }
        }, 500L);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            m111239a();
            m111240b();
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
        } catch (Exception e3) {
            C16489af.m112967b("MBBaseActivity", e3.getMessage());
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        OrientationEventListener orientationEventListener = this.f121678b;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.f121678b = null;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (C16320b.f122820c) {
            return;
        }
        getNotchParams();
        m111239a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        m111239a();
    }

    public abstract void setTopControllerPadding(int i3, int i4, int i5, int i6, int i7);
}
