package com.kursx.smartbook.shared;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.view.OnBackPressedCallback;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.mvp.MvpView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004Jc\u0010\u0016\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u000b2.\u0010\u0011\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/shared/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "m0", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lkotlin/Function1;", "", "Lkotlin/coroutines/Continuation;", "", "longProcess", "resultHandler", "", "withDialog", "Lkotlinx/coroutines/Job;", "j", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/Job;", "finish", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "j0", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "l0", "()Lcom/kursx/smartbook/shared/BaseActivity;", "messageId", "B", "(I)V", "", PglCryptUtils.KEY_MESSAGE, "r", "(Ljava/lang/String;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BaseActivity extends AppCompatActivity implements MvpView {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final Unit m108177k0(Function1 function1, kotlin.Result result) {
        Object value = result.getValue();
        if (kotlin.Result.m150691i(value) && function1 != null) {
            function1.invoke(value);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final void m108178n0(BaseActivity baseActivity, String str) {
        Toast.makeText(baseActivity, str, 0).show();
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: B */
    public void mo102079B(int messageId) {
        String string = getString(messageId);
        Intrinsics.m151743i(string, "getString(...)");
        mo102099r(string);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, R.anim.f117410b, R.anim.f117409a);
        } else {
            overridePendingTransition(R.anim.f117410b, R.anim.f117409a);
        }
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: j */
    public Job mo102095j(Function2 longProcess, final Function1 resultHandler, boolean withDialog) {
        Intrinsics.m151744j(longProcess, "longProcess");
        return ActivityExtensionsKt.m108696c(LifecycleOwnerKt.m31350a(this), longProcess, new Function1() { // from class: com.kursx.smartbook.shared.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseActivity.m108177k0(resultHandler, (kotlin.Result) obj);
            }
        }, this, withDialog);
    }

    /* JADX INFO: renamed from: j0 */
    public void mo100492j0() {
        finish();
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public BaseActivity mo102100s() {
        return this;
    }

    /* JADX INFO: renamed from: m0 */
    public void mo99966m0() {
        getOnBackPressedDispatcher().m312h(new OnBackPressedCallback() { // from class: com.kursx.smartbook.shared.BaseActivity$initOnBackPressedDispatcher$1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                this.f117237d.mo100492j0();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mo99966m0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.m151744j(menu, "menu");
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo523v(true);
            supportActionBar.mo519r(true);
            Drawable drawableM875b = AppCompatResources.m875b(this, com.kursx.smartbook.res.R.drawable.f114243c);
            if (drawableM875b != null) {
                supportActionBar.mo522u(drawableM875b);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.m151744j(item, "item");
        if (item.getItemId() == 16908332) {
            mo100492j0();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: r */
    public void mo102099r(final String message) {
        Intrinsics.m151744j(message, "message");
        runOnUiThread(new Runnable() { // from class: com.kursx.smartbook.shared.d
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.m108178n0(this.f118054b, message);
            }
        });
    }
}
