package com.mbridge.msdk.foundation.p250d;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.p251a.C16319a;
import com.mbridge.msdk.foundation.same.report.C16466i;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C16320b {

    /* JADX INFO: renamed from: a */
    public static int f122818a = -2;

    /* JADX INFO: renamed from: b */
    public static int f122819b = -2;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f122820c;

    /* JADX INFO: renamed from: d */
    private final RelativeLayout.LayoutParams f122821d;

    /* JADX INFO: renamed from: e */
    private final ConcurrentHashMap<String, C16319a> f122822e;

    /* JADX INFO: renamed from: f */
    private C16180g f122823f;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.d.b$a */
    static class a {

        /* JADX INFO: renamed from: a */
        private static final C16320b f122824a = new C16320b();
    }

    private C16320b() {
        this.f122821d = new RelativeLayout.LayoutParams(f122819b, f122818a);
        this.f122822e = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static C16320b m112084a() {
        return a.f122824a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m112085a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity activityM112087a = m112087a(context);
        if (activityM112087a == null || mBFeedBackDialog == null || activityM112087a.isDestroyed()) {
            return false;
        }
        try {
            if (mBFeedBackDialog.isShowing() || activityM112087a.isFinishing()) {
                return false;
            }
            mBFeedBackDialog.show();
            return true;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private C16319a m112086d(String str) {
        if (TextUtils.isEmpty(str)) {
            str = C16315c.m112030m().m111997k();
        }
        if (this.f122822e.containsKey(str)) {
            return this.f122822e.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Activity m112087a(Context context) {
        Activity activity;
        Context contextM111989e = C16315c.m112030m().m111989e();
        Activity activity2 = null;
        try {
            Activity activity3 = contextM111989e instanceof Activity ? (Activity) contextM111989e : null;
            try {
                if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                    activity3 = (Activity) context;
                }
                WeakReference<Activity> weakReferenceM111971a = C16315c.m112030m().m111971a();
                if (weakReferenceM111971a != null && (activity = weakReferenceM111971a.get()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    activity3 = activity;
                }
                if (activity3 == null || activity3.isFinishing() || activity3.isDestroyed()) {
                    return null;
                }
                return activity3;
            } catch (Exception e3) {
                e = e3;
                activity2 = activity3;
                e.printStackTrace();
                return activity2;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16319a m112088a(String str) {
        C16319a c16319a;
        if (TextUtils.isEmpty(str)) {
            str = C16315c.m112030m().m111997k();
        }
        if (this.f122822e.containsKey(str)) {
            c16319a = this.f122822e.get(str);
        } else {
            c16319a = new C16319a(str);
            this.f122822e.put(str, c16319a);
        }
        if (c16319a != null) {
            return c16319a;
        }
        C16319a c16319a2 = new C16319a(str);
        this.f122822e.put(str, c16319a2);
        return c16319a2;
    }

    /* JADX INFO: renamed from: a */
    public final void m112089a(String str, int i3) {
        m112088a(str).m112066a(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m112090a(String str, int i3, int i4, int i5, float f3, float f4, float f5, String str2, String str3, float f6, JSONArray jSONArray) {
        C16319a c16319aM112088a = m112088a(str);
        Context contextM111984c = C16315c.m112030m().m111984c();
        c16319aM112088a.m112067a(C16494ak.m113019a(contextM111984c, f3), C16494ak.m113019a(contextM111984c, f4), C16494ak.m113019a(contextM111984c, i3), C16494ak.m113019a(contextM111984c, i4), C16494ak.m113019a(contextM111984c, i5), f5, str2, str3, f6, jSONArray);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006e A[PHI: r2
      0x006e: PHI (r2v8 com.mbridge.msdk.foundation.d.a.a) = 
      (r2v7 com.mbridge.msdk.foundation.d.a.a)
      (r2v11 com.mbridge.msdk.foundation.d.a.a)
      (r2v14 com.mbridge.msdk.foundation.d.a.a)
     binds: [B:5:0x0035, B:7:0x004e, B:9:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final void m112091a(String str, int i3, int i4, String str2, String str3) {
        C16319a c16319aM112086d = m112086d(str + "_1");
        if (c16319aM112086d == null) {
            c16319aM112086d = m112086d(str + "_2");
            if (c16319aM112086d == null) {
                c16319aM112086d = m112086d(str + "_3");
                if (c16319aM112086d == null) {
                    c16319aM112086d = m112086d(str + "_4");
                    if (c16319aM112086d == null) {
                        c16319aM112086d = m112088a(str);
                    } else {
                        c16319aM112086d.m112073b(0);
                    }
                } else {
                    c16319aM112086d.m112073b(0);
                }
            } else {
                c16319aM112086d.m112073b(0);
            }
        }
        if (c16319aM112086d != null) {
            CampaignEx campaignExM112074c = c16319aM112086d.m112074c();
            C16466i.m112827a(campaignExM112074c, campaignExM112074c != null ? campaignExM112074c.getCampaignUnitId() : "", c16319aM112086d.m112079g(), c16319aM112086d.m112078f(), !TextUtils.isEmpty(str2) ? str2 : "", i3, campaignExM112074c != null ? campaignExM112074c.getAdType() : 0, i4, str3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112092a(String str, int i3, ViewGroup viewGroup) {
        C16319a c16319aM112088a = m112088a(str);
        if (c16319aM112088a.m112076d() != null) {
            c16319aM112088a.m112075c(i3);
            if (i3 == 0) {
                m112094a(str, C16315c.m112030m().m111984c(), viewGroup, (ViewGroup.LayoutParams) null, (InterfaceC16318a) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112093a(String str, int i3, InterfaceC16318a interfaceC16318a) {
        C16319a c16319aM112088a = m112088a(str);
        c16319aM112088a.m112068a(new C16319a.a(str, interfaceC16318a));
        if (i3 == 1) {
            c16319aM112088a.m112072b();
        } else {
            c16319aM112088a.m112077e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112094a(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, InterfaceC16318a interfaceC16318a) {
        if (m112102b()) {
            C16319a c16319aM112088a = m112088a(str);
            if (interfaceC16318a != null) {
                c16319aM112088a.m112068a(new C16319a.a(str, interfaceC16318a));
            }
            FeedBackButton feedBackButtonM112076d = c16319aM112088a.m112076d();
            if (feedBackButtonM112076d != null) {
                if (layoutParams == null) {
                    int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 10.0f);
                    this.f122821d.setMargins(iM113019a, iM113019a, iM113019a, iM113019a);
                    layoutParams = this.f122821d;
                }
                ViewGroup viewGroup2 = (ViewGroup) feedBackButtonM112076d.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(feedBackButtonM112076d);
                }
                Activity activityM112087a = m112087a(context);
                if (activityM112087a != null && viewGroup == null) {
                    viewGroup = (ViewGroup) activityM112087a.findViewById(R.id.content);
                }
                if (viewGroup != null) {
                    viewGroup.removeView(feedBackButtonM112076d);
                    viewGroup.addView(feedBackButtonM112076d, layoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112095a(String str, InterfaceC16318a interfaceC16318a) {
        C16319a c16319aM112088a = m112088a(str);
        if (interfaceC16318a != null) {
            c16319aM112088a.m112068a(new C16319a.a(str, interfaceC16318a));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112096a(String str, CampaignEx campaignEx) {
        m112088a(str).m112069a(campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public final void m112097a(String str, FeedBackButton feedBackButton) {
        m112088a(str).m112070a(feedBackButton);
    }

    /* JADX INFO: renamed from: a */
    public final void m112098a(String str, String str2) {
        m112088a(str).m112071a(str2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112099a(String str, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog != null) {
            return m112085a(context, mBFeedBackDialog);
        }
        C16489af.m112969c("", "mbAlertDialog  is null");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final FeedBackButton m112100b(String str) {
        return m112088a(str).m112076d();
    }

    /* JADX INFO: renamed from: b */
    public final void m112101b(String str, int i3) {
        m112088a(str).m112073b(i3);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m112102b() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.f122823f = c16180gM111490b;
        if (c16180gM111490b != null) {
            return false;
        }
        C16181h.m111482a();
        this.f122823f = C16182i.m111503a();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m112103c(String str) {
        try {
            C16319a c16319aM112086d = m112086d(str);
            if (c16319aM112086d != null) {
                c16319aM112086d.m112065a();
            }
            this.f122822e.remove(str);
            f122820c = false;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
