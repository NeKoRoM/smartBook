package com.kursx.smartbook.shared.routing;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/shared/routing/BottomSheetManager;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "type", "Landroid/os/Bundle;", "arguments", "", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;Landroid/os/Bundle;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BottomSheetManager {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m108916a(BottomSheetManager bottomSheetManager, FragmentActivity fragmentActivity, Router.BottomSheet bottomSheet, Bundle bundle, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomSheetFragment");
            }
            if ((i3 & 4) != 0) {
                bundle = null;
            }
            bottomSheetManager.mo104118a(fragmentActivity, bottomSheet, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo104118a(FragmentActivity activity, Router.BottomSheet type, Bundle arguments);
}
