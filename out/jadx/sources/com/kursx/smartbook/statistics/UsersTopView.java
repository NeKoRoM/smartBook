package com.kursx.smartbook.statistics;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.p005ui.platform.AbstractComposeView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/UsersTopView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "(Landroidx/compose/runtime/Composer;I)V", "", "Lcom/kursx/smartbook/statistics/UsersTopViewState;", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/runtime/MutableState;", "getState", "()Ljava/util/List;", "setState", "(Ljava/util/List;)V", "state", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UsersTopView extends AbstractComposeView {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsersTopView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.state = SnapshotStateKt__SnapshotStateKt.m15856e(CollectionsKt.m151042n(), null, 2, null);
    }

    public /* synthetic */ UsersTopView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // androidx.compose.p005ui.platform.AbstractComposeView
    /* JADX INFO: renamed from: a */
    public void mo10534a(Composer composer, int i3) {
        composer.mo14936q(-1310654996);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1310654996, i3, -1, "com.kursx.smartbook.statistics.UsersTopView.Content (UsersTopView.kt:51)");
        }
        if (!getState().isEmpty()) {
            UsersTopViewKt.m109222c(getState(), composer, 0);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
    }

    @NotNull
    public final List<UsersTopViewState> getState() {
        return (List) this.state.getValue();
    }

    public final void setState(@NotNull List<UsersTopViewState> list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.state.setValue(list);
    }
}
