package com.kursx.smartbook.home_new;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.p005ui.platform.AbstractComposeView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14332zm;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR;\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R;\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R;\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R+\u0010$\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/home_new/FirstDayTrialWidgetView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "(Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/MutableState;", "getOnClickClose", "()Lkotlin/jvm/functions/Function0;", "setOnClickClose", "(Lkotlin/jvm/functions/Function0;)V", "onClickClose", "l", "getOnClickOpen", "setOnClickOpen", "onClickOpen", "m", "getOnClickMore", "setOnClickMore", "onClickMore", "", C13832nb.f102296q, "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "description", "home_new_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FirstDayTrialWidgetView extends AbstractComposeView {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState onClickClose;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState onClickOpen;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState onClickMore;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState description;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstDayTrialWidgetView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.onClickClose = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.onClickOpen = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.onClickMore = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.description = SnapshotStateKt__SnapshotStateKt.m15856e(StringResKt.m109984b(StringRes.days_free_trial, C14332zm.f104889e) + " + " + StringResKt.m109984b(StringRes.first_month_off, new Object[0]), null, 2, null);
    }

    public /* synthetic */ FirstDayTrialWidgetView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // androidx.compose.p005ui.platform.AbstractComposeView
    /* JADX INFO: renamed from: a */
    public void mo10534a(Composer composer, int i3) {
        composer.mo14936q(-446046118);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-446046118, i3, -1, "com.kursx.smartbook.home_new.FirstDayTrialWidgetView.Content (FirstDayTrialWidgetHolder.kt:61)");
        }
        final Function0<Unit> onClickClose = getOnClickClose();
        if (onClickClose == null) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return;
        }
        final Function0<Unit> onClickOpen = getOnClickOpen();
        if (onClickOpen == null) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return;
        }
        final Function0<Unit> onClickMore = getOnClickMore();
        if (onClickMore == null) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
        } else {
            Context context = getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            SmartBookThemeKt.m111124d(ContextExtensionsKt.m101029a(context), ComposableLambdaKt.m16516e(-1234990187, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetView$Content$1
                /* JADX INFO: renamed from: b */
                public final void m103574b(Composer composer2, int i4) {
                    if ((i4 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1234990187, i4, -1, "com.kursx.smartbook.home_new.FirstDayTrialWidgetView.Content.<anonymous> (FirstDayTrialWidgetHolder.kt:67)");
                    }
                    FirstDayTrialWidgetKt.m103570b(this.f110464b.getDescription(), onClickClose, onClickOpen, onClickMore, null, composer2, 0, 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m103574b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer, 54), composer, 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
        }
    }

    @NotNull
    public final String getDescription() {
        return (String) this.description.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnClickClose() {
        return (Function0) this.onClickClose.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnClickMore() {
        return (Function0) this.onClickMore.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnClickOpen() {
        return (Function0) this.onClickOpen.getValue();
    }

    public final void setDescription(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.description.setValue(str);
    }

    public final void setOnClickClose(@Nullable Function0<Unit> function0) {
        this.onClickClose.setValue(function0);
    }

    public final void setOnClickMore(@Nullable Function0<Unit> function0) {
        this.onClickMore.setValue(function0);
    }

    public final void setOnClickOpen(@Nullable Function0<Unit> function0) {
        this.onClickOpen.setValue(function0);
    }
}
