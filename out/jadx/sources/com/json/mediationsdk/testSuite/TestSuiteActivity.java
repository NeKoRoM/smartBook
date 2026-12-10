package com.json.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.json.C13300at;
import com.json.C13491ft;
import com.json.C13960qs;
import com.json.InterfaceC13948qg;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0006\u0010\u0012\u001a\u00020\u0011R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "Landroid/app/Activity;", "Lcom/ironsource/qg;", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Landroid/widget/RelativeLayout$LayoutParams;", "c", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "onBackPressed", "onDestroy", "onUIReady", "onClosed", "Landroid/widget/RelativeLayout;", "getContainer", "Landroid/widget/RelativeLayout;", "mContainer", "Lcom/ironsource/ft;", "Lcom/ironsource/ft;", "mWebViewWrapper", "Lcom/ironsource/at;", "Lcom/ironsource/at;", "mNativeBridge", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class TestSuiteActivity extends Activity implements InterfaceC13948qg {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private RelativeLayout mContainer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private C13491ft mWebViewWrapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private C13300at mNativeBridge;

    /* JADX INFO: renamed from: a */
    private final String m96803a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m96804a(TestSuiteActivity this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: renamed from: b */
    private final JSONObject m96805b() {
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            String string = extras != null ? extras.getString(C13960qs.f102756a) : null;
            if (string != null && string.length() != 0) {
                return new JSONObject(string);
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m96806b(TestSuiteActivity this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        C13491ft c13491ft = this$0.mWebViewWrapper;
        C13491ft c13491ft2 = null;
        if (c13491ft == null) {
            Intrinsics.m151734B("mWebViewWrapper");
            c13491ft = null;
        }
        if (c13491ft.getMAppWebView().getParent() == null) {
            RelativeLayout relativeLayout = this$0.mContainer;
            if (relativeLayout == null) {
                Intrinsics.m151734B("mContainer");
                relativeLayout = null;
            }
            C13491ft c13491ft3 = this$0.mWebViewWrapper;
            if (c13491ft3 == null) {
                Intrinsics.m151734B("mWebViewWrapper");
                c13491ft3 = null;
            }
            relativeLayout.removeView(c13491ft3.getMLoadingScreenWebView());
            RelativeLayout relativeLayout2 = this$0.mContainer;
            if (relativeLayout2 == null) {
                Intrinsics.m151734B("mContainer");
                relativeLayout2 = null;
            }
            C13491ft c13491ft4 = this$0.mWebViewWrapper;
            if (c13491ft4 == null) {
                Intrinsics.m151734B("mWebViewWrapper");
                c13491ft4 = null;
            }
            relativeLayout2.addView(c13491ft4.getMAppWebView(), this$0.m96807c());
            C13491ft c13491ft5 = this$0.mWebViewWrapper;
            if (c13491ft5 == null) {
                Intrinsics.m151734B("mWebViewWrapper");
            } else {
                c13491ft2 = c13491ft5;
            }
            c13491ft2.m94747b();
        }
    }

    /* JADX INFO: renamed from: c */
    private final RelativeLayout.LayoutParams m96807c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @NotNull
    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.mContainer;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.m151734B("mContainer");
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.json.InterfaceC13948qg
    public void onClosed() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.a
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.m96804a(this.f102048b);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.mContainer = relativeLayout;
        setContentView(relativeLayout, m96807c());
        C13491ft c13491ft = new C13491ft(this, this, m96805b(), m96803a());
        this.mWebViewWrapper = c13491ft;
        C13300at c13300at = new C13300at(c13491ft);
        this.mNativeBridge = c13300at;
        c13300at.m93602d();
        RelativeLayout relativeLayout2 = this.mContainer;
        C13491ft c13491ft2 = null;
        if (relativeLayout2 == null) {
            Intrinsics.m151734B("mContainer");
            relativeLayout2 = null;
        }
        C13491ft c13491ft3 = this.mWebViewWrapper;
        if (c13491ft3 == null) {
            Intrinsics.m151734B("mWebViewWrapper");
        } else {
            c13491ft2 = c13491ft3;
        }
        relativeLayout2.addView(c13491ft2.getMLoadingScreenWebView(), m96807c());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C13300at c13300at = this.mNativeBridge;
        C13491ft c13491ft = null;
        if (c13300at == null) {
            Intrinsics.m151734B("mNativeBridge");
            c13300at = null;
        }
        c13300at.m93601a();
        RelativeLayout relativeLayout = this.mContainer;
        if (relativeLayout == null) {
            Intrinsics.m151734B("mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        C13491ft c13491ft2 = this.mWebViewWrapper;
        if (c13491ft2 == null) {
            Intrinsics.m151734B("mWebViewWrapper");
        } else {
            c13491ft = c13491ft2;
        }
        c13491ft.m94744a();
        super.onDestroy();
    }

    @Override // com.json.InterfaceC13948qg
    public void onUIReady() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.mediationsdk.testSuite.b
            @Override // java.lang.Runnable
            public final void run() {
                TestSuiteActivity.m96806b(this.f102049b);
            }
        });
    }
}
