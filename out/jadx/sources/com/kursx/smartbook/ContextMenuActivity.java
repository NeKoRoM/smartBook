package com.kursx.smartbook;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.IntentExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.SharedTranslationTextReceiver;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/ContextMenuActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "", "D0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "j", "Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "y0", "()Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "setSharedTranslationTextReceiver", "(Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;)V", "sharedTranslationTextReceiver", "Lcom/kursx/smartbook/db/dao/BooksDao;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/db/dao/BooksDao;", "x0", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ContextMenuActivity extends Hilt_ContextMenuActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public SharedTranslationTextReceiver sharedTranslationTextReceiver;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final Unit m99385A0(ContextMenuActivity contextMenuActivity, View it) {
        Intrinsics.m151744j(it, "it");
        Intent intent = new Intent(contextMenuActivity, (Class<?>) ParallatorActivity.class);
        intent.setAction(contextMenuActivity.getIntent().getAction());
        intent.putExtras(contextMenuActivity.getIntent());
        intent.putExtra("android.intent.extra.TEXT", IntentExtensionsKt.m108745a(intent));
        contextMenuActivity.startActivity(intent);
        contextMenuActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final Unit m99386B0(ContextMenuActivity contextMenuActivity, View button) {
        Intrinsics.m151744j(button, "button");
        ViewExtensionsKt.m108796q(button);
        ProgressBar progressBar = (ProgressBar) contextMenuActivity.findViewById(R.id.f105573g);
        Intrinsics.m151741g(progressBar);
        ViewExtensionsKt.m108797r(progressBar);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(contextMenuActivity), null, null, new ContextMenuActivity$onCreate$4$1(contextMenuActivity, progressBar, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final Unit m99387C0(ContextMenuActivity contextMenuActivity, View it) {
        Intrinsics.m151744j(it, "it");
        contextMenuActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: D0 */
    private final void m99388D0() {
        Intent intent = new Intent(this, (Class<?>) ExternalTranslatorActivity.class);
        intent.setAction(getIntent().getAction());
        intent.setFlags(DriveFile.MODE_READ_ONLY);
        intent.putExtras(getIntent());
        intent.putExtra("android.intent.extra.TEXT", IntentExtensionsKt.m108745a(intent));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final Unit m99393z0(ContextMenuActivity contextMenuActivity, View it) {
        Intrinsics.m151744j(it, "it");
        contextMenuActivity.m99388D0();
        contextMenuActivity.finish();
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.Hilt_ContextMenuActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Function1 function1 = m99395y0().getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (function1 != null) {
            Intent intent = getIntent();
            Intrinsics.m151743i(intent, "getIntent(...)");
            String strM108745a = IntentExtensionsKt.m108745a(intent);
            if (strM108745a != null) {
                function1.invoke(strM108745a);
            }
            finish();
            return;
        }
        Intent intent2 = getIntent();
        Intrinsics.m151743i(intent2, "getIntent(...)");
        onNewIntent(intent2);
        setContentView(R.layout.f105587b);
        ActivityExtensionsKt.m108700g(this, R.id.f105580n, new Function1() { // from class: com.kursx.smartbook.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextMenuActivity.m99393z0(this.f109083b, (View) obj);
            }
        });
        ActivityExtensionsKt.m108700g(this, R.id.f105575i, new Function1() { // from class: com.kursx.smartbook.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextMenuActivity.m99385A0(this.f109416b, (View) obj);
            }
        });
        ActivityExtensionsKt.m108700g(this, R.id.f105570d, new Function1() { // from class: com.kursx.smartbook.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextMenuActivity.m99386B0(this.f109640b, (View) obj);
            }
        });
        ActivityExtensionsKt.m108700g(this, R.id.f105574h, new Function1() { // from class: com.kursx.smartbook.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextMenuActivity.m99387C0(this.f109641b, (View) obj);
            }
        });
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        super.onNewIntent(intent);
        String strM108745a = IntentExtensionsKt.m108745a(intent);
        if (strM108745a == null || strM108745a.length() == 0 || strM108745a.length() >= 512) {
            return;
        }
        m99388D0();
        finish();
    }

    /* JADX INFO: renamed from: x0 */
    public final BooksDao m99394x0() {
        BooksDao booksDao = this.booksDao;
        if (booksDao != null) {
            return booksDao;
        }
        Intrinsics.m151734B("booksDao");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final SharedTranslationTextReceiver m99395y0() {
        SharedTranslationTextReceiver sharedTranslationTextReceiver = this.sharedTranslationTextReceiver;
        if (sharedTranslationTextReceiver != null) {
            return sharedTranslationTextReceiver;
        }
        Intrinsics.m151734B("sharedTranslationTextReceiver");
        return null;
    }
}
