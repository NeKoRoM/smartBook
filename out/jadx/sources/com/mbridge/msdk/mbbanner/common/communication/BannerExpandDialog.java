package com.mbridge.msdk.mbbanner.common.communication;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.click.p233b.C16190a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a;
import com.mbridge.msdk.mbsignalcommon.mraid.C16620a;
import com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b;
import com.mbridge.msdk.mbsignalcommon.p285b.C16588b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.p229c.p231b.C16174a;
import com.mbridge.msdk.widget.MBAdChoice;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BannerExpandDialog extends Dialog {

    /* JADX INFO: renamed from: a */
    private final String f123928a;

    /* JADX INFO: renamed from: b */
    private String f123929b;

    /* JADX INFO: renamed from: c */
    private boolean f123930c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f123931d;

    /* JADX INFO: renamed from: e */
    private WindVaneWebView f123932e;

    /* JADX INFO: renamed from: f */
    private TextView f123933f;

    /* JADX INFO: renamed from: g */
    private String f123934g;

    /* JADX INFO: renamed from: h */
    private List<CampaignEx> f123935h;

    /* JADX INFO: renamed from: i */
    private InterfaceC16556a f123936i;

    /* JADX INFO: renamed from: j */
    private InterfaceC16621b f123937j;

    public BannerExpandDialog(Context context, Bundle bundle, InterfaceC16556a interfaceC16556a) {
        super(context);
        this.f123928a = "BannerExpandDialog";
        this.f123937j = new InterfaceC16621b() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.5
            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final void close() {
                BannerExpandDialog.this.dismiss();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final void expand(String str, boolean z2) {
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final CampaignEx getMraidCampaign() {
                return null;
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final void open(String str) {
                try {
                    if (BannerExpandDialog.this.f123932e == null || System.currentTimeMillis() - BannerExpandDialog.this.f123932e.lastTouchTime <= C16190a.f121974c || !C16190a.m111600a((CampaignEx) BannerExpandDialog.this.f123935h.get(0), BannerExpandDialog.this.f123932e.getUrl(), C16190a.f121972a)) {
                        C16489af.m112967b("BannerExpandDialog", str);
                        if (BannerExpandDialog.this.f123935h.size() > 1) {
                            C16315c.m112030m().m111984c().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            str = null;
                        }
                        if (BannerExpandDialog.this.f123936i != null) {
                            BannerExpandDialog.this.f123936i.mo113296a(true, str);
                        }
                    }
                } catch (Throwable th) {
                    C16489af.m112968b("BannerExpandDialog", "open", th);
                }
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final void unload() {
                close();
            }

            @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
            public final void useCustomClose(boolean z2) {
                try {
                    BannerExpandDialog.this.f123933f.setVisibility(z2 ? 4 : 0);
                } catch (Throwable th) {
                    C16489af.m112968b("BannerExpandDialog", "useCustomClose", th);
                }
            }
        };
        if (bundle != null) {
            this.f123929b = bundle.getString("url");
            this.f123930c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.f123936i = interfaceC16556a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113379a() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113380a(BannerExpandDialog bannerExpandDialog) {
        String str;
        try {
            int i3 = C16315c.m112030m().m111984c().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            if (i3 == 2) {
                str = C14170v8.h.f104129C;
            } else {
                str = i3 == 1 ? C14170v8.h.f104131D : "undefined";
            }
            jSONObject.put("orientation", str);
            jSONObject.put("locked", C13781a.f101796g);
            float fM112908j = C16485ab.m112908j(C16315c.m112030m().m111984c());
            float fM112904h = C16485ab.m112904h(C16315c.m112030m().m111984c());
            HashMap mapM112907i = C16485ab.m112907i(C16315c.m112030m().m111984c());
            int iIntValue = ((Integer) mapM112907i.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM112907i.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(MRAIDCommunicatorUtil.KEY_PLACEMENTTYPE, "Interstitial");
            map.put("state", MRAIDCommunicatorUtil.STATES_EXPANDED);
            map.put(MRAIDCommunicatorUtil.KEY_VIEWABLE, C13781a.f101796g);
            map.put(MRAIDCommunicatorUtil.KEY_CURRENTORIENTATION, jSONObject);
            int[] iArr = new int[2];
            bannerExpandDialog.f123932e.getLocationInWindow(iArr);
            C16620a c16620aM113518a = C16620a.m113518a();
            WindVaneWebView windVaneWebView = bannerExpandDialog.f123932e;
            c16620aM113518a.m113523a(windVaneWebView, iArr[0], iArr[1], windVaneWebView.getWidth(), bannerExpandDialog.f123932e.getHeight());
            C16620a c16620aM113518a2 = C16620a.m113518a();
            WindVaneWebView windVaneWebView2 = bannerExpandDialog.f123932e;
            c16620aM113518a2.m113528b(windVaneWebView2, iArr[0], iArr[1], windVaneWebView2.getWidth(), bannerExpandDialog.f123932e.getHeight());
            C16620a.m113518a().m113527b(bannerExpandDialog.f123932e, fM112908j, fM112904h);
            C16620a.m113518a().m113530c(bannerExpandDialog.f123932e, iIntValue, iIntValue2);
            C16620a.m113518a().m113526a(bannerExpandDialog.f123932e, map);
            C16620a.m113518a().m113520a(bannerExpandDialog.f123932e);
        } catch (Throwable th) {
            C16489af.m112968b("BannerExpandDialog", "notifyMraid", th);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        CampaignEx campaignEx;
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f123931d = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f123932e = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f123931d.addView(this.f123932e);
        TextView textView = new TextView(getContext());
        this.f123933f = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f123933f.setLayoutParams(layoutParams);
        this.f123933f.setVisibility(this.f123930c ? 4 : 0);
        this.f123933f.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerExpandDialog.this.dismiss();
            }
        });
        BitmapDrawable bitmapDrawableM111970a = C16315c.m112030m().m111970a(this.f123934g, 296);
        if (bitmapDrawableM111970a != null) {
            ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
            C16494ak.m113023a(imageView, bitmapDrawableM111970a, this.f123931d.getResources().getDisplayMetrics());
            this.f123931d.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f123931d.addView(this.f123933f);
        setContentView(this.f123931d);
        m113379a();
        this.f123932e.setWebViewListener(new C16588b() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.2
            @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
            /* JADX INFO: renamed from: a */
            public final void mo113376a(WebView webView, String str) {
                super.mo113376a(webView, str);
                webView.evaluateJavascript("javascript:" + C16174a.m111405a().m111410b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.2.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
                BannerExpandDialog.m113380a(BannerExpandDialog.this);
            }
        });
        this.f123932e.setObject(this.f123937j);
        this.f123932e.loadUrl(this.f123929b);
        List<CampaignEx> list = this.f123935h;
        if (list != null && list.size() > 0 && (campaignEx = this.f123935h.get(0)) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
            MBAdChoice mBAdChoice = new MBAdChoice(C16315c.m112030m().m111984c());
            mBAdChoice.setCampaign(campaignEx);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f), C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f));
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = layoutParams.topMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            mBAdChoice.setFeedbackDialogEventListener(new InterfaceC16318a() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.3
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    BannerExpandDialog.this.m113379a();
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    BannerExpandDialog.this.m113379a();
                }
            });
            this.f123931d.addView(mBAdChoice, layoutParams2);
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mbridge.msdk.mbbanner.common.communication.BannerExpandDialog.4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (BannerExpandDialog.this.f123936i != null) {
                    BannerExpandDialog.this.f123936i.mo113295a(false);
                }
                BannerExpandDialog.this.f123932e.loadDataWithBaseURL(null, "", "text/html", C13832nb.f102272N, null);
                BannerExpandDialog.this.f123931d.removeView(BannerExpandDialog.this.f123932e);
                BannerExpandDialog.this.f123932e.release();
                BannerExpandDialog.this.f123932e = null;
                BannerExpandDialog.this.f123936i = null;
            }
        });
    }

    public void setCampaignList(String str, List<CampaignEx> list) {
        this.f123934g = str;
        this.f123935h = list;
    }
}
