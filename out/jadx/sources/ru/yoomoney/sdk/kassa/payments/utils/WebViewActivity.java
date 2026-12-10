package ru.yoomoney.sdk.kassa.payments.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.BundleKt;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.YandexMetrica;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.Checkout;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.logging.C27282a;
import ru.yoomoney.sdk.kassa.payments.metrics.C27317g1;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutActivityKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/utils/WebViewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lru/yoomoney/sdk/kassa/payments/utils/WebViewFragment$b;", "<init>", "()V", "a", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class WebViewActivity extends AppCompatActivity implements WebViewFragment.InterfaceC27861b {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f194131j = 0;

    /* JADX INFO: renamed from: f */
    public C27282a f194132f;

    /* JADX INFO: renamed from: g */
    public ContentLoadingProgressBar f194133g;

    /* JADX INFO: renamed from: h */
    public boolean f194134h;

    /* JADX INFO: renamed from: i */
    public Toolbar f194135i;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.WebViewActivity$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C27859a {
        /* JADX INFO: renamed from: a */
        public static Intent m167193a(Context context, String url, String str, TestParameters testParameters) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(testParameters, "testParameters");
            Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
            intent.putExtra("ru.yoomoney.sdk.kassa.payments.extra.URL", url);
            intent.putExtra(CheckoutActivityKt.EXTRA_TEST_PARAMETERS, testParameters);
            if (str != null) {
                intent.putExtra("ru.yoomoney.sdk.kassa.payments.extra.LOG_PARAM", str);
            }
            return intent;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m167188h0(WebViewActivity this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        C27282a c27282a = this$0.f194132f;
        if (c27282a == null) {
            Intrinsics.m151734B("reporterLogger");
            c27282a = null;
        }
        c27282a.mo167019a(false);
        this$0.setResult(0);
        this$0.finish();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebViewFragment.InterfaceC27861b
    /* JADX INFO: renamed from: a */
    public final void mo167189a() {
        ContentLoadingProgressBar contentLoadingProgressBar;
        this.f194134h = false;
        ContentLoadingProgressBar contentLoadingProgressBar2 = this.f194133g;
        if (contentLoadingProgressBar2 != null) {
            Intrinsics.m151744j(contentLoadingProgressBar2, "<this>");
            if (contentLoadingProgressBar2.getVisibility() != 0 || (contentLoadingProgressBar = this.f194133g) == null) {
                return;
            }
            contentLoadingProgressBar.hide();
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebViewFragment.InterfaceC27861b
    /* JADX INFO: renamed from: a */
    public final void mo167190a(int i3, String str, String str2) {
        C27282a c27282a = this.f194132f;
        if (c27282a == null) {
            Intrinsics.m151734B("reporterLogger");
            c27282a = null;
        }
        c27282a.mo167019a(false);
        setResult(1, new Intent().putExtras(getIntent()).putExtra(Checkout.EXTRA_ERROR_CODE, i3).putExtra(Checkout.EXTRA_ERROR_DESCRIPTION, str).putExtra(Checkout.EXTRA_ERROR_FAILING_URL, str2));
        finish();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebViewFragment.InterfaceC27861b
    /* JADX INFO: renamed from: b */
    public final void mo167191b() {
        C27282a c27282a = this.f194132f;
        if (c27282a == null) {
            Intrinsics.m151734B("reporterLogger");
            c27282a = null;
        }
        c27282a.mo167019a(false);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebViewFragment.InterfaceC27861b
    /* JADX INFO: renamed from: c */
    public final void mo167192c() {
        ContentLoadingProgressBar contentLoadingProgressBar;
        this.f194134h = true;
        ContentLoadingProgressBar contentLoadingProgressBar2 = this.f194133g;
        if (contentLoadingProgressBar2 != null) {
            Intrinsics.m151744j(contentLoadingProgressBar2, "<this>");
            if (contentLoadingProgressBar2.getVisibility() == 0 || (contentLoadingProgressBar = this.f194133g) == null) {
                return;
            }
            contentLoadingProgressBar.show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
        Menu menu;
        MenuItem menuItemFindItem;
        Toolbar toolbar = (Toolbar) findViewById(R.id.f191337g2);
        ContentLoadingProgressBar contentLoadingProgressBar = null;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.utils.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebViewActivity.m167188h0(this.f194157b, view);
                }
            });
            Intrinsics.m151744j(toolbar, "<this>");
            int childCount = toolbar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = toolbar.getChildAt(i3);
                if (childAt instanceof ImageButton) {
                    ((ImageButton) childAt).setColorFilter(new PorterDuffColorFilter(InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor(), PorterDuff.Mode.SRC_ATOP));
                }
            }
        } else {
            toolbar = null;
        }
        this.f194135i = toolbar;
        if (toolbar != null) {
            toolbar.mo1895x(R.menu.f191445a);
        }
        Toolbar toolbar2 = this.f194135i;
        View actionView = (toolbar2 == null || (menu = toolbar2.getMenu()) == null || (menuItemFindItem = menu.findItem(R.id.f191343i0)) == null) ? null : menuItemFindItem.getActionView();
        Intrinsics.m151742h(actionView, "null cannot be cast to non-null type android.view.ViewGroup");
        ContentLoadingProgressBar contentLoadingProgressBar2 = (ContentLoadingProgressBar) ((ViewGroup) actionView).getChildAt(0);
        if (contentLoadingProgressBar2 != null) {
            int dimensionPixelSize = contentLoadingProgressBar2.getResources().getDimensionPixelSize(R.dimen.f191144c);
            ViewGroup.LayoutParams layoutParams = contentLoadingProgressBar2.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            int dimensionPixelSize2 = contentLoadingProgressBar2.getResources().getDimensionPixelSize(R.dimen.f191156o);
            contentLoadingProgressBar2.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            boolean z2 = this.f194134h;
            if (z2) {
                mo167192c();
            } else if (!z2) {
                mo167189a();
            }
            contentLoadingProgressBar = contentLoadingProgressBar2;
        }
        this.f194133g = contentLoadingProgressBar;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IReporter reporter = YandexMetrica.getReporter(getApplicationContext(), "304c54b9-e8cd-424a-9e4c-a29cf9e9f6b5");
        Intrinsics.m151743i(reporter, "getReporter(applicationC…ldConfig.APP_METRICA_KEY)");
        C27317g1 c27317g1 = new C27317g1(reporter);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(CheckoutActivityKt.EXTRA_TEST_PARAMETERS);
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.m151742h(parcelableExtra, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters");
        this.f194132f = new C27282a(c27317g1, ((TestParameters) parcelableExtra).getShowLogs(), this);
        String loadUrl = getIntent().getStringExtra("ru.yoomoney.sdk.kassa.payments.extra.URL");
        if (loadUrl == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Intrinsics.m151743i(loadUrl, "requireNotNull(intent.getStringExtra(EXTRA_URL))");
        String stringExtra = getIntent().getStringExtra("ru.yoomoney.sdk.kassa.payments.extra.LOG_PARAM");
        Intrinsics.m151744j(loadUrl, "url");
        if (!URLUtil.isHttpsUrl(loadUrl)) {
            mo167190a(Integer.MIN_VALUE, "Not https:// url", loadUrl);
            return;
        }
        if (bundle == null && stringExtra != null) {
            C27282a c27282a = this.f194132f;
            if (c27282a == null) {
                Intrinsics.m151734B("reporterLogger");
                c27282a = null;
            }
            c27282a.mo167020c(stringExtra, null);
        }
        setContentView(R.layout.f191439u);
        setTitle((CharSequence) null);
        if (bundle == null) {
            FragmentTransaction fragmentTransactionM31024q = getSupportFragmentManager().m31024q();
            int i3 = R.id.f191400y;
            WebViewFragment.INSTANCE.getClass();
            Intrinsics.m151744j(loadUrl, "loadUrl");
            Intrinsics.m151744j("https://checkoutsdk.success", "redirectUrl");
            WebViewFragment webViewFragment = new WebViewFragment();
            webViewFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("loadUrl", loadUrl), TuplesKt.m150704a("returnUrl", "https://checkoutsdk.success")));
            fragmentTransactionM31024q.m31141s(i3, webViewFragment).mo30758j();
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebViewFragment.InterfaceC27861b
    public final void onSuccess() {
        C27282a c27282a = this.f194132f;
        if (c27282a == null) {
            Intrinsics.m151734B("reporterLogger");
            c27282a = null;
        }
        c27282a.mo167019a(true);
        setResult(-1, new Intent().putExtras(getIntent()));
        finish();
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        Toolbar toolbar = this.f194135i;
        if (toolbar != null) {
            ViewParent parent = toolbar.getParent();
            if (parent instanceof CollapsingToolbarLayout) {
                ((CollapsingToolbarLayout) parent).setTitle(charSequence);
                return;
            }
        }
        super.setTitle(charSequence);
    }
}
