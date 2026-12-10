package com.kursx.smartbook.cards;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordEditingActivity;", "Lcom/kursx/smartbook/cards/WordCreatingActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "n1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a1", "Landroid/content/Intent;", "intent", "", "b1", "(Landroid/content/Intent;)Z", "Lkotlinx/coroutines/Job;", "g1", "()Lkotlinx/coroutines/Job;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onClick", "(Landroid/view/View;)V", "J0", "()Z", "editable", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordEditingActivity extends WordCreatingActivity implements View.OnClickListener {
    /* JADX INFO: renamed from: n1 */
    private final void m100728n1() {
        if (m100680k().getRemove()) {
            MaterialDialog.m43403v(DialogBuilder.f117290a.m108234e(this, com.kursx.smartbook.shared.R.string.f117905x0, com.kursx.smartbook.shared.R.string.f117832p), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.cards.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WordEditingActivity.m100729o1(this.f106640b, (MaterialDialog) obj);
                }
            }, 2, null).show();
            return;
        }
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        String string = getString(com.kursx.smartbook.shared.R.string.f117914y0, m100680k().mo102726e(this));
        Intrinsics.m151743i(string, "getString(...)");
        dialogBuilder.m108238l(this, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public static final Unit m100729o1(final WordEditingActivity wordEditingActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        wordEditingActivity.mo102095j(new WordEditingActivity$deleteAll$1$1(wordEditingActivity, null), new Function1() { // from class: com.kursx.smartbook.cards.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordEditingActivity.m100730p1(this.f106641b, (Unit) obj);
            }
        }, true);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static final Unit m100730p1(WordEditingActivity wordEditingActivity, Unit it) {
        Intrinsics.m151744j(it, "it");
        wordEditingActivity.setResult(-1, wordEditingActivity.getIntent());
        wordEditingActivity.finish();
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity
    /* JADX INFO: renamed from: J0 */
    public boolean mo100661J0() {
        return m100680k().getEdit();
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity
    /* JADX INFO: renamed from: a1 */
    protected void mo100674a1() {
        super.mo100674a1();
        m100670U0().setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.cards.WordEditingActivity$initLanguageDropDown$1
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                this.f106552b.m100668R0().m100715C(this.f106552b.m100665N0(), position);
            }
        });
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router routerM100669T0 = m100669T0();
        DropDown dropDownM100664M0 = m100664M0();
        WordCreatingKit wordCreatingKitMo100710j = m100668R0().mo100710j();
        Intrinsics.m151742h(wordCreatingKitMo100710j, "null cannot be cast to non-null type com.kursx.smartbook.cards.WordEditingKit");
        LanguageSpinnerAdapter.Companion.m108321m(companion, routerM100669T0, dropDownM100664M0, ((WordEditingKit) wordCreatingKitMo100710j).getWord().getLang(), m100666O0(), 0, null, 48, null);
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity
    /* JADX INFO: renamed from: b1 */
    public boolean mo100675b1(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        if (intent.getSerializableExtra("WORD_WITH_TRANSLATIONS_EXTRA") == null) {
            return false;
        }
        m100668R0().m100719G(intent);
        return true;
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity
    /* JADX INFO: renamed from: g1 */
    protected Job mo100676g1() {
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new WordEditingActivity$save$1(this, null), 3, null);
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity, android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        if (view.getId() == R.id.f106401l) {
            m100728n1();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.kursx.smartbook.cards.WordCreatingActivity, com.kursx.smartbook.cards.Hilt_WordCreatingActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!m100680k().getEdit()) {
            ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this, R.id.f106405p));
            ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this, R.id.f106400k));
            m100670U0().setEnabled(false);
            m100664M0().setEnabled(false);
            m100673Y0().setEnabled(false);
        }
        ViewExtensionsKt.m108797r(ActivityExtensionsKt.m108698e(this, R.id.f106401l));
    }
}
