package com.p346my.target;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.gms.drive.DriveFile;
import com.p346my.target.common.MyTargetActivity;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.my.target.y0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18116y0 {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f129559a = new WeakHashMap();

    /* JADX INFO: renamed from: com.my.target.y0$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC17715b f129560a;

        public a(AbstractC17715b abstractC17715b) {
            this.f129560a = abstractC17715b;
        }

        /* JADX INFO: renamed from: a */
        public static a m118274a(AbstractC17715b abstractC17715b, String str, String str2) {
            return new b(abstractC17715b, str, str2);
        }

        /* JADX INFO: renamed from: a */
        public static a m118275a(String str, AbstractC17715b abstractC17715b) {
            return C17898la.m117276d(str) ? new c(str, abstractC17715b) : new d(str, abstractC17715b);
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo118276a(Context context);
    }

    /* JADX INFO: renamed from: com.my.target.y0$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b extends a {

        /* JADX INFO: renamed from: b */
        public final String f129561b;

        /* JADX INFO: renamed from: c */
        public final String f129562c;

        public b(AbstractC17715b abstractC17715b, String str, String str2) {
            super(abstractC17715b);
            this.f129561b = str;
            this.f129562c = str2;
        }

        @Override // com.p346my.target.C18116y0.a
        /* JADX INFO: renamed from: a */
        public boolean mo118276a(Context context) {
            String bundleId;
            Intent launchIntentForPackage;
            if (!"store".equals(this.f129560a.getNavigationType())) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 30 || this.f129560a.isAppInWhiteList()) {
                bundleId = this.f129560a.getBundleId();
                if (bundleId == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(bundleId)) == null) {
                    return false;
                }
            } else {
                bundleId = null;
                launchIntentForPackage = null;
            }
            if (C18116y0.m118266a(bundleId, this.f129560a.getDeeplink(), context)) {
                C17779ea.m116730a(this.f129560a.getStatHolder().m116690b("deeplinkClick"), context);
                return true;
            }
            if (!m118278a(bundleId, this.f129560a.getUrlscheme(), context) && !m118277a(launchIntentForPackage, context)) {
                return false;
            }
            C17779ea.m116730a(this.f129560a.getStatHolder().m116690b(this.f129562c), context);
            String str = this.f129561b;
            if (str != null && !C17898la.m117276d(str)) {
                C17898la.m117278g(this.f129561b).m117281b(context);
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m118277a(Intent intent, Context context) {
            if (intent == null) {
                return false;
            }
            return AbstractC17891l3.m117208a(intent, context);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m118278a(String str, String str2, Context context) {
            if (str2 == null) {
                return false;
            }
            return C18116y0.m118267b(str, str2, context);
        }
    }

    /* JADX INFO: renamed from: com.my.target.y0$c */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class c extends d {
        public c(String str, AbstractC17715b abstractC17715b) {
            super(str, abstractC17715b);
        }

        @Override // com.p346my.target.C18116y0.d, com.p346my.target.C18116y0.a
        /* JADX INFO: renamed from: a */
        public boolean mo118276a(Context context) {
            if (m118279d(this.f129563b, context)) {
                return true;
            }
            return super.mo118276a(context);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m118279d(String str, Context context) {
            return AbstractC17891l3.m117209a(str, context);
        }
    }

    /* JADX INFO: renamed from: com.my.target.y0$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static class d extends a {

        /* JADX INFO: renamed from: b */
        public final String f129563b;

        public d(String str, AbstractC17715b abstractC17715b) {
            super(abstractC17715b);
            this.f129563b = str;
        }

        @Override // com.p346my.target.C18116y0.a
        /* JADX INFO: renamed from: a */
        public boolean mo118276a(Context context) {
            if (m118281b(context)) {
                return true;
            }
            if (this.f129560a.isOpenInBrowser()) {
                return m118282b(this.f129563b, context);
            }
            if (m118280a(this.f129563b, context)) {
                return true;
            }
            return ("store".equals(this.f129560a.getNavigationType()) || (Build.VERSION.SDK_INT >= 28 && !C17898la.m117275c(this.f129563b))) ? m118282b(this.f129563b, context) : m118283c(this.f129563b, context);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m118280a(String str, Context context) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            return AbstractC17891l3.m117212a(str, "com.android.chrome", bundle, context);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m118281b(Context context) {
            if (!context.getPackageName().equals("ru.mail.browser")) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("com.android.browser.application_id", "ru.mail.browser");
            return AbstractC17891l3.m117212a(this.f129563b, "ru.mail.browser", bundle, context);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m118282b(String str, Context context) {
            return AbstractC17891l3.m117209a(str, context);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m118283c(String str, Context context) {
            e.m118284a(str).m118285a(context);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.my.target.y0$e */
    /* JADX INFO: loaded from: classes.dex */
    public static final class e implements MyTargetActivity.ActivityEngine {

        /* JADX INFO: renamed from: a */
        public final String f129564a;

        /* JADX INFO: renamed from: b */
        public C17814gb f129565b;

        public e(String str) {
            this.f129564a = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m118284a(String str) {
            return new e(str);
        }

        /* JADX INFO: renamed from: a */
        public void m118285a(Context context) {
            MyTargetActivity.activityEngine = this;
            Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intent);
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityAttach(MyTargetActivity myTargetActivity) {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityBackPressed() {
            C17814gb c17814gb = this.f129565b;
            if (c17814gb == null || !c17814gb.m116875a()) {
                return true;
            }
            this.f129565b.m116877c();
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityCreate(final MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
            myTargetActivity.setTheme(R.style.Theme.Light.NoTitleBar);
            Window window = myTargetActivity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(-12232092);
            try {
                C17814gb c17814gb = new C17814gb(myTargetActivity);
                this.f129565b = c17814gb;
                frameLayout.addView(c17814gb);
                this.f129565b.m116878d();
                this.f129565b.setUrl(this.f129564a);
                this.f129565b.setListener(new C17814gb.d() { // from class: com.my.target.ff
                    @Override // com.p346my.target.C17814gb.d
                    /* JADX INFO: renamed from: a */
                    public final void mo116807a() {
                        myTargetActivity.finish();
                    }
                });
            } catch (Throwable th) {
                AbstractC17864ja.m117088b("ClickHandler: Error - " + th.getMessage());
                myTargetActivity.finish();
            }
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityDestroy() {
            C17814gb c17814gb = this.f129565b;
            if (c17814gb == null) {
                return;
            }
            c17814gb.m116876b();
            this.f129565b = null;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityPause() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityResume() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStart() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStop() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18116y0 m118265a() {
        return new C18116y0();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118266a(String str, String str2, Context context) {
        if (str2 == null) {
            return false;
        }
        return m118267b(str, str2, context);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m118267b(String str, String str2, Context context) {
        return str == null ? AbstractC17891l3.m117209a(str2, context) : AbstractC17891l3.m117210a(str2, str, context);
    }

    /* JADX INFO: renamed from: a */
    public void m118268a(AbstractC17715b abstractC17715b, int i3, Context context) {
        String trackingLink;
        if (i3 == 2) {
            trackingLink = abstractC17715b.getCtaLink();
            if (trackingLink == null) {
                trackingLink = abstractC17715b.getTrackingLink();
                i3 = 1;
            }
        } else {
            trackingLink = abstractC17715b.getTrackingLink();
        }
        m118270a(abstractC17715b, trackingLink, i3, context);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118269a(AbstractC17715b abstractC17715b, Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            m118272a(str, abstractC17715b, context);
        }
        f129559a.remove(abstractC17715b);
    }

    /* JADX INFO: renamed from: a */
    public void m118270a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
        if (f129559a.containsKey(abstractC17715b)) {
            return;
        }
        String str2 = (i3 != 2 || abstractC17715b.getCtaLink() == null || (str != null && str.equals(abstractC17715b.getTrackingLink()))) ? "click" : "ctaClick";
        if (a.m118274a(abstractC17715b, str, str2).mo118276a(context)) {
            return;
        }
        if (str != null) {
            m118273b(str, abstractC17715b, context);
        }
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b(str2), context);
    }

    /* JADX INFO: renamed from: a */
    public void m118271a(AbstractC17715b abstractC17715b, String str, String str2, String str3, Context context) {
        if (m118266a(abstractC17715b.getBundleId(), str, context)) {
            return;
        }
        if ((TextUtils.isEmpty(str2) || !AbstractC17891l3.m117209a(str2, context)) && !TextUtils.isEmpty(str3)) {
            m118272a(str3, abstractC17715b, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118272a(String str, AbstractC17715b abstractC17715b, Context context) {
        a.m118275a(str, abstractC17715b).mo118276a(context);
    }

    /* JADX INFO: renamed from: b */
    public final void m118273b(String str, final AbstractC17715b abstractC17715b, final Context context) {
        if (abstractC17715b.isDirectLink() || C17898la.m117276d(str)) {
            m118272a(str, abstractC17715b, context);
        } else {
            f129559a.put(abstractC17715b, Boolean.TRUE);
            C17898la.m117278g(str).m117279a(new C17898la.a() { // from class: com.my.target.ef
                @Override // com.p346my.target.C17898la.a
                /* JADX INFO: renamed from: a */
                public final void mo116744a(String str2) {
                    this.f128082a.m118269a(abstractC17715b, context, str2);
                }
            }).m117281b(context);
        }
    }
}
