package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Locale;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes4.dex */
public final class CustomTabsIntent {

    /* JADX INFO: renamed from: a */
    public final Intent f3736a;

    /* JADX INFO: renamed from: b */
    public final Bundle f3737b;

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ActivityHeightResizeBehavior {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ActivitySideSheetDecorationType {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ActivitySideSheetPosition {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ActivitySideSheetRoundedCornersPosition {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api21Impl {
        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Locale m2004a(Intent intent) {
            String stringExtra = intent.getStringExtra("androidx.browser.customtabs.extra.TRANSLATE_LANGUAGE_TAG");
            if (stringExtra != null) {
                return Locale.forLanguageTag(stringExtra);
            }
            return null;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m2005b(Intent intent, Locale locale) {
            intent.putExtra("androidx.browser.customtabs.extra.TRANSLATE_LANGUAGE_TAG", locale.toLanguageTag());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ActivityOptions m2006a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class Api24Impl {
        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m2007a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m2008a(ActivityOptions activityOptions, boolean z2) {
            activityOptions.setShareIdentityEnabled(z2);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: c */
        private ArrayList f3740c;

        /* JADX INFO: renamed from: d */
        private ActivityOptions f3741d;

        /* JADX INFO: renamed from: e */
        private ArrayList f3742e;

        /* JADX INFO: renamed from: f */
        private SparseArray f3743f;

        /* JADX INFO: renamed from: g */
        private Bundle f3744g;

        /* JADX INFO: renamed from: j */
        private boolean f3747j;

        /* JADX INFO: renamed from: a */
        private final Intent f3738a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        private final CustomTabColorSchemeParams.Builder f3739b = new CustomTabColorSchemeParams.Builder();

        /* JADX INFO: renamed from: h */
        private int f3745h = 0;

        /* JADX INFO: renamed from: i */
        private boolean f3746i = true;

        public Builder() {
        }

        public Builder(CustomTabsSession customTabsSession) {
            if (customTabsSession != null) {
                m2017g(customTabsSession);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m2009c() {
            String strM2007a = Api24Impl.m2007a();
            if (TextUtils.isEmpty(strM2007a)) {
                return;
            }
            Bundle bundleExtra = this.f3738a.hasExtra("com.android.browser.headers") ? this.f3738a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey(HttpHeaders.ACCEPT_LANGUAGE)) {
                return;
            }
            bundleExtra.putString(HttpHeaders.ACCEPT_LANGUAGE, strM2007a);
            this.f3738a.putExtra("com.android.browser.headers", bundleExtra);
        }

        /* JADX INFO: renamed from: h */
        private void m2010h(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f3738a.putExtras(bundle);
        }

        /* JADX INFO: renamed from: i */
        private void m2011i() {
            if (this.f3741d == null) {
                this.f3741d = Api23Impl.m2006a();
            }
            Api34Impl.m2008a(this.f3741d, this.f3747j);
        }

        /* JADX INFO: renamed from: a */
        public CustomTabsIntent m2012a() {
            if (!this.f3738a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m2010h(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f3740c;
            if (arrayList != null) {
                this.f3738a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f3742e;
            if (arrayList2 != null) {
                this.f3738a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f3738a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f3746i);
            this.f3738a.putExtras(this.f3739b.m1994a().m1993a());
            Bundle bundle = this.f3744g;
            if (bundle != null) {
                this.f3738a.putExtras(bundle);
            }
            if (this.f3743f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f3743f);
                this.f3738a.putExtras(bundle2);
            }
            this.f3738a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f3745h);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 24) {
                m2009c();
            }
            if (i3 >= 34) {
                m2011i();
            }
            ActivityOptions activityOptions = this.f3741d;
            return new CustomTabsIntent(this.f3738a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        /* JADX INFO: renamed from: b */
        public Builder m2013b(int i3, CustomTabColorSchemeParams customTabColorSchemeParams) {
            if (i3 < 0 || i3 > 2 || i3 == 0) {
                throw new IllegalArgumentException("Invalid colorScheme: " + i3);
            }
            if (this.f3743f == null) {
                this.f3743f = new SparseArray();
            }
            this.f3743f.put(i3, customTabColorSchemeParams.m1993a());
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m2014d(CustomTabColorSchemeParams customTabColorSchemeParams) {
            this.f3744g = customTabColorSchemeParams.m1993a();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m2015e(Context context, int i3, int i4) {
            this.f3738a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptionsCompat.m26373a(context, i3, i4).mo26374b());
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m2016f(boolean z2) {
            this.f3746i = z2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m2017g(CustomTabsSession customTabsSession) {
            this.f3738a.setPackage(customTabsSession.m2045f().getPackageName());
            m2010h(customTabsSession.m2044e(), customTabsSession.m2046g());
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m2018j(int i3) {
            if (i3 < 0 || i3 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f3745h = i3;
            if (i3 == 1) {
                this.f3738a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            } else if (i3 == 2) {
                this.f3738a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            } else {
                this.f3738a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m2019k(boolean z2) {
            this.f3738a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z2 ? 1 : 0);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m2020l(Context context, int i3, int i4) {
            this.f3741d = ActivityOptions.makeCustomAnimation(context, i3, i4);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m2021m(boolean z2) {
            this.f3738a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z2);
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CloseButtonPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShareState {
    }

    CustomTabsIntent(Intent intent, Bundle bundle) {
        this.f3736a = intent;
        this.f3737b = bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m2003a(Context context, Uri uri) {
        this.f3736a.setData(uri);
        ContextCompat.startActivity(context, this.f3736a, this.f3737b);
    }
}
