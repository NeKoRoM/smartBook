package com.kursx.smartbook.settings.translators;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p507navigation.Activity;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorsActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class TranslatorsActivity extends Hilt_TranslatorsActivity {
    @Override // com.kursx.smartbook.settings.translators.Hilt_TranslatorsActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f117444c);
        SoftKeysPanel.f117961a.m108477m(this, ActivityExtensionsKt.m108698e(this, R.id.f117434r));
        Activity.m38500a(this, R.id.f117429m).m38640p0(com.kursx.smartbook.settings.R.navigation.f115450b);
    }
}
