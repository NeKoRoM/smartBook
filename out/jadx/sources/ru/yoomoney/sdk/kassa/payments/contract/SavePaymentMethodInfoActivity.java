package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.text.HtmlCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.gui.widget.button.PrimaryButtonView;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/contract/SavePaymentMethodInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class SavePaymentMethodInfoActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f191996f = 0;

    /* JADX INFO: renamed from: h0 */
    public static final void m166943h0(SavePaymentMethodInfoActivity this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m166944i0(SavePaymentMethodInfoActivity this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CharSequence string;
        CharSequence string2;
        super.onCreate(bundle);
        setContentView(R.layout.f191438t);
        Toolbar onCreate$lambda$1 = (Toolbar) findViewById(R.id.f191337g2);
        onCreate$lambda$1.setNavigationOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SavePaymentMethodInfoActivity.m166943h0(this.f192264b, view);
            }
        });
        Intrinsics.m151743i(onCreate$lambda$1, "onCreate$lambda$1");
        Intrinsics.m151744j(onCreate$lambda$1, "<this>");
        int childCount = onCreate$lambda$1.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = onCreate$lambda$1.getChildAt(i3);
            if (childAt instanceof ImageButton) {
                ((ImageButton) childAt).setColorFilter(new PorterDuffColorFilter(InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor(), PorterDuff.Mode.SRC_ATOP));
            }
        }
        TextView textView = (TextView) findViewById(R.id.f191321c2);
        String stringExtra = getIntent().getStringExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TITLE_STRING");
        if (stringExtra == null || (string = HtmlCompat.m27576a(stringExtra, 0)) == null) {
            string = getResources().getString(getIntent().getIntExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TITLE", 0));
        }
        textView.setText(string);
        TextView textView2 = (TextView) findViewById(R.id.f191292U);
        String stringExtra2 = getIntent().getStringExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TEXT_STRING");
        if (stringExtra2 == null || (string2 = HtmlCompat.m27576a(stringExtra2, 0)) == null) {
            string2 = getResources().getString(getIntent().getIntExtra("ru.yoo.money.android.extra.SAVE_PAYMENT_INFO_TEXT", 0));
        }
        textView2.setText(string2);
        PrimaryButtonView primaryButtonView = (PrimaryButtonView) findViewById(R.id.f191357l2);
        primaryButtonView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.contract.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SavePaymentMethodInfoActivity.m166944i0(this.f192009b, view);
            }
        });
        InMemoryColorSchemeRepository inMemoryColorSchemeRepository = InMemoryColorSchemeRepository.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.m151743i(baseContext, "baseContext");
        primaryButtonView.setBackgroundTintList(inMemoryColorSchemeRepository.backgroundStateList(baseContext));
        int intExtra = getIntent().getIntExtra("ru.yoo.money.android.extra.ADDITIONAL_TEXT_RES", 0);
        Integer numValueOf = Integer.valueOf(intExtra);
        if (intExtra == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            ((TextView) findViewById(R.id.f191314b)).setText(numValueOf.intValue());
        }
    }
}
